package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vel {
    public vf1 a;
    public fqd b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public List g;
    public c4l h;
    public j39 j;
    public ioy k;
    public g7 l;
    public huh m;
    public eny n;
    public long q;
    public long i = mmg.a;
    public int o = -1;
    public int p = -1;

    public vel(vf1 vf1Var, ioy ioyVar, fqd fqdVar, int i, boolean z, int i2, int i3, List list) {
        this.a = vf1Var;
        this.b = fqdVar;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.k = ioyVar;
    }

    public final int a(int i, huh huhVar) {
        int i2 = this.o;
        int i3 = this.p;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jA = e96.a(0, i, 0, Integer.MAX_VALUE);
        if (this.f > 1) {
            c4l c4lVar = this.h;
            ioy ioyVar = this.k;
            j39 j39Var = this.j;
            j39Var.getClass();
            c4l c4lVarL = q2j.L(c4lVar, huhVar, ioyVar, j39Var, this.b);
            this.h = c4lVarL;
            jA = c4lVarL.a(this.f, jA);
        }
        int iH = hzg.h(b(jA, huhVar).e);
        int i4 = b96.i(jA);
        if (iH < i4) {
            iH = i4;
        }
        this.o = i;
        this.p = iH;
        return iH;
    }

    public final tel b(long j, huh huhVar) {
        g7 g7VarE = e(huhVar);
        long jF = uq50.F(j, g7VarE.c(), this.c, this.d);
        boolean z = this.d;
        int i = this.c;
        int i2 = this.e;
        return new tel(g7VarE, jF, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    public final boolean c(long j, huh huhVar) {
        this.q = (this.q << 2) | 3;
        if (this.f > 1) {
            c4l c4lVar = this.h;
            ioy ioyVar = this.k;
            j39 j39Var = this.j;
            j39Var.getClass();
            c4l c4lVarL = q2j.L(c4lVar, huhVar, ioyVar, j39Var, this.b);
            this.h = c4lVarL;
            j = c4lVarL.a(this.f, j);
        }
        eny enyVar = this.n;
        if (enyVar != null) {
            tel telVar = enyVar.b;
            dny dnyVar = enyVar.a;
            if (!telVar.a.b()) {
                huh huhVar2 = dnyVar.h;
                long j2 = dnyVar.j;
                if (huhVar == huhVar2 && (b96.b(j, j2) || (b96.h(j) == b96.h(j2) && b96.j(j) == b96.j(j2) && b96.g(j) >= telVar.e && !telVar.c))) {
                    eny enyVar2 = this.n;
                    enyVar2.getClass();
                    if (b96.b(j, enyVar2.a.j)) {
                        return false;
                    }
                    eny enyVar3 = this.n;
                    enyVar3.getClass();
                    this.n = f(huhVar, j, enyVar3.b);
                    return true;
                }
            }
        }
        this.n = f(huhVar, j, b(j, huhVar));
        return true;
    }

    public final void d(j39 j39Var) {
        long jA;
        j39 j39Var2 = this.j;
        if (j39Var != null) {
            int i = mmg.b;
            jA = mmg.a(j39Var.b(), j39Var.u0());
        } else {
            jA = mmg.a;
        }
        if (j39Var2 == null) {
            this.j = j39Var;
            this.i = jA;
        } else if (j39Var == null || this.i != jA) {
            this.j = j39Var;
            this.i = jA;
            this.q = (this.q << 2) | 1;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
    }

    public final g7 e(huh huhVar) {
        g7 g7Var = this.l;
        if (g7Var == null || huhVar != this.m || g7Var.b()) {
            this.m = huhVar;
            vf1 vf1Var = this.a;
            ioy ioyVarE = koy.e(this.k, huhVar);
            j39 j39Var = this.j;
            j39Var.getClass();
            fqd fqdVar = this.b;
            List list = this.g;
            if (list == null) {
                list = y9a.b;
            }
            g7Var = new g7(vf1Var, ioyVarE, list, j39Var, fqdVar);
        }
        this.l = g7Var;
        return g7Var;
    }

    public final eny f(huh huhVar, long j, tel telVar) {
        float fMin = Math.min(telVar.a.c(), telVar.d);
        vf1 vf1Var = this.a;
        ioy ioyVar = this.k;
        List list = this.g;
        if (list == null) {
            list = y9a.b;
        }
        int i = this.e;
        boolean z = this.d;
        int i2 = this.c;
        j39 j39Var = this.j;
        j39Var.getClass();
        return new eny(new dny(vf1Var, ioyVar, list, i, z, i2, j39Var, huhVar, this.b, j), telVar, e96.d(j, (((long) hzg.h(fMin)) << 32) | (((long) hzg.h(telVar.e)) & 4294967295L)));
    }

    public final void g(vf1 vf1Var, ioy ioyVar, fqd fqdVar, int i, boolean z, int i2, int i3, List list) {
        this.a = vf1Var;
        boolean zC = ioyVar.c(this.k);
        this.k = ioyVar;
        if (!zC) {
            this.q <<= 2;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
        this.b = fqdVar;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.q = (this.q << 2) | 2;
        this.l = null;
        this.n = null;
        this.p = -1;
        this.o = -1;
    }

    public final String toString() {
        dny dnyVar;
        StringBuilder sb = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object b96Var = "null";
        sb.append(this.n != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) mmg.b(this.i));
        sb.append(", history=");
        sb.append(this.q);
        sb.append(", constraints=");
        eny enyVar = this.n;
        if (enyVar != null && (dnyVar = enyVar.a) != null) {
            b96Var = new b96(dnyVar.j);
        }
        return coi.k(sb, b96Var, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
