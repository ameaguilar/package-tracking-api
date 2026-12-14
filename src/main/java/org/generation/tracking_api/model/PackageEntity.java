package org.generation.tracking_api.model;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor // genera automat. un constructor vacío para no escribirlo a mano
@AllArgsConstructor // genera atuomat. un constructor que recibe un parametro por cada atributo no estatico de la clase
@Builder // patron de diseño
@Entity
@Table(name = "packages")


public class PackageEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY) // genera automat. el valo de la clave primaria id
    private Long id;
    private String trackingNumber;
    private String recipient;
    private String address;
    private String status;

} // PackageEntity
