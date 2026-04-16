package SIS_414.__Examen.Controller;

import SIS_414.__Examen.model.Curso;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private List<Curso> listaCursos = new ArrayList<>();

    public CursoController() {
        listaCursos.add(new Curso("Programacion Java", 3, "Basico", "Carlos Mendoza", 150.0));
        listaCursos.add(new Curso("Base de Datos", 4, "Intermedio", "Ana Lopez", 200.0));
        listaCursos.add(new Curso("Redes", 2, "Basico", "Luis Perez", 120.0));
    }

    @GetMapping
    public List<Curso> obtenerCursos() {
        return listaCursos;
    }

    @GetMapping("/{posicion}")
    public Curso obtenerCursoPorPosicion(@PathVariable int posicion) {
        return listaCursos.get(posicion);
    }

    @PostMapping
    public String agregarCurso(@RequestBody Curso curso) {
        listaCursos.add(curso);
        return "Curso agregado correctamente";
    }

    @PutMapping("/{posicion}")
    public String actualizarCurso(@PathVariable int posicion, @RequestBody Curso cursoActualizado) {
        listaCursos.set(posicion, cursoActualizado);
        return "Curso actualizado correctamente";
    }

    @DeleteMapping("/{posicion}")
    public String eliminarCurso(@PathVariable int posicion) {
        listaCursos.remove(posicion);
        return "Curso eliminado correctamente";
    }
}