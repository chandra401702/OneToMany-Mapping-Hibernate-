package hiberdemo;

import java.util.ArrayList;
import java.util.List;

import entity.Accounts;
import entity.Bank;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class BankAndAccounts {
	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		// Saving the Bank and Accounts Data

		List<Accounts> accounts = new ArrayList<Accounts>();

		Accounts ac1 = new Accounts();
		ac1.setAcid(401);
		ac1.setAcname("Chandra");
		ac1.setBalance(14500);

		Accounts ac2 = new Accounts();
		ac2.setAcid(402);
		ac2.setAcname("Sekhar");
		ac2.setBalance(91500);

		Accounts ac3 = new Accounts();
		ac3.setAcid(403);
		ac3.setAcname("Jayanth Kumar");
		ac3.setBalance(41500);

		accounts.add(ac1);
		accounts.add(ac2);
		accounts.add(ac3);

		Bank b1 = new Bank();
		b1.setId(4);
		b1.setName("Punjab National Bank");

		b1.setAccounts(accounts);

		et.begin();
		em.persist(b1);
		em.persist(ac1);
		em.persist(ac2);
		et.commit();

		// Fetching only accounts

		Accounts accc1 = em.find(Accounts.class, 302);
		if (accounts != null) {
			System.out.println(accc1.getAcname() + " has balance amount is " + accc1.getBalance());
		}

		// Fetching Bank and Accounts

		Bank bank1 = em.find(Bank.class, 2);
		List<Accounts> account = b1.getAccounts();
		if (bank1 != null && account != null) {
			System.out.println(b1.getName());
			for (Accounts ac : account) {
				System.out.println(ac.getAcname() + " has account in " + bank1.getName() + " bank and balance is :  "
						+ ac.getBalance());
			}
		}

		// Updating Only bank

		et.begin();
		Bank bank = em.find(Bank.class, 3);
		if (bank != null) {
			bank.setName("State Bank Of India");
			em.merge(bank);
			et.commit();
		} else {
			System.out.println("Id InValid !!!");
		}

		// Updating accounts(Individual account)

		et.begin();
		Bank bank2 = em.find(Bank.class, 1);
		Accounts AccountToUpdate = null;
		Accounts acc2 = em.find(Accounts.class, 101);
		if (bank2 != null) {
			List<Accounts> accounts1 = bank2.getAccounts();
			for (Accounts accounts2 : accounts1) {
				if (accounts2.getAcid() == 101) {
					AccountToUpdate = accounts2;
					break;
				}
			}

			AccountToUpdate.setBalance(199986);
			AccountToUpdate.setAcname("Chandra");
			em.merge(AccountToUpdate);
			em.merge(bank2);
			et.commit();
		}

		// Updating accounts(All accounts)

		et.begin();
		Bank b2 = em.find(Bank.class, 2);
		if (b2 != null) {
			List<Accounts> acc1 = bank.getAccounts();
			for (Accounts accounts1 : acc1) {
				accounts1.setBalance(accounts1.getBalance() + 100);
			}
			em.merge(b2);
			et.commit();
		}

		// Deleting if cascade is ALL type
				
		et.begin();
		Bank b3 = em.find(Bank.class, 3);
		if (b3 != null) {
			em.remove(b3);
			et.commit();
		} else {
			System.out.println("Id InValid !!!");
		}
		

		// Deleting account record
		
		et.begin();
		Bank b4 = em.find(Bank.class, 1);
		Accounts accounts1 = em.find(Accounts.class, 102);
		if(b4!=null && accounts1!=null) {
			b4.getAccounts().remove(accounts1);
			em.remove(accounts1);
			em.merge(b4);
			et.commit();
		}
		else {
			System.out.println("Id InValid !!!");
		}
		
	}
}
