package org.jemb.relaciones_jpa.Repository;

import org.jemb.relaciones_jpa.Entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
