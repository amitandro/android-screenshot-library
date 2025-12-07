//
//  Screenshot.swift
//  ScreenshotLibrary
//
//  Created on 12/7/2025.
//

import Foundation

struct Screenshot: Codable, Identifiable {
    let id: String
    let filename: String
    let timestamp: Date
    let path: String
    
    enum CodingKeys: String, CodingKey {
        case id
        case filename
        case timestamp
        case path
    }
}

struct ScreenshotUploadResponse: Codable {
    let success: Bool
    let message: String
    let screenshotId: String?
}
