package ch.qos.logback.core.joran.action;

import ch.qos.logback.core.joran.spi.ElementSelector;
import ch.qos.logback.core.joran.spi.InterpretationContext;
import ch.qos.logback.core.util.OptionHelper;
import defpackage.u;
import org.xml.sax.Attributes;

/* JADX INFO: loaded from: classes2.dex */
public class NewRuleAction extends Action {
    boolean inError = false;

    @Override // ch.qos.logback.core.joran.action.Action
    public void begin(InterpretationContext interpretationContext, String str, Attributes attributes) {
        this.inError = false;
        String value = attributes.getValue("pattern");
        String value2 = attributes.getValue("actionClass");
        if (OptionHelper.isEmpty(value)) {
            this.inError = true;
            addError("No 'pattern' attribute in <newRule>");
            return;
        }
        if (OptionHelper.isEmpty(value2)) {
            this.inError = true;
            addError("No 'actionClass' attribute in <newRule>");
            return;
        }
        try {
            addInfo("About to add new Joran parsing rule [" + value + "," + value2 + "].");
            interpretationContext.getJoranInterpreter().getRuleStore().addRule(new ElementSelector(value), value2);
        } catch (Exception unused) {
            this.inError = true;
            addError(u.k("Could not add new Joran parsing rule [", value, ",", value2, "]"));
        }
    }

    public void finish(InterpretationContext interpretationContext) {
    }

    @Override // ch.qos.logback.core.joran.action.Action
    public void end(InterpretationContext interpretationContext, String str) {
    }
}
