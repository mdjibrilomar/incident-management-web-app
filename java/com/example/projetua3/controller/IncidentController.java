package com.example.projetua3.controller;

import com.example.projetua3.model.Incident;
import com.example.projetua3.repository.IncidentRepository;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

@Controller
public class IncidentController {

    private static final Logger logger = LoggerFactory.getLogger(IncidentController.class);

    private final IncidentRepository incidentRepository;
    private final int pageSize;

    public IncidentController(IncidentRepository incidentRepository,
                              @Value("${app.pagination.page-size:5}") int pageSize) {
        this.incidentRepository = incidentRepository;
        this.pageSize = pageSize;
    }

    @GetMapping("/")
    public String rootRedirect() {
        return "redirect:/Incidents";
    }

    @GetMapping("/Incidents")
    public String index(@RequestParam(name = "page", defaultValue = "1") int page,
                        Model model,
                        @ModelAttribute("successMessage") String successMessage) {

        int currentPage = Math.max(page, 1);
        Pageable pageable = PageRequest.of(currentPage - 1, pageSize);
        Page<Incident> incidentPage = incidentRepository.findAllByOrderByDateCreationDesc(pageable);

        int totalPages = incidentPage.getTotalPages();
        List<Integer> pageNumbers = totalPages > 0
                ? IntStream.rangeClosed(1, totalPages).boxed().toList()
                : List.of(1);

        model.addAttribute("incidentPage", incidentPage);
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("pageNumbers", pageNumbers);

        if (successMessage != null && !successMessage.isBlank()) {
            model.addAttribute("successMessage", successMessage);
        }

        logger.info("Accès à la liste des incidents - page {}", currentPage);
        return "index";
    }

    @GetMapping("/Incidents/Details/{id}")
    public String details(@PathVariable("id") Long id,
                          @RequestParam(name = "page", defaultValue = "1") int page,
                          Model model,
                          RedirectAttributes redirectAttributes) {

        Optional<Incident> incidentOpt = incidentRepository.findById(id);
        if (incidentOpt.isEmpty()) {
            logger.warn("Tentative d'accès aux détails d'un incident inexistant : {}", id);
            redirectAttributes.addFlashAttribute("successMessage", "Incident introuvable.");
            return "redirect:/Incidents?page=" + page;
        }

        model.addAttribute("incident", incidentOpt.get());
        model.addAttribute("currentPage", page);
        logger.info("Consultation des détails de l'incident {}", id);
        return "details";
    }

    @GetMapping("/Incidents/Create")
    public String showCreateForm(@RequestParam(name = "page", defaultValue = "1") int page,
                                 Model model) {
        model.addAttribute("incident", new Incident());
        model.addAttribute("currentPage", page);
        logger.info("Affichage du formulaire de création d'incident");
        return "create";
    }

    @PostMapping("/Incidents/Create")
    public String create(@Valid @ModelAttribute("incident") Incident incident,
                         BindingResult bindingResult,
                         @RequestParam(name = "page", defaultValue = "1") int page,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("currentPage", page);
            logger.warn("Erreurs de validation lors de la création d'un incident");
            return "create";
        }

        Incident saved = incidentRepository.save(incident);
        logger.info("Création d'un nouvel incident avec id {}", saved.getIncidentId());

        redirectAttributes.addFlashAttribute("successMessage", "Incident créé avec succès.");
        return "redirect:/Incidents?page=" + page;
    }

    @GetMapping("/Incidents/Edit/{id}")
    public String showEditForm(@PathVariable("id") Long id,
                               @RequestParam(name = "page", defaultValue = "1") int page,
                               Model model,
                               RedirectAttributes redirectAttributes) {

        Optional<Incident> incidentOpt = incidentRepository.findById(id);
        if (incidentOpt.isEmpty()) {
            logger.warn("Tentative de modification d'un incident inexistant : {}", id);
            redirectAttributes.addFlashAttribute("successMessage", "Incident introuvable.");
            return "redirect:/Incidents?page=" + page;
        }

        model.addAttribute("incident", incidentOpt.get());
        model.addAttribute("currentPage", page);
        logger.info("Affichage du formulaire de modification pour l'incident {}", id);
        return "edit";
    }

    @PostMapping("/Incidents/Edit/{id}")
    public String edit(@PathVariable("id") Long id,
                       @Valid @ModelAttribute("incident") Incident formIncident,
                       BindingResult bindingResult,
                       @RequestParam(name = "page", defaultValue = "1") int page,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        Optional<Incident> existingOpt = incidentRepository.findById(id);
        if (existingOpt.isEmpty()) {
            logger.warn("Tentative de sauvegarde d'un incident inexistant : {}", id);
            redirectAttributes.addFlashAttribute("successMessage", "Incident introuvable.");
            return "redirect:/Incidents?page=" + page;
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("currentPage", page);
            logger.warn("Erreurs de validation lors de la modification de l'incident {}", id);
            return "edit";
        }

        Incident existing = existingOpt.get();
        existing.setTitre(formIncident.getTitre());
        existing.setDescription(formIncident.getDescription());
        existing.setGravite(formIncident.getGravite());
        existing.setStatut(formIncident.getStatut());

        incidentRepository.save(existing);
        logger.info("Modification de l'incident {}", id);

        redirectAttributes.addFlashAttribute("successMessage", "Incident modifié avec succès.");
        return "redirect:/Incidents?page=" + page;
    }

    @GetMapping("/Incidents/Delete/{id}")
    public String showDeleteConfirmation(@PathVariable("id") Long id,
                                         @RequestParam(name = "page", defaultValue = "1") int page,
                                         Model model,
                                         RedirectAttributes redirectAttributes) {

        Optional<Incident> incidentOpt = incidentRepository.findById(id);
        if (incidentOpt.isEmpty()) {
            logger.warn("Tentative de suppression d'un incident inexistant : {}", id);
            redirectAttributes.addFlashAttribute("successMessage", "Incident introuvable.");
            return "redirect:/Incidents?page=" + page;
        }

        model.addAttribute("incident", incidentOpt.get());
        model.addAttribute("currentPage", page);
        logger.info("Affichage de la page de confirmation de suppression pour l'incident {}", id);
        return "delete";
    }

    @PostMapping("/Incidents/Delete/{id}")
    public String delete(@PathVariable("id") Long id,
                         @RequestParam(name = "page", defaultValue = "1") int page,
                         RedirectAttributes redirectAttributes) {

        if (incidentRepository.existsById(id)) {
            incidentRepository.deleteById(id);
            logger.info("Suppression de l'incident {}", id);
            redirectAttributes.addFlashAttribute("successMessage", "Incident supprimé avec succès.");
        } else {
            logger.warn("Tentative de suppression d'un incident inexistant : {}", id);
            redirectAttributes.addFlashAttribute("successMessage", "Incident introuvable.");
        }

        return "redirect:/Incidents?page=" + page;
    }
}
