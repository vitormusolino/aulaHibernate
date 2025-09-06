package br.com.fiap.repositorio;

import br.com.fiap.modelo.Pessoa;
import org.hibernate.Session;
import org.hibernate.Transaction;

import br.com.fiap.util.HibernateUtil;

public class PessoaRepositorioImpl implements PessoaRepositorio {

    public void criar(Pessoa pessoa) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;
        try {

            transaction = session.beginTransaction();
            session.persist(pessoa);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

}

