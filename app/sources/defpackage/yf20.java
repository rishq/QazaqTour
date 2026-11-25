package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yf20 extends bd4 {
    @Override // defpackage.inf, defpackage.e86, defpackage.gls
    public final void apply() {
        r5x r5xVar;
        ArrayList arrayList = this.m0;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            r5xVar = this.k0;
            if (!zHasNext) {
                break;
            } else {
                r5xVar.b(it.next()).h();
            }
        }
        e86 e86Var = null;
        e86 e86Var2 = null;
        for (Object obj : arrayList) {
            e86 e86VarB = r5xVar.b(obj);
            if (e86Var2 == null) {
                Object obj2 = this.R;
                if (obj2 != null) {
                    e86VarB.p(obj2);
                    e86VarB.k(this.n).m(this.t);
                } else {
                    Object obj3 = this.S;
                    if (obj3 != null) {
                        e86VarB.d0 = n5x.TOP_TO_BOTTOM;
                        e86VarB.S = obj3;
                        e86VarB.k(this.n).m(this.t);
                    } else {
                        String string = e86VarB.a.toString();
                        e86VarB.p(0);
                        e86VarB.l(Float.valueOf(w(string))).n(Float.valueOf(v(string)));
                    }
                }
                e86Var2 = e86VarB;
            }
            if (e86Var != null) {
                String string2 = e86Var.a.toString();
                String string3 = e86VarB.a.toString();
                Object obj4 = e86VarB.a;
                e86Var.d0 = n5x.BOTTOM_TO_TOP;
                e86Var.U = obj4;
                e86Var.l(Float.valueOf(u(string2))).n(Float.valueOf(t(string2)));
                Object obj5 = e86Var.a;
                e86VarB.d0 = n5x.TOP_TO_BOTTOM;
                e86VarB.S = obj5;
                e86VarB.l(Float.valueOf(w(string3))).n(Float.valueOf(v(string3)));
            }
            String string4 = obj.toString();
            HashMap map = this.o0;
            float fFloatValue = map.containsKey(string4) ? ((Float) map.get(string4)).floatValue() : -1.0f;
            if (fFloatValue != -1.0f) {
                e86VarB.g = fFloatValue;
            }
            e86Var = e86VarB;
        }
        if (e86Var != null) {
            Object obj6 = this.U;
            if (obj6 != null) {
                e86Var.d0 = n5x.BOTTOM_TO_TOP;
                e86Var.U = obj6;
                e86Var.k(this.o).m(this.u);
            } else {
                Object obj7 = this.V;
                if (obj7 != null) {
                    e86Var.e(obj7);
                    e86Var.k(this.o).m(this.u);
                } else {
                    String string5 = e86Var.a.toString();
                    e86Var.e(0);
                    e86Var.l(Float.valueOf(u(string5))).n(Float.valueOf(t(string5)));
                }
            }
        }
        if (e86Var2 == null) {
            return;
        }
        float f = this.n0;
        if (f != 0.5f) {
            e86Var2.i = f;
        }
        int i = xf20.a[this.t0.ordinal()];
        if (i == 1) {
            e86Var2.e = (byte) 0;
        } else if (i == 2) {
            e86Var2.e = (byte) 1;
        } else {
            if (i != 3) {
                return;
            }
            e86Var2.e = (byte) 2;
        }
    }
}
