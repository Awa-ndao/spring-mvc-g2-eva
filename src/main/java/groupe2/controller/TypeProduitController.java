package groupe2.controller;

import groupe2.entity.TypeProduit;
import groupe2.service.TypeProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/type")
public class TypeProduitController {

    @Autowired
    private TypeProduitService typeProduitService;

    @GetMapping
    public String getList(Model model) {
        List<TypeProduit> list = typeProduitService.findAll();
        model.addAttribute("types", list);
        return "type";
    }

    @GetMapping("/new")
    public String form() {
        return "form-type";
    }

    @PostMapping
    public String save(@ModelAttribute TypeProduit typeProduit) {
        typeProduitService.save(typeProduit);
        return "redirect:/type";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        typeProduitService.delete(id);
        return "redirect:/type";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        TypeProduit typeProduit = typeProduitService.findById(id);
        model.addAttribute("type", typeProduit);
        return "form-type";
    }
}