package com.tiendagamer.api;

import com.tiendagamer.api.model.Producto;
import com.tiendagamer.api.model.Usuario;
import com.tiendagamer.api.repository.ProductoRepository;
import com.tiendagamer.api.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(ProductoRepository productoRepo,
							   UsuarioRepository usuarioRepo) {
		return args -> {
			// ================== PRODUCTOS DEMO ==================
			if (productoRepo.count() == 0) {
				productoRepo.save(Producto.builder()
						.nombre("Resident Evil 4 Remake")
						.marca("Capcom")
						.estado("Nuevo")
						.precio(49990)
						.descripcion("Remake del clásico survival horror.")
						.poster("/img/resident2.avif")
						.build());

				productoRepo.save(Producto.builder()
						.nombre("Dark Souls 3")
						.marca("FromSoftware")
						.estado("Nuevo")
						.precio(39990)
						.descripcion("RPG de acción desafiante y oscuro.")
						.poster("/img/darksoul3.jpg")
						.build());
			}

			// ================== USUARIO ADMIN DEMO ==================
			if (!usuarioRepo.existsByEmail("admin@tiendagamer.com")) {
				Usuario admin = Usuario.builder()
						.nombre("Administrador")
						.email("admin@tiendagamer.com")
						// OJO: si NO estás encriptando la contraseña en el servicio,
						// déjala tal cual. Debe coincidir con lo que pondrás en el login.
						.password("admin123")
						.rol("ADMIN")
						.build();

				usuarioRepo.save(admin);
			}
		};
	}
}
