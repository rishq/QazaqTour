package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qgc implements ugc {
    public final xi50 a;

    public qgc(xi50 xi50Var) {
        this.a = xi50Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qgc) && this.a == ((qgc) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Supported(resolvedFeatureGroup=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
