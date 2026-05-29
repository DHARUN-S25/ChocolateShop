package controller;

import db.DBConnection;
import model.Chocolate;
import view.ChocolateView;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ChocolateController {

    Connection con;
    ChocolateView view;

    public ChocolateController(ChocolateView view) {

        this.view = view;
        con = DBConnection.getConnection();
    }

    // Add Chocolate
    public void addChocolate() {

        try {

            Chocolate c = view.getChocolateDetails();

            String query =
                    "INSERT INTO chocolates VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, c.getId());
            ps.setString(2, c.getName());
            ps.setDouble(3, c.getPrice());
            ps.setInt(4, c.getQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                view.showMessage(
                        "Chocolate Added Successfully!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // View Chocolates
    public void viewChocolates() {

        try {

            String query = "SELECT * FROM chocolates";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Chocolate c = new Chocolate(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );

                view.displayChocolate(c);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Update Quantity
    public void updateQuantity() {

        try {

            int id = view.getChocolateId();

            int qty = view.getNewQuantity();

            String query =
                    "UPDATE chocolates SET quantity=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, qty);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                view.showMessage(
                        "Quantity Updated Successfully!"
                );

            } else {

                view.showMessage(
                        "Chocolate ID Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Delete Chocolate
    public void deleteChocolate() {

        try {

            int id = view.getChocolateId();

            String query =
                    "DELETE FROM chocolates WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                view.showMessage(
                        "Chocolate Deleted Successfully!"
                );

            } else {

                view.showMessage(
                        "Chocolate ID Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}