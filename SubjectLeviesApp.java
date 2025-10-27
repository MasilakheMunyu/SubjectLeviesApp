import java.util.Scanner;
public class SubjectLeviesApp
{
	public static void main(String []args)
	{
		Scanner kb = new Scanner(System.in);
		
		String[] subjectCodes = {"CFA115D", "COH115D", "PPA115D", "WEB115D", "PPB115D", "DCT115D", "CFB115D"};
		double[] oldLevies = {323.95, 100.05, 625.75, 380.95, 850.55, 122.55, 200.99};
		double[] newLevies = {0, 0, 0, 0, 0, 0, 0};
		String[] levyStatus = new String[subjectCodes.length];
		char option;
		String subjectCode;
		
		displayLevyDetails(subjectCodes, oldLevies, newLevies, levyStatus);
		
		do 
		{
			option = getUserOption();
			switch(option)
			{
				case 'C': 
				populateLevies(newLevies, subjectCodes, oldLevies);
				determineLevyStatus(levyStatus, newLevies, oldLevies);
				displayLevyDetails(subjectCodes, oldLevies, newLevies, levyStatus);
				break;
				
				case 'S':
				System.out.print("Search for levy - Enter the subject code: ");
				subjectCode = kb.next();
				int index = searchSubjectLevy(subjectCodes, subjectCode);
				if(index != -1)
				{
					System.out.print("Subject Code " + subjectCodes[index] + " Status : " + levyStatus[index]);
				}
				else 
				{
					System.out.print(subjectCode + "is an invalid subject code");
				}
				break;
				
				case 'E':
				break;
				
				default:
				System.out.print("Invalid Option");
			}
		}
		while(option != 'E');
	}
	
	public static void populateLevies(double[] newLevies, String[] subjectCodes, double[] oldLevies)
	{
		Scanner kb = new Scanner(System.in);
		
		for(int i = 0; i < subjectCodes.length; i++)
		{
			System.out.print("Enter new levies for " + subjectCodes[i] + ": ");
			double levy = kb.nextDouble();
			
			if(validateLevies(levy, oldLevies[i]))
			{
				break;
			}
			else 
			{
				System.out.print("Invalid levy amount entered, must not be negative or less than the current levy");
			}
			newLevies[i] = levy;
		}
	}
	
	public static boolean validateLevies(double levy, double oldLevies)
	{
		boolean isValid;
		if(levy > 0 && levy >= oldLevies)
		{
			isValid = true;
		}
		else 
		{
			isValid = false;
		}
		return isValid;
	}
	
	public static char getUserOption()
	{
		Scanner kb = new Scanner(System.in);
		
		System.out.println("\nSelect any option to start:");
		System.out.println("\tC - Calculate Levy Increase.");
		System.out.println("\tS - Search Subject Levy.");
		System.out.println("\tE - Exit.");
		char option = kb.next().toUpperCase().charAt(0);
		
		return option;
	}
	
	public static void determineLevyStatus(String[] levyStatus, double[] newLevies, double[] oldLevies)
	{
		for(int i = 0; i < newLevies.length; i++)
		{
			if(newLevies[i] < oldLevies[i])
			{
				levyStatus[i] = "Approved - less than previous levy";
			}
			else if(newLevies[i] == oldLevies[i])
			{
				levyStatus[i] = "Approved - levy stays the same";
			}
			else 
			{
				double percIncrease = ((newLevies[i] - oldLevies[i]) / oldLevies[i]) * 100;
				if(percIncrease <= 0.065)
				{
					levyStatus[i] = "Approved - increase % is not more than inflation";
				}
				else 
				{
					levyStatus[i] = "Not approved - increase % is more than inflation";
				}
			
			}
		}
	}
	
	public static int searchSubjectLevy(String[] subjectCodes, String subjectCode)
	{
		int index = -1;
		for(int i = 0; i < subjectCodes.length; i++)
		{
			if(subjectCodes[i].equalsIgnoreCase(subjectCode))
			{
				index = i;
			}
		}
		return index;
	}
	
	public static void displayLevyDetails(String[] subjectCodes, double[] oldLevies, double[] newLevies, String[] levyStatus)
	{
		System.out.println("Subject Code\tOld Levies\tNew Levies\tLevy Status");
		for(int i = 0; i < subjectCodes.length; i++)
		{
			System.out.println(subjectCodes[i] + "\t\t\t" + oldLevies[i] + "\t\t" + newLevies[i] + "\t\t" + levyStatus[i]);
		}
	}
}