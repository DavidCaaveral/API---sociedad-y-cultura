package proyecto_springboot.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import proyecto_springboot.model.enums.Facultad;

import java.util.List;

@Document(collection = "users")
public class User {
    @Id
    private String documento;
    public String nombre;
    public Facultad facultad;
    public String email;
    public int edad;
    public String rol;
    public String genero;
    public List<String> noticias;
    private String password;

    public User() {
    }

    public User(String documento, String nombre, Facultad facultad, String email, int edad, String genero,String rol, List<String> noticias, String password) {
        this.documento = documento;
        this.nombre = nombre;
        this.facultad = facultad;
        this.email = email;
        this.edad = edad;
        this.rol = rol;
        this.noticias = noticias;
        this.genero = genero;
        this.password = password;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Facultad getFacultad() {
        return facultad;
    }

    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getGenero() {return genero;}

    public void setGenero(String genero) {this.genero = genero;}

    public List<String> getNoticias() {
        return noticias;
    }

    public void setNoticias(List<String> noticias) {
        this.noticias = noticias;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
