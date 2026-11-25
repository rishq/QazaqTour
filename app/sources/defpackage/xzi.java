package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xzi {
    public long a;
    public long b;
    public long c;
    public long d;
    public final Object e;
    public Object f;
    public Object g;

    public xzi() {
        jgl jglVar = lug.a;
        this.e = new jgl();
        this.a = -1L;
        this.b = 0L;
        this.c = 0L;
    }

    public void a(asy asyVar, long j, long j2, float[] fArr, long j3) {
        long j4 = asyVar.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            asyVar.g = j3;
            asyVar.a(asyVar.e, asyVar.f, j, j2, fArr);
        }
    }

    public boolean b(long j, long j2, int i, float[] fArr, int i2) {
        boolean z;
        if (mug.b(j2, this.b)) {
            z = false;
        } else {
            this.b = j2;
            z = true;
        }
        if (!mug.b(j, this.c)) {
            this.c = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.d) {
            return z;
        }
        this.d = j3;
        return true;
    }

    public xzi(long j, j98 j98Var, long j2) {
        this.a = j;
        this.e = j98Var;
        this.f = j98Var.a;
        this.b = j2;
        this.g = hqs.h;
    }
}
