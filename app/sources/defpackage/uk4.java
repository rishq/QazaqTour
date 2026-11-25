package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uk4 {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public uk4(ym3 ym3Var) {
        this.a = (byte) 1;
        ym3Var.getClass();
        this.c = ym3Var;
        this.b = 262144L;
    }

    public void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        uk4 uk4Var = (uk4) this.c;
        if (uk4Var != null) {
            uk4Var.a(i - 64);
        }
    }

    public int b(int i) {
        uk4 uk4Var = (uk4) this.c;
        if (uk4Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(((1 << i) - 1) & j);
        }
        if (i < 64) {
            return Long.bitCount(((1 << i) - 1) & this.b);
        }
        return Long.bitCount(this.b) + uk4Var.b(i - 64);
    }

    public void c() {
        if (((uk4) this.c) == null) {
            this.c = new uk4();
        }
    }

    public boolean d(int i) {
        if (i < 64) {
            return ((1 << i) & this.b) != 0;
        }
        c();
        return ((uk4) this.c).d(i - 64);
    }

    public void e(int i, boolean z) {
        if (i >= 64) {
            c();
            ((uk4) this.c).e(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            h(i);
        } else {
            a(i);
        }
        if (z2 || ((uk4) this.c) != null) {
            c();
            ((uk4) this.c).e(0, z2);
        }
    }

    public boolean f(int i) {
        if (i >= 64) {
            c();
            return ((uk4) this.c).f(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        uk4 uk4Var = (uk4) this.c;
        if (uk4Var != null) {
            if (uk4Var.d(0)) {
                h(63);
            }
            ((uk4) this.c).f(0);
        }
        return z;
    }

    public void g() {
        this.b = 0L;
        uk4 uk4Var = (uk4) this.c;
        if (uk4Var != null) {
            uk4Var.g();
        }
    }

    public void h(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            c();
            ((uk4) this.c).h(i - 64);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                if (((uk4) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((uk4) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public uk4() {
        this.a = (byte) 0;
        this.b = 0L;
    }
}
