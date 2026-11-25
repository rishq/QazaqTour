package defpackage;

import android.view.autofill.AutofillValue;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rn6 extends du8 implements zhv {
    public uo00 r;
    public vly s;
    public x5i t;
    public boolean u;
    public boolean v;
    public e2o w;
    public lly x;
    public yeg y;
    public vmd z;

    public static void f1(x5i x5iVar, String str, boolean z) {
        if (z) {
            pmy pmyVar = x5iVar.e;
            dn6 dn6Var = x5iVar.v;
            if (pmyVar == null) {
                int length = str.length();
                dn6Var.invoke(new vly(4, uny.a(length, length), str));
            } else {
                vly vlyVarW = x5iVar.d.w(iz4.j(new yu8(), new g45(str, 1)));
                pmyVar.a(null, vlyVarW);
                dn6Var.invoke(vlyVarW);
            }
        }
    }

    @Override // defpackage.zhv
    public final boolean N0() {
        return true;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        boolean z = this.v;
        vf1 vf1Var = this.s.a;
        dgh[] dghVarArr = jiv.a;
        liv livVar = hiv.F;
        dgh[] dghVarArr2 = jiv.a;
        dgh dghVar = dghVarArr2[18];
        mivVar.d(livVar, vf1Var);
        vf1 vf1Var2 = this.r.a;
        liv livVar2 = hiv.G;
        dgh dghVar2 = dghVarArr2[19];
        mivVar.d(livVar2, vf1Var2);
        long j = this.s.b;
        liv livVar3 = hiv.H;
        dgh dghVar3 = dghVarArr2[20];
        mivVar.d(livVar3, new tny(j));
        y41 y41Var = ss4.g;
        liv livVar4 = hiv.s;
        dgh dghVar4 = dghVarArr2[9];
        mivVar.d(livVar4, y41Var);
        x51 x51Var = new x51(AutofillValue.forText(this.s.a));
        liv livVar5 = hiv.t;
        dgh dghVar5 = dghVarArr2[10];
        mivVar.d(livVar5, x51Var);
        jiv.d(mivVar, new qn6(this, (byte) 0));
        int i = this.y.d;
        if (i == 6) {
            ii6.a.getClass();
            z41 z41Var = fi6.c;
            liv livVar6 = hiv.r;
            dgh dghVar6 = dghVarArr2[8];
            mivVar.d(livVar6, z41Var);
        } else if (i == 7 || i == 8) {
            ii6.a.getClass();
            z41 z41Var2 = fi6.b;
            liv livVar7 = hiv.r;
            dgh dghVar7 = dghVarArr2[8];
            mivVar.d(livVar7, z41Var2);
        } else if (i == 4) {
            ii6.a.getClass();
            z41 z41Var3 = fi6.d;
            liv livVar8 = hiv.r;
            dgh dghVar8 = dghVarArr2[8];
            mivVar.d(livVar8, z41Var3);
        }
        if (!this.u) {
            mivVar.d(hiv.j, Unit.a);
        }
        if (z) {
            mivVar.d(hiv.L, Unit.a);
        }
        boolean z2 = this.u;
        liv livVar9 = hiv.O;
        dgh dghVar9 = dghVarArr2[28];
        mivVar.d(livVar9, Boolean.valueOf(z2));
        jiv.b(mivVar, new qn6(this, (byte) 1));
        if (z2) {
            mivVar.d(vhv.k, new j7(null, new qn6(this, (byte) 2)));
            mivVar.d(vhv.o, new j7(null, new qn6(this, mivVar)));
        }
        mivVar.d(vhv.j, new j7(null, new uu1(this, (byte) 11)));
        int i2 = this.y.e;
        pn6 pn6Var = new pn6(this, (byte) 6);
        mivVar.d(hiv.I, new xeg(i2));
        mivVar.d(vhv.p, new j7(null, pn6Var));
        jiv.c(mivVar, null, new pn6(this, (byte) 7));
        mivVar.d(vhv.c, new j7(null, new pn6(this, (byte) 1)));
        if (!tny.c(this.s.b) && !z) {
            mivVar.d(vhv.q, new j7(null, new pn6(this, (byte) 2)));
            if (this.u) {
                mivVar.d(vhv.r, new j7(null, new pn6(this, (byte) 3)));
            }
        }
        if (this.u) {
            mivVar.d(vhv.s, new j7(null, new pn6(this, (byte) 5)));
        }
    }
}
