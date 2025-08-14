# Script to download car images
$imageDir = "$PSScriptRoot\frontend\public\images\cars"

# Create directory if it doesn't exist
if (!(Test-Path $imageDir)) {
    New-Item -ItemType Directory -Path $imageDir -Force
}

# Car image URLs
$carImages = @(
    @{name="toyota-camry.jpg"; url="https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb?w=800&q=80"}, # Toyota Camry
    @{name="honda-accord.jpg"; url="https://images.unsplash.com/photo-1590510696537-c0c8b6f72c7d?w=800&q=80"}, # Honda Accord
    @{name="ford-mustang.jpg"; url="https://images.unsplash.com/photo-1584345604476-8ec5e12e42dd?w=800&q=80"}, # Ford Mustang
    @{name="chevrolet-camaro.jpg"; url="https://images.unsplash.com/photo-1552519507-da3b142c6e3d?w=800&q=80"}, # Chevrolet Camaro
    @{name="bmw-3-series.jpg"; url="https://images.unsplash.com/photo-1556189250-72ba954cfc2b?w=800&q=80"}, # BMW 3 Series
    @{name="mercedes-c-class.jpg"; url="https://images.unsplash.com/photo-1563720223185-11003d516935?w=800&q=80"}, # Mercedes C-Class
    @{name="audi-a4.jpg"; url="https://images.unsplash.com/photo-1606664515524-ed2f786a0bd6?w=800&q=80"}, # Audi A4
    @{name="tesla-model-3.jpg"; url="https://images.unsplash.com/photo-1560958089-b8a1929cea89?w=800&q=80"} # Tesla Model 3
)

# Download each image
foreach ($car in $carImages) {
    $output = "$imageDir\$($car.name)"
    Write-Host "Downloading $($car.name)..."
    Invoke-WebRequest -Uri $car.url -OutFile $output
    Write-Host "Downloaded to $output"
}

Write-Host "All car images downloaded successfully!"
