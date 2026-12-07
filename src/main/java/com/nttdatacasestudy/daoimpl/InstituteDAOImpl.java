package com.nttdatacasestudy.daoimpl;

import com.nttdatacasestudy.connection.DbConnection;
import com.nttdatacasestudy.dao.InstituteDAO;
import com.nttdatacasestudy.dto.Institute;
import com.nttdatacasestudy.exceptions.DAOException;
import com.nttdatacasestudy.security.CredentialStore;
import com.nttdatacasestudy.security.CredentialStore.Account;
import com.nttdatacasestudy.security.PasswordHasher;
import com.nttdatacasestudy.mapper.InstituteRecordMapperImpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * InstituteDAOImpl class for InstituteDAO interface.
 *
 * @author TrainingInstitute
 * @since 2021-10-08
 * @version 1.2
 */

public class InstituteDAOImpl implements InstituteDAO {
  private static final Logger LOGGER = LoggerFactory.getLogger(InstituteDAO.class);

  @Override
  public boolean addNewInstitution(Institute institute) throws DAOException {
    LOGGER.trace("Executing addNewInstitution");
    boolean b = false;

    try (Connection con = DbConnection.getDatabaseConnection()) {

      PreparedStatement pst = con.prepareStatement("insert into institute values(?,?,?,?,?,?)");

      pst.setInt(1, institute.getInstituteID());
      pst.setString(2, institute.getInstituteName());
      pst.setString(3, PasswordHasher.hash(institute.getInstitutePassword()));
      pst.setString(4, institute.getAffiliationDate());
      pst.setString(5, institute.getAddress());
      pst.setInt(6, institute.getSeats());

      int count = pst.executeUpdate();

      if (count > 0) {

        LOGGER.info("New Institution added successfully");
        b = true;
      }
    } catch (SQLIntegrityConstraintViolationException e) {
      LOGGER.error("Presense Of Duplicate Entry!");
      System.out.println("Duplicate Entry. Institute Already Exsists!");
    } catch (SQLException e) {
      LOGGER.error(e.getMessage());
      System.out.println("ERROR! Check Logs");
    }
    return b;
  }

  @Override
  public boolean validateInstituteForLogin(Institute institute) throws DAOException {
    LOGGER.trace("Executing validateInstituteForLogin");
    if (institute.getInstituteID() == -1 || institute.getInstitutePassword() == null) {
      return false;
    }
    try (Connection con = DbConnection.getDatabaseConnection()) {
      boolean valid = CredentialStore.verify(con, Account.INSTITUTE, institute.getInstituteID(), institute.getInstitutePassword());
      LOGGER.info(valid ? "institute credentials verified" : "Invalid institute credentials");
      return valid;
    } catch (SQLException e) {
      LOGGER.error(e.getMessage());
      return false;
    }
  }

  @Override
  public List<Institute> viewAllInstitutesUsingMapperClass() throws DAOException {
    LOGGER.trace("Executing viewAllInstitutesUsingMapperClass");
    List<Institute> lstInstitute = new ArrayList<>();
    try (Connection con = DbConnection.getDatabaseConnection()) {
      PreparedStatement pst = con.prepareStatement("select * from institute");
      ResultSet rs = pst.executeQuery();
      InstituteRecordMapperImpl mapper = new InstituteRecordMapperImpl();
      if (rs.next()) {
        LOGGER.info("Displaying Institute Details");
        do {
          Institute institute = mapper.mapInstituteRecord(rs);
          lstInstitute.add(institute);
        } while (rs.next());
      } else {
        LOGGER.info("No Records in institution table");
      }
    } catch (SQLException e) {
      LOGGER.error(e.getMessage());
      System.out.println("ERROR! Check Logs");
    }
    return lstInstitute;
  }

  @Override
  public boolean deleteInstitute(int instituteID) throws DAOException {
    LOGGER.trace("Excuting deleteInstitute");
    boolean b = false;
    try (Connection con = DbConnection.getDatabaseConnection()) {

      PreparedStatement pst = con.prepareStatement("delete from institute where instituteID = ?");

      pst.setInt(1, instituteID);

      int count = pst.executeUpdate();

      if (count > 0) {
        LOGGER.info("Institute is deleted");
        b = true;
      } else {
        LOGGER.warn("Institute not deleted or not found");
      }

    } catch (SQLException e) {
      LOGGER.error(e.getMessage());
      System.out.println("ERROR! Check Logs");
    }
    return b;
  }

  @Override
  public boolean updateInstituteRecord(Institute institute) throws DAOException {
    LOGGER.trace("Executing updateInstituteRecord");
    boolean b = false;
    try (Connection con = DbConnection.getDatabaseConnection()) {
      PreparedStatement pst = con.prepareStatement(
          "update institute set instituteName = ?, address = ?, seats = ? where instituteID = ?");

      pst.setString(1, institute.getInstituteName());
      pst.setString(2, institute.getAddress());
      pst.setInt(3, institute.getSeats());
      pst.setInt(4, institute.getInstituteID());
      int count = pst.executeUpdate();
      String password = institute.getInstitutePassword();
      if (count > 0 && password != null && !password.isBlank()) {
        CredentialStore.updatePassword(con, Account.INSTITUTE, institute.getInstituteID(), password);
      }

      if (count > 0) {
        LOGGER.info("Institution Details Updated");
        b = true;
      } else {
        LOGGER.warn("Failed to Update Institution");
      }
    } catch (SQLException e) {
      LOGGER.error(e.getMessage());
      System.out.println("ERROR! Check Logs");
    }
    return b;
  }

  @Override
  public List<Institute> viewInstituteProfile(int instituteid) throws DAOException {
    List<Institute> lstInstitute = new ArrayList<>();
    try (Connection con = DbConnection.getDatabaseConnection()) {
      PreparedStatement pst = con.prepareStatement("select * from institute where instituteid = ?");
      pst.setInt(1, instituteid);
      ResultSet rs = pst.executeQuery();
      InstituteRecordMapperImpl mapper = new InstituteRecordMapperImpl();
      if (rs.next()) {
        LOGGER.info("Displaying Institute Details");
        do {
          Institute institute = mapper.mapInstituteRecord(rs);
          lstInstitute.add(institute);
        } while (rs.next());
      } else {
        LOGGER.info("No Records in institution table");
      }
    } catch (SQLException e) {
      LOGGER.error(e.getMessage());
      System.out.println("ERROR! Check Logs");
    }
    return lstInstitute;
  }

}
