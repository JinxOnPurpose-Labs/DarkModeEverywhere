#!/usr/bin/env python3
"""Check the actual distributable, not merely the compiler's exit code."""
import hashlib
import json
import re
import pathlib
import struct
import sys
import zipfile

root = pathlib.Path(__file__).resolve().parents[1]
jar = pathlib.Path(sys.argv[1]) if len(sys.argv) > 1 else root / 'build/libs/dark-mode-everywhere-fabric-26.4-1.0.2-jinx.1.jar'
with zipfile.ZipFile(jar) as archive:
    assert archive.testzip() is None, 'Archive integrity failure'
    names = archive.namelist()
    assert len(names) == len(set(names)), 'Duplicate archive paths'
    assert not any(n.startswith(('/', 'net/minecraft/', 'com/mojang/')) or '..' in pathlib.PurePosixPath(n).parts for n in names)
    assert not any(n.endswith(('.log', '.token', '.secret', '.sqlite')) or n.startswith(('run/', 'config/')) for n in names)
    assert 'META-INF/mods.toml' not in names, 'Obsolete Forge metadata must not be shipped'
    mod = json.loads(archive.read('fabric.mod.json'))
    assert mod['id'] == 'darkmodeeverywhere' and mod['environment'] == 'client'
    profiles = {'1.0.0-jinx.1': '>=0.170.1', '1.0.1-jinx.1': '>=0.169.4', '1.0.2-jinx.1': '>=0.169.4'}
    assert mod['version'] in profiles and jar.name.endswith('-' + mod['version'] + '.jar')
    assert mod['depends'] == {'fabricloader': '>=0.20.1', 'minecraft': '=26.4', 'java': '>=25', 'fabric-api': profiles[mod['version']]}
    assert archive.read('LICENSE_darkmodeeverywhere') == (root / 'LICENSE').read_bytes()
    mixins = json.loads(archive.read('darkmodeeverywhere.mixins.json'))
    assert mixins['required'] and mixins['injectors']['defaultRequire'] == 1
    expectedMixins = ['GameRenderMixin', 'FontMixin', 'ShaderInstanceMixin']
    if mod['version'] == '1.0.2-jinx.1': expectedMixins.append('ShaderReloadMixin')
    assert mixins['client'] == expectedMixins
    classes = [n for n in names if n.endswith('.class')]
    assert len(classes) == (10 if mod['version'] == '1.0.2-jinx.1' else 9), classes
    currentVersion = re.search(r"^version = '([^']+)'", (root / 'build.gradle').read_text(), re.M).group(1)
    compared = 0
    for name in classes:
        data = archive.read(name)
        assert data[:4] == b'\xca\xfe\xba\xbe' and struct.unpack('>H', data[6:8])[0] == 69
        assert name.startswith('com/buuz135/darkmodeeverywhere/') and 'Test' not in name
        compiled = root / 'build/classes/java/main' / name
        if mod['version'] == currentVersion and compiled.exists():
            assert data == compiled.read_bytes(), 'JAR/classpath byte mismatch'
            compared += 1
    for shader in ['perfect_dark', 'less_perfect_dark', 'toasted_light']:
        name = f'assets/darkmodeeverywhere/shaders/core/{shader}.fsh'
        assert archive.read(name) == (root / 'src/main/resources' / name).read_bytes()
        assert archive.read(name).startswith(b'#version 330')
    pack = json.loads(archive.read('pack.mcmeta'))['pack']
    assert pack['min_format'] == [104, 0] and pack['max_format'] == [104, 0]
print(json.dumps({'jar': jar.name, 'bytes': jar.stat().st_size, 'sha256': hashlib.sha256(jar.read_bytes()).hexdigest(), 'classes': len(classes), 'exactCompiledClassesCompared': compared, 'metadataLicenseShadersPackAndArchiveVerified': True}, indent=2))
