package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.InhousePartService;
import com.example.demo.service.InhousePartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;

@Controller
public class AddInhousePartController{
    @Autowired
    private ApplicationContext context;

    @GetMapping("/showFormAddInPart")
    public String showFormAddInhousePart(Model theModel) {
        InhousePart inhousepart = new InhousePart();
        theModel.addAttribute("inhousepart", inhousepart);
        return "InhousePartForm";
    }

    @PostMapping("/updateInhousePart") // Updated mapping
    public String updateInhousePart(@Valid @ModelAttribute("inhousepart") InhousePart part, BindingResult bindingResult, Model theModel) {
        theModel.addAttribute("inhousepart", part);

        // Check if the inventory is below the minimum
        if (part.getInv() < part.getMinInventory()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory is below the minimum allowed.");
        }

        // Check if the inventory exceeds the maximum
        if (part.getInv() > part.getMaxInventory()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory exceeds the maximum allowed.");
        }

        if (bindingResult.hasErrors()) {
            return "InhousePartForm";
        } else {
            InhousePartService repo = context.getBean(InhousePartServiceImpl.class);
            InhousePart ip = repo.findById((int) part.getId());
            if (ip != null) {
                part.setProducts(ip.getProducts());
            }
            repo.save(part);
            return "confirmationaddpart";
        }
    }
}