package defpackage;

import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y1t {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public Object e;
    public Object f;

    public /* synthetic */ y1t(int i, Object obj, Object obj2) {
        this.e = obj;
        this.c = i;
        this.f = obj2;
        this.d = 0;
        this.a = false;
        this.b = false;
    }

    public static void b(f63 f63Var) {
        byte b = f63Var.i;
        if (b == 2) {
            ln1.F(b == 2);
            f63Var.i = (byte) 1;
            f63Var.v();
        }
    }

    public static boolean k(f63 f63Var) {
        return f63Var.i != 0;
    }

    public static void o(f63 f63Var, long j) {
        f63Var.o = true;
        if (f63Var instanceof xny) {
            xny xnyVar = (xny) f63Var;
            ln1.F(xnyVar.o);
            xnyVar.M = j;
        }
    }

    public static boolean y(gm60 gm60Var) {
        return gm60Var.i != 0;
    }

    public static final void z(gm60 gm60Var) {
        byte b = gm60Var.i;
        if (b == 2) {
            i150.f(b == 2);
            gm60Var.i = (byte) 1;
            gm60Var.f();
        }
    }

    public int A() {
        gm60 gm60Var = (gm60) this.f;
        boolean zY = y((gm60) this.e);
        int i = 0;
        if (gm60Var != null && gm60Var.i != 0) {
            i = 1;
        }
        return (zY ? 1 : 0) + i;
    }

    public void B() {
        gm60 gm60Var = (gm60) this.e;
        i150.f(gm60Var.i == 0);
        gm60Var.c();
        this.a = false;
        gm60 gm60Var2 = (gm60) this.f;
        if (gm60Var2 != null) {
            i150.f(gm60Var2.i == 0);
            gm60Var2.c();
            this.b = false;
        }
    }

    public void C() {
        if (!y((gm60) this.e)) {
            w(true);
        }
        gm60 gm60Var = (gm60) this.f;
        if (gm60Var == null || gm60Var.i != 0) {
            return;
        }
        w(false);
    }

    public void D(Object obj) {
        gm60 gm60Var = (gm60) this.e;
        if (gm60Var.c != 2) {
            return;
        }
        int i = this.d;
        if (i != 4 && i != 1) {
            gm60Var.a(1, obj);
            return;
        }
        gm60 gm60Var2 = (gm60) this.f;
        gm60Var2.getClass();
        gm60Var2.a(1, obj);
    }

    public void E() {
        byte b;
        gm60 gm60Var = (gm60) this.e;
        byte b2 = gm60Var.i;
        if (b2 == 1 && this.d != 4) {
            i150.f(b2 == 1);
            gm60Var.i = (byte) 2;
            gm60Var.e();
            return;
        }
        gm60 gm60Var2 = (gm60) this.f;
        if (gm60Var2 == null || (b = gm60Var2.i) != 1 || this.d == 3) {
            return;
        }
        i150.f(b == 1);
        gm60Var2.i = (byte) 2;
        gm60Var2.e();
    }

    public void a(f63 f63Var, jx2 jx2Var) {
        ln1.F(((f63) this.e) == f63Var || ((f63) this.f) == f63Var);
        if (k(f63Var)) {
            if (f63Var == ((f63) jx2Var.f)) {
                jx2Var.g = null;
                jx2Var.f = null;
                jx2Var.c = true;
            }
            b(f63Var);
            ln1.F(f63Var.i == 1);
            f63Var.d.c();
            f63Var.i = (byte) 0;
            f63Var.j = null;
            f63Var.k = null;
            f63Var.o = false;
            f63Var.p();
            f63Var.r = null;
            f63Var.s = -9223372036854775807L;
        }
    }

    public int c() {
        boolean zK = k((f63) this.e);
        f63 f63Var = (f63) this.f;
        return (zK ? 1 : 0) + ((f63Var == null || !k(f63Var)) ? 0 : 1);
    }

    public f63 d(vqk vqkVar) {
        rgu rguVar;
        if (vqkVar == null || (rguVar = vqkVar.c[this.c]) == null) {
            return null;
        }
        f63 f63Var = (f63) this.e;
        if (f63Var.j == rguVar) {
            return f63Var;
        }
        f63 f63Var2 = (f63) this.f;
        if (f63Var2 == null || f63Var2.j != rguVar) {
            return null;
        }
        return f63Var2;
    }

    public boolean e(vqk vqkVar, f63 f63Var) {
        int i = this.c;
        if (f63Var == null) {
            return true;
        }
        rgu rguVar = vqkVar.c[i];
        rgu rguVar2 = f63Var.j;
        if (rguVar2 == null) {
            return true;
        }
        if (rguVar2 == rguVar) {
            if (rguVar == null || f63Var.l()) {
                return true;
            }
            vqk vqkVar2 = vqkVar.m;
            if (vqkVar.g.f && vqkVar2 != null && vqkVar2.e && ((f63Var instanceof xny) || (f63Var instanceof x2l) || f63Var.n >= vqkVar2.e())) {
                return true;
            }
        }
        for (vqk vqkVar3 = vqkVar.m; vqkVar3 != null; vqkVar3 = vqkVar3.m) {
            if (Objects.equals(vqkVar3.c[i], f63Var.j)) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        f63 f63Var = (f63) this.f;
        f63 f63Var2 = (f63) this.e;
        boolean zM = k(f63Var2) ? f63Var2.m() : true;
        return (f63Var == null || f63Var.i == 0) ? zM : zM & f63Var.m();
    }

    public boolean g() {
        int i = this.d;
        return i == 2 || i == 5 || i == 3 || i == 4;
    }

    public boolean h(vqk vqkVar) {
        int i = this.d;
        boolean z = (i == 2 || i == 5) && d(vqkVar) == ((f63) this.e);
        int i2 = this.d;
        return z || ((i2 == 3 || i2 == 4) && d(vqkVar) == ((f63) this.f));
    }

    public boolean i(vqk vqkVar) {
        return d(vqkVar) != null;
    }

    public boolean j() {
        int i = this.d;
        if (i == 0 || i == 2 || i == 5) {
            return k((f63) this.e);
        }
        f63 f63Var = (f63) this.f;
        f63Var.getClass();
        return f63Var.i != 0;
    }

    public void l(boolean z) {
        if (z) {
            if (this.a) {
                f63 f63Var = (f63) this.e;
                ln1.F(f63Var.i == 0);
                f63Var.d.c();
                f63Var.t();
                this.a = false;
                return;
            }
            return;
        }
        if (this.b) {
            f63 f63Var2 = (f63) this.f;
            f63Var2.getClass();
            ln1.F(f63Var2.i == 0);
            f63Var2.d.c();
            f63Var2.t();
            this.b = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int m(f63 f63Var, vqk vqkVar, zez zezVar, jx2 jx2Var) {
        int i;
        int i2;
        rgu[] rguVarArr = vqkVar.c;
        f63 f63Var2 = (f63) this.e;
        int i3 = this.c;
        if (f63Var == null || f63Var.i == 0 || (f63Var == f63Var2 && ((i2 = this.d) == 2 || i2 == 5))) {
            return 1;
        }
        if (f63Var == ((f63) this.f) && ((i = this.d) == 3 || i == 4)) {
            return 1;
        }
        Object[] objArr = f63Var.j != rguVarArr[i3];
        boolean zX = zezVar.x(i3);
        if (!zX || objArr != false) {
            if (!f63Var.o) {
                x2b x2bVar = ((x2b[]) zezVar.f)[i3];
                int length = x2bVar != null ? x2bVar.length() : 0;
                a[] aVarArr = new a[length];
                for (int i4 = 0; i4 < length; i4++) {
                    x2bVar.getClass();
                    aVarArr[i4] = x2bVar.e(i4);
                }
                rgu rguVar = rguVarArr[i3];
                rguVar.getClass();
                f63Var.A(aVarArr, rguVar, vqkVar.e(), vqkVar.p, vqkVar.g.a);
                return 3;
            }
            if (!f63Var.m()) {
                return 0;
            }
            a(f63Var, jx2Var);
            if (!zX || g()) {
                l(f63Var == f63Var2);
                return 1;
            }
        }
        return 1;
    }

    public void n() {
        if (!k((f63) this.e)) {
            l(true);
        }
        f63 f63Var = (f63) this.f;
        if (f63Var == null || f63Var.i != 0) {
            return;
        }
        l(false);
    }

    public void p() {
        byte b;
        f63 f63Var = (f63) this.e;
        byte b2 = f63Var.i;
        if (b2 == 1 && this.d != 5) {
            ln1.F(b2 == 1);
            f63Var.i = (byte) 2;
            f63Var.u();
            return;
        }
        f63 f63Var2 = (f63) this.f;
        if (f63Var2 == null || (b = f63Var2.i) != 1 || this.d == 4) {
            return;
        }
        ln1.F(b == 1);
        f63Var2.i = (byte) 2;
        f63Var2.u();
    }

    public boolean q() {
        int i = this.d;
        return i == 2 || i == 4 || i == 3;
    }

    public boolean r() {
        int i = this.d;
        if (i == 0 || i == 2 || i == 4) {
            return y((gm60) this.e);
        }
        gm60 gm60Var = (gm60) this.f;
        gm60Var.getClass();
        return gm60Var.i != 0;
    }

    public boolean s(int i) {
        int i2 = this.c;
        int i3 = this.d;
        return ((i3 == 2 || i3 == 4) && i == i2) || (i3 == 3 && i != i2);
    }

    public int t(gm60 gm60Var, ls60 ls60Var, zez zezVar, jx2 jx2Var) {
        int i;
        gm60 gm60Var2 = (gm60) this.e;
        int i2 = this.c;
        if (gm60Var == null || gm60Var.i == 0 || (gm60Var == gm60Var2 && ((i = this.d) == 2 || i == 4))) {
            return 1;
        }
        if (gm60Var == ((gm60) this.f) && this.d == 3) {
            return 1;
        }
        o470 o470Var = gm60Var.j;
        o470 o470Var2 = ls60Var.c[i2];
        boolean zJ = zezVar.J(i2);
        if (!zJ || o470Var != o470Var2) {
            if (!gm60Var.o) {
                b670 b670Var = ((b670[]) zezVar.f)[i2];
                int iK = b670Var != null ? b670Var.k() : 0;
                r670[] r670VarArr = new r670[iK];
                for (int i3 = 0; i3 < iK; i3++) {
                    b670Var.getClass();
                    r670VarArr[i3] = b670Var.v(i3);
                }
                o470 o470Var3 = ls60Var.c[i2];
                o470Var3.getClass();
                gm60Var.h(r670VarArr, o470Var3, ls60Var.c(), ls60Var.p, ls60Var.g.a);
                return 3;
            }
            if (!gm60Var.p()) {
                return 0;
            }
            v(gm60Var, jx2Var);
            if (!zJ || q()) {
                w(gm60Var == gm60Var2);
                return 1;
            }
        }
        return 1;
    }

    public gm60 u(ls60 ls60Var) {
        if (ls60Var == null) {
            return null;
        }
        o470 o470Var = ls60Var.c[this.c];
        if (o470Var == null) {
            return null;
        }
        gm60 gm60Var = (gm60) this.e;
        if (gm60Var.j == o470Var) {
            return gm60Var;
        }
        gm60 gm60Var2 = (gm60) this.f;
        if (gm60Var2 == null || gm60Var2.j != o470Var) {
            return null;
        }
        return gm60Var2;
    }

    public void v(gm60 gm60Var, jx2 jx2Var) {
        i150.f(((gm60) this.e) == gm60Var || ((gm60) this.f) == gm60Var);
        if (y(gm60Var)) {
            if (gm60Var == ((gm60) jx2Var.f)) {
                jx2Var.g = null;
                jx2Var.f = null;
                jx2Var.c = true;
            }
            z(gm60Var);
            i150.f(gm60Var.i == 1);
            f000 f000Var = gm60Var.d;
            f000Var.d = null;
            f000Var.c = null;
            gm60Var.i = (byte) 0;
            gm60Var.j = null;
            gm60Var.k = null;
            gm60Var.o = false;
            gm60Var.z();
        }
    }

    public void w(boolean z) {
        if (z) {
            if (this.a) {
                gm60 gm60Var = (gm60) this.e;
                i150.f(gm60Var.i == 0);
                f000 f000Var = gm60Var.d;
                f000Var.d = null;
                f000Var.c = null;
                gm60Var.d();
                this.a = false;
                return;
            }
            return;
        }
        if (this.b) {
            gm60 gm60Var2 = (gm60) this.f;
            gm60Var2.getClass();
            i150.f(gm60Var2.i == 0);
            f000 f000Var2 = gm60Var2.d;
            f000Var2.d = null;
            f000Var2.c = null;
            gm60Var2.d();
            this.b = false;
        }
    }

    public boolean x(ls60 ls60Var, gm60 gm60Var) {
        int i = this.c;
        if (gm60Var == null) {
            return true;
        }
        o470 o470Var = ls60Var.c[i];
        o470 o470Var2 = gm60Var.j;
        if (o470Var2 == null) {
            return true;
        }
        if (o470Var2 == o470Var && (o470Var == null || gm60Var.m())) {
            return true;
        }
        ls60 ls60Var2 = ls60Var.m;
        return ls60Var2 != null && ls60Var2.c[i] == gm60Var.j;
    }

    public y1t() {
    }
}
