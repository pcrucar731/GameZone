package GameZone.GameZone.controller;

import GameZone.GameZone.dto.AuthRespuestaDto;
import GameZone.GameZone.dto.LoginDto;
import GameZone.GameZone.dto.RegistroDto;
import GameZone.GameZone.service.AutenticacionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AutenticacionUsuarioController {

    private final AutenticacionService autenticacionService;

    public AutenticacionUsuarioController(AutenticacionService autenticacionService) {
        this.autenticacionService = autenticacionService;
    }

    @PostMapping("/registro")
    public ResponseEntity<AuthRespuestaDto> registro(@RequestBody RegistroDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(autenticacionService.registrar(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthRespuestaDto> login(@RequestBody LoginDto dto) {
        return ResponseEntity.ok(autenticacionService.login(dto));
    }
}