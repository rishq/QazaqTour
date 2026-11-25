package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xy extends inf {
    public final /* synthetic */ byte n0;
    public float o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xy(r5x r5xVar, p5x p5xVar, byte b) {
        super(r5xVar, p5xVar);
        this.n0 = b;
    }

    @Override // defpackage.inf, defpackage.e86, defpackage.gls
    public final void apply() {
        byte b = this.n0;
        r5x r5xVar = this.k0;
        ArrayList arrayList = this.m0;
        switch (b) {
            case 0:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e86 e86VarB = r5xVar.b(it.next());
                    e86VarB.g();
                    Object obj = this.N;
                    if (obj != null) {
                        e86VarB.o(obj);
                    } else {
                        Object obj2 = this.O;
                        if (obj2 != null) {
                            e86VarB.d0 = n5x.START_TO_END;
                            e86VarB.O = obj2;
                        } else {
                            e86VarB.o(0);
                        }
                    }
                    Object obj3 = this.P;
                    if (obj3 != null) {
                        e86VarB.d0 = n5x.END_TO_START;
                        e86VarB.P = obj3;
                    } else {
                        Object obj4 = this.Q;
                        if (obj4 != null) {
                            e86VarB.i(obj4);
                        } else {
                            e86VarB.i(0);
                        }
                    }
                    float f = this.o0;
                    if (f != 0.5f) {
                        e86VarB.h = f;
                    }
                }
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    e86 e86VarB2 = r5xVar.b(it2.next());
                    e86VarB2.h();
                    Object obj5 = this.R;
                    if (obj5 != null) {
                        e86VarB2.p(obj5);
                    } else {
                        Object obj6 = this.S;
                        if (obj6 != null) {
                            e86VarB2.d0 = n5x.TOP_TO_BOTTOM;
                            e86VarB2.S = obj6;
                        } else {
                            e86VarB2.p(0);
                        }
                    }
                    Object obj7 = this.U;
                    if (obj7 != null) {
                        e86VarB2.d0 = n5x.BOTTOM_TO_TOP;
                        e86VarB2.U = obj7;
                    } else {
                        Object obj8 = this.V;
                        if (obj8 != null) {
                            e86VarB2.e(obj8);
                        } else {
                            e86VarB2.e(0);
                        }
                    }
                    float f2 = this.o0;
                    if (f2 != 0.5f) {
                        e86VarB2.i = f2;
                    }
                }
                break;
        }
    }
}
