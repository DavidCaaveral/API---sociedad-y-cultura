package proyecto_springboot.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import proyecto_springboot.model.Noticia;
import java.util.List;

public interface NoticiaRepository extends MongoRepository<Noticia, String> {
    List<Noticia> findByCategoria(String categoria);
}
