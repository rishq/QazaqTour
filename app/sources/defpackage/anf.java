package defpackage;

import androidx.media3.common.ParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class anf implements c7c {
    public e7c b;
    public d7c c;
    public edj d;
    public qcl e;
    public int g;
    public long h;
    public int i;
    public final lop a = new lop(16);
    public long j = -1;
    public byte f = 0;

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                lop lopVar = this.a;
                if (i == 0) {
                    if (!d7cVar.o(lopVar.a, 0, 8, true)) {
                        e7c e7cVar = this.b;
                        e7cVar.getClass();
                        e7cVar.E();
                        this.b.m(new yw2(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    lopVar.M(0);
                    this.h = lopVar.B();
                    this.g = lopVar.m();
                }
                if (this.h == 1) {
                    d7cVar.readFully(lopVar.a, 8, 8);
                    this.i += 8;
                    this.h = lopVar.F();
                }
                if (this.g == 1836086884) {
                    long position = d7cVar.getPosition();
                    this.j = position;
                    long j = this.i;
                    nbl nblVar = new nbl(0L, position - j, -9223372036854775807L, position, this.h - j);
                    e7c e7cVar2 = this.b;
                    e7cVar2.getClass();
                    jbz jbzVarI = e7cVar2.I(1024, 4);
                    nud nudVar = new nud();
                    nudVar.n = b4l.n("image/heic");
                    nudVar.l = new f2l(nblVar);
                    yjx.s(nudVar, jbzVarI);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                d7cVar.H((int) (this.h - ((long) this.i)));
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        ea20.q();
                        return 0;
                    }
                    if (this.d == null || d7cVar != this.c) {
                        this.c = d7cVar;
                        this.d = new edj(d7cVar, this.j);
                    }
                    qcl qclVar = this.e;
                    qclVar.getClass();
                    int iA = qclVar.a(this.d, s5dVar);
                    if (iA == 1) {
                        s5dVar.b += this.j;
                    }
                    return iA;
                }
                if (this.e == null) {
                    this.e = new qcl(iox.R0, 8);
                }
                edj edjVar = new edj(d7cVar, this.j);
                this.d = edjVar;
                if (this.e.b(edjVar)) {
                    qcl qclVar2 = this.e;
                    long j2 = this.j;
                    e7c e7cVar3 = this.b;
                    e7cVar3.getClass();
                    qclVar2.f(new edj(j2, e7cVar3));
                    this.f = (byte) 3;
                } else {
                    e7c e7cVar4 = this.b;
                    e7cVar4.getClass();
                    e7cVar4.E();
                    this.b.m(new yw2(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        return keh.p0(d7cVar, true);
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                qcl qclVar = this.e;
                qclVar.getClass();
                qclVar.c(j, j2);
                return;
            }
            return;
        }
        this.f = (byte) 0;
        this.i = 0;
        this.j = -1L;
        if (this.e != null) {
            this.e = null;
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.b = e7cVar;
    }

    @Override // defpackage.c7c
    public final void release() {
        qcl qclVar = this.e;
        if (qclVar != null) {
            qclVar.getClass();
            this.e = null;
        }
    }
}
