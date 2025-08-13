package model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Pessoa {

    private String cpf;
    private String nome;
    private int idade;

}