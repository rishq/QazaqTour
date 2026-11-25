package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lqmd;", "Lw7l;", "Lumd;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class qmd extends w7l {
    public final smd c;

    public qmd(smd smdVar) {
        this.c = smdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qmd) && this.c.equals(((qmd) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        umd umdVar = new umd();
        umdVar.p = this.c;
        return umdVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "focusProperties";
        logVar.c.c(this.c, Action.SCOPE_ATTRIBUTE);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((umd) n7lVar).p = this.c;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
