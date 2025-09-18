package AssignmentsSeleniumPrograms;

public class XpathFacebookExamples {

	public static void main(String[] args) {

		//Writing some xpaths for facebook page
		
		//Find the sign-up button from the registration form present in the facebook application (Child)
		//div[@id='reg_form_box']/child::div[11]/button
		
		//Locate Firstname field from signup button in facebook (parent)
		////button[@id='u_0_n_0G']/parent::*/parent::*/child::div[1]/div/div[1]
		
		//Identify password from mobile number field in facebook (Following)
		//input[@id='u_0_h_D9']/following::input[2]
		
		//Locate mobile number from new password field in facebook (Preceding)
		//input[@id='password_step_input']/preceding::input[2]
		
		//Locate Lastname from female radio button in facebook (Ancestor)
		//(//input[@id='sex'])[1]/ancestor::div[2]/div[1]/div/div[2]
		//or we can write like this also
		//(//input[@id='sex'])[1]/ancestor::div[2]//input[@id='u_0_a_H0']
		
		//Identify google text box from google search button in google home page (Parent)
		//input[@name='btnK'][1]/parent::*/parent::*/parent::*/div[1]
		
		//Identify Sell link from amazon search text box present in amazon home page (Following)
		//input[@id='twotabsearchtextbox']/following::a[contains(text(),'Sell')]
		
		//Identify mobile links from the part of menu bar
		//div[@id='nav-xshop']/descendant::a[@href='/gp/bestsellers/?ref_=nav_cs_bestsellers']
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
