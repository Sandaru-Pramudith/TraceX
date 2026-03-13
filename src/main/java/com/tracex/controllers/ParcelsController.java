package com.tracex.controllers;

import com.tracex.models.Parcel;
import com.tracex.models.ParcelStatusForm;
import com.tracex.services.ParcelsServices;
import com.tracex.services.ParcelHistoryServices;
import com.tracex.services.PostOfficeServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/parcels")
public class ParcelsController {

    @Autowired
    private ParcelsServices parcelsServices;

    @Autowired
    private ParcelHistoryServices parcelHistoryServices;

    @Autowired
    private PostOfficeServices postOfficeServices;

    @GetMapping
    public String listParcels(@RequestParam(required = false) String search, Model model) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("parcels", parcelsServices.searchParcels(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("parcels", parcelsServices.getAllParcels());
        }
        return "parcels/list";
    }

    @GetMapping("/new")
    public String newParcelForm(Model model) {
        model.addAttribute("parcel", new Parcel());
        model.addAttribute("postOffices", postOfficeServices.getAllPostOffices());
        return "parcels/form";
    }

    @PostMapping("/save")
    public String saveParcel(@Valid @ModelAttribute Parcel parcel, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("postOffices", postOfficeServices.getAllPostOffices());
            return "parcels/form";
        }
        parcelsServices.saveParcel(parcel);
        return "redirect:/parcels";
    }

    @GetMapping("/{id}")
    public String viewParcel(@PathVariable Long id, Model model) {
        Parcel parcel = parcelsServices.getParcelById(id)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));
        model.addAttribute("parcel", parcel);
        model.addAttribute("history", parcelHistoryServices.getHistoryByParcelId(id));
        model.addAttribute("statusForm", new ParcelStatusForm());
        model.addAttribute("statuses", parcelsServices.getAllStatuses());
        return "parcels/view";
    }

    @GetMapping("/{id}/edit")
    public String editParcelForm(@PathVariable Long id, Model model) {
        Parcel parcel = parcelsServices.getParcelById(id)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));
        model.addAttribute("parcel", parcel);
        model.addAttribute("postOffices", postOfficeServices.getAllPostOffices());
        return "parcels/form";
    }

    @PostMapping("/{id}/update")
    public String updateParcel(@PathVariable Long id, @Valid @ModelAttribute Parcel parcel,
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("postOffices", postOfficeServices.getAllPostOffices());
            return "parcels/form";
        }
        parcel.setId(id);
        parcelsServices.updateParcel(parcel);
        return "redirect:/parcels";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @ModelAttribute ParcelStatusForm form) {
        parcelsServices.updateStatus(id, form);
        return "redirect:/parcels/" + id;
    }

    @PostMapping("/{id}/delete")
    public String deleteParcel(@PathVariable Long id) {
        parcelsServices.deleteParcel(id);
        return "redirect:/parcels";
    }
}
