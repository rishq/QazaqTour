package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tn2 {
    public final int a;

    public /* synthetic */ tn2(int i) {
        this.a = i;
    }

    public static final /* synthetic */ tn2 a(int i) {
        return new tn2(i);
    }

    public final /* synthetic */ int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tn2) {
            return this.a == ((tn2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.k("AutoClearFocusBehavior(value=", this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
