package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y41 {
    public final byte a;

    public final boolean equals(Object obj) {
        if (obj instanceof y41) {
            return this.a == ((y41) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.k("AndroidContentDataType(androidAutofillType=", this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
