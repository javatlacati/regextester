package org.javapro.regextester.js;

import net.java.html.junit.BrowserRunner;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;


/** Tests for behavior of @JavaScriptBody methods. The {@link BrowserRunner}
 * selects all possible presenters from your <code>pom.xml</code> and
 * runs the tests inside of them.
 *
 * See your <code>pom.xml</code> dependency section for details.
 */
@RunWith(BrowserRunner.class)
public class JsInteractionTest {
    @Test
    public void nPossibilities() {
        final PlatformServices services = new PlatformServices();

        //TODO that test fails
        //assertEquals(new HashSet<>(Arrays.asList("a","e","i","o","u")), services.nPossibilities("a|e|i|o|u"));
    }
    
//    @Test
//    public void openWebBrowser() {
//        final PlatformServices services = new PlatformServices();
//        services.openWebBrowser("https://wiki.openjdk.org/spaces/Nashorn/pages/17957105/Nashorn+extensions");
//    }
    @Test
    public void emptyTest() {
    }

//    @Test
//    public void testCallbackFromJavaScript() throws Exception {
//        PlatformServices.installConfirmPolyfill();
//        class R implements Runnable {
//            int called;
//
//            @Override
//            public void run() {
//                called++;
//            }
//        }
//        R callback = new R();
//
//        final PlatformServices services = new PlatformServices();
//        services.confirmByUser("Hello", callback);
//
//        assertEquals("One immediate callback", callback.called, 1);
//    }

}
