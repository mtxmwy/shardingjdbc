package com.mt.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.validation.Valid;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ModelVaild implements Serializable {

    @Size(max = 10, message = "10")
    private String name;
    private String color;

    @Valid
    private List<Person> personList;
}
