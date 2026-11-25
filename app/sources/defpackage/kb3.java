package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kb3 {
    public final int a;
    public final Object b;
    public final Object c;
    public Object d;

    public kb3(qr30 qr30Var, rr30 rr30Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.c = rr30Var;
        this.a = i;
        this.b = new pr30(qr30Var, j, j2, j3, j4, j5);
    }

    public static int b(d7c d7cVar, long j, s5d s5dVar) {
        if (j == d7cVar.getPosition()) {
            return 0;
        }
        s5dVar.b = j;
        return 1;
    }

    public static final int f(ds30 ds30Var, long j, s5d s5dVar) {
        if (j == ds30Var.d()) {
            return 0;
        }
        s5dVar.b = j;
        return 1;
    }

    public int a(d7c d7cVar, s5d s5dVar) {
        jb3 jb3Var = (jb3) this.c;
        while (true) {
            gb3 gb3Var = (gb3) this.d;
            gb3Var.getClass();
            long j = gb3Var.f;
            long j2 = gb3Var.g;
            long j3 = gb3Var.h;
            if (j2 - j <= this.a) {
                this.d = null;
                jb3Var.p();
                return b(d7cVar, j, s5dVar);
            }
            long position = j3 - d7cVar.getPosition();
            if (position < 0 || position > 262144) {
                return b(d7cVar, j3, s5dVar);
            }
            d7cVar.H((int) position);
            d7cVar.l();
            ib3 ib3VarB = jb3Var.b(d7cVar, gb3Var.b);
            int i = ib3VarB.a;
            long j4 = ib3VarB.b;
            long j5 = ib3VarB.c;
            if (i == -3) {
                this.d = null;
                jb3Var.p();
                return b(d7cVar, j3, s5dVar);
            }
            if (i == -2) {
                gb3Var.d = j4;
                gb3Var.f = j5;
                gb3Var.h = gb3.a(gb3Var.b, j4, gb3Var.e, j5, gb3Var.g, gb3Var.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        k530.f("Invalid case");
                        return 0;
                    }
                    long position2 = j5 - d7cVar.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        d7cVar.H((int) position2);
                    }
                    this.d = null;
                    jb3Var.p();
                    return b(d7cVar, j5, s5dVar);
                }
                gb3Var.e = j4;
                gb3Var.g = j5;
                gb3Var.h = gb3.a(gb3Var.b, gb3Var.d, j4, gb3Var.f, j5, gb3Var.c);
            }
        }
    }

    public void c(long j) {
        gb3 gb3Var = (gb3) this.d;
        if (gb3Var == null || gb3Var.a != j) {
            fb3 fb3Var = (fb3) this.b;
            this.d = new gb3(j, fb3Var.a.a(j), fb3Var.c, fb3Var.d, fb3Var.e, fb3Var.f, (byte) 0);
        }
    }

    public int d(ds30 ds30Var, s5d s5dVar) {
        rr30 rr30Var = (rr30) this.c;
        while (true) {
            gb3 gb3Var = (gb3) this.d;
            i150.c(gb3Var);
            long j = gb3Var.f;
            long j2 = gb3Var.g;
            long j3 = gb3Var.h;
            if (j2 - j <= this.a) {
                this.d = null;
                rr30Var.g();
                return f(ds30Var, j, s5dVar);
            }
            long jD = j3 - ds30Var.d();
            if (jD < 0 || jD > 262144) {
                return f(ds30Var, j3, s5dVar);
            }
            ds30Var.z((int) jD);
            ds30Var.j();
            ib3 ib3VarD = rr30Var.d(ds30Var, gb3Var.b);
            int i = ib3VarD.a;
            long j4 = ib3VarD.b;
            long j5 = ib3VarD.c;
            if (i == -3) {
                this.d = null;
                rr30Var.g();
                return f(ds30Var, j3, s5dVar);
            }
            if (i == -2) {
                gb3Var.d = j4;
                gb3Var.f = j5;
                gb3Var.h = gb3.b(gb3Var.b, j4, gb3Var.e, j5, gb3Var.g, gb3Var.c);
            } else {
                if (i != -1) {
                    long jD2 = j5 - ds30Var.d();
                    if (jD2 >= 0 && jD2 <= 262144) {
                        ds30Var.z((int) jD2);
                    }
                    this.d = null;
                    rr30Var.g();
                    return f(ds30Var, j5, s5dVar);
                }
                gb3Var.e = j4;
                gb3Var.g = j5;
                gb3Var.h = gb3.b(gb3Var.b, gb3Var.d, j4, gb3Var.f, j5, gb3Var.c);
            }
        }
    }

    public void e(long j) {
        gb3 gb3Var = (gb3) this.d;
        if (gb3Var == null || gb3Var.a != j) {
            pr30 pr30Var = (pr30) this.b;
            this.d = new gb3(j, pr30Var.a.j(j), pr30Var.c, pr30Var.d, pr30Var.e, pr30Var.f, (byte) 1);
        }
    }

    public kb3(hb3 hb3Var, jb3 jb3Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.c = jb3Var;
        this.a = i;
        this.b = new fb3(hb3Var, j, j2, j3, j4, j5);
    }
}
