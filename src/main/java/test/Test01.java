package test;

import dao.ClienteDAO;
import dao.ClienteDAOImpl;
import model.Cliente;

public class Test01 {

	public static void main(String[] args) {
		
		ClienteDAO dao = new ClienteDAOImpl();
		Cliente cliente = new Cliente();
		
		cliente.setNombres("ANA");
		cliente.setApellidos("ROLDAN SANCHEZ");
		cliente.setDni(88888888);
		cliente.setTelefono(999999999);
		cliente.setCorreo("example@CIBERTEC.com");
		
		dao.create(cliente);
		
	}

}
