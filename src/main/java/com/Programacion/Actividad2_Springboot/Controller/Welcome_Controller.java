package com.Programacion.Actividad2_Springboot.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Welcome_Controller {

    @GetMapping("/")
    public String Welcome() {
        return "Welcome";
    }
    
    @GetMapping("/pruebas")
    public String pruebas(){
        return "pruebas";
    }
    
}
