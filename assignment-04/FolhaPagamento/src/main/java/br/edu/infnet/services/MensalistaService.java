package br.edu.infnet.services;

import br.edu.infnet.domain.Mensalista;
import br.edu.infnet.infra.MensalistaRepository;

import java.util.List;
import java.util.Optional;

public class MensalistaService {
    private final MensalistaRepository repository;

    public MensalistaService() {
        this.repository = new MensalistaRepository();
    }

    public List<Mensalista> listarTodos() {
        return repository.findAll();
    }

    public Optional<Mensalista> buscarPorMatricula(long matricula) {
        if (matricula <= 0) {
            throw new IllegalArgumentException("Matrícula inválida.");
        }
        return repository.findByMatricula(matricula);
    }

    public Mensalista cadastrar(Mensalista mensalista) {
        if (mensalista == null) {
            throw new IllegalArgumentException("Dados do mensalista são obrigatórios.");
        }
        if (mensalista.getMatricula() <= 0) {
            throw new IllegalArgumentException("Matrícula deve ser maior que zero.");
        }
        if (repository.findByMatricula(mensalista.getMatricula()).isPresent()) {
            throw new IllegalArgumentException("Já existe um mensalista cadastrado com esta matrícula.");
        }
        if (mensalista.getNome() == null || mensalista.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome do mensalista é obrigatório.");
        }
        if (mensalista.getCargo() == null || mensalista.getCargo().isBlank()) {
            throw new IllegalArgumentException("Cargo do mensalista é obrigatório.");
        }
        if (mensalista.getSalario() <= 0) {
            throw new IllegalArgumentException("Salário deve ser maior que zero.");
        }

        return repository.insert(mensalista);
    }
}
