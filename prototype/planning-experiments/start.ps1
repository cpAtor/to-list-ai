$prototypePath = Split-Path -Parent $MyInvocation.MyCommand.Path
$bundledPython = 'C:\Users\chait\.cache\codex-runtimes\codex-primary-runtime\dependencies\python\python.exe'

if (Test-Path -LiteralPath $bundledPython) {
    & $bundledPython -m http.server 4174 --bind 127.0.0.1 --directory $prototypePath
    exit $LASTEXITCODE
}

$pythonCommand = Get-Command python -ErrorAction SilentlyContinue
if ($pythonCommand) {
    & $pythonCommand.Source -m http.server 4174 --bind 127.0.0.1 --directory $prototypePath
    exit $LASTEXITCODE
}

throw 'Python is required to serve this throwaway prototype.'
