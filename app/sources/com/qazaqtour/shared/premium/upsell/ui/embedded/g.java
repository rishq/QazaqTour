package com.qazaqtour.shared.premium.upsell.ui.embedded;

import defpackage.c6a;
import defpackage.dfh;
import defpackage.f6s;
import defpackage.lom;
import defpackage.mom;
import defpackage.o7l;
import defpackage.psi;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.sbe;
import defpackage.szr;
import defpackage.wce;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static final g a = new g();

    public final void a(mom momVar, o7l o7lVar, rk5 rk5Var, int i) {
        momVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1149360862);
        int i2 = (wceVar.h(momVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            NavigatorSelectRouteUpsell$Type navigatorSelectRouteUpsell$Type = NavigatorSelectRouteUpsell$Type.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = lom.b;
                wceVar.R0(objO0);
            }
            c6a.b(navigatorSelectRouteUpsell$Type, (Function2) ((dfh) objO0), szr.K(-1137154400, wceVar, new sbe(momVar, o7lVar, (byte) 24)), wceVar, 438);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) this, (Object) momVar, (Object) o7lVar, i, (byte) 21);
        }
    }
}
