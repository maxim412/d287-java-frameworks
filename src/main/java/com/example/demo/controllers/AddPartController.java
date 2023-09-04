package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.service.*;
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

/**
 *
 *
 *
 *
 */
@Controller
public class AddPartController {
    @Autowired
    private ApplicationContext context;

    private final PartService partService;

    @Autowired
    public AddPartController(PartService partService) {
        this.partService = partService;
    }

    @PostMapping("/updatePart")
    public String updatePart(@Valid @ModelAttribute("part") Part part, BindingResult bindingResult) {
        // Check if the inventory is below the minimum
        if (part.getInv() < part.getMinInventory()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory is below the minimum allowed.");
        }

        // Check if the inventory exceeds the maximum (only if the minimum check passed)
        if (part.getInv() > part.getMaxInventory()) {
            bindingResult.rejectValue("inv", "error.inv", "Inventory exceeds the maximum allowed.");
        }

        // Handle other validation errors here if needed

        if (bindingResult.hasErrors()) {
            // Return to the form with error messages
            return "partForm";
        }

        // Handle the case when validation passes
        // Save the updated part
        partService.save(part);
        return "redirect:/";
    }

    @GetMapping("/showPartFormForUpdate")
    public String showPartFormForUpdate(@RequestParam("partID") int theId, Model theModel) {
        PartService repo = context.getBean(PartServiceImpl.class);
        OutsourcedPartService outsourcedRepo = context.getBean(OutsourcedPartServiceImpl.class);
        InhousePartService inhouseRepo = context.getBean(InhousePartServiceImpl.class);

        // Try to retrieve an in-house part
        InhousePart inhousePart = inhouseRepo.findById(theId);

        if (inhousePart != null) {
            // If it's an in-house part, add it to the model
            System.out.println("In-house Part found: " + inhousePart);
            theModel.addAttribute("inhousepart", inhousePart);
            return "InhousePartForm";
        }

        // Try to retrieve an outsourced part
        OutsourcedPart outsourcedPart = outsourcedRepo.findById(theId);

        if (outsourcedPart != null) {
            // If it's an outsourced part, add it to the model
            System.out.println("Outsourced Part found: " + outsourcedPart);
            theModel.addAttribute("outsourcedpart", outsourcedPart);
            return "OutsourcedPartForm";
        }

        // Try to retrieve a regular part
        Part part = repo.findById(theId);

        if (part != null) {
            // If it's a regular part, add it to the model
            System.out.println("Regular Part found: " + part);
            theModel.addAttribute("part", part);
            return "partForm";
        }

        // Handle the case when no part is found with the given ID
        // You can add appropriate error handling or redirection logic here
        System.out.println("Part not found with ID: " + theId);
        return "errorpage"; // Adjust this to your needs
    }


    @GetMapping("/deletepart")
    public String deletePart(@Valid @RequestParam("partID") int theId,  Model theModel){
        PartService repo = context.getBean(PartServiceImpl.class);
        Part part=repo.findById(theId);
        if(part.getProducts().isEmpty()){
            repo.deleteById(theId);
            return "confirmationdeletepart";
        }
        else{
            return "negativeerror";
        }
    }

}
