package herencia;

public class Prueba {
	 public static void main(String[] args) {
	   
	        Guerrero g1 = new Guerrero("Conan", 0, 0, 0, 0, 0);
	        Caballero c1 = new Caballero("Lancelot", 3, 4);
	        Arquero a1 = new Arquero("Legolas", 50, 50);
	        Mago m1 = new Mago("Merlin", 100, 100);

	       
	        System.out.println("\n--- Posiciones iniciales ---");
	        mostrarPosiciones(g1, c1, a1, m1);

	       
	        System.out.println("\nCaballero ataca a Guerrero: " + c1.ataca(g1));
	        System.out.println("Vitalidad de Guerrero: " + g1.getVitalidad());

	        System.out.println("\nArquero ataca a Guerrero: " + a1.ataca(g1));
	        System.out.println("Vitalidad de Guerrero: " + g1.getVitalidad());

	        System.out.println("\nMago ataca a Arquero: " + m1.ataca(a1));
	        System.out.println("Vitalidad de Arquero: " + a1.getVitalidad());

	       
	        System.out.println("\nMago cura a Guerrero: " + m1.curar(g1));
	        System.out.println("Vitalidad de Guerrero después de ser curado: " + g1.getVitalidad());

	       
	        System.out.println("\nMago se teletransporta a (1,1): " + m1.teletransportarse(1, 1));
	        System.out.println("Nueva posición de Mago: (" + m1.getPosX() + ", " + m1.getPosicion().getPosy() + ")");

	        
	        System.out.println("Magia restante del Mago: " + m1.getMagia());

	        
	        for (int i = 0; i < 20; i++) {
	            a1.ataca(g1); 
	        }
	        System.out.println("\nArquero sin flechas intenta atacar de cerca: " + a1.ataca(g1));
	        System.out.println("Vitalidad de Guerrero: " + g1.getVitalidad());

	       
	        c1.getPosicion().incrementaPos(2, 2);
	        System.out.println("\nNueva posición de Caballero: (" + c1.getPosX() + ", " + c1.getPosicion().getPosy() + ")");
	    }

	    public static void mostrarPosiciones(Personaje... personajes) {
	        for (Personaje p : personajes) {
	            System.out.println(p.getNombre() + ": (" + p.getPosX() + ", " + p.getPosicion().getPosy() + ")");
	        }
	    }
}
