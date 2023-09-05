package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 *
 *
 *
 *
 */

@Controller
public class MainScreenControllerr {
   // private final PartRepository partRepository;
   // private final ProductRepository productRepository;'

    private PartService partService;
    private ProductService productService;

    private List<Part> theParts;
    private List<Product> theProducts;


    public MainScreenControllerr(PartService partService,ProductService productService){
        this.partService=partService;
        this.productService=productService;
    }

    @GetMapping("/buyButtonSuccessMessage")
    public String showBuyButtonSuccessMessage() {
        return "buyButtonSuccessMessage";
    }

    @GetMapping("/buyButtonFailureMessage")
    public String buyButtonFailureMessage(){
        return "buyButtonFailureMessage";
    }
    @GetMapping("/")
    public String redirectToMainScreen() {
        return "redirect:/mainscreen";
    }
    @PostMapping("/buyProduct")
    public String buyProduct(@RequestParam("productID") int productId, Model model) {
        // Use the existing findById method with the int ID
        Product product = productService.findById(productId);
        System.out.println("Button clicked");

        if (product != null && product.getInv() > 0) {
            // Decrement the product's inventory by 1
            System.out.println("Product ID: " + product.getId());
            System.out.println("Product Inventory Before Purchase: " + product.getInv());

            product.setInv(product.getInv() - 1);
            productService.save(product); // Save the updated product


            // Assuming a successful purchase
            model.addAttribute("message", "Purchase successful!");



            return "redirect:/buyButtonSuccessMessage";
        } else {
            System.out.println("Didn't find product");

            // Handle out-of-stock or invalid product scenarios
            // Or for a failed purchase
            model.addAttribute("purchaseResult", "Purchase failed. Product is out of stock or invalid.");

            return "redirect:/buyButtonFailureMessage";
        }
    }
    @GetMapping("/mainscreen")
    public String listPartsandProducts(Model theModel, @Param("partkeyword") String partkeyword, @Param("productkeyword") String productkeyword){
        //add to the spring model
        List<Part> partList=partService.listAll(partkeyword);
        theModel.addAttribute("parts",partList);
        theModel.addAttribute("partkeyword",partkeyword);
    //    theModel.addAttribute("products",productService.findAll());
        List<Product> productList=productService.listAll(productkeyword);
        theModel.addAttribute("products", productList);
        theModel.addAttribute("productkeyword",productkeyword);
        return "mainscreen";
    }

    @GetMapping("/about")
    public String aboutPage() {
        return "about"; // Return the name of the HTML template for the About Us page
    }
}
