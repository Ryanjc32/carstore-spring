package br.com.carstore.controller;
import br.com.carstore.model.Car;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CarroController {

    @GetMapping("/car")
    public ResponseEntity <Car> nome(){
        Car car = new Car();
        car.setName("Golf");
        car.setColor("Branco");
        return ResponseEntity.ok(car);
    }

    @PostMapping(value = "/car", produces = "text/html")
    public ResponseEntity<String> criarCarro(@RequestBody Car car) {
        String html = "<html><body>" +
                "<h1>Carro Criado</h1>" +
                "<p>Nome: " + car.getName() + "</p>" +
                "<p>Cor: " + car.getColor() + "</p>" +
                "</body></html>";
        return ResponseEntity.ok(html);
    }
}
