package GetPet;


	import java.util.*;

	abstract class Pet {
	    protected String name;
	    protected int price;

	    public Pet(String name, int price) {
	        this.name = name;
	        this.price = price;
	    }

	    public String getName() {
	        return name;
	    }

	    public int getPrice() {
	        return price;
	    }

	    public abstract void showPetCareTips();
	}


	class Dog extends Pet {
	    public Dog() { super("Dog", 10000); }

	    @Override
	    public void showPetCareTips() {
	        System.out.println(" Dog Care Tips:");
	        System.out.println("1. Take your dog for daily walks.");
	        System.out.println("2. Provide regular vet check-ups.");
	        System.out.println("3. Keep them vaccinated.");
	        System.out.println("4. Give them love and training.");
	    }
	}


	class Cat extends Pet {
	    public Cat() { super("Cat", 8000); }

	    @Override
	    public void showPetCareTips() {
	        System.out.println(" Cat Care Tips:");
	        System.out.println("1. Keep litter box clean.");
	        System.out.println("2. Provide scratching posts.");
	        System.out.println("3. Groom regularly.");
	        System.out.println("4. Give them space & affection.");
	    }
	}


	class Fish extends Pet {
	    public Fish() { super("Fish", 2000); }

	    @Override
	    public void showPetCareTips() {
	        System.out.println(" Fish Care Tips:");
	        System.out.println("1. Maintain clean aquarium water.");
	        System.out.println("2. Do not overfeed.");
	        System.out.println("3. Keep water at correct temperature.");
	        System.out.println("4. Provide enough oxygen & light.");
	    }
	}

	class Bird extends Pet {
	    public Bird() { super("Bird", 3000); }

	    @Override
	    public void showPetCareTips() {
	        System.out.println(" Bird Care Tips:");
	        System.out.println("1. Provide a spacious cage.");
	        System.out.println("2. Give fresh water daily.");
	        System.out.println("3. Talk and interact regularly.");
	        System.out.println("4. Provide safe toys for stimulation.");
	    }
	}


	class Turtle extends Pet {
	    public Turtle() { super("Turtle", 4000); }

	    @Override
	    public void showPetCareTips() {
	        System.out.println(" Turtle Care Tips:");
	        System.out.println("1. Maintain a clean water tank.");
	        System.out.println("2. Provide a basking area.");
	        System.out.println("3. Feed proper pellets and veggies.");
	        System.out.println("4. Keep warm temperature.");
	    }
	}


	class Rabbit extends Pet {
	    public Rabbit() { super("Rabbit", 5000); }

	    @Override
	    public void showPetCareTips() {
	        System.out.println(" Rabbit Care Tips:");
	        System.out.println("1. Provide hay for digestion.");
	        System.out.println("2. Allow free roaming time.");
	        System.out.println("3. Keep nails trimmed.");
	        System.out.println("4. Protect from heat.");
	    }
	}


	class Hamster extends Pet {
	    public Hamster() { super("Hamster", 2500); }

	    @Override
	    public void showPetCareTips() {
	        System.out.println(" Hamster Care Tips:");
	        System.out.println("1. Provide running wheel for exercise.");
	        System.out.println("2. Keep cage clean.");
	        System.out.println("3. Handle gently.");
	        System.out.println("4. Give chew toys to protect teeth.");
	    }
	}



