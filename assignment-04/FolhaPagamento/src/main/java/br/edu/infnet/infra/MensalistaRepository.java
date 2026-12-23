package br.edu.infnet.infra;

import br.edu.infnet.domain.Mensalista;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MensalistaRepository {
    private final List<Mensalista> mensalistas = new ArrayList<>();

    public List<Mensalista> findAll() {
        return new ArrayList<>(mensalistas);
    }

    public Optional<Mensalista> findByMatricula(long matricula) {
        return mensalistas.stream()
                .filter(m -> m.getMatricula() == matricula)
                .findFirst();
    }

    public Mensalista insert(Mensalista mensalista) {
        if (mensalista.getId() == null || mensalista.getId().isBlank()) {
            mensalista.setId(UUID.randomUUID().toString());
        }
        if (mensalista.getTipo() == null || mensalista.getTipo().isBlank()) {
            mensalista.setTipo("mensalista");
        }
        mensalistas.add(mensalista);
        return mensalista;
    }
}
