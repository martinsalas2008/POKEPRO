import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class PracticaPokepro {
	
	private static final int NUM_POKEPROS = 9;
	private static final int INICIAL_MIN = 1;
	private static final int INICIAL_MAX = 3;
	private static final double PROB_APARICION = 0.25;
	private static final double PROB_CAPTURA = 0.25;
	private static final int FILA_INICIO = 1;
	private static final int COL_INICIO = 1;
	
	private static final int OPC_NUEVO_JUEGO = 0;
	private static final int OPC_EXPORTAR = 1;
	private static final int OPC_ABRIR = 2;
	private static final int OPC_SALIR = 3;
	private static final String[] OPCIONES_MENU = {
		"Nuevo Juego",
		"Exportar PROkedex",
		"Abrir PROkedex",
		"Salir",
	};
	
	private static final String[] PORTADA = {
		"\r\n"
		+ "██████╗░░█████╗░██╗░░██╗███████╗██████╗░██████╗░░█████╗░\r\n"
		+ "██╔══██╗██╔══██╗██║░██╔╝██╔════╝██╔══██╗██╔══██╗██╔══██╗\r\n"
		+ "██████╔╝██║░░██║█████═╝░█████╗░░██████╔╝██████╔╝██║░░██║\r\n"
		+ "██╔═══╝░██║░░██║██╔═██╗░██╔══╝░░██╔═══╝░██╔══██╗██║░░██║\r\n"
		+ "██║░░░░░╚█████╔╝██║░╚██╗███████╗██║░░░░░██║░░██║╚█████╔╝\r\n"
		+ "╚═╝░░░░░░╚════╝░╚═╝░░╚═╝╚══════╝╚═╝░░░░░╚═╝░░╚═╝░╚════╝░"
	};
	
	private static final char CAR_JUGADOR = '@';
	private static final char CAR_MURO = '#';
	private static final char CAR_CESPED = 'v';
	private static final char CAR_VACIO = ' ';
	private static final char TECLA_ARRIBA = 'w';
	private static final char TECLA_ABAJO = 's';
	private static final char TECLA_IZQ = 'a';
	private static final char TECLA_DER = 'd';
	private static final char RESP_SI = 's';
	private static final char RESP_NO = 'n';
	
	private static final String RUTA_PUEBLO = "maps/PUEBLO_INFORMATICA.txt";
	private static final String RUTA_BOSQUE = "maps/BOSQUE_GRANDE.txt";
	private static final String RUTA_GIMNASIO = "maps/GIMNASIO_LAMARR.txt";
	private static final String CARPETA_EXPORTS = "exports";
	private static final String RUTA_EXPORT = "exports/myLastPROkedex.txt";
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		Pokepro[] catalogo = crearCatalogo();
		Pokepro[] pokedex = inicializarPokedex();
		int opcion;
		
		do {
			opcion = elegirOpcionMenu(in);
			if (opcion == OPC_NUEVO_JUEGO) {
				Pokepro jugador = elegirInicial(in, catalogo, pokedex);
				System.out.print("Pulsa enter para empezar tu partida en " + "PUEBLO INFORMATICA ");
				in.nextLine();
				
				char[][] mapaPueblo = cargarMapa(RUTA_PUEBLO);
				if (jugarRegion(in, mapaPueblo, jugador, pokedex, catalogo)) {
					System.out.println("\nAvanzaste a BOSQUE GRANDE");
					char[][] mapaBosque = cargarMapa(RUTA_BOSQUE);
					if (jugarRegion(in, mapaBosque, jugador, pokedex, catalogo)) {
						System.out.println("\nAvanzaste a GIMNASIO LAMARR");
						char[][] mapaGimnasio = cargarMapa(RUTA_GIMNASIO);
						jugarRegion(in, mapaGimnasio, jugador, pokedex, catalogo);
						System.out.println("\n¡Has completado todas las " + "regiones!\n");
					}
				}
			
			} else if (opcion == OPC_EXPORTAR) {
				exportarPokedex(pokedex);
			} else if (opcion == OPC_ABRIR) {
				mostrarPokedex(pokedex);
				}
		} while (opcion != OPC_SALIR);
	
		System.out.println("¡Hasta pronto, entrenador!");
		in.close();
	}
	
	public static Pokepro[] crearCatalogo() {
		Pokepro[] cat = new Pokepro[NUM_POKEPROS];
		cat[0] = new Pokepro(Assets.VOLTACHU_NAME,Assets.VOLTACHU_EMOJI,Assets.VOLTACHU_TYPE,Assets.VOLTACHU_POKEPRO);
		cat[1] = new Pokepro(Assets.VERDESAURIO_NAME,Assets.VERDESAURIO_EMOJI,Assets.VERDESAURIO_TYPE,Assets.VERDESAURIO_POKEPRO);
		cat[2] = new Pokepro(Assets.FLAMAMANDRA_NAME,Assets.FLAMAMANDRA_EMOJI,Assets.FLAMAMANDRA_TYPE,Assets.FLAMAMANDRA_POKEPRO);
		cat[3] = new Pokepro(Assets.SQUIRTUGA_NAME,Assets.SQUIRTUGA_EMOJI,Assets.SQUIRTUGA_TYPE,Assets.SQUIRTUGA_POKEPRO);
		cat[4] = new Pokepro(Assets.GUSANOPIE_NAME,Assets.GUSANOPIE_EMOJI,Assets.GUSANOPIE_TYPE,Assets.GUSANOPIE_POKEPRO);
		cat[5] = new Pokepro(Assets.MIAURICIO_NAME,Assets.MIAURICIO_EMOJI,Assets.MIAURICIO_TYPE,Assets.MIAURICIO_POKEPRO);
		cat[6] = new Pokepro(Assets.GENGANSTER_NAME,Assets.GENGANSTER_EMOJI,Assets.GENGANSTER_TYPE,Assets.GENGANSTER_POKEPRO);
		cat[7] = new Pokepro(Assets.EEVEECTOR_NAME,Assets.EEVEECTOR_EMOJI,Assets.EEVEECTOR_TYPE,Assets.EEVEECTOR_POKEPRO);
		cat[8] = new Pokepro(Assets.DORMILAX_NAME,Assets.DORMILAX_EMOJI,Assets.DORMILAX_TYPE,Assets.DORMILAX_POKEPRO);
		return cat;
	}
	
	public static Pokepro[] inicializarPokedex() {
		Pokepro[] dex = new Pokepro[NUM_POKEPROS];
		for (int i = 0; i < dex.length; i++) {
			dex[i] = new Pokepro();
		}
		return dex;
	}
	
	public static void imprimirMenu(int opcionActual) {
		for (int i = 0; i < PORTADA.length; i++) {
			System.out.println(PORTADA[i]);
		}
		System.out.println("--------------------");
		System.out.println("Menu Principal\n");
		for (int i = 0; i < OPCIONES_MENU.length; i++) {
			String marca = "o ";
			if (i == opcionActual) {
				marca = "◉ ";
			}
			System.out.println(marca + OPCIONES_MENU[i]);
		}
		System.out.println("--------------------");
		System.out.print("Tu opcion:");
	}
	
	public static int elegirOpcionMenu(Scanner in) {
		int opcionActual = OPC_NUEVO_JUEGO;
		boolean seleccionado = false;
		
		while (!seleccionado) {
			imprimirMenu(opcionActual);
			String entrada = in.nextLine().trim();
			
			if (entrada.isEmpty()) {
				seleccionado = true;
			} else if (entrada.length() == 1) {
				char tecla = Character.toLowerCase(entrada.charAt(0));
				if (tecla == TECLA_ARRIBA) {
					if (opcionActual > OPC_NUEVO_JUEGO) {
						opcionActual--;
					}
				} else if (tecla == TECLA_ABAJO) {
					if (opcionActual < OPC_SALIR) {
						opcionActual++;
					}
				} else {
					System.out.println("Tecla no valida. Usa w, s o enter.");
				}
			} else {
				System.out.println("Entrada no valida. Usa w, s o enter.");
			}
		}
		
		return opcionActual;
	}
	
	public static String formatearPokedex(Pokepro[] pokedex) {
		String texto = "*=====*=====*=====*=====*=====*=====*\n";
		texto += "PROKEDEX\n";
		texto += "*=====*=====*=====*=====*=====*=====*\n\n";
		
		for (int i = 0; i < pokedex.length; i++) {
			texto += "Number: " + pokedex[i].number + "\n";
			texto += "Name: " + pokedex[i].name + "\n";
			texto += "Emoji: " + pokedex[i].emoji + "\n";
			texto += "Type: " + pokedex[i].type + "\n\n";
		}
		return texto;
	}
	
	public static void mostrarPokedex(Pokepro[] pokedex) {
		System.out.print(formatearPokedex(pokedex));
	}
	
	public static void exportarPokedex(Pokepro[] pokedex) {
		File carpeta = new File(CARPETA_EXPORTS);
		if(!carpeta.exists()) {
			carpeta.mkdirs();
		}
		
		try {
			PrintWriter fich = new PrintWriter(new FileWriter(RUTA_EXPORT));
			fich.print(formatearPokedex(pokedex));
			fich.close();
			System.out.println("PROkedex exportada en " + RUTA_EXPORT);
		} catch (IOException e) {
			System.out.println("Error al exportar la PROkedex.");
		}
	}
	
	public static Pokepro elegirInicial(Scanner in, Pokepro[] catalogo, Pokepro[] pokedex) {
		int opcion = 0;
		 boolean valido = false;
		 
		 while (!valido) {
			 System.out.println("\nElige una PokePRO con la que jugar:\n");
				System.out.println(".=====================================.");
				System.out.println("|      . - .       . - .       . - .  |");
				System.out.println("|     (  o  )" + Assets.VERDESAURIO_TYPE +"   (  o  )" + Assets.FLAMAMANDRA_TYPE+ "   (  o  )" + Assets.SQUIRTUGA_TYPE + " |");
				System.out.println("|      ' - '       ' - '       ' - '  |");
				System.out.println("|       [1]         [2]         [3]   |");
				System.out.println("'====================================='\n");
				System.out.print("Introduce tu selección: ");
				String entrada = in.nextLine().trim();
				
				if (entrada.length() == 1) {
					int num = entrada.charAt(0) - '0';
					if ((num >= INICIAL_MIN) && (num <= INICIAL_MAX)) {
						opcion = num;
						valido = true;
					}
				}
				if (!valido) {
					System.out.println("Seleccion no valida. Elige 1, 2 o 3.");
				}
		 }
		 
		 Pokepro elegido = catalogo[opcion];
		 pokedex[elegido.number] = elegido;
		 System.out.print("Has elegido a... (pulsa enter para continuar)");
		 in.nextLine();
		 System.out.println("\n" + elegido.type + " " + elegido.name + " " + elegido.emoji + "\n");
		 return elegido;
	}
	
	public static char[][] cargarMapa(String ruta) {
		char[][] mapa = new char[0][0];
		try {
			BufferedReader cont = new BufferedReader(new FileReader(ruta));
			int filas = 0;
			int cols = 0;
			String linea = cont.readLine();
			while (linea != null) {
				if (!linea.isEmpty()) {
					if (filas == 0) {
						cols = linea.length();
					}
					filas++;
				}
				linea = cont.readLine();
			}
			cont.close();
			
			mapa = new char[filas][cols];
			BufferedReader lector = new BufferedReader(new FileReader(ruta));
			for (int i = 0; i < filas; i++) {
				linea = lector.readLine();
				for (int j = 0; j < cols; j++) {
					mapa[i][j] = linea.charAt(j);
				}
			}
			lector.close();
		} catch (IOException e) {
			System.out.println("Error al cargar el mapa: " + ruta);
		}
		return mapa;
	}
	
	public static void imprimirMapa(char[][] mapa, String emoji) {
		for (int i = 0; i < mapa.length; i++) {
			for (int j = 0; j < mapa[i].length; j++) {
				if (mapa[i][j] == CAR_JUGADOR) {
					System.out.print(emoji);
				} else {
					System.out.print("" + mapa[i][j] + mapa[i][j]);
				}
			}
			System.out.println();
		}
	}
	
	public static char leerDireccion(Scanner in) {
		char dir = CAR_VACIO;
		boolean valido = false;
		
		while(!valido) {
			System.out.print("Comando: ");
			String entrada = in.nextLine().trim();
			if (entrada.length() ==1) {
				char c = Character.toLowerCase(entrada.charAt(0));
				if ((c == TECLA_ARRIBA) || (c == TECLA_ABAJO) || (c == TECLA_IZQ) || (c == TECLA_DER)) {
					dir = c;
					valido = true;
				}
			}
			if (!valido) {
				System.out.println("Comando no valido. Usa w, a, s o d");
			}
		}
		return dir;
	}

	public static boolean jugarRegion(Scanner in, char[][] mapa, Pokepro jug, Pokepro[] pokedex, Pokepro[] catalogo) {
		int fila = FILA_INICIO;
		int col = COL_INICIO;
		char casillaDebajo = mapa[fila][col]; mapa[fila][col] = CAR_JUGADOR;
		boolean completada = false;
		
		while (!completada) {
			imprimirMapa(mapa, jug.emoji);
			char dir = leerDireccion(in);
			int nFila = fila;
			int nCol = col;
			
			if (dir == TECLA_ARRIBA) {
				nFila--;
			} else if (dir == TECLA_ABAJO) {
				nFila++;
			} else if (dir == TECLA_IZQ) {
				nCol--;
			} else if (dir == TECLA_DER) {
				nCol++;
			}
			
			boolean dentro = (nFila >= 0) && (nFila < mapa.length) && (nCol >= 0) && (nCol < mapa[0].length);
			if (!dentro || (mapa[nFila][nCol] == CAR_MURO)) {
				System.out.println("No puedes pasar por ahi. ");
			} else {
				mapa[fila][col] = casillaDebajo;
				fila = nFila;
				col = nCol;
				casillaDebajo = mapa[fila][col];
				mapa[fila][col] = CAR_JUGADOR;
				
				boolean enBorde = (fila == 0) || (fila == mapa.length - 1) || (col == 0) || (col == mapa[0].length - 1);
				if (enBorde && (casillaDebajo == CAR_VACIO)) {
					completada = true;
				} else if (casillaDebajo == CAR_CESPED) {
					gestionarEncuentro(in, pokedex, catalogo);
				}
			}
		}
		return completada;
	}
	
	public static boolean leerConfirmacion(Scanner in) {
		boolean valido = false;
		boolean respuesta = false;
		
		while (!valido) {
			System.out.print("¿Quieres lanzarle una pokeball? (s/n): ");
			String entrada = in.nextLine().trim();
			if (entrada.length() == 1) {
				char c = Character.toLowerCase(entrada.charAt(0));
				if (c == RESP_SI) {
					respuesta = true;
					valido = true;
				} else if (c == RESP_NO) {
					respuesta = false;
					valido = true;
				}
			}
			if (!valido) {
				System.out.println("Respuesta no valida. Escribe s o n.");
			}
		}
		return respuesta;
	}
	
	public static void gestionarEncuentro(Scanner in, Pokepro[] pokedex, Pokepro[] catalogo) {
		if (Math.random() < PROB_APARICION) {
			int idx = (int) (Math.random() * NUM_POKEPROS);
			Pokepro salvaje = catalogo[idx];
			System.out.println("\nHa aparecido un " + salvaje.name);
			System.out.println("SALVAJE " + salvaje.emoji);
			
			if (leerConfirmacion(in)) {
				if (Math.random() < PROB_CAPTURA) {
					pokedex[salvaje.number] = salvaje;
					System.out.println("¡Enhorabuena! Lo capturaste.\n");
				} else {
					System.out.println("¡Lastima! Se ha escapado.\n");
				}
			}
		}
	}
}	


