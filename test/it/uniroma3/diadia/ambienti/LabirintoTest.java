package it.uniroma3.diadia.ambienti;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class LabirintoTest {
	private Labirinto labirinto;

	@Before
	public void setUp() {
		this.labirinto = new Labirinto();
	}

	@Test
	public void testStanzaCorrenteIniziale() {
		assertNotNull(this.labirinto.getStanzaCorrente());
		assertEquals("Atrio", this.labirinto.getStanzaCorrente().getNome());
	}

	@Test
	public void testStanzaVincenteIniziale() {
		assertNotNull(this.labirinto.getStanzaVincente());
		assertEquals("Biblioteca", this.labirinto.getStanzaVincente().getNome());
	}

	@Test
	public void testSetStanzaCorrente() {
		Stanza nuovaStanza = new Stanza("Nuova Stanza");
		this.labirinto.setStanzaCorrente(nuovaStanza);
		assertEquals(nuovaStanza, this.labirinto.getStanzaCorrente());
	}
}