package dev.matheus.api10practices;

import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Usado para indicar que a classe é um controlador REST e lidar com solicitações HTTP
@RequestMapping("/api/v1/users") //Usado para mapear solicitações HTTP para métodos de manipulador específicos,
//definindo o caminho base para todas as solicitações nesse controlador ex: /users
public class UserController {


    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }
    @GetMapping("/all")
    List<User> getAllUsers(Pageable page, @RequestParam(required = false) String name) throws Exception {

        if(page.getPageNumber() > 0){
            throw new GlobalExceptionHandler().handlePageError();
        }

        if(name != null){
            return userRepository.findByNameContaining(name, page);
        }

        return userRepository.findAll(page).toList();
    }

    @PostMapping //? Isso significa que o méto-do createUser pode retornar qualquer tipo de objeto,
    // independentemente do tipo de objeto que foi enviado no corpo da solicitação.
    public ResponseEntity<?> createUser(
            @Valid @RequestBody UserRequest user){
            return ResponseEntity.status(HttpStatus.CREATED).build(); // Retorna um ResponseEntity com o status HTTP 201 Created
    }
}
