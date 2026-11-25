package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b1j extends c1j {
    public static final b1j b = new b1j(true);
    public static final b1j c = new b1j(false);

    public final boolean equals(Object obj) {
        if (obj instanceof b1j) {
            return this.a == ((b1j) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return fbu.n(new StringBuilder("NotLoading(endOfPaginationReached="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
