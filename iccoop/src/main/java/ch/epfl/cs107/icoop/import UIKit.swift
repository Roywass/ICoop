import UIKit

class ViewController: UIViewController {

    override func viewDidLoad() {
        super.viewDidLoad()

        // Configuration du bouton
        let button = UIButton(type: .system)
        button.frame = CGRect(x: 100, y: 200, width: 200, height: 50)
        button.setTitle("Appuyez-moi", for: .normal)
        button.addTarget(self, action: #selector(buttonTapped), for: .touchUpInside)

        // Ajout du bouton à la vue
        self.view.addSubview(button)
    }

    // Action du bouton
    @objc func buttonTapped() {
        let alert = UIAlertController(title: "Bonjour", message: "Vous avez appuyé sur le bouton!", preferredStyle: .alert)
        alert.addAction(UIAlertAction(title: "OK", style: .default))
        present(alert, animated: true, completion: nil)
    }
}
