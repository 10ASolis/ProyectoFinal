package com.example.ProyectoFinal.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.ProyectoFinal.model.Empleado;
import com.example.ProyectoFinal.model.Rol;
import com.example.ProyectoFinal.model.Usuario;
import com.example.ProyectoFinal.service.EmpleadoService;
import com.example.ProyectoFinal.service.UsuarioService;

@Controller
@RequestMapping
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final EmpleadoService empleadoService;

    public UsuarioController(UsuarioService usuarioService, EmpleadoService empleadoService) {
        this.usuarioService = usuarioService;
        this.empleadoService = empleadoService;
    }

    @GetMapping("/admin/usuario/nuevo")
    public String mostrarFormularioCreacion(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", Rol.values());
        model.addAttribute("empleados", empleadoService.listar());
        return "usuario-form";
    }

    @PostMapping("/admin/usuario/nuevo")
    public String crear(@RequestParam String username,
                        @RequestParam Rol rol,
                        Model model) {
        try {

            Empleado empleado = empleadoService.buscarPorEmail(username);
            String password = empleado.getCedula();
            usuarioService.crearUsuario(username, password, rol);
            return "redirect:/admin";

        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
            model.addAttribute("error", e.getMessage());
            model.addAttribute("roles", Rol.values());
            model.addAttribute("empleados", empleadoService.listar());
            model.addAttribute("usuario", new Usuario());
            return "usuario-form";
        }
    }

    @GetMapping("/admin/usuario/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        System.out.println("EDITAR USUARIO ID: " + id);
        Usuario usuario = usuarioService.buscarPorId(id);
        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", Rol.values());
        return "usuario-form";
    }

    @PostMapping("/admin/usuario/editar/{id}")
    public String editar(@PathVariable Long id,
                         @RequestParam Rol rol,
                         @RequestParam boolean enabled) {
        usuarioService.actualizarUsuario(id, rol, enabled);
        return "redirect:/admin";
    }

    @PostMapping("/admin/usuario/desactivar/{username}")
    public String desactivar(@PathVariable String username) {
        usuarioService.desactivar(username);
        return "redirect:/admin";
    }

    @GetMapping("/usuario")
    public String usuarioHome() {
        return "usuario";
    }

    @GetMapping("/usuario/perfil")
    public String perfilUsuario(Model model) {
    try {
            String username = org.springframework.security.core.context.SecurityContextHolder
                    .getContext()
                    .getAuthentication()
                    .getName();
            Empleado empleado = empleadoService.buscarPorEmail(username);
            model.addAttribute("empleado", empleado);
            return "usuario-perfil";
    } catch (Exception e) {
            model.addAttribute("error", "Error cargando perfil: " + e.getMessage());
            return "usuario";
    } }

    @PostMapping("/usuario/perfil")
    public String actualizarPerfil(@RequestParam String email,
                                @RequestParam String telefono,
                                @RequestParam String direccion,
                                Model model) {
        try { 
        String username = org.springframework.security.core.context.SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        Empleado empleado = empleadoService.buscarPorEmail(username);
        empleado.setEmail(email);
        empleado.setTelefono(telefono);
        empleado.setDireccion(direccion);
        empleadoService.crear(empleado);
        return "redirect:/usuario";
        } catch (Exception e) {
            model.addAttribute("error", "Error actualizando perfil: " + e.getMessage());
            return "usuario-perfil";
        }
    }

    @GetMapping("/usuario/password")
    public String cambiarPasswordForm() {
        return "usuario-change-password";
    }

    @PostMapping("/usuario/password")
    public String cambiarPassword(@RequestParam String actual,
                                @RequestParam String nueva,
                                @RequestParam String confirmar,
                                Model model) {
        try {
            String username = SecurityContextHolder.getContext()
                    .getAuthentication()
                    .getName();
            usuarioService.cambiarPassword(username, actual, nueva, confirmar);
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "Error cambiando contraseña: " + e.getMessage());
            return "usuario-change-password";
        } 
    }

    @GetMapping("/usuario/horario")
    public String horariosUsuario() {
        return "horario";
    }
    
}