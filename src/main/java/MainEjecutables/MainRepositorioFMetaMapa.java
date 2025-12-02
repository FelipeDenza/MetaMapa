package MainEjecutables;

import jakarta.ws.rs.client.Client;

import repositorios.RepositorioFuentes;

public class MainRepositorioFMetaMapa {

  public static void main(Client client) {
    RepositorioFuentes repositorio = RepositorioFuentes.getInstance();

    repositorio.getFuentesMetaMapa().forEach(f-> f.actualizarHechos(client));
  }
}
