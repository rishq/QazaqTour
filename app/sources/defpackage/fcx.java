package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fcx {
    public long a;
    public long b;
    public long c;
    public byte d;
    public int e;
    public long f;
    public boolean g;
    public boolean h;
    public final Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public fcx(byte b) {
        switch (b) {
            case 1:
                this.i = new l2o((byte) 1);
                this.m = new m330((byte) 5, false);
                break;
            default:
                this.i = new l2o((byte) 0);
                this.m = new dgn((byte) 20);
                break;
        }
    }

    public void a(long j) {
        this.c = j;
    }

    public long b(lop lopVar) {
        byte[] bArr = lopVar.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            lopVar.N(4);
            lopVar.H();
        }
        int iA = yqk.A(i, lopVar);
        lopVar.M(0);
        return iA;
    }

    public abstract boolean c(lop lopVar, long j, dgn dgnVar);

    public void d(boolean z) {
        if (z) {
            this.m = new dgn((byte) 20);
            this.b = 0L;
            this.d = (byte) 0;
        } else {
            this.d = (byte) 1;
        }
        this.a = -1L;
        this.c = 0L;
    }

    public long e(rd50 rd50Var) {
        byte[] bArr = rd50Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6) {
            rd50Var.k(4);
            rd50Var.D();
        } else if (i == 7) {
            i = 7;
            rd50Var.k(4);
            rd50Var.D();
        }
        int iH0 = t2j.h0(i, rd50Var);
        rd50Var.j(0);
        return iH0;
    }

    public void f(boolean z) {
        byte b;
        if (z) {
            this.m = new m330((byte) 5, false);
            this.b = 0L;
            b = 0;
        } else {
            b = 1;
        }
        this.d = b;
        this.a = -1L;
        this.c = 0L;
    }

    public abstract boolean g(rd50 rd50Var, long j, m330 m330Var);

    public void h(long j) {
        this.c = j;
    }
}
