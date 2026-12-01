package trailguide.view;

import trailguide.model.Item;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
* ItemTableModel.java
* @author Paul Sheridan and Matthew Rodarmel
* This program creates the table that will be utilized within Main.java
**/
public class ItemTableModel extends AbstractTableModel {
  private static final String[] COLUMNS = {"ID", "Name", "Region", "Length in Miles", "Dog Friendly?"};

  private List<Item> trails = new ArrayList<>();

  public void setTrails(List<Item> newTrails) {
    trails = new ArrayList<>(newTrails);
    fireTableDataChanged();
  }
  public Item getTrailAt(int row) {
    if (row < 0 || row >= trails.size()) {
      return null;
    }
    return trails.get(row);
  }
  @Override
  public int getRowCount() {
    return trails.size();
  }
  @Override
  public int getColumnCount() {
    return COLUMNS.length;
  }
  @Override
  public String getColumnName(int column) {
    return COLUMNS[column];
  }
  @Override
  public Class<?> getColumnClass(int column) {
    if(column == 0) {
      return Integer.class;
  } else if (column == 4) {
      return Boolean.class;
    }
    return String.class;
  }
  @Override
  public Object getValueAt(int row, int column) {
    Item t = trails.get(row);
    switch (column) {
      case 0: return t.getId();
      case 1: return t.getName();
      case 2: return t.getRegion();
      case 3: return String.format("%.2f", t.getLengthMiles());
      case 4: return t.isDogFriendly();
      default: return "";
    }
  }
}
