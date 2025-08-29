    package GetPet;

	import java.util.*;

	public class Main {
	    static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {
	        System.out.println("Welcome to Pet Adoption & Buying");

	        System.out.print("Enter your Name: ");
	        String name = sc.nextLine();
	        while (name.length() < 3) {
	            System.out.print(" Name must be at least 3 characters. Enter again: ");
	            name = sc.nextLine();
	        }

	        System.out.print("Enter your Location: ");
	        String location = sc.nextLine();
	        while (location.length() < 3) {
	            System.out.print(" Location must be at least 3 characters. Enter again: ");
	            location = sc.nextLine();
	        }

	        System.out.print("Enter your Phone Number: ");
	        String phone = sc.nextLine();
	        while (!phone.matches("\\d{10}")) {
	            System.out.print(" Phone number must be 10 digits. Enter again: ");
	            phone = sc.nextLine();
	        }

	        System.out.println("\nChoose an Option:");
	        System.out.println("1. Buy a Pet");
	        System.out.println("2. Adopt a Pet");
	        System.out.println("3. Give / Donate a Pet");
	        int choice = sc.nextInt();
	        sc.nextLine();

	        switch (choice) {
	            case 1:
	                buyPet(location, phone);
	                break;
	            case 2:
	                adoptPet(location, phone);
	                break;
	            case 3:
	                givePet();
	                break;
	            default:
	                System.out.println(" Invalid Option");
	        }
	    }

	 
	    public static void buyPet(String location, String phone) {
	        Pet pet = choosePet();
	        if (pet == null) return;

	        System.out.println(" Price for " + pet.getName() + " is Rs." + pet.getPrice());
	        System.out.print("Do you agree to buy? (yes/no): ");
	        String agree = sc.nextLine();

	        if (agree.equalsIgnoreCase("yes")) {
	            System.out.println(" Pet " + pet.getName() + " will be delivered soon to " + location + ".");
	            System.out.println(" Contact will be made at " + phone);
	            pet.showPetCareTips();
	        } else {
	            System.out.println(" Purchase cancelled.");
	        }
	    }


	    public static void adoptPet(String location, String phone) {
	        Pet pet = choosePet();
	        if (pet == null) return;

	        System.out.println(" You chose to adopt a " + pet.getName());
	        System.out.print("Confirm adoption? (yes/no): ");
	        String agree = sc.nextLine();

	        if (agree.equalsIgnoreCase("yes")) {
	            System.out.println(" Pet " + pet.getName() + " will be delivered soon to " + location + ".");
	            System.out.println(" Contact will be made at " + phone);
	            pet.showPetCareTips();
	        } else {
	            System.out.println(" Adoption cancelled.");
	        }
	    }


	    public static void givePet() {
	        Pet pet = choosePet();
	        if (pet == null) return;

	        System.out.print("Reason for giving/donating this pet: ");
	        String reason = sc.nextLine();

	        System.out.print("Please provide some tips about your pet: ");
	        String tips = sc.nextLine();

	        System.out.println(" Thank you! We will contact NGOs/Adopters soon.");
	        System.out.println(" Reason: " + reason);
	        System.out.println(" Your shared tip: " + tips);
	    }


	    public static Pet choosePet() {
	        System.out.println("Choose Pet (Dog, Cat, Fish, Bird, Turtle, Rabbit, Hamster): ");
	        String type = sc.nextLine().toLowerCase();

	        switch (type) {
	            case "dog": return new Dog();
	            case "cat": return new Cat();
	            case "fish": return new Fish();
	            case "bird": return new Bird();
	            case "turtle": return new Turtle();
	            case "rabbit": return new Rabbit();
	            case "hamster": return new Hamster();
	            default:
	                System.out.println(" Invalid Pet Choice");
	                return null;
	        }
	    }
	}




