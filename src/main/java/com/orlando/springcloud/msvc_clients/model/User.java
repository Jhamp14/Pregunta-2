package com.orlando.springcloud.msvc_clients.model;

import java.sql.Date;

public record User(Long id, String dni, String nombres, String apellidos, Date nacimiento, String usuario, String contrasenia) {

}
