package restAssuredRahulShetty;

import java.util.List;

public class InnerJson1 {

//	to create getter and setter methods select all variables and use shortcut Alt+Shift+S

	private List<apijson> api;
	private List<mobilejson> mobile;
	private List<webAutomationjson> webAutomation;

	public List<apijson> getApi() {
		return api;
	}

	public void setApi(List<apijson> api) {
		this.api = api;
	}

	public List<mobilejson> getMobile() {
		return mobile;
	}

	public void setMobile(List<mobilejson> mobile) {
		this.mobile = mobile;
	}

	public List<webAutomationjson> getWebAutomation() {
		return webAutomation;
	}

	public void setWebAutomation(List<webAutomationjson> webAutomation) {
		this.webAutomation = webAutomation;
	}

}
