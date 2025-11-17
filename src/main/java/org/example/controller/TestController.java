package org.example.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.example.dto.test.TestCreateDto;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/test")
@Api(tags = "Test Controller", description = "Bu controller test maqsadida yozilgan")
public class TestController {

    @GetMapping("/test-action")
    @ApiOperation(value = "test action prosto", notes = "Bu endpoint  nima kiritsang oshani qaytaradi")
    public String hello(@RequestParam String text) {
        return text;
    }

    @PostMapping("/create")
    @ApiOperation(value = "Create uchun", notes = "Bu endpoint  nima kiritsang oshani qaytaradi")
    public String create(@RequestBody TestCreateDto request) {
        return request.getTitle();
    }
}
