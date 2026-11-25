package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cu9 implements p33 {
    public final v33 a;
    public final v33 b;
    public final yz4 c;
    public final ecd d;
    public final ecd e;
    public final ecd f;
    public final ecd g;
    public Matrix h;

    public cu9(v33 v33Var, v33 v33Var2, zt9 zt9Var) {
        this.b = v33Var;
        this.a = v33Var2;
        t33 t33VarA0 = ((ib1) zt9Var.c).a0();
        this.c = (yz4) t33VarA0;
        t33VarA0.a(this);
        v33Var2.f(t33VarA0);
        ecd ecdVarA0 = ((jb1) zt9Var.d).a0();
        this.d = ecdVarA0;
        ecdVarA0.a(this);
        v33Var2.f(ecdVarA0);
        ecd ecdVarA1 = ((jb1) zt9Var.e).a0();
        this.e = ecdVarA1;
        ecdVarA1.a(this);
        v33Var2.f(ecdVarA1);
        ecd ecdVarA2 = ((jb1) zt9Var.f).a0();
        this.f = ecdVarA2;
        ecdVarA2.a(this);
        v33Var2.f(ecdVarA2);
        ecd ecdVarA3 = ((jb1) zt9Var.g).a0();
        this.g = ecdVarA3;
        ecdVarA3.a(this);
        v33Var2.f(ecdVarA3);
    }

    @Override // defpackage.p33
    public final void a() {
        this.b.a();
    }

    public final yt9 b(Matrix matrix, int i) {
        float fM = this.e.m() * 0.017453292f;
        float fFloatValue = ((Float) this.f.f()).floatValue();
        double d = fM;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.g.f()).floatValue();
        int iIntValue = ((Integer) this.c.f()).intValue();
        int iArgb = Color.argb(Math.round((((Float) this.d.f()).floatValue() * i) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
        yt9 yt9Var = new yt9();
        yt9Var.a = fFloatValue2 * 0.33f;
        yt9Var.b = fSin;
        yt9Var.c = fCos;
        yt9Var.d = iArgb;
        yt9Var.e = null;
        yt9Var.d(matrix);
        if (this.h == null) {
            this.h = new Matrix();
        }
        this.a.w.e().invert(this.h);
        yt9Var.d(this.h);
        return yt9Var;
    }

    public final void c(s39 s39Var) {
        this.c.k(s39Var);
    }

    public final void d(s39 s39Var) {
        this.e.k(s39Var);
    }

    public final void e(s39 s39Var) {
        this.f.k(s39Var);
    }

    public final void f(s39 s39Var) {
        ecd ecdVar = this.d;
        if (s39Var == null) {
            ecdVar.k(null);
        } else {
            ecdVar.k(new bu9(s39Var));
        }
    }

    public final void g(s39 s39Var) {
        this.g.k(s39Var);
    }
}
