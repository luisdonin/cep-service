package br.edu.utfpr.cep.web;

import br.edu.utfpr.cep.data.EnderecoRepository;
import br.edu.utfpr.cep.domain.Endereco;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CepController {

    private final EnderecoRepository repository;

    public CepController(EnderecoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/cep/{cep}")
    public ResponseEntity<Endereco> consultar(@PathVariable String cep) {
        return repository.findByCep(cep)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
