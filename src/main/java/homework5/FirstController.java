package homework5;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/api")
@Component
public class FirstController {

	@RequestMapping(value = "/one", method=RequestMethod.GET)
	public ModelAndView firstMethod() {
		// Amma
		ModelAndView mv = new ModelAndView();
		mv.addObject("message", "Amma");
		mv.setViewName("home");
		return mv;
	}
	
	@RequestMapping("/second")
	public ModelAndView secondMethod() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("message", "Amma2");
		mv.setViewName("home");
		return mv;
	}

}
