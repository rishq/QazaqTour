package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tk implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ tk(List list, Function1 function1, byte b) {
        this.b = b;
        this.c = list;
        this.d = function1;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        List list = this.c;
        Function1 function1 = this.d;
        byte b2 = 1;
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
                    zdv zdvVar = (zdv) list.get(iIntValue);
                    wceVar.F0(-1448803568);
                    apy apyVarF = dpy.f(zdvVar.a);
                    w8g w8gVar = new w8g(zdvVar.d);
                    boolean z = zdvVar.c;
                    boolean zH = wceVar.h(function1) | wceVar.h(zdvVar);
                    Object objO0 = wceVar.o0();
                    Object obj5 = objO0;
                    if (zH || objO0 == pk5Var) {
                        x5 x5Var = new x5(function1, zdvVar, b2);
                        wceVar.R0(x5Var);
                        obj5 = x5Var;
                    }
                    Function0 function0 = (Function0) obj5;
                    zfx.b.getClass();
                    float f = y29.E;
                    float f2 = y29.G;
                    wq60.a(apyVarF, w8gVar, z, function0, ut3.I0(l7lVar, f2, iIntValue == 0 ? f : 0.0f, f2, f), wceVar, 0);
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
                    int iIntValue5 = ((Number) list.get(iIntValue3)).intValue();
                    wceVar2.F0(-320692417);
                    jy9 jy9Var = jy9.r;
                    apy apyVar = new apy(fbu.f(iIntValue5, "Open detail "));
                    apy apyVar2 = new apy(fbu.f(iIntValue5, "Open detail "));
                    boolean zH2 = wceVar2.h(function1) | wceVar2.f(iIntValue5);
                    Object objO1 = wceVar2.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new cr(function1, iIntValue5, (byte) 0);
                        wceVar2.R0(objO1);
                    }
                    jy9Var.t(apyVar, apyVar2, (Function0) objO1, null, null, false, false, null, null, 0, 0, wceVar2, 0, 0, 4088);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                exh exhVar3 = (exh) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue7 = ((Number) obj4).intValue();
                if ((iIntValue7 & 6) == 0) {
                    i3 = iIntValue7 | (((wce) rk5Var3).h(exhVar3) ? 4 : 2);
                } else {
                    i3 = iIntValue7;
                }
                if ((iIntValue7 & 48) == 0) {
                    i3 |= ((wce) rk5Var3).f(iIntValue6) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(i3 & 1, (i3 & 147) != 146)) {
                    wkg wkgVar = (wkg) list.get(iIntValue6);
                    wceVar3.F0(1058192984);
                    x9j.j(wkgVar, function1, wceVar3, 0);
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                exh exhVar4 = (exh) obj;
                int iIntValue8 = ((Number) obj2).intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue9 = ((Number) obj4).intValue();
                if ((iIntValue9 & 6) == 0) {
                    i4 = iIntValue9 | (((wce) rk5Var4).h(exhVar4) ? 4 : 2);
                } else {
                    i4 = iIntValue9;
                }
                if ((iIntValue9 & 48) == 0) {
                    i4 |= ((wce) rk5Var4).f(iIntValue8) ? 32 : 16;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(i4 & 1, (i4 & 147) != 146)) {
                    m8q m8qVar = (m8q) list.get(iIntValue8);
                    wceVar4.F0(-1367345941);
                    boolean zH3 = wceVar4.h(function1) | wceVar4.h(m8qVar);
                    Object objO2 = wceVar4.o0();
                    Object obj6 = objO2;
                    if (zH3 || objO2 == pk5Var) {
                        y5h y5hVar = new y5h((Object) function1, (Object) m8qVar, (byte) 22);
                        wceVar4.R0(y5hVar);
                        obj6 = y5hVar;
                    }
                    syi.e(m8qVar, (Function0) obj6, null, wceVar4, 0);
                    wceVar4.w(false);
                } else {
                    wceVar4.w0();
                }
                break;
            default:
                iwh iwhVar = (iwh) obj;
                int iIntValue10 = ((Number) obj2).intValue();
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue11 = ((Number) obj4).intValue();
                if ((iIntValue11 & 6) == 0) {
                    i5 = iIntValue11 | (((wce) rk5Var5).h(iwhVar) ? 4 : 2);
                } else {
                    i5 = iIntValue11;
                }
                if ((iIntValue11 & 48) == 0) {
                    i5 |= ((wce) rk5Var5).f(iIntValue10) ? 32 : 16;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(i5 & 1, (i5 & 147) != 146)) {
                    o8z o8zVar = (o8z) list.get(iIntValue10);
                    wceVar5.F0(1081423455);
                    String str = o8zVar.a.b;
                    o7l o7lVarN = jq6.n(0.8f, phw.e(l7lVar, 1.0f), false);
                    boolean zH4 = wceVar5.h(function1);
                    if ((((i5 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !wceVar5.f(iIntValue10)) && (i5 & 48) != 32) {
                        b2 = 0;
                    }
                    int i6 = (zH4 ? 1 : 0) | b2;
                    Object objO3 = wceVar5.o0();
                    if (i6 != 0 || objO3 == pk5Var) {
                        objO3 = new cr(function1, iIntValue10, (byte) 3);
                        wceVar5.R0(objO3);
                    }
                    x9j.t(0, wceVar5, b.c(o7lVarN, false, null, null, (Function0) objO3, 15), str);
                    wceVar5.w(false);
                } else {
                    wceVar5.w0();
                }
                break;
        }
        return Unit.a;
    }
}
