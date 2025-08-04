package med.vol.api.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicos")
public class HelloController {

    @PostMapping(value = "/cadastrar")
    public void cadastrar(@RequestBody )

}
