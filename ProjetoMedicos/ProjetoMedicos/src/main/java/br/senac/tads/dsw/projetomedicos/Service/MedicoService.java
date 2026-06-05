package br.senac.tads.dsw.projetomedicos.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.senac.tads.dsw.projetomedicos.Model.Medico;
import br.senac.tads.dsw.projetomedicos.Repository.MedicoRepository;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository repository;

    public List<Medico> listar(){
		return repository.findAll();
    }
    public Optional<Medico> buscar(Long id){
		return repository.findById(id);
    }
    public Medico salvar(Medico medico){
		return repository.save(medico);
    }
    public void excluir(Long id){
		repository.deleteById(id);
    }

}
