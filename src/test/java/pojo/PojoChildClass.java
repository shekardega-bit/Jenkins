package pojo;

import java.util.List;

public class PojoChildClass {
	
	private List<ChildClassA> webAutomation;
	private List<ChildClassB> api;
	private List<ChildClassC> mobile;
	public List<ChildClassA> getWebAutomation() {
		return webAutomation;
	}
	public void setWebAutomation(List<ChildClassA> webAutomation) {
		this.webAutomation = webAutomation;
	}
	public List<ChildClassB> getApi() {
		return api;
	}
	@Override
	public String toString() {
		return "PojoChildClass [webAutomation=" + webAutomation + ", api=" + api + ", mobile=" + mobile + "]";
	}
	public void setApi(List<ChildClassB> api) {
		this.api = api;
	}
	public List<ChildClassC> getMobile() {
		return mobile;
	}
	public void setMobile(List<ChildClassC> mobile) {
		this.mobile = mobile;
	}
	
	
	
	
	
	

}
