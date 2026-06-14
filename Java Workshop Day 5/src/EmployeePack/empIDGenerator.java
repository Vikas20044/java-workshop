package EmployeePack;

class empIDGenerator{
	static int id;
	static
	{
		id=0;
	}
	static int getID()
	{
		return ++id;
	}
}