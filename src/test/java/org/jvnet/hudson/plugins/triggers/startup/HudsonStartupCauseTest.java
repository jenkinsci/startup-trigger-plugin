package org.jvnet.hudson.plugins.triggers.startup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hudson.model.Run;
import org.junit.jupiter.api.Test;
import org.jvnet.hudson.test.Issue;
import org.jvnet.hudson.test.JenkinsRule;
import org.jvnet.hudson.test.junit.jupiter.WithJenkins;

@WithJenkins
class HudsonStartupCauseTest {

    @Test
    @Issue("87")
    void doesNotSaveTheNodeInTheBuild(JenkinsRule j) {
        HudsonStartupCause cause = new HudsonStartupCause(j.jenkins);

        String xml = Run.XSTREAM2.toXML(cause);

        // For the built-in node the Node is Jenkins itself, which Jenkins refuses to load from a build.xml
        assertFalse(xml.contains("hudson.model.Hudson"), xml);
        assertEquals("Started due to the start of the node " + j.jenkins.getDisplayName(), cause.getShortDescription());
        assertEquals(
                cause.getShortDescription(), ((HudsonStartupCause) Run.XSTREAM2.fromXML(xml)).getShortDescription());
    }

    @Test
    @Issue("87")
    void loadsCausesSavedWithTheNode(JenkinsRule j) {
        String xml = "<org.jvnet.hudson.plugins.triggers.startup.HudsonStartupCause>\n"
                + "  <node class=\"hudson.model.Hudson\"/>\n"
                + "</org.jvnet.hudson.plugins.triggers.startup.HudsonStartupCause>";

        Object cause = Run.XSTREAM2.fromXML(xml);

        assertInstanceOf(HudsonStartupCause.class, cause);
        assertTrue(((HudsonStartupCause) cause).getShortDescription().startsWith("Started due to the start of"));
    }
}
