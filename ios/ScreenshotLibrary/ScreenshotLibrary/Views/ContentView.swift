//
//  ContentView.swift
//  ScreenshotLibrary
//
//  Created on 12/7/2025.
//

import SwiftUI

struct ContentView: View {
    @StateObject private var screenshotService = ScreenshotService()
    @State private var screenshotResult: String = ""
    
    var body: some View {
        NavigationView {
            VStack(spacing: 20) {
                Text("iOS Screenshot Library")
                    .font(.largeTitle)
                    .fontWeight(.bold)
                    .padding()
                
                Button(action: {
                    takeScreenshot()
                }) {
                    HStack {
                        Image(systemName: "camera.fill")
                        Text("Take Screenshot")
                    }
                    .padding()
                    .background(Color.blue)
                    .foregroundColor(.white)
                    .cornerRadius(10)
                }
                
                if !screenshotResult.isEmpty {
                    Text(screenshotResult)
                        .padding()
                        .multilineTextAlignment(.center)
                }
                
                Spacer()
            }
            .padding()
            .navigationTitle("Screenshot Library")
        }
    }
    
    private func takeScreenshot() {
        screenshotService.captureScreenshot { result in
            switch result {
            case .success(let path):
                screenshotResult = "Screenshot saved to: \(path)"
            case .failure(let error):
                screenshotResult = "Error: \(error.localizedDescription)"
            }
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
