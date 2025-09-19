// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "TotalAplicacionesTotalKeyboard",
    platforms: [.iOS(.v14)],
    products: [
        .library(
            name: "TotalAplicacionesTotalKeyboard",
            targets: ["TotalKeyboardPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor-swift-pm.git", from: "7.0.0")
    ],
    targets: [
        .target(
            name: "TotalKeyboardPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor-swift-pm"),
                .product(name: "Cordova", package: "capacitor-swift-pm")
            ],
            path: "ios/Sources/TotalKeyboardPlugin"),
        .testTarget(
            name: "TotalKeyboardPluginTests",
            dependencies: ["TotalKeyboardPlugin"],
            path: "ios/Tests/TotalKeyboardPluginTests")
    ]
)