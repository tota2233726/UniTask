$ErrorActionPreference = 'Stop'
Set-Location (Split-Path $PSScriptRoot -Parent)
$base = 'https://raw.githubusercontent.com/gradle/gradle/v8.9.0'
New-Item -ItemType Directory -Force gradle/wrapper | Out-Null
Invoke-WebRequest "$base/gradlew" -OutFile gradlew
Invoke-WebRequest "$base/gradlew.bat" -OutFile gradlew.bat
Invoke-WebRequest "$base/gradle/wrapper/gradle-wrapper.jar" -OutFile gradle/wrapper/gradle-wrapper.jar
Write-Host 'Gradle wrapper downloaded. Open the UniTask folder in Android Studio.'
