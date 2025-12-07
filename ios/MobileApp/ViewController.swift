import UIKit

class ViewController: UIViewController {

    @IBOutlet weak var label: UILabel!
    @IBOutlet weak var button: UIButton!
    
    private let apiService = ApiService.shared

    override func viewDidLoad() {
        super.viewDidLoad()
        setupUI()
    }

    private func setupUI() {
        label.text = "Welcome to Mobile App!"
        button.setTitle("Click Me", for: .normal)
        button.addTarget(self, action: #selector(buttonTapped), for: .touchUpInside)
    }

    @objc private func buttonTapped() {
        label.text = "Button clicked!"
        
        // Example API call
        Task {
            do {
                let response = try await apiService.getHello()
                await MainActor.run {
                    if let message = response["message"] {
                        self.label.text = message
                    }
                }
            } catch {
                print("Error: \(error)")
            }
        }
    }
}
