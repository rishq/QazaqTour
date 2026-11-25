package defpackage;

import android.content.Context;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dbm implements y3e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ dbm(cbm cbmVar, kpl kplVar, boolean z, t6m t6mVar, Function0 function0, aum aumVar, jpo jpoVar, ipo ipoVar, npm npmVar, zum zumVar, uhl uhlVar, uhl uhlVar2) {
        this.d = cbmVar;
        this.e = kplVar;
        this.c = z;
        this.f = t6mVar;
        this.g = function0;
        this.h = aumVar;
        this.i = jpoVar;
        this.j = ipoVar;
        this.k = npmVar;
        this.l = zumVar;
        this.m = uhlVar;
        this.n = uhlVar2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.n;
        Object obj5 = this.m;
        Object obj6 = this.l;
        Object obj7 = this.k;
        Object obj8 = this.j;
        Object obj9 = this.i;
        Object obj10 = this.h;
        Object obj11 = this.g;
        Object obj12 = this.f;
        Object obj13 = this.e;
        Object obj14 = this.d;
        final byte b2 = 1;
        switch (b) {
            case 0:
                cbm cbmVar = (cbm) obj14;
                kpl kplVar = (kpl) obj13;
                final t6m t6mVar = (t6m) obj12;
                Function0 function0 = (Function0) obj11;
                aum aumVar = (aum) obj10;
                jpo jpoVar = (jpo) obj9;
                ipo ipoVar = (ipo) obj8;
                npm npmVar = (npm) obj7;
                final zum zumVar = (zum) obj6;
                w5x w5xVar = (w5x) obj5;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    int i = cbmVar == null ? -1 : gbm.b[cbmVar.ordinal()];
                    if (i == -1) {
                        wceVar.F0(-819954265);
                        wceVar.w(false);
                    } else if (i == 1) {
                        wceVar.F0(-820028648);
                        boolean zBooleanValue = ((Boolean) w5xVar.getValue()).booleanValue();
                        wm9 wm9Var = (wm9) w5xVar2.getValue();
                        float f = y29.E;
                        boolean zJ = wceVar.j(t6mVar);
                        Object objO0 = wceVar.o0();
                        if (zJ || objO0 == pk5Var) {
                            objO0 = new ram(t6mVar, b2);
                            wceVar.R0(objO0);
                        }
                        Function1 function1 = (Function1) objO0;
                        boolean zJ2 = wceVar.j(t6mVar);
                        Object objO1 = wceVar.o0();
                        if (zJ2 || objO1 == pk5Var) {
                            objO1 = new hsk(1, t6mVar, t6m.class, "handleNavigatorSheetActionClick", "handleNavigatorSheetActionClick(Lcom/alltrails/navigator/ui/bottomsheet/state/NavigatorSheetAction;)V", 0, (byte) 17);
                            wceVar.R0(objO1);
                        }
                        Function1 function2 = (Function1) ((dfh) objO1);
                        boolean zJ3 = wceVar.j(aumVar);
                        Object objO2 = wceVar.o0();
                        if (zJ3 || objO2 == pk5Var) {
                            objO2 = new hsk(1, aumVar, aum.class, "receiveMessage", "receiveMessage(Lcom/alltrails/navigator/statecontainer/NavigatorMessageHandler$Message;)V", 0, (byte) 18);
                            wceVar.R0(objO2);
                        }
                        lwi.k(kplVar, zBooleanValue, wm9Var, this.c, f, function1, function0, function2, (Function1) ((dfh) objO2), wceVar, 0);
                        wceVar.w(false);
                    } else if (i == 2) {
                        wceVar.F0(-819982996);
                        boolean zJ4 = wceVar.j(ipoVar);
                        Object objO3 = wceVar.o0();
                        if (zJ4 || objO3 == pk5Var) {
                            objO3 = new hsk(1, ipoVar, ipo.class, "onOverlayEvent", "onOverlayEvent(Lcom/alltrails/overlays/ui/OverlayUiEvent;)V", 0, (byte) 19);
                            wceVar.R0(objO3);
                        }
                        jpo jpoVar2 = jpo.d;
                        uhj.h(jpoVar, (Function1) ((dfh) objO3), wceVar, 56);
                        wceVar.w(false);
                    } else {
                        if (i != 3) {
                            throw yjx.p(wceVar, -820030077, false);
                        }
                        wceVar.F0(-819973205);
                        mpm mpmVar = npmVar.s;
                        boolean z = npmVar.t;
                        boolean zJ5 = wceVar.j(t6mVar) | wceVar.j(zumVar);
                        Object objO4 = wceVar.o0();
                        if (zJ5 || objO4 == pk5Var) {
                            final byte b3 = 0;
                            objO4 = new Function0() { // from class: fbm
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b4 = b3;
                                    zum zumVar2 = zumVar;
                                    t6m t6mVar2 = t6mVar;
                                    switch (b4) {
                                        case 0:
                                            ((s6m) t6mVar2).f.R(n3u.b);
                                            zumVar2.D6(null);
                                            break;
                                        default:
                                            ((s6m) t6mVar2).f.R(m3u.b);
                                            zumVar2.D6(null);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO4);
                        }
                        Function0 function3 = (Function0) objO4;
                        boolean zJ6 = wceVar.j(t6mVar) | wceVar.j(zumVar);
                        Object objO5 = wceVar.o0();
                        if (zJ6 || objO5 == pk5Var) {
                            objO5 = new Function0() { // from class: fbm
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    byte b4 = b2;
                                    zum zumVar2 = zumVar;
                                    t6m t6mVar2 = t6mVar;
                                    switch (b4) {
                                        case 0:
                                            ((s6m) t6mVar2).f.R(n3u.b);
                                            zumVar2.D6(null);
                                            break;
                                        default:
                                            ((s6m) t6mVar2).f.R(m3u.b);
                                            zumVar2.D6(null);
                                            break;
                                    }
                                    return Unit.a;
                                }
                            };
                            wceVar.R0(objO5);
                        }
                        qej.u(mpmVar, z, function3, (Function0) objO5, wceVar, 0);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                Function1 function4 = (Function1) obj14;
                j120 j120Var = (j120) obj13;
                ci9 ci9Var = (ci9) obj12;
                final c220 c220Var = (c220) obj11;
                final Context context = (Context) obj10;
                final Function1 function5 = (Function1) obj9;
                final Function1 function6 = (Function1) obj8;
                final Function1 function7 = (Function1) obj7;
                final Function1 function8 = (Function1) obj6;
                final b120 b120Var = (b120) obj5;
                final Function1 function9 = (Function1) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Set setB = luv.b(bi9.EndToStart);
                    boolean zH = wceVar2.h(function4) | wceVar2.h(j120Var);
                    Object objO6 = wceVar2.o0();
                    if (zH || objO6 == pk5Var) {
                        objO6 = new zd00(function4, j120Var, (byte) 27);
                        wceVar2.R0(objO6);
                    }
                    o7l o7lVarC = yhv.c(l7l.b, false, (Function1) objO6);
                    Object objO7 = wceVar2.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new pu10((byte) 4);
                        wceVar2.R0(objO7);
                    }
                    final boolean z2 = this.c;
                    s7j.w(ci9Var, o7lVarC, setB, (Function1) objO7, szr.K(-445284518, wceVar2, new y3e() { // from class: zy10
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj15, Object obj16, Object obj17) {
                            rk5 rk5Var3 = (rk5) obj16;
                            int iIntValue3 = ((Integer) obj17).intValue();
                            ((jdu) obj15).getClass();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                fz10.h(c220Var, context, function5, function6, function7, function8, z2, b120Var, function9, wceVar3, 0);
                            } else {
                                wceVar3.w0();
                            }
                            return Unit.a;
                        }
                    }), wceVar2, 224640);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ dbm(Function1 function1, j120 j120Var, ci9 ci9Var, c220 c220Var, Context context, Function1 function2, Function1 function3, Function1 function4, Function1 function5, boolean z, b120 b120Var, Function1 function6) {
        this.d = function1;
        this.e = j120Var;
        this.f = ci9Var;
        this.g = c220Var;
        this.h = context;
        this.i = function2;
        this.j = function3;
        this.k = function4;
        this.l = function5;
        this.c = z;
        this.m = b120Var;
        this.n = function6;
    }
}
