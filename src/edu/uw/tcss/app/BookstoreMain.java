/*
 * TCSS 305 Assignment 1 - UW Bookstore
 */

package edu.uw.tcss.app;


import edu.uw.tcss.io.InventoryLoader;
import edu.uw.tcss.model.Item;
import edu.uw.tcss.res.R;
import edu.uw.tcss.view.BookstoreFrame;
import java.awt.EventQueue;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * BookstoreMain provides the main method for a simple shopping cart GUI
 * displayer and calculator.
 *
 * @author Marty Stepp
 * @author Daniel M. Zimmerman (Formatting and Comments)
 * @author Alan Fowler (Numerous changes including use of BigDecimal and file input)
 * @author Charles Bryan (Added multiple file loading options/changed name)
 * @author Charles Bryan (Removed credentialling sytsem)
 * @version Autumn 2026
 */

public final class BookstoreMain {

    /**
     * A Logger object for all your logging needs.
     * You should move away from using System.out.println as your logging/debugging method.
     */
    public static final Logger LOGGER = Logger.getLogger(BookstoreMain.class.getName());

    /** The campus of the user logging in. */
    private static final String CAMPUS = "Tacoma";

    static {
        // Level.ALL - Display ALL logging messages
        // Level.OFF - Display NO logging messages
        LOGGER.setLevel(Level.ALL);
    }

    /**
     * A private constructor, to prevent external instantiation.
     */
    private BookstoreMain() {
        super();
    }

    /**
     * The main() method - displays and runs the bookstore GUI.
     * <p>
     * File I/O can take a long time, so it should stay off the Event Dispatch Thread (EDT),
     * the thread that draws the window and responds to the user. The main() method does not
     * run on the EDT, so it loads the inventory files itself. Swing components should be
     * created on the EDT, so main() passes that step to invokeLater().
     *
     * @param args Command line arguments, ignored by this program.
     */
    public static void main(final String... args) {

        final Map<String, List<Item>> inventories = loadInventories();
        EventQueue.invokeLater(() -> new BookstoreFrame(inventories, CAMPUS));

    } // end main()

    /**
     * Loads the inventory of every campus listed in the configuration file.
     * NOTE: THERE ARE NO ERRORS/BUGS IN THIS METHOD
     *
     * @return a Map from each campus name to the Items sold at that campus
     */
    private static Map<String, List<Item>> loadInventories() {
        final Map<String, List<Item>> inventories = new HashMap<>();
        final List<String> campusNames =
                InventoryLoader.readConfigurationFromFile(R.SystemStrings.IO_FILE_LOCATION
                        + R.SystemStrings.IO_CONFIG_FILE);
        for (final String campusName : campusNames) {
            inventories.put(campusName, InventoryLoader
                    .readItemsFromFile(R.SystemStrings.IO_FILE_LOCATION
                            + campusName.toLowerCase(Locale.ENGLISH)
                            + R.SystemStrings.IO_FILE_EXTENSION));
        }
        return inventories;
    }

} // end class BookstoreMain
