package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bjg {
    public final int a;

    public final /* synthetic */ int a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bjg) {
            return this.a == ((bjg) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.k("IndirectPointerEventPrimaryDirectionalMotionAxis(value=", this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
