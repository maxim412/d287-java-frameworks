package com.example.demo;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class VeloxsDataInitializer implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    public VeloxsDataInitializer(PartRepository partRepository, ProductRepository productRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Clear existing parts and products in the repositories
        partRepository.deleteAll();
        productRepository.deleteAll();

        // Create a map to store counts of each product and part
        Map<String, Integer> productCounts = new HashMap<>();
        Map<String, Integer> partCounts = new HashMap<>();

        // Simulate adding products and parts, including duplicates
        String[] productNames = {"Cyborg PC", "Robot PC", "Mordekaiser PC", "Psychedelic PC", "Sylas PC"};
        String[] partNames = {"Case", "CPU", "Motherboard", "Ram", "GPU"};

        for (String productName : productNames) {
            productCounts.put(productName, productCounts.getOrDefault(productName, 0) + 1);
        }

        for (String partName : partNames) {
            partCounts.put(partName, partCounts.getOrDefault(partName, 0) + 1);
        }

        // Create sets to store parts and products
        Set<Part> partsSet = new LinkedHashSet<>();
        Set<Product> productsSet = new LinkedHashSet<>();

        // Create and save multi-pack parts based on duplicates
        for (Map.Entry<String, Integer> entry : partCounts.entrySet()) {
            String partName = entry.getKey();
            Integer count = entry.getValue();

            if (count > 1) {
                Part multiPackPart = new InhousePart("Multi-pack " + partName, 5 * count,  5* count, 5,10);
                partsSet.add(multiPackPart);
                partRepository.save(multiPackPart);
            } else {
                Part part = new InhousePart(partName, 200,5 ,5,10);
                partsSet.add(part);
                partRepository.save(part);
            }


        }

        for (Map.Entry<String, Integer> entry : productCounts.entrySet()) {
            String productName = entry.getKey();
            Integer count = entry.getValue();

            Product product = new Product(productName, 1000 * count, 5* count);
            productsSet.add(product);
            productRepository.save(product);
        }

        // Print the stored products' names, prices, and inventory in ascending order
        System.out.println("Stored Products (Ascending Order):");
        List<Product> sortedProducts = new ArrayList<>(productsSet);
        sortedProducts.sort(Comparator.comparing(Product::getName));
        sortedProducts.forEach(product -> {
            System.out.println("Name: " + product.getName());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Inventory: " + product.getInv());
            System.out.println("--------------------");
        });

        // Print the stored parts' names, prices, and inventory in ascending order
        System.out.println("Stored Parts (Ascending Order):");
        List<Part> sortedParts = new ArrayList<>(partsSet);
        sortedParts.sort(Comparator.comparing(Part::getName));
        sortedParts.forEach(part -> {
            System.out.println("Name: " + part.getName());
            System.out.println("Price: " + part.getPrice());
            System.out.println("Inventory: " + part.getInv());
            System.out.println("--------------------");
        });

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products: "+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts: "+partRepository.count());
        System.out.println(partRepository.findAll());
    }
}