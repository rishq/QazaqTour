package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s9i implements uth {
    public static final s9i b = new s9i("butt");
    public static final s9i c = new s9i("round");
    public static final s9i d = new s9i("square");
    public final String a;

    public s9i(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s9i) {
            return this.a.equals(((s9i) obj).a);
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
        return u.o(new StringBuilder("LineCap(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
