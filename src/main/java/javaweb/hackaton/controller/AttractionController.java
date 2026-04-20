package javaweb.hackaton.controller;

import javaweb.hackaton.model.Attraction;
import javaweb.hackaton.service.AttractionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/attraction")
public class AttractionController {

    private final AttractionService attractionService;

    public AttractionController(AttractionService attractionService) {
        this.attractionService = attractionService;
    }

    @GetMapping
    public String getAttraction(@RequestParam(value = "search", required = false) String search, Model model) {
        model.addAttribute("attractions", attractionService.searchAttractions(search));
        return "attraction";
    }

    @GetMapping("/form")
    public String getForm(@RequestParam(value = "id", required = false) Long id, Model model) {
        Attraction attraction = id != null ? attractionService.findById(id).orElse(new Attraction()) : new Attraction();
        model.addAttribute("attraction", attraction);
        return "form";
    }

    @PostMapping("/save")
    public String saveAttraction(@ModelAttribute Attraction attraction, Model model) {
        if (attraction.getName() == null || attraction.getName().trim().isEmpty()) {
            model.addAttribute("nameError", "Name khong hop le");
            model.addAttribute("attraction", attraction);
            return "form";
        }
        if (attraction.getName().length() < 10 || attraction.getName().length() > 200) {
            model.addAttribute("nameError", "Tên từ 10-200 ký tự");
            model.addAttribute("attraction", attraction);
            return "form";
        }

        if (attraction.getLocation() == null || attraction.getLocation().trim().isEmpty()) {
            model.addAttribute("locationError", "Location không hợp lệ");
            model.addAttribute("attraction", attraction);
            return "form";
        }
        if (attraction.getRating() == null) {
            model.addAttribute("ratingError", "Rating không hợp lệ");
            model.addAttribute("attraction", attraction);
            return "form";
        }
        if (attraction.getRating() < 1 || attraction.getRating() > 5) {
            model.addAttribute("ratingError", "Đánh giá từ 1-5");
            model.addAttribute("attraction", attraction);
            return "form";
        }
        attractionService.save(attraction);
        return "redirect:/attraction";
    }

    @GetMapping("/delete")
    public String deleteAttraction(@RequestParam("id") Long id) {
        attractionService.deleteById(id);
        return "redirect:/attraction";
    }
}
