package backend;

import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AdminTableUtil {

    public static DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData meta = rs.getMetaData();
        int colCount = meta.getColumnCount();

        String[] columns = new String[colCount];
        for (int i = 1; i <= colCount; i++) {
            columns[i - 1] = meta.getColumnName(i);
        }

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        while (rs.next()) {
            Object[] row = new Object[colCount];
            for (int i = 1; i <= colCount; i++) {
                row[i - 1] = rs.getObject(i);
            }
            model.addRow(row);
        }
        return model;
    }
}
