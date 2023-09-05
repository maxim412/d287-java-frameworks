package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.PartService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Controller
public class AddProductController {

    @Autowired
    private ApplicationContext context;
    private PartService partService;
    private ProductService productService;
    private static Product product1;

    @GetMapping("/showFormAddProduct")
    public String showFormAddPart(Model theModel) {
        theModel.addAttribute("parts", partService.findAll());
        product1 = new Product();
        theModel.addAttribute("product", product1);

        List<Part> availParts = new ArrayList<>();
        for (Part p : partService.findAll()) {
            if (!product1.getParts().contains(p)) {
                availParts.add(p);
            }
        }
        theModel.addAttribute("availparts", availParts);
        theModel.addAttribute("assparts", product1.getParts());
        return "productForm";
    }

    @PostMapping("/showFormAddProduct")
    public String submitForm(@Valid @ModelAttribute("product") Product product, BindingResult bindingResult, Model theModel) {
        theModel.addAttribute("product", product);

        // Check for low inventory
        if (product.getInv() < product.getMinInventory()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory is below the minimum allowed.");
        }

        // Check for high inventory (only if low inventory check passes)
        if (product.getInv() > product.getMaxInventory()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory exceeds the maximum allowed.");
        }

        if (bindingResult.hasErrors()) {
            Product product2 = productService.findById((int) product.getId());
            theModel.addAttribute("parts", partService.findAll());
            List<Part> availParts = new ArrayList<>();
            for (Part p : partService.findAll()) {
                if (!product2.getParts().contains(p)) {
                    availParts.add(p);
                }
            }
            theModel.addAttribute("availparts", availParts);
            theModel.addAttribute("assparts", product2.getParts());
            return "productForm";
        }

        ProductService repo = context.getBean(ProductService.class);

        if (product.getId() != 0) {
            Product product2 = repo.findById((int) product.getId());
            product.setInv(product2.getInv()); // Set the inventory to the current value
            repo.save(product);
            return "confirmationaddproduct";
        }

        return "mainscreen";
    }

    @GetMapping("/showProductFormForUpdate")
    public String showProductFormForUpdate(@RequestParam("productID") int theId, Model theModel) {
        theModel.addAttribute("parts", partService.findAll());
        Product theProduct = productService.findById(theId);
        product1 = theProduct;

        theModel.addAttribute("product", theProduct);
        theModel.addAttribute("assparts", theProduct.getParts());

        List<Part> availParts = new ArrayList<>();
        for (Part p : partService.findAll()) {
            if (!theProduct.getParts().contains(p)) {
                availParts.add(p);
            }
        }
        theModel.addAttribute("availparts", availParts);

        return "productForm";
    }

    @GetMapping("/deleteproduct")
    public String deleteProduct(@RequestParam("productID") int theId, Model theModel) {
        Product product2 = productService.findById(theId);
        for (Part part : product2.getParts()) {
            part.getProducts().remove(product2);
            partService.save(part);
        }
        product2.getParts().removeAll(product2.getParts());
        productService.save(product2);
        productService.deleteById(theId);

        return "confirmationdeleteproduct";
    }

    public AddProductController(PartService partService, ProductService productService) {
        this.partService = partService;
        this.productService = productService;
    }

    @GetMapping("/associatepart")
    public String associatePart(@Valid @RequestParam("partID") int theID, Model theModel) {
        if (product1.getName() == null) {
            return "saveproductscreen";
        } else {
            Part selectedPart = partService.findById(theID);

            // Add the selected part to the product
            product1.getParts().add(selectedPart);

            // Add the product to the part's list of products
            selectedPart.getProducts().add(product1);

            // Save the updated product and part
            productService.save(product1);
            partService.save(selectedPart);

            theModel.addAttribute("product", product1);
            theModel.addAttribute("assparts", product1.getParts());

            List<Part> availParts = new ArrayList<>();
            for (Part p : partService.findAll()) {
                if (!product1.getParts().contains(p)) {
                    availParts.add(p);
                }
            }
            theModel.addAttribute("availparts", availParts);

            return "productForm";
        }
    }

    @GetMapping("/removepart")
    public String removePart(@RequestParam("partID") int theID, Model theModel) {
        theModel.addAttribute("product", product1);
        product1.getParts().remove(partService.findById(theID));

        // Remove the product from the part's list of products
        Part selectedPart = partService.findById(theID);
        selectedPart.getProducts().remove(product1);

        // Save the updated product and part
        productService.save(product1);
        partService.save(selectedPart);

        theModel.addAttribute("assparts", product1.getParts());

        List<Part> availParts = new ArrayList<>();
        for (Part p : partService.findAll()) {
            if (!product1.getParts().contains(p)) {
                availParts.add(p);
            }
        }
        theModel.addAttribute("availparts", availParts);

        return "productForm";
    }
}
