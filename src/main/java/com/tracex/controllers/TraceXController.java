package com.tracex.controllers;

import com.tracex.services.ParcelsServices;
import com.tracex.services.PostOfficeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TraceXController {

    @Autowired
    private ParcelsServices parcelsServices;

    @Autowired
    private PostOfficeServices postOfficeServices;

    @GetMapping("/")
    public String dashboard(Model model) {
        long totalParcels = parcelsServices.getAllParcels().size();
        long deliveredParcels = parcelsServices.getAllParcels().stream()
                .filter(p -> "DELIVERED".equals(p.getStatus())).count();
        long inTransitParcels = parcelsServices.getAllParcels().stream()
                .filter(p -> "IN_TRANSIT".equals(p.getStatus())).count();
        long totalOffices = postOfficeServices.getAllPostOffices().size();

        model.addAttribute("totalParcels", totalParcels);
        model.addAttribute("deliveredParcels", deliveredParcels);
        model.addAttribute("inTransitParcels", inTransitParcels);
        model.addAttribute("totalOffices", totalOffices);
        model.addAttribute("recentParcels", parcelsServices.getAllParcels()
                .stream().limit(5).toList());
        return "dashboard";
    }
}
