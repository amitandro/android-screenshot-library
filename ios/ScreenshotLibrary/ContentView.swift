import SwiftUI

struct ContentView: View {
    @StateObject private var screenshotManager = ScreenshotManager()
    @State private var showAlert = false
    @State private var alertMessage = ""
    
    var body: some View {
        NavigationView {
            VStack(spacing: 20) {
                Text("iOS Screenshot Library")
                    .font(.title)
                    .fontWeight(.bold)
                    .padding(.top, 40)
                
                Text(screenshotManager.statusMessage)
                    .padding()
                    .background(Color.gray.opacity(0.2))
                    .cornerRadius(8)
                    .padding(.horizontal)
                
                if let image = screenshotManager.lastScreenshot {
                    Image(uiImage: image)
                        .resizable()
                        .scaledToFit()
                        .frame(height: 300)
                        .cornerRadius(10)
                        .padding()
                }
                
                Button(action: {
                    captureScreenshot()
                }) {
                    Text("Take Screenshot")
                        .frame(maxWidth: .infinity)
                        .padding()
                        .background(Color.blue)
                        .foregroundColor(.white)
                        .cornerRadius(10)
                }
                .padding(.horizontal)
                
                Button(action: {
                    uploadScreenshot()
                }) {
                    Text("Upload to Backend")
                        .frame(maxWidth: .infinity)
                        .padding()
                        .background(screenshotManager.lastScreenshotPath != nil ? Color.green : Color.gray)
                        .foregroundColor(.white)
                        .cornerRadius(10)
                }
                .padding(.horizontal)
                .disabled(screenshotManager.lastScreenshotPath == nil)
                
                Spacer()
            }
            .navigationBarTitleDisplayMode(.inline)
        }
        .alert(isPresented: $showAlert) {
            Alert(title: Text("Screenshot"), message: Text(alertMessage), dismissButton: .default(Text("OK")))
        }
    }
    
    private func captureScreenshot() {
        screenshotManager.takeScreenshot { result in
            switch result {
            case .success(let path):
                alertMessage = "Screenshot saved to: \(path)"
                showAlert = true
            case .failure(let error):
                alertMessage = "Error: \(error.localizedDescription)"
                showAlert = true
            }
        }
    }
    
    private func uploadScreenshot() {
        screenshotManager.uploadToBackend { result in
            switch result {
            case .success:
                alertMessage = "Screenshot uploaded successfully!"
                showAlert = true
            case .failure(let error):
                alertMessage = "Upload failed: \(error.localizedDescription)"
                showAlert = true
            }
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
