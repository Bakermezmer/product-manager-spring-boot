package ma.ensa.productmanager.web;

import jakarta.validation.Valid;
import ma.ensa.productmanager.entities.Product;
import ma.ensa.productmanager.repositories.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/products")
    public String listProducts(
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            Model model
    ) {
        if (keyword.isBlank()) {
            model.addAttribute("listProducts", productRepository.findAll());
        } else {
            model.addAttribute(
                    "listProducts",
                    productRepository.findByNameContainsIgnoreCase(keyword)
            );
        }

        model.addAttribute("keyword", keyword);

        return "products";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        return "formProduct";
    }

    @PostMapping("/products/save")
    public String saveProduct(
            @Valid @ModelAttribute("product") Product product,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "formProduct";
        }

        productRepository.save(product);

        return "redirect:/products";
    }

    @GetMapping("/products/edit/{id}")
    public String editProduct(
            @PathVariable("id") Long id,
            Model model
    ) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        model.addAttribute("product", product);

        return "formProduct";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productRepository.deleteById(id);

        return "redirect:/products";
    }
}