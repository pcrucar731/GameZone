package GameZone.GameZone.dto;

import GameZone.GameZone.model.Rol;

// DTO para recibir el nuevo rol al cambiar el rol de un usuario.
// El constructor vacío es necesario para que Spring
// pueda crear el objeto a partir del JSON recibido.
public class RolActualizarDto {

    private Rol rol;

    public RolActualizarDto() {
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
}