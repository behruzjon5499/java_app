package org.example.dto.test;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(description = "Create uchun DTO")
@Data
public class TestCreateDto {

    @ApiModelProperty(value = "Foydalanuvchi ismi", example = "Bekhruz")
    private String title;
    @ApiModelProperty(value = "Foydalanuvchi yoshi", example = "25")
    private int age;


}

