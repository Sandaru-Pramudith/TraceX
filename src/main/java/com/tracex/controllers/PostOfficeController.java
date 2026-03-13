package com.tracex.controllers;

import com.tracex.models.PostOffice;
import com.tracex.services.PostOfficeServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/offices")
public class PostOfficeController {

    @Autowired
    private PostOfficeServices postOfficeServices;

    @GetMapping
    public String listOffices(Model model) {
        model.addAttribute("offices", postOfficeServices.getAllPostOffices());
        return "offices/list";
    }

    @GetMapping("/new")
    public String newOfficeForm(Model model) {
        model.addAttribute("office", new PostOffice());
        return "offices/form";
    }

    @PostMapping("/save")
    public String saveOffice(@Valid @ModelAttribute("office") PostOffice office, BindingResult result) {
        if (result.hasErrors()) return "offices/form";
        postOfficeServices.savTraceXOffice(office);
        return "redirect:/offices";
    }

    @GetMapping("/{id}/edit")
    public String editOfficeForm(@PathVariable Long id, Model model) {
        PostOffice office = postOfficeServices.getPostOfficeById(id)
                .orElseThrow(() -> new RuntimeException("Post office not found"));
        model.addAttribute("office", office);
        return "offices/form";
    }

    @PostMapping("/{id}/update")
    public String updateOffice(@PathVariable Long id, @Valid @ModelAttribute("office") PostOffice office,
                                BindingResult result) {
        if (result.hasErrors()) return "offices/form";
        office.setId(id);
        postOfficeServices.updatTraceXOffice(office);
        return "redirect:/offices";
    }

    @PostMapping("/{id}/delete")
    public String deleteOffice(@PathVariable Long id) {
        postOfficeServices.deletTraceXOffice(id);
        return "redirect:/offices";
    }
}
