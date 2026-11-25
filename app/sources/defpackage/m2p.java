package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m2p {
    public String a;
    public ioy b;
    public fqd c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public long h;
    public j39 i;
    public q71 j;
    public boolean k;
    public long l;
    public c4l m;
    public l2p n;
    public huh o;
    public long p;
    public int q;
    public int r;
    public long s;

    public m2p(String str, ioy ioyVar, fqd fqdVar, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = ioyVar;
        this.c = fqdVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        int i4 = mmg.b;
        this.h = mmg.a;
        this.l = 0L;
        if (!(true & true)) {
            img.a("width and height must be >= 0");
        }
        this.p = e96.h(0, 0, 0, 0);
        this.q = -1;
        this.r = -1;
    }

    public static long g(m2p m2pVar, long j, huh huhVar) {
        ioy ioyVar = m2pVar.b;
        c4l c4lVar = m2pVar.m;
        j39 j39Var = m2pVar.i;
        j39Var.getClass();
        c4l c4lVarL = q2j.L(c4lVar, huhVar, ioyVar, j39Var, m2pVar.c);
        m2pVar.m = c4lVarL;
        return c4lVarL.a(m2pVar.g, j);
    }

    public final int a(int i, huh huhVar) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA = e96.a(0, i, 0, Integer.MAX_VALUE);
        if (this.g > 1) {
            jA = g(this, jA, huhVar);
        }
        l2p l2pVarE = e(huhVar);
        long jF = uq50.F(jA, l2pVarE.c(), this.d, this.e);
        boolean z = this.e;
        int i4 = this.d;
        int i5 = this.f;
        int iH = hzg.h(new q71((u71) l2pVarE, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, jF).b());
        int i6 = b96.i(jA);
        if (iH < i6) {
            iH = i6;
        }
        this.q = i;
        this.r = iH;
        return iH;
    }

    public final boolean b(long j, huh huhVar) {
        l2p l2pVar;
        this.s = (this.s << 2) | 3;
        boolean z = true;
        long jG = this.g > 1 ? g(this, j, huhVar) : j;
        q71 q71Var = this.j;
        boolean z2 = false;
        if (q71Var != null && (l2pVar = this.n) != null && !l2pVar.b() && huhVar == this.o && (b96.b(jG, this.p) || (b96.h(jG) == b96.h(this.p) && b96.j(jG) == b96.j(this.p) && b96.g(jG) >= q71Var.b() && !q71Var.d.d))) {
            if (!b96.b(jG, this.p)) {
                q71 q71Var2 = this.j;
                q71Var2.getClass();
                long jD = e96.d(jG, (((long) hzg.h(Math.min(q71Var2.a.j.b(), q71Var2.d()))) << 32) | (((long) hzg.h(q71Var2.b())) & 4294967295L));
                this.l = jD;
                if (this.d == 3 || (((int) (jD >> 32)) >= q71Var2.d() && ((int) (4294967295L & jD)) >= q71Var2.b())) {
                    z = false;
                }
                this.k = z;
                this.p = jG;
            }
            return false;
        }
        l2p l2pVarE = e(huhVar);
        long jF = uq50.F(jG, l2pVarE.c(), this.d, this.e);
        boolean z3 = this.e;
        int i = this.d;
        int i2 = this.f;
        q71 q71Var3 = new q71((u71) l2pVarE, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, jF);
        this.p = jG;
        long jD2 = e96.d(jG, (((long) hzg.h(q71Var3.b())) & 4294967295L) | (((long) hzg.h(q71Var3.d())) << 32));
        this.l = jD2;
        if (this.d != 3 && (((int) (jD2 >> 32)) < q71Var3.d() || ((int) (jD2 & 4294967295L)) < q71Var3.b())) {
            z2 = true;
        }
        this.k = z2;
        this.j = q71Var3;
        return true;
    }

    public final void c() {
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = e96.h(0, 0, 0, 0);
        this.l = 0L;
        this.k = false;
    }

    public final void d(j39 j39Var) {
        long jA;
        j39 j39Var2 = this.i;
        if (j39Var != null) {
            int i = mmg.b;
            jA = mmg.a(j39Var.b(), j39Var.u0());
        } else {
            jA = mmg.a;
        }
        if (j39Var2 == null) {
            this.i = j39Var;
            this.h = jA;
        } else if (j39Var == null || this.h != jA) {
            this.i = j39Var;
            this.h = jA;
            this.s = (this.s << 2) | 1;
            c();
        }
    }

    public final l2p e(huh huhVar) {
        l2p u71Var = this.n;
        if (u71Var == null || huhVar != this.o || u71Var.b()) {
            this.o = huhVar;
            String str = this.a;
            ioy ioyVarE = koy.e(this.b, huhVar);
            y9a y9aVar = y9a.b;
            j39 j39Var = this.i;
            j39Var.getClass();
            u71Var = new u71(str, ioyVarE, y9aVar, y9aVar, this.c, j39Var);
        }
        this.n = u71Var;
        return u71Var;
    }

    public final void f(String str, ioy ioyVar, fqd fqdVar, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = ioyVar;
        this.c = fqdVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.s = (this.s << 2) | 2;
        c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) mmg.b(this.h));
        sb.append(", history=");
        return d6e.r(sb, ", constraints=$)", this.s);
    }
}
