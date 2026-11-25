package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class agw implements c7c {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public e7c f;
    public jbz g;

    public agw(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            ea20.q();
            return 0;
        }
        jbz jbzVar = this.g;
        jbzVar.getClass();
        int iC = jbzVar.c(d7cVar, 1024, true);
        if (iC != -1) {
            this.d += iC;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        int i = this.b;
        int i2 = this.a;
        ln1.F((i2 == -1 || i == -1) ? false : true);
        lop lopVar = new lop(i);
        ((ym8) d7cVar).g(lopVar.a, 0, i, false);
        return lopVar.G() == i2;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.f = e7cVar;
        jbz jbzVarI = e7cVar.I(1024, 4);
        this.g = jbzVarI;
        nud nudVar = new nud();
        String str = this.c;
        nudVar.n = b4l.n(str);
        nudVar.o = b4l.n(str);
        yjx.s(nudVar, jbzVarI);
        this.f.E();
        this.f.m(new bgw());
        this.e = (byte) 1;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
