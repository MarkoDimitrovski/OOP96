package OOP96;

public class OOP96 {
	int id;
	String ime;
	int godini;
		public int getId() {
			return id;
		}
		
		public void setId(int id) {
			this.id= id;
		}
		
		public String getIme() {
			return ime;
		}
		
		public void setIme(String ime) {
			this.ime = ime;
		}
		
		public int getGodini() {
			return godini;
		}
		
		public void setGodini(int godine) {
			if (godine >0 && godine <100) {
			this.godini = godine;
			}
			else {
				System.out.println("od 0 do 100 godini");
			}
		}

	public static void main(String[] args) {
		OOP96 marko = new OOP96();
		marko.setId(1);
		marko.setIme("Marko");
		marko.setGodini(180);
		System.out.println("Reden broj "+marko.getId()+" so ime "+marko.getIme()+" so godini: "+marko.getGodini());
		

	}

}
