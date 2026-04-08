package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

/**
 * Classe principale di diadia, un semplice gioco di ruolo ambientato al dia.
 * Per giocare crea un'istanza di questa classe e invoca il metodo gioca
 *
 * Questa e' la classe principale crea e istanzia tutte le altre
 *
 * @author  docente di POO 
 * (da un'idea di Michael Kolling and David J. Barnes) 
 * @version base
 */
public class DiaDia {

	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	
	static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};

	private Partita partita;
	private IOConsole io; // Variabile per memorizzare l'istanza di IO

	// Costruttore modificato per ricevere l'IOconsole
	public DiaDia(IOConsole console) {
		this.partita = new Partita();
		this.io = console;
	}

	public void gioca() {
		String istruzione; 

		this.io.mostraMessaggio(MESSAGGIO_BENVENUTO);
		
		do {
			istruzione = this.io.leggiRiga(); // Usa IOconsole al posto dello Scanner
		} while (!processaIstruzione(istruzione));
	}   

	/**
	 * Processa una istruzione 
	 *
	 * @return true se l'istruzione e' eseguita e il gioco continua, false altrimenti
	 */
	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire = new Comando(istruzione);
		String nomeComando = comandoDaEseguire.getNome();

		if (nomeComando == null) {
			this.io.mostraMessaggio("Non hai inserito nessun comando!");
			return false;
		}

		if ("fine".equals(nomeComando)) {
			this.fine(); 
			return true;
		} else if ("vai".equals(nomeComando)) {
			this.vai(comandoDaEseguire.getParametro());
		} else if ("prendi".equals(nomeComando)) {
			this.prendi(comandoDaEseguire.getParametro());
		} else if ("posa".equals(nomeComando)) {
			this.posa(comandoDaEseguire.getParametro());
		} else if ("aiuto".equals(nomeComando)) {
			this.aiuto();
		} else {
			this.io.mostraMessaggio("Comando sconosciuto");
		}
		
		if (this.partita.vinta()) {
			this.io.mostraMessaggio("Hai vinto! Sei arrivato in Biblioteca!");
			return true;
		} else if (this.partita.getGiocatore().getCfu() == 0) {
			this.io.mostraMessaggio("Hai esaurito i CFU! Partita finita.");
			return true;
		} else {
			return false;
		}
	}

	// implementazioni dei comandi dell'utente:

	/**
	 * Stampa informazioni di aiuto.
	 */
	private void aiuto() {
		// Concateniamo i comandi in una stringa per stamparli su un'unica riga
		StringBuilder comandi = new StringBuilder();
		for(int i=0; i< elencoComandi.length; i++) {
			comandi.append(elencoComandi[i]).append(" ");
		}
		this.io.mostraMessaggio(comandi.toString());
	}

	/**
	 * Cerca di andare in una direzione. Se c'e' una stanza ci entra 
	 * e ne stampa il nome, altrimenti stampa un messaggio di errore
	 */
	private void vai(String direzione) {
		if(direzione==null) {
			this.io.mostraMessaggio("Dove vuoi andare ?");
			return;
		}
		
		Stanza prossimaStanza = null;
		
		prossimaStanza = this.partita.getLabirinto().getStanzaCorrente().getStanzaAdiacente(direzione);
		
		if (prossimaStanza == null) {
			this.io.mostraMessaggio("Direzione inesistente");
		} else {
			this.partita.getLabirinto().setStanzaCorrente(prossimaStanza);
			int cfu = this.partita.getGiocatore().getCfu();
			this.partita.getGiocatore().setCfu(cfu - 1);
		}
		
		this.io.mostraMessaggio(this.partita.getLabirinto().getStanzaCorrente().getDescrizione());
	}
	
	private void prendi(String nomeAttrezzo) {
		if (nomeAttrezzo == null) {
			this.io.mostraMessaggio("Cosa vuoi prendere?");
			return;
		}

		Stanza stanzaCorrente = this.partita.getLabirinto().getStanzaCorrente();
		Attrezzo attrezzoDaPrendere = stanzaCorrente.getAttrezzo(nomeAttrezzo);

		if (attrezzoDaPrendere != null) {
			if (this.partita.getGiocatore().borsa.addAttrezzo(attrezzoDaPrendere)) {
				stanzaCorrente.removeAttrezzo(attrezzoDaPrendere);
				this.io.mostraMessaggio("Hai preso: " + nomeAttrezzo);
			} else {
				this.io.mostraMessaggio("La borsa è piena o l'attrezzo è troppo pesante!");
			}
		} else {
			this.io.mostraMessaggio("L'attrezzo '" + nomeAttrezzo + "' non è presente in questa stanza.");
		}
	}

	/**
	 * Comando "Posa".
	 * Rimuove un attrezzo dalla borsa del giocatore e lo posa nella stanza.
	 */
	private void posa(String nomeAttrezzo) {
		if (nomeAttrezzo == null) {
			this.io.mostraMessaggio("Cosa vuoi posare?");
			return;
		}

		Attrezzo attrezzoDaPosare = this.partita.getGiocatore().borsa.removeAttrezzo(nomeAttrezzo);

		if (attrezzoDaPosare != null) {
			Stanza stanzaCorrente = this.partita.getLabirinto().getStanzaCorrente();
			if (stanzaCorrente.addAttrezzo(attrezzoDaPosare)) {
				this.io.mostraMessaggio("Hai posato: " + nomeAttrezzo);
			} else {
				this.io.mostraMessaggio("Non c'è più spazio in questa stanza per posare oggetti!");
				this.partita.getGiocatore().borsa.addAttrezzo(attrezzoDaPosare); 
			}
		} else {
			this.io.mostraMessaggio("L'attrezzo '" + nomeAttrezzo + "' non è presente nella tua borsa.");
		}
	}
	
	/**
	 * Comando "Fine".
	 */
	private void fine() {
		this.io.mostraMessaggio("Grazie di aver giocato!"); 
	}

	public static void main(String[] argc) {
		// Creiamo UNA SOLA istanza di IOconsole qui nel main
		IOConsole console = new IOConsole();
		
		// La passiamo al costruttore di DiaDia
		DiaDia gioco = new DiaDia(console);
		gioco.gioca();
	}
}