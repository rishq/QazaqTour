package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lte30;", "Lw7l;", "Lue30;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class te30 extends w7l {
    public final float c;

    public te30(float f) {
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof te30) && Float.compare(this.c, ((te30) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        ue30 ue30Var = new ue30();
        ue30Var.p = this.c;
        return ue30Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("zIndex");
        logVar.b().c(Float.valueOf(this.c), "zIndex");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((ue30) n7lVar).p = this.c;
    }

    public final String toString() {
        return cy3.m(new StringBuilder("ZIndexElement(zIndex="), this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
