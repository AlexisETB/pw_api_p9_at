package ec.edu.ec.application.Representation;

import java.time.LocalDate;
import java.util.List;

public class VehiculoRepresentation {
    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public LocalDate fechaMatricula;
    public LocalDate fechaFab;

    public List<LinkDto> links;
    
}
