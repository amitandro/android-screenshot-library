import UIKit
import SwiftUI

class ScreenshotManager: ObservableObject {
    @Published var statusMessage: String = "Ready to capture screenshots"
    @Published var lastScreenshot: UIImage?
    @Published var lastScreenshotPath: String?
    
    private let apiClient = APIClient()
    
    func takeScreenshot(completion: @escaping (Result<String, Error>) -> Void) {
        DispatchQueue.main.async {
            guard let window = UIApplication.shared.windows.first(where: { $0.isKeyWindow }) else {
                completion(.failure(ScreenshotError.noWindow))
                return
            }
            
            let renderer = UIGraphicsImageRenderer(bounds: window.bounds)
            let image = renderer.image { context in
                window.drawHierarchy(in: window.bounds, afterScreenUpdates: true)
            }
            
            self.lastScreenshot = image
            
            // Save to documents directory
            if let data = image.pngData() {
                let filename = "screenshot_\(Date().timeIntervalSince1970).png"
                let documentsPath = FileManager.default.urls(for: .documentDirectory, in: .userDomainMask)[0]
                let fileURL = documentsPath.appendingPathComponent(filename)
                
                do {
                    try data.write(to: fileURL)
                    self.lastScreenshotPath = fileURL.path
                    self.statusMessage = "Screenshot captured successfully"
                    completion(.success(fileURL.path))
                } catch {
                    self.statusMessage = "Failed to save screenshot"
                    completion(.failure(error))
                }
            }
        }
    }
    
    func uploadToBackend(completion: @escaping (Result<Void, Error>) -> Void) {
        guard let screenshotPath = lastScreenshotPath else {
            completion(.failure(ScreenshotError.noScreenshot))
            return
        }
        
        let deviceId = UIDevice.current.identifierForVendor?.uuidString ?? "unknown"
        let request = ScreenshotUploadRequest(
            deviceId: deviceId,
            platform: "ios",
            timestamp: Int64(Date().timeIntervalSince1970 * 1000),
            filePath: screenshotPath
        )
        
        apiClient.uploadScreenshot(request: request) { [weak self] result in
            DispatchQueue.main.async {
                switch result {
                case .success:
                    self?.statusMessage = "Screenshot uploaded successfully"
                    completion(.success(()))
                case .failure(let error):
                    self?.statusMessage = "Upload failed: \(error.localizedDescription)"
                    completion(.failure(error))
                }
            }
        }
    }
}

enum ScreenshotError: Error {
    case noWindow
    case noScreenshot
    case saveFailed
}

extension ScreenshotError: LocalizedError {
    var errorDescription: String? {
        switch self {
        case .noWindow:
            return "No window available for screenshot"
        case .noScreenshot:
            return "No screenshot available to upload"
        case .saveFailed:
            return "Failed to save screenshot"
        }
    }
}
