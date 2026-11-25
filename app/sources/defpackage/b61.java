package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b61 implements mfq {
    public final int b;

    public b61(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b61) && this.b == ((b61) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return rr4.p(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
