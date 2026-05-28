package ni.edu.uam.registro_api.modelos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Carrera {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column (name = "id_carrera")
    private long id;

    @Column (name = "nombre_carrera", nullable = false, length = 100)
    private String nombre;

    @Column (name = "descripcion_carrera", nullable = false, length = 255)
    private String descripcion;

    @Column (name = "costo_carrera", nullable = false, length = 100)

    private double costo;


}
