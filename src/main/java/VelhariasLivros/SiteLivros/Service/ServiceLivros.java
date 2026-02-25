package VelhariasLivros.SiteLivros.Service;


import VelhariasLivros.SiteLivros.Controller.CreateBookDTO;
import VelhariasLivros.SiteLivros.Model.Livros;
import VelhariasLivros.SiteLivros.Repository.RepositoryLivros;
import ch.qos.logback.core.testUtil.RandomUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
public class ServiceLivros {

    private final RepositoryLivros repositoryLivros;

    public ServiceLivros(RepositoryLivros repositoryLivros){
        this.repositoryLivros = repositoryLivros;
    }



    //Lista toda o banco de dados
    public List<Livros> getAll(){
        return repositoryLivros.findAll();
    }

    // post new book
    public int saveBook(@RequestBody CreateBookDTO createBookDTO)
    {
        var livro = new Livros(0,createBookDTO.name(),createBookDTO.price(),createBookDTO.quantity());
        System.out.println(livro.getId());
        repositoryLivros.save(livro);
        return livro.getId();
    }

    public Optional<Livros> find(String id){return repositoryLivros.findById(Long.parseLong(id));}

    public void delete(String id) {
        boolean exist = repositoryLivros.existsById(Long.parseLong(id));

        if (exist) {
            repositoryLivros.deleteById(Long.parseLong(id));
        } else {
            System.out.println("that user not exist");
        }
    }

    public void updateBook(String userId, CreateBookDTO createBookDTO){
        boolean exist = repositoryLivros.existsById(Long.parseLong(userId));
        var userEntity = repositoryLivros.findById(Long.parseLong(userId));

        if(exist){
            var user = userEntity.get();
            if(createBookDTO.name() != null){
                user.setName(createBookDTO.name());
            }
            if(createBookDTO.price() != 0){
                user.setPrice(createBookDTO.price());
            }
            if(createBookDTO.quantity() != 0){
                user.setPrice(createBookDTO.quantity());
            }

            repositoryLivros.save(user);

        }



    }

}
