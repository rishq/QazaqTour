package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class why implements uth {
    public static final why b = new why("center");
    public static final why c = new why("left");
    public static final why d = new why("right");
    public static final why e = new why("top");
    public static final why f = new why("bottom");
    public static final why g = new why("top-left");
    public static final why h = new why("top-right");
    public static final why i = new why("bottom-left");
    public static final why j = new why("bottom-right");
    public final String a;

    public why(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof why) {
            return this.a.equals(((why) obj).a);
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
        return u.o(new StringBuilder("TextAnchor(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
