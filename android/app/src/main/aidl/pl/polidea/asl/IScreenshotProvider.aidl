package pl.polidea.asl;

interface IScreenshotProvider {
    boolean isAvailable();
    String takeScreenshot();
}
