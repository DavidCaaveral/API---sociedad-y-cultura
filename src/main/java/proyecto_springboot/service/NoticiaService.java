package proyecto_springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import proyecto_springboot.model.Noticia;
import proyecto_springboot.model.User;
import proyecto_springboot.repository.NoticiaRepository;
import proyecto_springboot.repository.UserRepository;

@Service
public class NoticiaService {

    @Autowired
    private NoticiaRepository noticiaRepository;
    @Autowired
    private UserRepository userRepository;

    /*public Noticia guardarNoticia(Noticia noticia) {
        return noticiaRepository.save(noticia);
    }*/
    public Noticia guardarNoticia(String userId,Noticia noticia) {
        User user = userRepository
                .findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if(!"ADMIN".equalsIgnoreCase(user.getRol())){
            throw new RuntimeException(
                    "No tienes permisos para crear noticias"
            );
        }
        return noticiaRepository.save(noticia);
    }

    public List<Noticia> obtenerNoticias() {
        return noticiaRepository.findAll();
    }

    public List<Noticia> obtenerNoticiasPorCategoria(String facultad) {
        return noticiaRepository.findByCategoria(facultad);
    }
}
