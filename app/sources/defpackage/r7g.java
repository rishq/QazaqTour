package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r7g implements uth {
    public static final r7g b = new r7g("center");
    public static final r7g c = new r7g("left");
    public static final r7g d = new r7g("right");
    public static final r7g e = new r7g("top");
    public static final r7g f = new r7g("bottom");
    public static final r7g g = new r7g("top-left");
    public static final r7g h = new r7g("top-right");
    public static final r7g i = new r7g("bottom-left");
    public static final r7g j = new r7g("bottom-right");
    public final String a;

    public r7g(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r7g) {
            return this.a.equals(((r7g) obj).a);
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
        return u.o(new StringBuilder("IconAnchor(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
