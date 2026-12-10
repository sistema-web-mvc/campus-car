package com.mvp.campuscar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.mvp.campuscar.model.Carona;
import com.mvp.campuscar.model.Usuario;

@Repository
public class CaronaRepository {

    private final JdbcTemplate jdbcTemplate;

    public CaronaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Carona> rowMapper = (rs, rowNum) -> {
        Carona carona = new Carona();
        carona.setId(rs.getLong("id"));
        carona.setMotoristaId(rs.getLong("motorista_id"));
        carona.setOrigem(rs.getString("origem"));
        carona.setDestino(rs.getString("destino"));
        carona.setDisponibilidade(rs.getString("disponibilidade"));
        carona.setVagasDisponiveis(rs.getInt("vagas_disponiveis"));
        Usuario motorista = new Usuario();
        motorista.setId(carona.getMotoristaId());
        motorista.setNome(rs.getString("motorista_nome"));
        carona.setMotorista(motorista);
        return carona;
    };

    public int save(Carona carona) {
        String sql = "INSERT INTO caronas (motorista_id, origem, destino, disponibilidade, vagas_disponiveis) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, 
            carona.getMotoristaId(), 
            carona.getOrigem(), 
            carona.getDestino(), 
            carona.getDisponibilidade(),
            carona.getVagasDisponiveis()
        );
    }

    public boolean existsByMotoristaId(Long motoristaId) {
        String sql = "SELECT COUNT(*) FROM caronas WHERE motorista_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, motoristaId);
        return count != null && count > 0;
    }

    public boolean existsByMotoristaIdAndIdNot(Long motoristaId, Long caronaId) {
        String sql = "SELECT COUNT(*) FROM caronas WHERE motorista_id = ? AND id <> ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, motoristaId, caronaId);
        return count != null && count > 0;
    }

    public List<Carona> findAll() {
        String sql = "SELECT c.*, u.nome AS motorista_nome " +
                     "FROM caronas c " +
                     "JOIN usuarios u ON c.motorista_id = u.id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Optional<Carona> findById(Long id) {
        String sql = "SELECT c.*, u.nome AS motorista_nome " +
                     "FROM caronas c " +
                     "JOIN usuarios u ON c.motorista_id = u.id " +
                     "WHERE c.id = ?";
        List<Carona> resultados = jdbcTemplate.query(sql, rowMapper, id);
        return resultados.stream().findFirst();
    }

    public int update(Carona carona) {
        String sql = "UPDATE caronas SET motorista_id = ?, origem = ?, destino = ?, disponibilidade = ?, vagas_disponiveis = ? WHERE id = ?";
        return jdbcTemplate.update(sql,
            carona.getMotoristaId(),
            carona.getOrigem(),
            carona.getDestino(),
            carona.getDisponibilidade(),
            carona.getVagasDisponiveis(),
            carona.getId()
        );
    }

    public int deleteById(Long id) {
        String sql = "DELETE FROM caronas WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}