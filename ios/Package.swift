// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "MobileApp",
    platforms: [
        .iOS(.v15)
    ],
    products: [
        .library(
            name: "MobileApp",
            targets: ["MobileApp"]
        ),
    ],
    dependencies: [
        // Add your dependencies here
        // Example: .package(url: "https://github.com/Alamofire/Alamofire.git", from: "5.8.0")
    ],
    targets: [
        .target(
            name: "MobileApp",
            dependencies: []
        ),
        .testTarget(
            name: "MobileAppTests",
            dependencies: ["MobileApp"]
        ),
    ]
)
