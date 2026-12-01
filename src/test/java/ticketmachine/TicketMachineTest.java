package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant.
	void noTicketWhenNotEnoughMoney() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent insuffisant
		machine.insertMoney(PRICE - 1);
		// THEN On ne peut pas imprimer le ticket
		assertFalse(machine.printTicket(), "Le ticket ne devrait pas être imprimé si le montant est insuffisant");	}


	// S4 : on imprime le ticket si le montant inséré est suffisant
	@Test
	void ticketPrintedWhenEnoughMoney() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent suffisant
		machine.insertMoney(PRICE);
		// THEN On peut imprimer le ticket
		assertTrue(machine.printTicket(), "Le ticket devrait être imprimé si le montant est suffisant");
	}

	// S5 : Quand on imprime un ticket la balance est décrémentée du prix du ticket
	@Test
	void balanceDecreasesWhenTicketPrinted() {
		// GIVEN on a inséré plus que le prix
		machine.insertMoney(PRICE + 20);
		// WHEN on imprime un ticket
		machine.printTicket();
		// THEN la balance est diminuée du prix du ticket
		assertEquals(20, machine.getBalance(), "La balance doit être décrémentée du prix du ticket");
	}

	// S6 : Le montant collecté est mis à jour quand on imprime un ticket (pas
	// avant).
	@Test
	void totalIncreasesWhenTicketPrinted() {
		// GIVEN on a inséré plus que le prix
		machine.insertMoney(PRICE + 30);
		// WHEN on imprime un ticket
		machine.printTicket();
		// THEN le montant collecté est mis à jour
		assertEquals(PRICE, machine.getTotal(), "Le montant collecté doit être mis à jour quand on imprime un ticket");
	}

	// s7 : refund() rend correctement la monnaie
	@Test
	void refundReturnsCorrectAmount() {
		// GIVEN on a inséré de l'argent
		machine.insertMoney(PRICE + 40);
		// WHEN on demande un remboursement
		int refundedAmount = machine.refund();
		// THEN le montant remboursé est correct
		assertEquals(PRICE + 40, refundedAmount,
				"Le montant remboursé doit être égal à la balance avant le remboursement");
	}

	// S8 : refund() remet la balance à zéro
	@Test
	void refundResetsBalance() {
		// GIVEN on a inséré de l'argent
		machine.insertMoney(PRICE + 50);
		// WHEN on demande un remboursement
		machine.refund();
		// THEN la balance est remise à zéro
		assertEquals(0, machine.getBalance(), "La balance doit être remise à zéro après un remboursement");
	}

	// s9 : on ne peut pas insérer un montant négatif
	@Test
	void cannotInsertNegativeAmount() {
		// GIVEN une machine vierge (initialisée dans @BeforeEach)
		// WHEN on tente d'insérer un montant négatif
		// THEN une exception est levée
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10),
				"Onne peut pas insérer un montant négatif");
	}

	// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix
	// est négatif
	@Test
	void cannotCreateMachineWithNegativePrice() {
		// GIVEN un prix négatif
		int negativePrice = -50;
		// WHEN on tente de créer une machine avec ce prix
		// THEN une exception est levée
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(negativePrice),
				"On ne peut pas créer une machine avec un prix négatif");
	}
}
