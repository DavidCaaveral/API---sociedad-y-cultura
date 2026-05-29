package proyecto_springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import proyecto_springboot.model.Noticia;
import proyecto_springboot.model.dto.LoginDTO;
import proyecto_springboot.model.dto.UpdateUserDTO;
import proyecto_springboot.model.dto.UserDTO;
import proyecto_springboot.repository.UserRepository;
import proyecto_springboot.model.User;
import proyecto_springboot.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public User createUser(@RequestBody UserDTO userDTO) {
        return userService.createUser(userDTO);
    }
    @PostMapping("/login")
    public User login(@RequestBody LoginDTO loginDTO) {
        return userService.login(loginDTO);
    }
    @GetMapping
    public List<User> ObtenerUsers(){
        return userService.obtenerUsers();
    }

    @GetMapping("/newsUser")
    public List<Noticia> ObtenerNoticias(@RequestParam String userId) {
        return userService.obtenerNoticias(userId);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable String id, @RequestBody UpdateUserDTO  updateUserDTO) {
        return  userService.actualizarUser(id, updateUserDTO);
    }

}
