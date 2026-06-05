package br.senac.tads.dsw.projetomedicos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.senac.tads.dsw.projetomedicos.Model.Medico;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long>{

}
