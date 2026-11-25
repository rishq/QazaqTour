package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class reg {
    public static int j;
    public static final c56 k = new c56(11);
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final pd20 e;
    public final long f;
    public final int g;
    public final boolean h;
    public final int i;

    public reg(float f, float f2, float f3, float f4, pd20 pd20Var, long j2, int i, boolean z) {
        int i2;
        synchronized (k) {
            i2 = j;
            j = i2 + 1;
        }
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = pd20Var;
        this.f = j2;
        this.g = i;
        this.h = z;
        this.i = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof reg)) {
            return false;
        }
        reg regVar = (reg) obj;
        if (!fp9.b(this.a, regVar.a) || !fp9.b(this.b, regVar.b) || this.c != regVar.c || this.d != regVar.d || !this.e.equals(regVar.e)) {
            return false;
        }
        long j2 = regVar.f;
        int i = vz4.k;
        return l610.a(this.f, j2) && this.g == regVar.g && this.h == regVar.h;
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + h18.b(h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31)) * 31;
        int i = vz4.k;
        k610 k610Var = l610.c;
        return Boolean.hashCode(this.h) + d6e.a(this.g, u.b(iHashCode, 31, this.f), 31);
    }
}
