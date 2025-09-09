package pt.isec.pa.chess.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

/**
 * It provides functionality to add, retrieve, and clear logs, as well as
 * notifying listeners of changes to the log list.
 *
 * @author group16
 * @version 1.0.0
 *
 * @see ModelLog
 */

public class ModelLog {
    /***
     * Singleton instance of ModelLog.
     * This ensures that there is only one instance of ModelLog throughout the application.
     */
    private static final ModelLog instance = new ModelLog();

    /**
     * Property name for log changes.
     * This property is used to notify listeners when a new log is added or when logs are cleared.
     */
    public static final String PROP_LOG = "log";

    /**
     * List to store Logs
     */
    private final List<String> logs;
    /**
     * PropertyChangeSupport object to manage property change listeners.
     */
    private final PropertyChangeSupport pcs;

    /**
     * Constructs a new ModelLog instance.
     * Initializes the logs list and the PropertyChangeSupport object.
     */
    private ModelLog() {
        logs = new ArrayList<>();
        pcs = new PropertyChangeSupport(this);
    }

    /**
     * Returns the singleton instance of ModelLog.
     * This method provides access to the single instance of ModelLog.
     *
     * @return The singleton instance of ModelLog
     */
    public static ModelLog getInstance() {
        return instance;
    }

    /**
     * Adds a log message to the logs list.
     *
     * @param log The log message to be added
     */
    public void addLog(String log) {
        logs.add(log);
        pcs.firePropertyChange(PROP_LOG, null, log);
    }

    /**
     * Retrieves the list of logs.
     *
     * @return A list containing all log messages
     */
    public List<String> getLogs() {
        return logs;
    }

    /**
     * Clears all logs from the logs list.
     */
    public void clearLogs() {
        logs.clear();
        pcs.firePropertyChange(PROP_LOG, null, null);
    }

    /**
     * Adds a PropertyChangeListener for a specific property.
     *
     * @param property The property name to listen for changes.
     * @param listener The PropertyChangeListener to be added.
     *
     */
    public void addPropertyChangeListener(String property,PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(property,listener);
    }
}
