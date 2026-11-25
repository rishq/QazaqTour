package com.qazaqtour.shared.premium.upsell.ui.embedded;

import com.qazaqtour.qazaqtour.R;
import defpackage.bpy;
import defpackage.c6a;
import defpackage.dfh;
import defpackage.f6s;
import defpackage.k6a;
import defpackage.l7l;
import defpackage.mnx;
import defpackage.n6a;
import defpackage.qdb;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.s0;
import defpackage.sdb;
import defpackage.szr;
import defpackage.uu1;
import defpackage.wce;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final a a = new a();
    public static final k6a b = new k6a(new n6a(mnx.INSTANCE), new bpy(R.string.explore_fsa_banner_title), new bpy(R.string.explore_fsa_banner_subtitle), new bpy(R.string.explore_fsa_banner_cta));

    public final void a(sdb sdbVar, rk5 rk5Var, int i) {
        int i2;
        sdbVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1554239610);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(sdbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(l7l.b) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ExploreFsaBannerUpsell$Type exploreFsaBannerUpsell$Type = ExploreFsaBannerUpsell$Type.a;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qdb.b;
                wceVar.R0(objO0);
            }
            c6a.b(exploreFsaBannerUpsell$Type, (Function2) ((dfh) objO0), szr.K(1631336312, wceVar, new uu1(sdbVar)), wceVar, 438);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(this, sdbVar, i);
        }
    }
}
