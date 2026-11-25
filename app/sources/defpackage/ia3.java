package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ia3 implements yy {
    public final float a;

    public ia3(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, huh huhVar) {
        float f = (i2 - i) / 2.0f;
        huh huhVar2 = huh.Ltr;
        float f2 = this.a;
        if (huhVar != huhVar2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ia3) && Float.compare(this.a, ((ia3) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return cy3.m(new StringBuilder("Horizontal(bias="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
