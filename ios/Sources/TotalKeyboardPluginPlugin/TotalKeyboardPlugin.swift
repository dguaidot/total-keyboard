import Foundation

@objc public class TotalKeyboardPlugin: NSObject {
    @objc public func echo(_ value: String) -> String {
        print(value)
        return value
    }
}
