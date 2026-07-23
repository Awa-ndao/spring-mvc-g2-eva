package groupe2.repository;

import groupe2.entity.TypeProduit;

import java.util.List;

public interface TypeProduitRepository {
    void save(TypeProduit typeProduit);

    List<TypeProduit> findAll();

    TypeProduit findById(Long id);

    void delete(Long id);
}