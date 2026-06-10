package com.vcube.LSMS.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.vcube.LSMS.model.Customer;
import com.vcube.LSMS.repo.CustomerRepository;

@Controller
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    // ✅ LIST CUSTOMERS
    @GetMapping("/customers")
    public String list(Model model) {
        model.addAttribute("customers", repo.findAll());
        return "customers";
    }

    // ✅ SHOW ADD FORM
    @GetMapping("/customers/new")
    public String showAddForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "add-customer";
    }

    // ✅ SAVE CUSTOMER
    @PostMapping("/customers")
    public String save(@ModelAttribute Customer customer) {
        repo.save(customer);
        return "redirect:/customers";
    }

    // ✅ EDIT CUSTOMER
    @GetMapping("/customers/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Customer customer = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        model.addAttribute("customer", customer);
        return "edit-customer";
    }

    // ✅ UPDATE CUSTOMER
    @PostMapping("/customers/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Customer customer) {
        customer.setId(id);
        repo.save(customer);
        return "redirect:/customers";
    }

    // ✅ DELETE CUSTOMER
    @GetMapping("/customers/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/customers";
    }
}