package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f81 implements qsq {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public f81(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f81.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((f81) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return rr4.p(new StringBuilder("AndroidPointerIcon(type="), this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
