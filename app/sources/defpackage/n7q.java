package defpackage;

import android.graphics.Bitmap;
import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n7q implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ n7q(List list, vyp vypVar, boolean z, Function1 function1, Function1 function2) {
        this.d = list;
        this.e = vypVar;
        this.c = z;
        this.f = function1;
        this.g = function2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ipa ipaVarF;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        Object obj8 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                List list = (List) obj8;
                vyp vypVar = (vyp) obj7;
                Function1 function1 = (Function1) obj6;
                Function1 function2 = (Function1) obj5;
                exh exhVar = (exh) obj;
                int iIntValue = ((Integer) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                exhVar.getClass();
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
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = isg.y(h.b, wceVar);
                        wceVar.R0(objO0);
                    }
                    to6 to6Var = (to6) objO0;
                    qt qtVar = (qt) list.get(iIntValue);
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(Boolean.valueOf(!z), vlf.t);
                        wceVar.R0(objO1);
                    }
                    uhl uhlVar = (uhl) objO1;
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = b.a(-300.0f);
                        wceVar.R0(objO2);
                    }
                    fqw fqwVar = (fqw) objO2;
                    Boolean bool = Boolean.TRUE;
                    boolean zJ = ((i & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(list) | wceVar.h(vypVar);
                    Object objO3 = wceVar.o0();
                    if (zJ || objO3 == pk5Var) {
                        dto dtoVar = new dto(iIntValue, list, vypVar, uhlVar, fqwVar, (Continuation) null);
                        wceVar.R0(dtoVar);
                        objO3 = dtoVar;
                    }
                    isg.k(wceVar, bool, (Function2) objO3);
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    o7l o7lVarA = exh.a(exhVar, l7lVar, uq50.o0(600, 0, null, 6), 6);
                    boolean zI = wceVar.i(z);
                    Object objO4 = wceVar.o0();
                    if (zI || objO4 == pk5Var) {
                        objO4 = new le2(z, fqwVar, (byte) 6);
                        wceVar.R0(objO4);
                    }
                    o7l o7lVarO0 = ln1.o0(o7lVarA, (Function1) objO4);
                    if (z) {
                        wceVar.F0(-882541849);
                        ipa ipaVarF2 = bpa.f(uq50.o0(600, 0, null, 6), 2);
                        Object objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = new v3q((byte) 2);
                            wceVar.R0(objO5);
                        }
                        ipaVarF = ipaVarF2.a(bpa.n((Function1) objO5));
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-882420081);
                        wceVar.w(false);
                        ipaVarF = bpa.f(null, 3);
                    }
                    j740.g(zBooleanValue, o7lVarO0, ipaVarF, bpa.g(null, 3), null, szr.K(-1475959244, wceVar, new lb((Object) qtVar, function1, (Object) to6Var, (Object) function2, (Object) uhlVar, (byte) 14)), wceVar, 199680, 16);
                    if (iIntValue == list.size() - 1) {
                        wceVar.F0(-2087890193);
                        zfx.b.getClass();
                        e78.d(wceVar, phw.n(l7lVar, y29.G));
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-2087760458);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            default:
                hb1 hb1Var = (hb1) obj8;
                uhl uhlVar2 = (uhl) obj7;
                uhl uhlVar3 = (uhl) obj6;
                hb1 hb1Var2 = (hb1) obj5;
                k72 k72Var = (k72) obj2;
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((f2s) obj).getClass();
                k72Var.getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= (iIntValue3 & 64) == 0 ? ((wce) rk5Var2).h(k72Var) : ((wce) rk5Var2).j(k72Var) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    if (!z) {
                        uhlVar2.setValue(yqk.F(k72Var.b.a));
                    }
                    oo3.h(k72Var.a, null, yg8.Q(phw.d(l7lVar, 1.0f), ((Boolean) uhlVar3.getValue()).booleanValue() && z, new x4u(hb1Var2, (byte) 18), wceVar2, 6), null, ofj.g, 0.0f, null, wceVar2, 24632, SyslogConstants.LOG_AUDIT);
                    if (((Boolean) uhlVar3.getValue()).booleanValue()) {
                        wceVar2.F0(1651914906);
                        if (z) {
                            wceVar2.F0(1652264183);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(1651957624);
                            nat.b((Bitmap) uhlVar2.getValue(), phw.d(a930.k(l7lVar, ((Number) hb1Var.e()).floatValue()), 1.0f), null, null, null, wceVar2, 0, 60);
                            wceVar2.w(false);
                        }
                        o7l o7lVarK = a930.k(phw.d(l7lVar, 1.0f), ((Number) hb1Var.e()).floatValue());
                        Object objO6 = wceVar2.o0();
                        if (objO6 == pk5Var) {
                            objO6 = new c4p((byte) 25);
                            wceVar2.R0(objO6);
                        }
                        b0f.e(o7lVarK, 0.5f, (Function1) objO6, false, wceVar2, 432, 8);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1652588567);
                        wceVar2.w(false);
                    }
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ n7q(boolean z, hb1 hb1Var, uhl uhlVar, uhl uhlVar2, hb1 hb1Var2) {
        this.c = z;
        this.d = hb1Var;
        this.e = uhlVar;
        this.f = uhlVar2;
        this.g = hb1Var2;
    }
}
