package ec.edu.ec.application;

import java.util.ArrayList;
import java.util.List;

import ec.edu.ec.application.Representation.VehiculoRepresentation;
import ec.edu.ec.domain.Vehiculo;
import ec.edu.ec.infrastructure.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;

    public List<VehiculoRepresentation> obtenerTodos(){
        List<VehiculoRepresentation> lista = new ArrayList<>();
        for(Vehiculo v : vehiculoRepository.listAll()){
            lista.add(mapperToVR(v));
        }
        return lista;
    }

    public VehiculoRepresentation obtenerPorId(Integer id){
        return mapperToVR(vehiculoRepository.findById(id.longValue()));
    }

    @Transactional
    public void crearVehiculo(VehiculoRepresentation vRepresentation){
        vehiculoRepository.persist(mapperToV(vRepresentation));
    }

    @Transactional
    public void eliminarVehiculo(Integer id){
        vehiculoRepository.deleteById(id.longValue());
    }

    private VehiculoRepresentation mapperToVR(Vehiculo vehiculo){
        VehiculoRepresentation dto = new VehiculoRepresentation();
        dto.id = vehiculo.id;
        dto.marca = vehiculo.marca;
        dto.modelo = vehiculo.modelo;
        dto.chasis = vehiculo.chasis;
        dto.fechaMatricula = vehiculo.fechaMatricula;
        dto.fechaFab = vehiculo.fechaFab;
        return dto;
    }

    private Vehiculo mapperToV(VehiculoRepresentation vehiculoRepresentation){
        Vehiculo entity = new Vehiculo();
        entity.id = vehiculoRepresentation.id;
        entity.marca = vehiculoRepresentation.marca;
        entity.modelo = vehiculoRepresentation.modelo;
        entity.chasis = vehiculoRepresentation.chasis;
        entity.fechaMatricula = vehiculoRepresentation.fechaMatricula;
        entity.fechaFab = vehiculoRepresentation.fechaFab;
        return entity;
    }
}
