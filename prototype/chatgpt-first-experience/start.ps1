$prototypePath = Split-Path -Parent $MyInvocation.MyCommand.Path
$pythonCommand = Get-Command python -ErrorAction SilentlyContinue
if ($pythonCommand) { & $pythonCommand.Source -m http.server 4177 --bind 127.0.0.1 --directory $prototypePath; exit $LASTEXITCODE }
throw 'Python is required to serve this throwaway prototype.'
