package init.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import init.dtos.ClienteDto;
import init.dtos.LibroDto;
import init.service.ClientesService;
import init.service.LibrosService;
import init.service.VentasService;
import jakarta.servlet.http.HttpSession;

@Controller
public class LibreriaController {

    @Autowired
    ClientesService clientesService;

    @Autowired
    LibrosService librosService;

    @Autowired
    VentasService ventasService;

    // ✅ Cambiado a PostMapping (contraseña no viaja en la URL)
    @PostMapping("login")
    public String autenticar(HttpSession sesion, Model model,
            @RequestParam("usuario") String usuario,
            @RequestParam("password") String password) {

        ClienteDto cliente = clientesService.autenticarUsuario(usuario, password);

        if (cliente != null) {
            sesion.setAttribute("cliente", cliente);
            model.addAttribute("temas", librosService.temas());
            model.addAttribute("content", "libros :: content");
            return "layout";
        } else {
            // ✅ Corregido: usa layout para que mensaje.html se renderice con estilos
            model.addAttribute("mensaje", "Cliente no válido!!");
            model.addAttribute("content", "mensaje :: content");
            return "layout";
        }
    }

    @PostMapping("alta")
    public String registrar(Model model, @ModelAttribute ClienteDto cliente) {

        if (!clientesService.guardar(cliente)) {
            // ✅ Corregido: usa layout para que mensaje.html se renderice con estilos
            model.addAttribute("mensaje", "No se puede repetir nombre de usuario!!");
            model.addAttribute("content", "mensaje :: content");
            return "layout";
        }
        // ✅ Corregido: redirige al login en lugar de renderizar la vista directamente
        return "redirect:/goLogin";
    }

    @GetMapping("libros")
    public String verLibros(Model model, @RequestParam("temaSel") int idTemaSel) {
        model.addAttribute("idTemaSel", idTemaSel);
        model.addAttribute("temas", librosService.temas());
        model.addAttribute("libros", librosService.librosTema(idTemaSel));
        model.addAttribute("content", "libros :: content");
        return "layout";
    }

    @GetMapping("agregar")
    public String agregar(Model model,
            @RequestParam("temaSel") int idTemaSel,
            @RequestParam("isbn") int isbn,
            HttpSession sesion) {

        LibroDto libro = librosService.buscarLibroPorIsbn(isbn);
        List<LibroDto> carrito = (List<LibroDto>) sesion.getAttribute("carrito");

        if (carrito != null) {
            carrito.add(libro);
        } else {
            carrito = new ArrayList<>();
            carrito.add(libro);
            sesion.setAttribute("carrito", carrito);
        }

        model.addAttribute("idTemaSel", idTemaSel);
        model.addAttribute("temas", librosService.temas());
        model.addAttribute("libros", librosService.librosTema(idTemaSel));
        model.addAttribute("content", "libros :: content");
        return "layout";
    }

    @GetMapping("quitar")
    public String eliminar(Model model,
            @RequestParam("temaSel") int idTemaSel,
            @RequestParam("posicion") int posicion,
            HttpSession sesion) {

        List<LibroDto> carrito = (List<LibroDto>) sesion.getAttribute("carrito");
        if (carrito != null) {
            carrito.remove(posicion);
        }

        model.addAttribute("idTemaSel", idTemaSel);
        model.addAttribute("temas", librosService.temas());
        model.addAttribute("libros", librosService.librosTema(idTemaSel));
        // ✅ Corregido: añade content y devuelve layout
        model.addAttribute("content", "libros :: content");
        return "layout";
    }

    @GetMapping("comprar")
    public String comprar(Model model, HttpSession sesion) {
        List<LibroDto> carrito = (List<LibroDto>) sesion.getAttribute("carrito");
        ClienteDto cliente = (ClienteDto) sesion.getAttribute("cliente");
        ventasService.nuevaVenta(cliente.getIdCliente(), carrito);
        sesion.invalidate();
        model.addAttribute("mensaje", "Compra realizada!!");
        model.addAttribute("content", "mensaje :: content");
        return "layout";
    }

    @GetMapping("informe")
    public String informe(Model model,
            @RequestParam String fecha1,
            @RequestParam String fecha2) {

        // ✅ Corregido: rango completo del día (00:00:00 → 23:59:59)
        LocalDateTime ld1 = LocalDate.parse(fecha1).atStartOfDay();
        LocalDateTime ld2 = LocalDate.parse(fecha2).atTime(LocalTime.MAX);

        model.addAttribute("ventas", ventasService.ventasPorFechas(ld1, ld2));
        model.addAttribute("content", "ventas :: content");
        return "layout";
    }
}