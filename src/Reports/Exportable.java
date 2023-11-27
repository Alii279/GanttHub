package Reports;

/**
 * Implement Exportable when generating anything that can exist as standalone file i.e. pdf, png, etc
 */
public interface Exportable {
    public void exportToFile(String filename);
}
