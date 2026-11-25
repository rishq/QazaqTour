package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kcj extends mcj {
    public final Exception a;

    public kcj(Exception exc) {
        this.a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kcj) && this.a.equals(((kcj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final Exception l0() {
        return this.a;
    }

    public final String toString() {
        return "Error(error=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
