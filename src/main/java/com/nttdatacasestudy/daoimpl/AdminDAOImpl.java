package com.nttdatacasestudy.daoimpl;

import com.nttdatacasestudy.dao.AdminDAO;
import com.nttdatacasestudy.dto.Admin;
import com.nttdatacasestudy.exceptions.DAOException;
import com.nttdatacasestudy.security.AdminAccess;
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

  private final AdminAccess access;

  public AdminDAOImpl() {
    this(AdminAccess.current());
  }

  public AdminDAOImpl(AdminAccess access) {
    this.access = access;
  }

  @Override
  public boolean validateAdminForLogin(Admin admin) throws DAOException {
    LOGGER.trace("Executing validateAdminForLogin");
    boolean valid = access.verify(admin.getAdminID(), admin.getAdminPassword());
    LOGGER.info(valid ? "admin credentials verified" : "Invalid admin credentials");
    return valid;
  }

}
