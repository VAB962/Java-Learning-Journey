
$ErrorActionPreference = "Continue"

# Go to the project directory
$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectPath

Write-Host "================================="
Write-Host "  AUTOMATIC GIT PUSH STARTED"
Write-Host "================================="

# Verify branch
$branch = git branch --show-current

if ($branch -ne "master") {
    Write-Host "Error: Expected master branch."
    exit 1
}

# Verify remote
$remote = git remote get-url origin

if ($LASTEXITCODE -ne 0) {
    Write-Host "Error: GitHub remote not configured."
    exit 1
}

Write-Host "Branch: $branch"
Write-Host "Remote: $remote"

while ($true) {

    # Check for changes
    git add -A

    $hasChanges = git diff --cached --quiet

    if ($LASTEXITCODE -ne 0) {

        $time = Get-Date -Format "yyyy-MM-dd HH:mm:ss"

        Write-Host "Changes detected!"
        Write-Host "Creating automatic commit..."

        git commit -m "Auto update: $time"

        if ($LASTEXITCODE -eq 0) {

            Write-Host "Commit successful!"
            Write-Host "Pushing to GitHub..."

            git push origin master

            if ($LASTEXITCODE -eq 0) {
                Write-Host "Successfully pushed to GitHub!"
            }
            else {
                Write-Host "Push failed. Your commit remains local."
            }
        }
    }

    Start-Sleep -Seconds 15
}
