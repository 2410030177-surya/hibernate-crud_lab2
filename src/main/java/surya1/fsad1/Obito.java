package surya1.fsad1;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="product")
public class Obito {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
	private int Pid;
	private int Pquant;
	private int Pprice;
	private String Pname;
	private String Pdescription;
	public int getPid() {
		return Pid;
	}
	public void setPid(int pid) {
		Pid = pid;
	}
	public int getPquant() {
		return Pquant;
	}
	public void setPquant(int pquant) {
		Pquant = pquant;
	}
	public int getPprice() {
		return Pprice;
	}
	public void setPprice(int pprice) {
		Pprice = pprice;
	}
	public String getPname() {
		return Pname;
	}
	public void setPname(String pname) {
		Pname = pname;
	}
	public String getPdescription() {
		return Pdescription;
	}
	public void setPdescription(String pdescription) {
		Pdescription = pdescription;
	}
	
}
