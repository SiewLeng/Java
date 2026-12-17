// https://www.hackerrank.com/challenges/java-annotations/problem?isFullScreen=true

import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;

@Target(ElementType.METHOD) 
// Restricts this annotation so it can only be applied to methods
@Retention(RetentionPolicy.RUNTIME) 
// Tells the compiler and JVM to keep this annotation available at runtime, so you can inspect it using Java Reflection
@interface FamilyBudget { 
    // Declares the custom annotation type.
	String userRole() default "GUEST"; 
    // element of FamilyBudget annotation with default value
	int budgetLimit() default 0; 
    // element of FamilyBudget annotation with default value
}

class FamilyMember {
	@FamilyBudget(userRole="SENIOR", budgetLimit=100)
	public void seniorMember(int budget, int moneySpend) {
		System.out.println("Senior Member");
		System.out.println("Spend: " + moneySpend);
		System.out.println("Budget Left: " + (budget - moneySpend));
	}

	@FamilyBudget(userRole="JUNIOR", budgetLimit=50)
	public void juniorUser(int budget, int moneySpend) {
		System.out.println("Junior Member");
		System.out.println("Spend: " + moneySpend);
		System.out.println("Budget Left: " + (budget - moneySpend));
	}
}

public class Solution_8 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int testCases = Integer.parseInt(in.nextLine());
		while (testCases > 0) {
			String role = in.next();
			int spend = in.nextInt();
			try {
				Class<FamilyMember> annotatedClass = FamilyMember.class;
				Method[] methods = annotatedClass.getMethods();
				for (Method method : methods) {
					if (method.isAnnotationPresent(FamilyBudget.class)) {
						FamilyBudget family = method
								.getAnnotation(FamilyBudget.class);
						String userRole = family.userRole();
						int budgetLimit = family.budgetLimit();
						if (userRole.equals(role)) {
							if(spend <= budgetLimit){
								method.invoke(annotatedClass.getDeclaredConstructor().newInstance(), budgetLimit, spend);
							} else {
								System.out.println("Budget Limit Over");
							}
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			testCases--;
		}
	}
}



