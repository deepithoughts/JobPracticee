package oopsConcepts;

public class EncapsulationMain {

	public static void main(String[] args) {

		EncapuslationConcept ec = new EncapuslationConcept();
		ec.setAccno(10101);
		ec.setName("Deepika");
		ec.setAmount(40000.90);
		
		System.out.println(ec.getAccno());
		System.out.println(ec.getName());
		System.out.println(ec.getAmount());
		
	}

}
