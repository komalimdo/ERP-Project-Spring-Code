package Production.ERP.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import Production.ERP.Pojo.BasicdetailsPojo;


@Repository
public class basicdetailsDao {

	@Autowired
	private NamedParameterJdbcTemplate namedJdbcTemplate;
	
	public List<BasicdetailsPojo> getallBasicdetails(){ 
	String sql="SELECT \"EMP_ID\", \"EMP_NAME\", \"EMP_MIDDLE_NAME\", \"EMP_LAST_NAME\", \"EMP_CITY\", \"EMP_STATE\", \"EMP_PINCODE\", \"EMP_DOJ\", \"EMP_MARRIED_NOT\"\r\n"
			+ "	FROM public.\"Emp_Basic_Details\";";
	
	
	  return  namedJdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BasicdetailsPojo.class));
	}
}
