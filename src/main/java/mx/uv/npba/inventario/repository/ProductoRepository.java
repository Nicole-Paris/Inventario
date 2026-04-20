package mx.uv.npba.inventario.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import mx.uv.npba.inventario.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
        
} 
