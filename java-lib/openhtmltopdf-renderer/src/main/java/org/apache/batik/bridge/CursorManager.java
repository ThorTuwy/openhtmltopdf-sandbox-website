package org.apache.batik.bridge;

import java.awt.Cursor;
import java.awt.Image;
import java.awt.geom.Point2D;
import java.awt.image.RenderedImage;

import org.apache.batik.css.engine.value.Value;
import org.apache.batik.ext.awt.image.renderable.Filter;
import org.apache.batik.util.ParsedURL;
import org.apache.batik.util.SVGConstants;
import org.w3c.dom.Element;

/**
 * Headless-safe replacement for Batik's CursorManager.
 *
 * <p>Batik's implementation initializes AWT cursors and {@code Toolkit} in its
 * static initializer, which is unsupported under CheerpJ. Static SVG rendering
 * does not use cursors, so these stubs avoid touching AWT's toolkit entirely.</p>
 */
public class CursorManager implements SVGConstants, ErrorConstants {
    protected static java.util.Map cursorMap;
    public static final Cursor DEFAULT_CURSOR = null;
    public static final Cursor ANCHOR_CURSOR = null;
    public static final Cursor TEXT_CURSOR = null;
    public static final int DEFAULT_PREFERRED_WIDTH = 32;
    public static final int DEFAULT_PREFERRED_HEIGHT = 32;

    protected BridgeContext ctx;

    public CursorManager(BridgeContext ctx) {
        this.ctx = ctx;
    }

    public static Cursor getPredefinedCursor(String name) {
        return null;
    }

    public Cursor convertCursor(Element e) {
        return null;
    }

    public Cursor convertBuiltInCursor(Element e, String cursor) {
        return null;
    }

    public Cursor convertSVGCursor(Element e, Value v) {
        return null;
    }

    public Cursor convertSVGCursorElement(Element e) {
        return null;
    }

    protected Filter cursorHrefToFilter(Element cursorElement, ParsedURL purl, Point2D p) {
        return null;
    }

    protected Image renderedImageToImage(RenderedImage ri) {
        return null;
    }
}
