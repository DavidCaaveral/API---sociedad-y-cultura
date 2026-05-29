package proyecto_springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import proyecto_springboot.model.Noticia;
import proyecto_springboot.service.NoticiaService;
import proyecto_springboot.service.UserService;

import java.util.List;


@RestController //iniciar rest
@RequestMapping("/noticias") //definir direccion
public class ProyectoController {
    @Autowired
    public NoticiaService noticiaService;

    @PostMapping
    public Noticia guardarNoticia(
            @RequestParam String userId,
            @RequestBody Noticia noticia) {
        return noticiaService.guardarNoticia(userId, noticia);
    }

    @GetMapping
    public List<Noticia> obtenerNoticias() {
        return noticiaService.obtenerNoticias();
    }

    @GetMapping("/facultad")
    public List<Noticia> obtenerNoticiasFacultad(@RequestParam String facultad) {
        return noticiaService.obtenerNoticiasPorCategoria(facultad);
    }

}
