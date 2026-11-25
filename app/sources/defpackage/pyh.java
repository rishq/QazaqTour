package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pyh {
    public final int a;
    public final int b;

    public pyh(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (!(i >= 0)) {
            jmg.a("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        jmg.a("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pyh)) {
            return false;
        }
        pyh pyhVar = (pyh) obj;
        return this.a == pyhVar.a && this.b == pyhVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.a);
        sb.append(", end=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
