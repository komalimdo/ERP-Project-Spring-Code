package Production.ERP.Pojo;

import java.util.Date;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Repository;


public class BasicdetailsPojo {

	public int getEMP_ID() {
		return EMP_ID;
	}
	public void setEMP_ID(int eMP_ID) {
		EMP_ID = eMP_ID;
	}
	public String getEMP_NAME() {
		return EMP_NAME;
	}
	public void setEMP_NAME(String eMP_NAME) {
		EMP_NAME = eMP_NAME;
	}
	public String getEMP_MIDDLE_NAME() {
		return EMP_MIDDLE_NAME;
	}
	public void setEMP_MIDDLE_NAME(String eMP_MIDDLE_NAME) {
		EMP_MIDDLE_NAME = eMP_MIDDLE_NAME;
	}
	public String getEMP_LAST_NAME() {
		return EMP_LAST_NAME;
	}
	public void setEMP_LAST_NAME(String eMP_LAST_NAME) {
		EMP_LAST_NAME = eMP_LAST_NAME;
	}
	public String getEMP_CITY() {
		return EMP_CITY;
	}
	public void setEMP_CITY(String eMP_CITY) {
		EMP_CITY = eMP_CITY;
	}
	public String getEMP_STATE() {
		return EMP_STATE;
	}
	public void setEMP_STATE(String eMP_STATE) {
		EMP_STATE = eMP_STATE;
	}
	public int getEMP_PINCODE() {
		return EMP_PINCODE;
	}
	public void setEMP_PINCODE(int eMP_PINCODE) {
		EMP_PINCODE = eMP_PINCODE;
	}
	public Date getEMP_DOJ() {
		return EMP_DOJ;
	}
	public void setEMP_DOJ(Date eMP_DOJ) {
		EMP_DOJ = eMP_DOJ;
	}
	public boolean isEMP_MARRIED_NOT() {
		return EMP_MARRIED_NOT;
	}
	public void setEMP_MARRIED_NOT(boolean eMP_MARRIED_NOT) {
		EMP_MARRIED_NOT = eMP_MARRIED_NOT;
	}
	int EMP_ID; 
    public BasicdetailsPojo(int eMP_ID, String eMP_NAME, String eMP_MIDDLE_NAME, String eMP_LAST_NAME, String eMP_CITY,
			String eMP_STATE, int eMP_PINCODE, Date eMP_DOJ, boolean eMP_MARRIED_NOT) {
		super();
		EMP_ID = eMP_ID;
		EMP_NAME = eMP_NAME;
		EMP_MIDDLE_NAME = eMP_MIDDLE_NAME;
		EMP_LAST_NAME = eMP_LAST_NAME;
		EMP_CITY = eMP_CITY;
		EMP_STATE = eMP_STATE;
		EMP_PINCODE = eMP_PINCODE;
		EMP_DOJ = eMP_DOJ;
		EMP_MARRIED_NOT = eMP_MARRIED_NOT;
	}
	String EMP_NAME; 
    String EMP_MIDDLE_NAME ;
    String EMP_LAST_NAME;
    String EMP_CITY ; 
    String EMP_STATE ; 
    int EMP_PINCODE;
    Date EMP_DOJ  ;
    boolean EMP_MARRIED_NOT; 
   
	
	
	
}
