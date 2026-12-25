package homework5;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/api")
@Component
public class ThirdController {
	
	@RequestMapping("/third")
	public ModelAndView thirdMethod() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("message3", "Amma31");
		mv.setViewName("third");
		return mv;
	}
	
}