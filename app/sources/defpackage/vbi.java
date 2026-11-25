package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vbi implements uth {
    public static final vbi b = new vbi("round");
    public static final vbi c = new vbi("miter");
    public final String a;

    public vbi(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vbi) {
            return this.a.equals(((vbi) obj).a);
        }
        return false;
    }

    @Override // defpackage.uth
    public final String getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return u.o(new StringBuilder("LineJoin(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
