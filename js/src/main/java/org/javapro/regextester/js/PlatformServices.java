package org.javapro.regextester.js;

import java.util.HashSet;
import java.util.Set;
import net.java.html.js.JavaScriptBody;

/**
 * Use {@link JavaScriptBody} annotation on methods to directly interact with
 * JavaScript. See
 * http://bits.netbeans.org/html+java/1.3/net/java/html/js/package-summary.html
 * to understand how.
 */
public class PlatformServices {

    /**
     * Opens a new browser at the specified url.
     *
     * @param url the specified url.
     */
    public void openWebBrowser(String url) {
        openWebBrowserImpl(url);
    }

    /**
     * Opens the provided url in an external web browser
     *
     * @param url the URL to be opened
     */
    @JavaScriptBody(
            args = {"url"}, body
            = "    with (new JavaImporter(java.io, java.net)) {\n"
            + "        // more or less regular java code except for static types\n"
            + "        var is = new URL(url).openStream();\n"
            + "        try {\n"
            + "            var reader = new BufferedReader(\n"
            + "                new InputStreamReader(is));\n"
            + "            var buf = '', line = null;\n"
            + "            while ((line = reader.readLine()) != null) {\n"
            + "                buf += line;\n"
            + "            }\n"
            + "        } finally {\n"
            + "            reader.close();\n"
            + "        }\n"
            + "        return buf;\n"
            + "    }\n"
    )
    public static native void openWebBrowserImpl(String url);

    /**
     * Generates 5 possible values from the provided regex
     *
     * @param regexText regular expression string
     */
    public Set<String> nPossibilities(String regexText) {
        Set<String> allPossibilities = new HashSet<>();
        try {
            for (int i = 0; i < 5; i++) {
                allPossibilities.add(RandExp.gen(regexText));
                //RandExp randExp = RandExp.create(regexText);
                //allPossibilities.add(randExp.gen());
            }
        } catch (IllegalArgumentException iae) {
            allPossibilities.add(iae.getMessage());
            return allPossibilities;
        }
        return allPossibilities;
    }

    /** Makes sure {@code confirm} function is defined. Used from unit tests.
     */
    @JavaScriptBody(args = {},
            body = "\n"
                    + "if (typeof confirm === 'undefined') {\n"
                    + "  confirm = function(ignore) {\n"
                    + "    return true;\n"
                    + "  }\n"
                    + "}\n"
    )
    static native void installConfirmPolyfill();


    /**
     * Shows confirmation dialog to the user.
     *
     * @param msg the message
     * @param callback called back when the use accepts (can be null)
     */
//    public void confirmByUser(String msg, Runnable callback) {
//        confirmImpl(msg, callback);
//    }

    /**
     * Shows confirmation dialog to the user.
     *
     * @param msg the message
     * @param callback called back when the use accepts (can be null)
     */
//    @JavaScriptBody(
//            args = {"msg", "callback"},
//            javacall = true,
//            body = "if (confirm(msg)) {\n"
//                    + "  callback.@java.lang.Runnable::run()();\n"
//                    + "}\n"
//    )
//    static native void confirmImpl(String msg, Runnable callback);
}
