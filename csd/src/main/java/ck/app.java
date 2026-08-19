package ck;


public class app {
	public int userlogin(String in_user,String in_pwd)
	{
		ResourceBundle rd=ResouceBundle.getBundle("config");
		String userName=rd.getString("username");
		String password=rd.getString("password");
		
		if(in_user.equals(username)&&in_pwd.euals(password))
		retun 1;
		else return 0;
	}

}
