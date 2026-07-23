package groupe2.repository.impl;

import groupe2.entity.TypeProduit;
import groupe2.repository.TypeProduitRepository;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class TypeProduitRepositoryImpl implements TypeProduitRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void save(TypeProduit typeProduit) {
        entityManager.merge(typeProduit);
    }

    @Override
    public List<TypeProduit> findAll() {
        return entityManager
                .createQuery("FROM TypeProduit", TypeProduit.class)
                .getResultList();
    }

    @Override
    public TypeProduit findById(Long id) {
        return entityManager.find(TypeProduit.class, id);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        TypeProduit typeProduit = findById(id);

        if (typeProduit != null) {
            entityManager.remove(typeProduit);
        }
    }
}