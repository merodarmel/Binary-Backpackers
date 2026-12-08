package trailguide.controller;

import java.util.ArrayList;
import java.util.List;
import trailguide.model.Item;
import trailguide.model.ItemRepository;
import trailguide.view.ItemView;

/**
 * Handles the trail form actions and updates the view after repository changes.
 * @author Matthew Rodarmel and Paul Sheridan
 */
public class ItemController {

    private final ItemRepository repository;
    private final ItemView view;

    public ItemController(ItemRepository repository, ItemView view) {
        this.repository = repository;
        this.view = view;

        view.addCreateListener(event -> createTrail());
        view.addUpdateListener(event -> updateTrail());
        view.addDeleteListener(event -> deleteTrail());
        view.addClearListener(event -> clearForm());
        view.addSelectionListener(this::showSelectedTrail);

        loadSampleTrailsIfEmpty();
        refreshTable();
        view.showMessage("Ready. " + repository.findAll().size() + " trails loaded.");
    }

    private void createTrail() {
        Item item = readItem(0);
        if (item == null) {
            return;
        }
        try {
            Item savedItem = repository.save(item);
            refreshTable();
            view.clearForm();
            view.showMessage("Saved " + savedItem.getName() + " as #"
                    + savedItem.getId() + ".");
        } catch (IllegalStateException e) {
            reportFailure(e);
        }
    }

    private void updateTrail() {
        Item selectedTrail = view.getSelectedTrail();
        if (selectedTrail == null) {
            view.showError("Nothing selected. Click a trail in the table first.");
            return;
        }

        Item updatedTrail = readItem(selectedTrail.getId());
        if (updatedTrail == null) {
            return;
        }
        try {
            repository.save(updatedTrail);
            refreshTable();
            view.clearForm();
            view.showMessage("Updated #" + updatedTrail.getId() + " "
                    + updatedTrail.getName() + ".");
        } catch (IllegalStateException e) {
            reportFailure(e);
        }
    }

    private void deleteTrail() {
        Item selectedTrail = view.getSelectedTrail();
        if (selectedTrail == null) {
            view.showError("Nothing selected. Click a trail in the table first.");
            return;
        }

        String question = "Delete #" + selectedTrail.getId() + " "
                + selectedTrail.getName() + "?";
        if (!view.confirm(question)) {
            view.showMessage("Delete cancelled. Nothing was changed.");
            return;
        }
        try {
            repository.deleteById(selectedTrail.getId());
            refreshTable();
            view.clearForm();
            view.showMessage("Deleted " + selectedTrail.getName() + ".");
        } catch (IllegalStateException e) {
            reportFailure(e);
        }
    }

    private void clearForm() {
        view.clearForm();
        view.showMessage("Form cleared. Nothing stored was changed.");
    }

    private void showSelectedTrail() {
        Item selectedTrail = view.getSelectedTrail();
        if (selectedTrail == null) {
            return;
        }

        view.fillForm(selectedTrail);
        view.showMessage("Selected #" + selectedTrail.getId()
                + ". Edit, then Update or Delete.");
    }

    private Item readItem(int id) {
        String lengthText = view.getLengthMilesInput().trim();
        if (lengthText.isEmpty()) {
            view.showError("Length is required.");
            return null;
        }

        float lengthMiles;
        try {
            lengthMiles = Float.parseFloat(lengthText);
        } catch (NumberFormatException exception) {
            view.showError("Length must be a number, for example 3.4.");
            return null;
        }

        if (!Float.isFinite(lengthMiles) || lengthMiles <= 0) {
            view.showError("Length must be greater than zero.");
            return null;
        }

        try {
            return new Item(id, view.getNameInput(), view.getRegionInput(),
                    lengthMiles, view.isDogFriendlyInput());
        } catch (IllegalArgumentException exception) {
            view.showError(exception.getMessage());
            return null;
        }
    }

    private void reportFailure(IllegalStateExecption e) {
        view.showError(e.getMessage() + " Nothing was changed.");
        System.err.println("Storage problem: " + e.getMessage() + " Cause: " + e.getCause());
    }
    
    private void refreshTable() {
        view.showItems(repository.findAll());
    }

    private void loadSampleTrailsIfEmpty() {
        if (!repository.findAll().isEmpty()) {
            return;
        }

        for (Item item : sampleTrails()) {
            repository.save(item);
        }
    }

    private List<Item> sampleTrails() {
        List<Item> trails = new ArrayList<>();
        trails.add(new Item("Mist Trail", "Yosemite National Park", 3.0f, false));
        trails.add(new Item("Lands End Trail", "San Francisco", 3.4f, true));
        trails.add(new Item("Dipsea Trail", "Mill Valley", 7.4f, true));
        trails.add(new Item("Runyon Canyon Loop", "Los Angeles", 3.0f, true));
        trails.add(new Item("Guy Fleming Trail", "Torrey Pines", 0.7f, false));
        trails.add(new Item("McWay Waterfall Trail", "Big Sur", 0.6f, false));
        trails.add(new Item("Rubicon Trail", "Lake Tahoe", 4.0f, true));
        trails.add(new Item("Griffith Observatory Loop", "Los Angeles", 2.5f, true));
        trails.add(new Item("Muir Woods Main Trail", "Mill Valley", 2.0f, false));
        trails.add(new Item("Cabrillo Tidepool Trail", "San Diego", 1.0f, false));
        return trails;
    }
}

try {
    loadSampleItemsIfEmpty();
    refreshTable();
    view.showMessage("Ready. " + repository.findAll().size() + " items loaded.");
} catch (IllegalStateException e) {
    reportFailure(e);
    view.showErrorDialog(e.getMessage()
                        + "\nThe windowwill open, but nothing can be saved until"
                        + "\nthe database can be reached.");
}

