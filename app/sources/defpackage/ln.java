package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ln implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ List c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public ln(tfg tfgVar, boolean z, Context context, tfg tfgVar2) {
        this.c = tfgVar;
        this.d = z;
        this.e = context;
        this.f = tfgVar2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        ith ithVar;
        int i3;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        boolean z = this.d;
        List list = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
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
                    rn rnVar = (rn) list.get(iIntValue);
                    wceVar.F0(1424313244);
                    u2j.x(rnVar, (Function1) obj6, this.d, (Function1) obj5, exh.a(exhVar, phw.n(l7lVar, yg8.w(wceVar, R.dimen.add_photo_widget_item_size)), null, 7), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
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
                    Pair pair = (Pair) list.get(iIntValue3);
                    wceVar2.F0(764781844);
                    r2k r2kVar = (r2k) pair.b;
                    ith ithVar2 = (ith) pair.c;
                    boolean zJ = wceVar2.j(ithVar2) | wceVar2.j(r2kVar) | wceVar2.i(z) | wceVar2.h((Function0) obj5) | wceVar2.h((Function1) obj6);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        ithVar = ithVar2;
                        ath athVar = new ath(ithVar, r2kVar, this.d, (Function0) obj5, (Function1) obj6);
                        wceVar2.R0(athVar);
                        objO0 = athVar;
                    } else {
                        ithVar = ithVar2;
                    }
                    hj30.y(ithVar, null, null, (Function0) objO0, null, wceVar2, 0, 22);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                exh exhVar3 = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                Context context = (Context) obj6;
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((wce) rk5Var3).h(exhVar3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((wce) rk5Var3).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(i3 & 1, (i3 & 147) != 146)) {
                    gy gyVar = (gy) ((tfg) list).b.get(iIntValue5);
                    wceVar3.F0(1400333804);
                    boolean zJ2 = wceVar3.j(context);
                    Object objO1 = wceVar3.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new d4p(context, (byte) 1);
                        wceVar3.R0(objO1);
                    }
                    cvt.b(gyVar, z, (Function1) objO1, wceVar3, 0);
                    if (iIntValue5 != ((tfg) obj5).size() - 1) {
                        wceVar3.F0(1400830640);
                        aij.h(6, 0, wceVar3, ut3.H0(l7lVar, 0.0f, yg8.w(wceVar3, R.dimen.space_300), 1), false);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(1401032450);
                        wceVar3.w(false);
                    }
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public ln(List list, Function1 function1, boolean z, Function1 function2) {
        this.c = list;
        this.e = function1;
        this.d = z;
        this.f = function2;
    }

    public ln(List list, boolean z, Function0 function0, Function1 function1) {
        this.c = list;
        this.d = z;
        this.f = function0;
        this.e = function1;
    }
}
