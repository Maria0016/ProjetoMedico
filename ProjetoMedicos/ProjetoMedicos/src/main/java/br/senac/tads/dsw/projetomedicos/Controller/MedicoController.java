package br.senac.tads.dsw.projetomedicos.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.senac.tads.dsw.projetomedicos.Model.Medico;
import br.senac.tads.dsw.projetomedicos.Service.MedicoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/medicos")
@CrossOrigin("*")
public class MedicoController {
    
    @Autowired
    private MedicoService service;

    @GetMapping
    public List<Medico> listar(){
        return service.listar();
    }
    @GetMapping("/{id}")
    public Medico buscar(@PathVariable Long id){
        return service.buscar(id).orElseThrow();
    }
    @PostMapping
    public Medico salvar(@Valid @RequestBody Medico medico){
        return service.salvar(medico);
    }
    @PutMapping("/{id}")
    public Medico atualizar(@PathVariable Long id, @Valid @RequestBody Medico medico){
        medico.setId(id);
        return service.salvar(medico);
    }
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){
        service.excluir(id);
    }

}
