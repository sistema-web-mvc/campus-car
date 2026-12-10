package com.mvp.campuscar.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.mvp.campuscar.model.Carona;
import com.mvp.campuscar.model.Usuario;
import com.mvp.campuscar.service.CaronaService;

import jakarta.validation.Valid;

@Controller
public class CaronaController {

    private final CaronaService caronaService;

    public CaronaController(CaronaService caronaService) {
        this.caronaService = caronaService;
    }

    @GetMapping("/caronas/criar")
    public String formulario(Model model) {
        model.addAttribute("carona", new Carona());
        model.addAttribute("motoristas", caronaService.motoristasDisponiveis());
        return "carona-form";
    }

    @PostMapping("/caronas/criar")
    public String criar(@Valid @ModelAttribute("carona") Carona carona, BindingResult result, Model model) {
        List<Usuario> motoristas = caronaService.motoristasDisponiveis();
        try {
            caronaService.validarMotoristaDisponivel(carona.getMotoristaId());
        } catch (IllegalStateException e) {
            result.rejectValue("motoristaId", "carona.motoristaId.indisponivel", e.getMessage());
        }

        model.addAttribute("motoristas", motoristas);
        if (result.hasErrors()) {
            return "carona-form";
        }

        try {
            caronaService.criarCarona(carona);
        } catch (IllegalStateException e) {
            result.rejectValue("motoristaId", "carona.motoristaId.indisponivel", e.getMessage());
            model.addAttribute("motoristas", caronaService.motoristasDisponiveis());
            return "carona-form";
        }
        return "redirect:/caronas";
    }

    @GetMapping("/caronas/editar/{id}")
    public String formularioEdicao(@PathVariable Long id, Model model) {
        model.addAttribute("carona", caronaService.buscarPorId(id));
        model.addAttribute("motoristas", caronaService.motoristasDisponiveis(id));
        return "carona-form";
    }

    @PostMapping("/caronas/editar/{id}")
    public String editar(@PathVariable Long id, @Valid @ModelAttribute("carona") Carona carona,
                         BindingResult result, Model model) {
        carona.setId(id);
        List<Usuario> motoristas = caronaService.motoristasDisponiveis(id);
        try {
            caronaService.validarMotoristaDisponivel(carona.getMotoristaId(), id);
        } catch (IllegalStateException e) {
            result.rejectValue("motoristaId", "carona.motoristaId.indisponivel", e.getMessage());
        }

        model.addAttribute("motoristas", motoristas);
        if (result.hasErrors()) {
            return "carona-form";
        }

        try {
            caronaService.atualizarCarona(carona);
        } catch (IllegalStateException e) {
            result.rejectValue("motoristaId", "carona.motoristaId.indisponivel", e.getMessage());
            model.addAttribute("motoristas", caronaService.motoristasDisponiveis(id));
            return "carona-form";
        }
        return "redirect:/caronas";
    }

    @GetMapping("/caronas/excluir/{id}")
    public String excluirGet(@PathVariable Long id) {
        caronaService.excluirCarona(id);
        return "redirect:/caronas";
    }

    @PostMapping("/caronas/excluir/{id}")
    public String excluirPost(@PathVariable Long id) {
        caronaService.excluirCarona(id);
        return "redirect:/caronas";
    }
}
