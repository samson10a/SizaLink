/*
 * SizaLink — Copyright (c) 2026 Mosa Nkuna. All rights reserved.
 */
package za.sizalink.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import za.sizalink.model.Complaint;
import za.sizalink.service.ComplaintService;

@Controller
public class WebController {
    private final ComplaintService service;
    public WebController(ComplaintService service) { this.service = service; }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("complaints", service.all());
        model.addAttribute("total", service.count());
        model.addAttribute("unresolved", service.unresolvedCount());
        model.addAttribute("pressure", service.pressureIndex());
        return "index";
    }
    @GetMapping("/report")
    public String report(Model model) { model.addAttribute("complaint", new Complaint()); return "report"; }
    @PostMapping("/report")
    public String submit(@ModelAttribute Complaint complaint, Model model) {
        Complaint saved = service.submit(complaint);
        model.addAttribute("submitted", saved);
        return "submitted";
    }
    @GetMapping("/track")
    public String track(@RequestParam(required=false) String reference, Model model) {
        if (reference != null && !reference.isBlank()) model.addAttribute("result", service.track(reference.trim()));
        model.addAttribute("reference", reference);
        return "track";
    }
    // DEMO ONLY: this route has no authentication. Secure it before public deployment.
    @PostMapping("/admin/complaints/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        if (!java.util.List.of("RECEIVED","IN_PROGRESS","REFERRED","RESOLVED").contains(status))
            throw new IllegalArgumentException("Unsupported status");
        service.updateStatus(id, status);
        return "redirect:/";
    }
    @GetMapping("/about")
    public String about() { return "about"; }
}
