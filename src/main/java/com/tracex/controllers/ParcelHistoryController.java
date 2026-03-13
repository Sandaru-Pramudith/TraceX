package com.tracex.controllers;

import com.tracex.services.ParcelHistoryServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/history")
public class ParcelHistoryController {

    @Autowired
    private ParcelHistoryServices parcelHistoryServices;

    @GetMapping
    public String allHistory(Model model) {
        model.addAttribute("historyList", parcelHistoryServices.getAllHistory());
        return "history/list";
    }

    @GetMapping("/parcel/{parcelId}")
    public String parcelHistory(@PathVariable Long parcelId, Model model) {
        model.addAttribute("historyList", parcelHistoryServices.getHistoryByParcelId(parcelId));
        model.addAttribute("parcelId", parcelId);
        return "history/list";
    }
}
