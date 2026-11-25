package com.alltrails.shared.premium.upsell.ui.embedded;

import defpackage.c6a;
import defpackage.dfh;
import defpackage.f6s;
import defpackage.gh5;
import defpackage.j0m;
import defpackage.j2m;
import defpackage.k2m;
import defpackage.l7l;
import defpackage.l9;
import defpackage.n2m;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.sbe;
import defpackage.szr;
import defpackage.voh;
import defpackage.wce;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final e a = new e();

    public final void a(n2m n2mVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        n2mVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(381750953);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(n2mVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(l7l.b) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            NavigatorAlongTheTrailUpsell$Type navigatorAlongTheTrailUpsell$Type = NavigatorAlongTheTrailUpsell$Type.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = j2m.b;
                wceVar.R0(objO0);
            }
            c6a.b(navigatorAlongTheTrailUpsell$Type, (Function2) ((dfh) objO0), szr.K(1389494123, wceVar, new sbe(n2mVar, gh5Var)), wceVar, 438);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m(this, n2mVar, gh5Var, i);
        }
    }

    public final void b(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(132290462);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            NavigatorAlongTheTrailUpsell$Type navigatorAlongTheTrailUpsell$Type = NavigatorAlongTheTrailUpsell$Type.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = k2m.b;
                wceVar.R0(objO0);
            }
            c6a.b(navigatorAlongTheTrailUpsell$Type, (Function2) ((dfh) objO0), szr.K(762025184, wceVar, new l9(gh5Var, (byte) 6)), wceVar, 438);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(this, gh5Var, i, (byte) 29);
        }
    }
}
