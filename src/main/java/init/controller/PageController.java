package init.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
//controlador para navegaciones etáticas
@Controller
public class PageController {

//	@GetMapping({"/","goLogin"})
//	public String inicio() {
//		return "login";
		
	

	
	@GetMapping({"/","goLogin"})
	public String inicio(Model model) {
		   model.addAttribute("content", "login :: content");
		    return "layout";
	}
	
	@GetMapping("goRegistro")
	public String goRegistro(Model model) {
	    model.addAttribute("content", "registro :: content");
	    return "layout";
	}

	@GetMapping("goVentas")
	public String ventas(Model model) {
	    model.addAttribute("content", "ventas :: content");
	    return "layout";
	}

	
	
	
}
