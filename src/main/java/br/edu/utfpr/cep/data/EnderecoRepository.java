package br.edu.utfpr.cep.data;

import br.edu.utfpr.cep.domain.Endereco;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class EnderecoRepository {

    private final Map<String, Endereco> enderecos = new HashMap<>();

    public EnderecoRepository(ObjectMapper objectMapper) {
        try {
            List<Endereco> lista = objectMapper.readValue(
                    new ClassPathResource("data/enderecos.json").getInputStream(),
                    new TypeReference<List<Endereco>>() {
                    });
            lista.forEach(e -> enderecos.put(e.cep(), e));
        } catch (IOException e) {
            throw new IllegalStateException("Falha ao carregar enderecos.json", e);
        }
    }

    public Optional<Endereco> findByCep(String cep) {
        return Optional.ofNullable(enderecos.get(cep));
    }
}
