package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jrp extends rrp {
    public final float c;

    public jrp(float f) {
        super(3);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jrp) && Float.compare(this.c, ((jrp) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return cy3.m(new StringBuilder("RelativeHorizontalTo(dx="), this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
