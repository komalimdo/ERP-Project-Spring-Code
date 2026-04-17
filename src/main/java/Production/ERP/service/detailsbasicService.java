package Production.ERP.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;
import Production.ERP.Pojo.BasicdetailsPojo;
import Production.ERP.Dao.*;

@ComponentScan
@Service
public class detailsbasicService {

	
	@Autowired 
	private basicdetailsDao basicdetailsDao;
	
	public List<BasicdetailsPojo> getallbasicdetails(){
		
		try {
			return basicdetailsDao.getallBasicdetails();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
		
	}
	
	
}
