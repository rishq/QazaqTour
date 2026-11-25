package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oho implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;

    public oho(List list, Function1 function1, float f) {
        this.b = (byte) 0;
        this.c = list;
        this.e = function1;
        this.d = f;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        byte b = this.b;
        float f = this.d;
        List list = this.c;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                Function1 function1 = (Function1) obj5;
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    yho yhoVar = (yho) list.get(iIntValue);
                    wceVar.F0(-2000961906);
                    qlo qloVarA = yhoVar.a();
                    qlo qloVar = qlo.HeatmapOverlay;
                    l7l l7lVar = l7l.b;
                    if (qloVarA == qloVar) {
                        wceVar.F0(-2000922134);
                        v5g.t(yhoVar, function1, exhVar.b(l7lVar, f), wceVar, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-2000659192);
                        tho.f(yhoVar, function1, exhVar.b(l7lVar, f), wceVar, 0);
                        wceVar.w(false);
                    }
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
                    xm10 xm10Var = (xm10) list.get(iIntValue3);
                    wceVar2.F0(-1038153141);
                    szi.y(xm10Var, f, szr.K(-543970624, wceVar2, new jl10(xm10Var, (Function1) obj5, (byte) 0)), wceVar2, 384);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                exh exhVar3 = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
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
                    xm10 xm10Var2 = (xm10) list.get(iIntValue5);
                    wceVar3.F0(9557354);
                    szi.y(xm10Var2, f, szr.K(-1329643187, wceVar3, new jl10(xm10Var2, (Function1) obj5, (byte) 1)), wceVar3, 384);
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                exh exhVar4 = (exh) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                ypq ypqVar = (ypq) obj5;
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((wce) rk5Var4).h(exhVar4) ? 4 : 2);
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= ((wce) rk5Var4).f(iIntValue7) ? 32 : 16;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(i4 & 1, (i4 & 147) != 146)) {
                    ilq ilqVar = (ilq) list.get(iIntValue7);
                    wceVar4.F0(-2011400882);
                    Long lValueOf = ilqVar.i ? Long.valueOf(ilqVar.a) : null;
                    x8g x8gVarN = swi.N(ilqVar.d);
                    apy apyVarF = dpy.f(ilqVar.b);
                    String str = ilqVar.e;
                    apy apyVar = str != null ? new apy(str) : null;
                    String strD0 = uq50.d0(wceVar4, R.string.trail_details_poi_click_label);
                    boolean zH = wceVar4.h(ypqVar) | wceVar4.j(ilqVar);
                    Object objO0 = wceVar4.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new y5h(ypqVar, ilqVar, (byte) 23);
                        wceVar4.R0(objO0);
                    }
                    thj.l(this.d, lValueOf, x8gVarN, apyVarF, apyVar, strD0, (Function0) objO0, wceVar4, 0);
                    wceVar4.w(false);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ oho(List list, float f, Object obj, byte b) {
        this.b = b;
        this.c = list;
        this.d = f;
        this.e = obj;
    }
}
