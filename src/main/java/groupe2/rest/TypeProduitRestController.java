package groupe2.rest;


import groupe2.entity.TypeProduit;
import groupe2.service.TypeProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type")
public class TypeProduitRestController {

    @Autowired
    private TypeProduitService typeProduitService;

    @GetMapping
    public List<TypeProduit> getList(){
        List<TypeProduit> list = typeProduitService.findAll();
        return list;
    }

    @PostMapping
    public String save(@RequestBody TypeProduit typeProduit){
        typeProduitService.save(typeProduit);
        return "Type ajoute avec succes";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        typeProduitService.delete(id);
        return "Type supprime avec succes";
    }

    @PutMapping("/edit/{id}")
    public TypeProduit edit(@PathVariable Long id, @RequestBody TypeProduit typeProduit){
        TypeProduit typeProduitBd = typeProduitService.findById(id);
        typeProduitBd.setLibelle(typeProduit.getLibelle());
        typeProduitService.save(typeProduitBd);

        return typeProduitBd;
    }

}