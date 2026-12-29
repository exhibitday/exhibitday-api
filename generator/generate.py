"""Rebuilds the generated code of every SDK from openapi.json.

python generator/generate.py [--download]    --download fetches the current public description first.
"""
import importlib
import sys
import urllib.request
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE))
import model  # noqa: E402

if "--download" in sys.argv:
    with urllib.request.urlopen("https://api.exhibitday.com/openapi.json", timeout=60) as answer:
        (HERE / "openapi.json").write_bytes(answer.read())
api = model.load(HERE / "openapi.json")
for language in ("python", "javascript", "dotnet", "java", "ruby"):
    if (HERE / f"write_{language}.py").exists():
        importlib.import_module(f"write_{language}").write(api, HERE.parent / language)
print(f"{api.operations} operations, {len(api.schemas)} record types")
importlib.import_module("guides").write(HERE.parent)
importlib.import_module("llms").write(api, HERE.parent)
