package trailguide;

import trailguide.controller.ItemController;
import trailguide.model.ItemRepository;
import trailguide.model.InMemoryItemRepository;
import trailguide.model.PersistentItemRepository;
import trailguide.view.ItemView;
import javax.swing.SwingUtilities;

/**
* Main.java
* @author Paul Sheridan and Matthew Rodarmel
* The Main puts all of the other programs together to make everything function
**/
public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      ItemRepository repo = new PersistentItemRepository();
      //ItemRepository repo = new InMemoryItemRepository();
      ItemView view = new ItemView();
      new ItemController(repo, view);
      view.setVisible(true);
    });
  }
}
