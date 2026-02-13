package ec.edu.ec.infrastructure;

import ec.edu.ec.domain.Vehiculo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VehiculoRepository implements PanacheRepository<Vehiculo>{
    
}
