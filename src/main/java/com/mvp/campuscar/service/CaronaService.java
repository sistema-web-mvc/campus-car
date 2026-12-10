package com.mvp.campuscar.service;

import java.util.List;
import java.util.Objects;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.mvp.campuscar.model.Carona;
import com.mvp.campuscar.model.Usuario;
import com.mvp.campuscar.repository.CaronaRepository;
import com.mvp.campuscar.repository.UsuarioRepository;

@Service
public class CaronaService {

    private static final String MOTORISTA_INDISPONIVEL =
            "Selecione um motorista disponível. Cada motorista pode ter apenas uma carona cadastrada.";

    private final CaronaRepository caronaRepository;
    private final UsuarioRepository usuarioRepository;

    public CaronaService(CaronaRepository caronaRepository, UsuarioRepository usuarioRepository) {
        this.caronaRepository = caronaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> motoristasDisponiveis() {
        return motoristasDisponiveis(null);
    }

    public List<Usuario> motoristasDisponiveis(Long caronaAtualId) {
        return usuarioRepository.findAll().stream()
                .filter(Usuario::isMotorista)
                .filter(motorista -> caronaAtualId == null
                        ? !caronaRepository.existsByMotoristaId(motorista.getId())
                        : !caronaRepository.existsByMotoristaIdAndIdNot(motorista.getId(), caronaAtualId))
                .toList();
    }

    public void validarMotoristaDisponivel(Long motoristaId) {
        validarMotoristaDisponivel(motoristaId, null);
    }

    public void validarMotoristaDisponivel(Long motoristaId, Long caronaAtualId) {
        if (motoristaId != null && motoristasDisponiveis(caronaAtualId).stream()
                .noneMatch(motorista -> Objects.equals(motorista.getId(), motoristaId))) {
            throw new IllegalStateException(MOTORISTA_INDISPONIVEL);
        }
    }

    public void criarCarona(Carona carona) {
        try {
            caronaRepository.save(carona);
        } catch (DuplicateKeyException e) {
            throw new IllegalStateException(MOTORISTA_INDISPONIVEL, e);
        }
    }

    public Carona buscarPorId(Long id) {
        return caronaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Carona inválida: " + id));
    }

    public void atualizarCarona(Carona carona) {
        try {
            caronaRepository.update(carona);
        } catch (DuplicateKeyException e) {
            throw new IllegalStateException(MOTORISTA_INDISPONIVEL, e);
        }
    }

    public void excluirCarona(Long id) {
        caronaRepository.deleteById(id);
    }
}