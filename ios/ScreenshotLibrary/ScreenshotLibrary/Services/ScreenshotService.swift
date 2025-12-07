//
//  ScreenshotService.swift
//  ScreenshotLibrary
//
//  Created on 12/7/2025.
//

import Foundation
import UIKit

enum ScreenshotError: Error {
    case captureFailure
    case savingFailure
}

class ScreenshotService: ObservableObject {
    @Published var isProcessing = false
    
    func captureScreenshot(completion: @escaping (Result<String, Error>) -> Void) {
        isProcessing = true
        
        DispatchQueue.main.async {
            guard let window = UIApplication.shared.windows.first else {
                completion(.failure(ScreenshotError.captureFailure))
                self.isProcessing = false
                return
            }
            
            let renderer = UIGraphicsImageRenderer(bounds: window.bounds)
            let image = renderer.image { context in
                window.layer.render(in: context.cgContext)
            }
            
            self.saveScreenshot(image: image, completion: completion)
        }
    }
    
    private func saveScreenshot(image: UIImage, completion: @escaping (Result<String, Error>) -> Void) {
        guard let imageData = image.pngData() else {
            completion(.failure(ScreenshotError.savingFailure))
            isProcessing = false
            return
        }
        
        let timestamp = Int(Date().timeIntervalSince1970)
        let filename = "screenshot_\(timestamp).png"
        
        if let documentsDirectory = FileManager.default.urls(for: .documentDirectory, in: .userDomainMask).first {
            let fileURL = documentsDirectory.appendingPathComponent(filename)
            
            do {
                try imageData.write(to: fileURL)
                completion(.success(fileURL.path))
            } catch {
                completion(.failure(error))
            }
        } else {
            completion(.failure(ScreenshotError.savingFailure))
        }
        
        isProcessing = false
    }
    
    func uploadScreenshot(imagePath: String, completion: @escaping (Result<Bool, Error>) -> Void) {
        // This will connect to the Spring Boot backend
        guard let url = URL(string: "http://localhost:8080/api/screenshots/upload") else {
            completion(.failure(ScreenshotError.savingFailure))
            return
        }
        
        var request = URLRequest(url: url)
        request.httpMethod = "POST"
        request.setValue("application/json", forHTTPHeaderField: "Content-Type")
        
        let task = URLSession.shared.dataTask(with: request) { data, response, error in
            if let error = error {
                completion(.failure(error))
                return
            }
            
            completion(.success(true))
        }
        
        task.resume()
    }
}
