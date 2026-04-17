package Production.ERP.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import Production.ERP.Pojo.BasicdetailsPojo;
import Production.ERP.service.detailsbasicService;

@RestController
public class BaseController {

	@Autowired
	private detailsbasicService detailsbasicService;
	
	@Autowired
	private BasicdetailsPojo basicdetailsPojo;
	
	@GetMapping("/hello1")
	public String  hello23() {
		
		return "Hello guys";
	}
	
	
	
	@GetMapping("/GetAllDetails")
	public List<BasicdetailsPojo> getalldetails() {
		
		
		
		
		return detailsbasicService.getallbasicdetails();
	}
	
	
}
