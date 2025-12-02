package dominio;

import io.javalin.security.RouteRole;

public enum Rol implements RouteRole {
  ADMIN,
  USER
}