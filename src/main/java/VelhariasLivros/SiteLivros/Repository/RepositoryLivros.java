package VelhariasLivros.SiteLivros.Repository;

import VelhariasLivros.SiteLivros.Model.Livros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryLivros extends JpaRepository<Livros, Long> {
}
