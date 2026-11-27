package utilites;

import com.github.javafaker.Faker;

public class RandomDataUtitiles {

	Faker rdata=new Faker();
	
	public String generateRandomUserName()
	{
		return rdata.name().username();
	}
	
	public String generateRandomPassword()
	{
		return rdata.internet().password();
	}

	public String generateRandomFullName()
	{
		return rdata.name().fullName();
	}

	public String generateRandomEmailId()
	{
		return rdata.internet().emailAddress();
	}
	
	public String generateRandomPhoneNumber()
	{
		return rdata.phoneNumber().cellPhone();
	}
	
}


