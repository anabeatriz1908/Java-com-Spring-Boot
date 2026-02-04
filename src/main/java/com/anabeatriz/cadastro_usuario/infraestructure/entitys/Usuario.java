package com.anabeatriz.cadastro_usuario.infraestructure.entitys;
// Classe model que terá os atributos que serão salvos no BD
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuario")
@Entity

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "email", unique = true, length = 70)
    private String email;

    @Column(name = "nome")
    private String nome;


}
