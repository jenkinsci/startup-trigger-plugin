/*
  The MIT License
  Copyright (c) 2015 Ash Lux, Gregory Boissinot and all contributors
  <p/>
  Permission is hereby granted, free of charge, to any person obtaining a copy
  of this software and associated documentation files (the "Software"), to deal
  in the Software without restriction, including without limitation the rights
  to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
  copies of the Software, and to permit persons to whom the Software is
  furnished to do so, subject to the following conditions:
  <p/>
  The above copyright notice and this permission notice shall be included in
  all copies or substantial portions of the Software.
  <p/>
  THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
  IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
  FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
  AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
  LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
  OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
  THE SOFTWARE.
 */
package org.jvnet.hudson.plugins.triggers.startup;

import hudson.model.Cause;
import hudson.model.Node;

public class HudsonStartupCause extends Cause {

    /**
     * Only the name is kept: the cause is saved in the build, and saving the {@link Node} copied the whole node
     * configuration into it. For the built-in node that is Jenkins itself, which Jenkins refuses to load from a build.
     */
    private final String nodeDisplayName;

    public HudsonStartupCause(Node node) {
        this.nodeDisplayName = node.getDisplayName();
    }

    @Override
    public String getShortDescription() {
        if (nodeDisplayName == null) {
            // saved by an older version, which kept the node itself
            return "Started due to the start of a node";
        }
        return "Started due to the start of the node " + nodeDisplayName;
    }
}
