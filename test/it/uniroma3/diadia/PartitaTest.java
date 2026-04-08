package it.uniroma3.diadia;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class PartitaTest {
	private Partita partita;

	@Before
	public void setUp() {
		this.partita = new Partita();
	}

	@Test
	public void testVinta_InizioPartita() {
		assertFalse(this.partita.vinta());
	}

	@Test
	public void testVinta_StanzaCorrenteUgualeVincente() {
		// Simulo l'arrivo nella stanza vincente
		this.partita.getLabirinto().setStanzaCorrente(this.partita.getLabirinto().getStanzaVincente());
		assertTrue(this.partita.vinta());
	}

	@Test
	public void testIsFinita_CfuEsauriti() {
		this.partita.getGiocatore().setCfu(0);
		assertTrue(this.partita.isFinita());
	}
	
	@Test
	public void testIsFinita_Vinta() {
		this.partita.getLabirinto().setStanzaCorrente(this.partita.getLabirinto().getStanzaVincente());
		assertTrue(this.partita.isFinita());
	}
}
