package GameZone.GameZone.service;

import GameZone.GameZone.dto.CategoriaCrearDto;
import GameZone.GameZone.dto.CategoriaDto;
import GameZone.GameZone.exception.ConflictoException;
import GameZone.GameZone.exception.PeticionInvalidaException;
import GameZone.GameZone.exception.RecursoNoEncontradoException;
import GameZone.GameZone.model.Genero;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GeneroService {

    private final List<Genero> generos = new ArrayList<>();
    private Long siguienteId = 1L;

    public GeneroService() {
        cargarDatosEjemplo();
    }

    private void cargarDatosEjemplo() {
        crearGenero("RPG", "Juegos de rol y aventura");
        crearGenero("Acción", "Juegos de combate y velocidad");
        crearGenero("Estrategia", "Juegos de gestión y táctica");
    }

    private Genero crearGenero(String nombre, String descripcion) {
        Genero g = new Genero(siguienteId++, nombre, descripcion);
        generos.add(g);
        return g;
    }

    // ---- Métodos que devuelven DTOs (para el controlador) ----

    public List<CategoriaDto> listar() {
        List<CategoriaDto> resultado = new ArrayList<>();
        for (Genero g : generos) {
            resultado.add(aDto(g));
        }
        return resultado;
    }

    public CategoriaDto obtener(Long id) {
        return aDto(buscarPorId(id));
    }

    public CategoriaDto crear(CategoriaCrearDto dto) {
        validarNombre(dto.getNombre());
        if (existeNombre(dto.getNombre(), null)) {
            throw new ConflictoException("Ya existe un género con el nombre " + dto.getNombre());
        }
        return aDto(crearGenero(dto.getNombre().trim(), dto.getDescripcion()));
    }

    public CategoriaDto modificar(Long id, CategoriaCrearDto dto) {
        Genero genero = buscarPorId(id);
        validarNombre(dto.getNombre());
        if (existeNombre(dto.getNombre(), id)) {
            throw new ConflictoException("Ya existe un género con el nombre " + dto.getNombre());
        }
        genero.setNombre(dto.getNombre().trim());
        genero.setDescripcion(dto.getDescripcion());
        return aDto(genero);
    }

    public void eliminar(Long id) {
        generos.remove(buscarPorId(id));
    }

    // ---- Método que devuelve el modelo (para otros servicios, como VideoJuegoService) ----

    public Genero buscarPorId(Long id) {
        for (Genero g : generos) {
            if (g.getId().equals(id)) {
                return g;
            }
        }
        throw new RecursoNoEncontradoException("No existe el género con id " + id);
    }

    // ---- Auxiliares ----

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new PeticionInvalidaException("El nombre del género es obligatorio");
        }
    }

    // idExcluido sirve al modificar: un género puede conservar su propio nombre
    private boolean existeNombre(String nombre, Long idExcluido) {
        for (Genero g : generos) {
            boolean mismoGenero = idExcluido != null && g.getId().equals(idExcluido);
            if (!mismoGenero && g.getNombre().equalsIgnoreCase(nombre.trim())) {
                return true;
            }
        }
        return false;
    }

    private CategoriaDto aDto(Genero g) {
        return new CategoriaDto(g.getId(), g.getNombre(), g.getDescripcion());
    }
}