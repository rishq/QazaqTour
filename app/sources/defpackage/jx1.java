package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jx1 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ky1 c;

    public /* synthetic */ jx1(ky1 ky1Var, byte b) {
        this.b = b;
        this.c = ky1Var;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        ky1 ky1Var = this.c;
        switch (b) {
            case 0:
                Pair pair = (Pair) obj;
                List list = (List) pair.b;
                vie vieVar = (vie) pair.c;
                e6x e6xVar = ky1Var.q;
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                    dz1 dz1Var = (dz1) it.next();
                    axs axsVarM = wgj.M(vieVar, dz1Var.b);
                    vie vieVar2 = dz1Var.b;
                    double d = vieVar.b;
                    double d2 = vieVar.c;
                    n3l n3lVar = vieVar.d;
                    double d3 = 0.0d;
                    rx9 rx9VarX = cm60.x(d, d2, n3lVar != null ? n3lVar.a : 0.0d);
                    n3l n3lVar2 = vieVar2.d;
                    if (n3lVar2 != null) {
                        d3 = n3lVar2.a;
                    }
                    double d4 = vieVar2.b;
                    double d5 = vieVar2.c;
                    rx9 rx9VarX2 = cm60.x(d4, d5, d3);
                    double d6 = rx9VarX.a - rx9VarX2.a;
                    double d7 = rx9VarX.b - rx9VarX2.b;
                    double d8 = rx9VarX.c - rx9VarX2.c;
                    double radians = Math.toRadians(d4);
                    double radians2 = Math.toRadians(d5);
                    double dSin = Math.sin(radians);
                    double dCos = Math.cos(radians);
                    vie vieVar3 = vieVar;
                    double dSin2 = Math.sin(radians2);
                    double dCos2 = Math.cos(radians2);
                    double d9 = (dCos2 * d7) + ((-dSin2) * d6);
                    double d10 = (dCos * d8) + ((((-dCos2) * dSin) * d6) - ((dSin * dSin2) * d7));
                    arrayList.add(new bxs(dz1Var, new ubd((float) d9, (float) ((dSin * d8) + (dCos * dSin2 * d7) + (dCos2 * dCos * d6)), -((float) d10)), axsVarM));
                    vieVar = vieVar3;
                }
                e6xVar.getClass();
                e6xVar.m(null, arrayList);
                break;
            default:
                ky1Var.J.l((az1) obj);
                break;
        }
        return Unit.a;
    }
}
