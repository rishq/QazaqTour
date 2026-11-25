package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ark {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public ark(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final ark a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new ark(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(ark arkVar) {
        if (arkVar == null) {
            return false;
        }
        if (this == arkVar) {
            return true;
        }
        return this.a.equals(arkVar.a) && this.b == arkVar.b && this.c == arkVar.c && this.d == arkVar.d;
    }

    public final boolean c() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ark)) {
            return false;
        }
        ark arkVar = (ark) obj;
        return b(arkVar) && this.e == arkVar.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public ark(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public ark(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public ark(Object obj) {
        this(obj, -1L);
    }
}
