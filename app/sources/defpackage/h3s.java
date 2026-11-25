package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h3s {
    public final int a;
    public final int b;
    public final int c;

    public h3s(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3s)) {
            return false;
        }
        h3s h3sVar = (h3s) obj;
        return this.a == h3sVar.a && this.b == h3sVar.b && this.c == h3sVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return d6e.q(d6e.s(this.a, this.b, "ResultCounts(pois=", ", parks=", ", trails="), ")", this.c);
    }
}
