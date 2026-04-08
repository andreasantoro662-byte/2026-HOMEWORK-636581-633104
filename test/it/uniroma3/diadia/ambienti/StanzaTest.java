package it.uniroma3.diadia.ambienti;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaTest {
	private Stanza stanzaVuota;
	private Stanza stanzaConAttrezzo;
	private Attrezzo osso;

	@Before
	public void setUp() {
		this.stanzaVuota = new Stanza("Stanza Vuota");
		this.stanzaConAttrezzo = new Stanza("Stanza con Attrezzo");
		this.osso = new Attrezzo("osso", 1);
		this.stanzaConAttrezzo.addAttrezzo(this.osso);
	}

	@Test
	public void testAddAttrezzo() {
		assertTrue(this.stanzaVuota.addAttrezzo(this.osso));
		assertTrue(this.stanzaVuota.hasAttrezzo("osso"));
	}

	@Test
	public void testRemoveAttrezzo() {
		assertTrue(this.stanzaConAttrezzo.removeAttrezzo(this.osso));
		assertFalse(this.stanzaConAttrezzo.hasAttrezzo("osso"));
	}
	
	@Test
	public void testRemoveAttrezzoInesistente() {
		Attrezzo spada = new Attrezzo("spada", 3);
		assertFalse(this.stanzaVuota.removeAttrezzo(spada));
	}

	@Test
	public void testGetStanzaAdiacente() {
		Stanza adiacente = new Stanza("Adiacente");
		this.stanzaVuota.impostaStanzaAdiacente("nord", adiacente);
		assertEquals(adiacente, this.stanzaVuota.getStanzaAdiacente("nord"));
	}
	
	@Test
	public void testGetStanzaAdiacenteInesistente() {
		assertNull(this.stanzaVuota.getStanzaAdiacente("sud"));
	}
}