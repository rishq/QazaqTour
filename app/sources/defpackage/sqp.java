package defpackage;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sqp extends sb20 {
    public yl3 b;
    public float f;
    public yl3 g;
    public float k;
    public float m;
    public boolean p;
    public tdx q;
    public final v71 r;
    public v71 s;
    public v71 t;
    public final xvh u;
    public float c = 1.0f;
    public List d = qd20.a;
    public float e = 1.0f;
    public int h = 0;
    public int i = 0;
    public float j = 4.0f;
    public float l = 1.0f;
    public boolean n = true;
    public boolean o = true;

    public sqp() {
        v71 v71VarA = z71.a();
        this.r = v71VarA;
        this.s = v71VarA;
        this.u = myh.a(f2i.NONE, vuh.j);
    }

    @Override // defpackage.sb20
    public final void a(yr9 yr9Var) {
        tdx tdxVar;
        if (this.n) {
            e78.U(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        yl3 yl3Var = this.b;
        if (yl3Var != null) {
            yr9.I(yr9Var, this.s, yl3Var, this.c, null, 56);
        }
        yl3 yl3Var2 = this.g;
        if (yl3Var2 != null) {
            tdx tdxVar2 = this.q;
            if (this.o || tdxVar2 == null) {
                tdx tdxVar3 = new tdx(this.f, this.j, this.h, this.i, null, 16);
                this.q = tdxVar3;
                this.o = false;
                tdxVar = tdxVar3;
            } else {
                tdxVar = tdxVar2;
            }
            yr9.I(yr9Var, this.s, yl3Var2, this.e, tdxVar, 48);
        }
    }

    public final void e() {
        float f = this.k;
        v71 v71Var = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = v71Var;
            return;
        }
        v71 v71Var2 = this.s;
        if (v71Var2 != v71Var) {
            int i = v71Var2.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.s.a.rewind();
            this.s.k(i);
        } else {
            this.s = z71.a();
        }
        xvh xvhVar = this.u;
        ((x71) xvhVar.getValue()).d(v71Var);
        float fA = ((x71) xvhVar.getValue()).a();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * fA;
        float f5 = ((this.l + f3) % 1.0f) * fA;
        if (f4 <= f5) {
            ((x71) xvhVar.getValue()).c(f4, f5, this.s);
            return;
        }
        v71 v71VarA = this.t;
        if (v71VarA == null) {
            v71VarA = z71.a();
            this.t = v71VarA;
        }
        v71VarA.j();
        ((x71) xvhVar.getValue()).c(f4, fA, v71VarA);
        v71.a(this.s, v71VarA);
        v71VarA.j();
        ((x71) xvhVar.getValue()).c(0.0f, f5, v71VarA);
        v71.a(this.s, v71VarA);
    }

    public final String toString() {
        return this.r.toString();
    }
}
