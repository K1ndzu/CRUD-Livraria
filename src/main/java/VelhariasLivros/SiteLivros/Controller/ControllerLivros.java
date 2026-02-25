package VelhariasLivros.SiteLivros.Controller;


import VelhariasLivros.SiteLivros.Model.Livros;
import VelhariasLivros.SiteLivros.Service.ServiceLivros;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/livros")
public class ControllerLivros {


    @Autowired
    private final ServiceLivros serviceLivros;

    public ControllerLivros(ServiceLivros serviceLivros) {
        this.serviceLivros = serviceLivros;
    }
    @GetMapping("/v1/{userId}")
    public ResponseEntity<Livros> livroByID(@PathVariable("userId")String userId){
        var user = serviceLivros.find(userId);
        if (user.isPresent()){
        return ResponseEntity.ok(user.get());
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/get")
    public List<Livros> getAll(){
        return serviceLivros.getAll();
    }

    @PostMapping("/post")
    public ResponseEntity<CreateBookDTO> createUser(@RequestBody CreateBookDTO createBookDTO){
        var idNewUser = serviceLivros.saveBook(createBookDTO);
        return ResponseEntity.created(URI.create("/user/" + idNewUser)).build();
    }


    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId){
        serviceLivros.delete(userId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/put/{userId}")
    public ResponseEntity<Void> updateUser(@PathVariable String userId, @RequestBody CreateBookDTO createBookDTO){
        serviceLivros.updateBook(userId, createBookDTO);
        return ResponseEntity.noContent().build();
    }


}
