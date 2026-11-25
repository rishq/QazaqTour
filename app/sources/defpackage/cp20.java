package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cp20 implements uth {
    public static final cp20 b = new cp20("visible");
    public static final cp20 c = new cp20("none");
    public final String a;

    public cp20(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cp20) {
            return this.a.equals(((cp20) obj).a);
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
        return u.o(new StringBuilder("Visibility(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
