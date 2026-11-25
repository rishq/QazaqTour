package defpackage;

import android.content.Context;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rhp implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ List c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ tfg f;

    public rhp(List list, tfg tfgVar, boolean z, Context context) {
        this.c = list;
        this.f = tfgVar;
        this.d = z;
        this.e = context;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        byte b = this.b;
        tfg tfgVar = this.f;
        pk5 pk5Var = qk5.a;
        List list = this.c;
        Context context = this.e;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    wkg wkgVar = (wkg) list.get(iIntValue);
                    wceVar.F0(-1022920698);
                    wkg wkgVar2 = (wkg) CollectionsKt.W(iIntValue - 1, tfgVar);
                    boolean z = wkgVar2 != null && wkgVar2.getClass() == wkgVar.getClass();
                    boolean zJ = wceVar.j(context);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new d4p(context, (byte) 2);
                        wceVar.R0(objO0);
                    }
                    shj.k(wkgVar, this.d, z, (Function1) objO0, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(exhVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    gy gyVar = (gy) list.get(iIntValue3);
                    wceVar2.F0(1604184699);
                    boolean zJ2 = wceVar2.j(context);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new d4p(context, (byte) 3);
                        wceVar2.R0(objO1);
                    }
                    cvt.b(gyVar, this.d, (Function1) objO1, wceVar2, 0);
                    if (iIntValue3 != tfgVar.size() - 1) {
                        wceVar2.F0(1604738234);
                        jy9.t.C(null, null, 0.0f, wceVar2, 0, 7);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1604803582);
                        wceVar2.w(false);
                    }
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public rhp(List list, boolean z, Context context, tfg tfgVar) {
        this.c = list;
        this.d = z;
        this.e = context;
        this.f = tfgVar;
    }
}
