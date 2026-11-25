package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dnh implements Comparable {
    public static final cnh f = new cnh(null);
    public static final dnh g = new dnh(2, 4, 21);
    public final byte b;
    public final byte c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public dnh(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            this.e = (i << 16) + (i2 << 8) + i3;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + CoreConstants.DOT + i2 + CoreConstants.DOT + i3).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        dnh dnhVar = (dnh) obj;
        dnhVar.getClass();
        return this.e - dnhVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        dnh dnhVar = obj instanceof dnh ? (dnh) obj : null;
        return dnhVar != null && this.e == dnhVar.e;
    }

    public final int hashCode() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((int) this.b);
        sb.append(CoreConstants.DOT);
        sb.append((int) this.c);
        sb.append(CoreConstants.DOT);
        sb.append((int) this.d);
        return sb.toString();
    }
}
