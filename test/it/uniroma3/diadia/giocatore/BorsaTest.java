package it.uniroma3.diadia.giocatore;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class BorsaTest {
	private Borsa borsa;
	private Attrezzo attrezzoLeggero;
	private Attrezzo attrezzoPesante;

	@Before
	public void setUp() {
		this.borsa = new Borsa(); // peso max 10
		this.attrezzoLeggero = new Attrezzo("piuma", 1);
		this.attrezzoPesante = new Attrezzo("incudine", 11);
	}

	@Test
	public void testAddAttrezzo_PesoConsentito() {
		assertTrue(this.borsa.addAttrezzo(this.attrezzoLeggero));
		assertEquals(1, this.borsa.getPeso());
		assertTrue(this.borsa.hasAttrezzo("piuma"));
	}

	@Test
	public void testAddAttrezzo_TroppoPesante() {
		assertFalse(this.borsa.addAttrezzo(this.attrezzoPesante));
		assertTrue(this.borsa.isEmpty());
	}

	@Test
	public void testRemoveAttrezzo() {
		this.borsa.addAttrezzo(this.attrezzoLeggero);
		Attrezzo rimosso = this.borsa.removeAttrezzo("piuma");
		assertEquals(this.attrezzoLeggero, rimosso);
		assertTrue(this.borsa.isEmpty());
	}
	
	@Test
	public void testGetPeso_ConPiuAttrezzi() {
		this.borsa.addAttrezzo(new Attrezzo("a1", 3));
		this.borsa.addAttrezzo(new Attrezzo("a2", 4));
		assertEquals(7, this.borsa.getPeso());
	}
}
