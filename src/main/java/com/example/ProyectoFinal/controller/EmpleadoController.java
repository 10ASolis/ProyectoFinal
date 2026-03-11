package com.example.ProyectoFinal.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.ProyectoFinal.model.Empleado;
import com.example.ProyectoFinal.model.Puesto;
import com.example.ProyectoFinal.service.EmpleadoService;
import com.example.ProyectoFinal.service.PuestoService;
import com.example.ProyectoFinal.service.UsuarioService;


@Controller
@RequestMapping("/admin")
public class EmpleadoController {

    private final UsuarioService usuarioService;
    private final EmpleadoService empleadoService;
    private final PuestoService puestoService;

    public EmpleadoController(EmpleadoService empleadoService, PuestoService puestoService, UsuarioService usuarioService) {
    this.empleadoService = empleadoService;
    this.puestoService = puestoService;
    this.usuarioService = usuarioService;
}
    @GetMapping
    public String admin(@RequestParam(required = false) String view,
                        Model model) {
        if (view == null) {
            view = "empleados";
        }
        model.addAttribute("view", view);
        model.addAttribute("empleados", empleadoService.listar());
        model.addAttribute("usuarios", usuarioService.listar());
        return "admin";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioCreacion(Model model) {
        model.addAttribute("empleado", new Empleado());
        model.addAttribute("puestos", puestoService.listar());
        return "empleado-form";
    }

    @PostMapping("/nuevo")
    public String crear(@RequestParam String cedula,
                        @RequestParam String nombre,
                        @RequestParam String apellido1,
                        @RequestParam String apellido2,
                        @RequestParam String email,
                        @RequestParam String telefono,
                        @RequestParam String fechaNacimiento,
                        @RequestParam String fechaInicioLabores,
                        @RequestParam Long puesto,
                        Model model) {

        try {
            Empleado empleado = new Empleado();
            empleado.setCedula(cedula);
            empleado.setNombre(nombre);
            empleado.setApellido1(apellido1);
            empleado.setApellido2(apellido2);
            empleado.setEmail(email);
            empleado.setTelefono(telefono);
            empleado.setFechaNacimiento(LocalDate.parse(fechaNacimiento));
            empleado.setFechaInicioLabores(LocalDate.parse(fechaInicioLabores));
            Puesto p = puestoService.buscarPorId(puesto);
            empleado.setPuesto(p);
            empleadoService.crear(empleado);
            return "redirect:/admin";

        } catch (Exception e) {
            model.addAttribute("error", "Error creando empleado");
            model.addAttribute("puestos", puestoService.listar());
            return "empleado-form";
        }
    }

    @PostMapping("/desactivar/{cedula}")
    public String desactivar(@PathVariable String cedula) {
        empleadoService.desactivar(cedula);
        return "redirect:/admin";
    }
    
    
    @GetMapping("/editar/{cedula}")
    public String mostrarFormularioEdicion(@PathVariable String cedula, Model model) {
        Empleado empleado = empleadoService.buscarPorCedula(cedula);
        model.addAttribute("empleado", empleado);
        model.addAttribute("puestos", puestoService.listar());
        return "empleado-form";
    }

    @PostMapping("/editar")
    public String editar(@RequestParam String cedula,
                        @RequestParam String nombre,
                        @RequestParam String apellido1,
                        @RequestParam String apellido2,
                        @RequestParam String email,
                        @RequestParam String telefono,
                        @RequestParam String fechaNacimiento,
                        @RequestParam String fechaInicioLabores,
                        @RequestParam String direccion,
                        @RequestParam Long puesto,
                        Model model) {
        try {
            Empleado empleado = empleadoService.buscarPorCedula(cedula);
            empleado.setNombre(nombre);
            empleado.setApellido1(apellido1);
            empleado.setApellido2(apellido2);
            empleado.setEmail(email);
            empleado.setTelefono(telefono);
            empleado.setFechaNacimiento(LocalDate.parse(fechaNacimiento));
            empleado.setFechaInicioLabores(LocalDate.parse(fechaInicioLabores));
            empleado.setDireccion(direccion);
            Puesto p = puestoService.buscarPorId(puesto);
            empleado.setPuesto(p);
            empleadoService.crear(empleado);
            return "redirect:/admin";
        } catch (Exception e) {
            model.addAttribute("error", "Error actualizando empleado");
            model.addAttribute("puestos", puestoService.listar());
            return "empleado-form";
        }
    }

    @GetMapping("/usuario/perfil")
    public String verPerfil(Model model) {
        String email = org.springframework.security.core.context.SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        Empleado empleado = empleadoService.buscarPorEmail(email);
        model.addAttribute("empleado", empleado);
        return "empleado-perfil";
    }

    @PostMapping("/usuario/perfil")
    public String actualizarPerfil(@RequestParam String telefono,
                                @RequestParam String direccion) {
        String email = org.springframework.security.core.context.SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        Empleado empleado = empleadoService.buscarPorEmail(email);
        empleado.setTelefono(telefono);
        empleado.setDireccion(direccion);
        empleadoService.crear(empleado);
        return "redirect:/usuario";
    }

}
