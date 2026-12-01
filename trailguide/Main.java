package trailguide;

import trailguide.controller.ItemController;
import trailguide.model.ItemRepository;
import trailguide.model.InMemoryItemRepository;
import trailguide.view.ItemView;
import javax.swing.SwingUtilities;

public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      ItemRepository repo = new InMemoryItemRepository();
      ItemView view = new ItemView();
      new ItemController(repo, view);
      view.setVisible(true);
    });
  }
}
