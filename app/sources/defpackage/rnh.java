package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rnh {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public rnh(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i3 + i2;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rnh)) {
            return false;
        }
        rnh rnhVar = (rnh) obj;
        return this.a == rnhVar.a && this.b == rnhVar.b && this.c == rnhVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return d6e.q(d6e.s(this.a, this.b, "LabelLaydown(index=", ", x=", ", width="), ")", this.c);
    }
}
