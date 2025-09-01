package com.ailton.cadastro_usuario.infrastructure.entitys;


import jakarta.persistence.*;
import lombok.*;

@Getter
//Gera automaticamente os métodos get para todos os atributos da classe.
@Setter
//Gera automaticamente os métodos set para todos os atributos da classe.
@AllArgsConstructor
//Cria automaticamente um construtor com todos os atributos da classe.
@NoArgsConstructor
//Cria automaticamente um construtor vazio (sem parâmetros).
@Builder
//Implementa o padrão de projeto Builder para facilitar
//a criação de objetos de forma fluente.
@Table(name = "usuario")
//Indica que está classe será uma tabela no banco dedados
@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "nome")
    private String nome;

}
