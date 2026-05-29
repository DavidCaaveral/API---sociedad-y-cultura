package proyecto_springboot.service;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import proyecto_springboot.model.Noticia;
import proyecto_springboot.model.dto.LoginDTO;
import proyecto_springboot.model.dto.UpdateUserDTO;
import proyecto_springboot.model.dto.UserDTO;
import proyecto_springboot.repository.NoticiaRepository;
import proyecto_springboot.repository.UserRepository;
import proyecto_springboot.model.User;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NoticiaRepository noticiaRepository;

    public User createUser(UserDTO dto) {
        User user  = new User();

        user.setDocumento(dto.getDocumento());
        user.setNombre(dto.getNombre());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setEdad(dto.getEdad());
        user.setFacultad(dto.getFacultad());
        user.setGenero(dto.getGenero());

        return  userRepository.save(user);
    }

    public User login(LoginDTO dto) {

        Optional<User> userOptional = userRepository.findByEmail(dto.getEmail());

        if(userOptional.isEmpty()){
            throw new RuntimeException("Usuario no encontrado");
        }
        User user = userOptional.get();
        if(!user.getPassword().equals(dto.getPassword())){
            throw new RuntimeException("Contraseña incorrecta");
        }
        user.setPassword(null);
        return user;

    }

    public User actualizarUser(String id, UpdateUserDTO dto) {
        User user = userRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Usuario no encontrado"
                        ));

        if (dto.getNombre() != null){
            user.setNombre(dto.getNombre());
        }
        if (dto.getEdad() != 0){
            user.setEdad(dto.getEdad());
        }
        if (dto.getFacultad() != null){
            user.setFacultad(dto.getFacultad());
        }
        if (dto.getGenero() != null){
            user.setGenero(dto.getGenero());
        }
        if (dto.getRol() != null){
        user.setRol(dto.getRol());
    }

        return userRepository.save(user);

    }

    public User guardarUser(User user) {
        return userRepository.save(user);
    }

    public List<Noticia> obtenerNoticias(String userId){
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        List<String> noticias = user.getNoticias();
        return noticiaRepository.findAllById(noticias);
    }

    public List<User> obtenerUsers() {
        return userRepository.findAll();
    }
}
