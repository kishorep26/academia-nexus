package com.nttdatacasestudy.daoimpl;

import com.nttdatacasestudy.connection.DbConnection;
import com.nttdatacasestudy.dao.AdminDAO;
import com.nttdatacasestudy.dto.Admin;
import com.nttdatacasestudy.exceptions.DAOException;
import com.nttdatacasestudy.security.CredentialStore;
import com.nttdatacasestudy.security.CredentialStore.Account;
import java.sql.Connection;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * AdminDAOImpl class for AdminDAO interface.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

public class AdminDAOImpl implements AdminDAO {
  private static final Logger LOGGER = LoggerFactory.getLogger(AdminDAOImpl.class);

  @Override
  public boolean validateAdminForLogin(Admin admin) throws DAOException {
    LOGGER.trace("Executing validateAdminForLogin");
    if (admin.getAdminID() == null || admin.getAdminPassword() == null) {
      return false;
    }
    try (Connection con = DbConnection.getDatabaseConnection()) {
      boolean valid = CredentialStore.verify(con, Account.ADMIN, admin.getAdminID(), admin.getAdminPassword());
      LOGGER.info(valid ? "admin credentials verified" : "Invalid admin credentials");
      return valid;
    } catch (SQLException e) {
      LOGGER.error(e.getMessage());
      return false;
    }
  }

}
