package com.alltrails.shared.premium.upsell.ui.embedded;

import defpackage.c6a;
import defpackage.clo;
import defpackage.eer;
import defpackage.f6s;
import defpackage.f8q;
import defpackage.fer;
import defpackage.fhv;
import defpackage.jhv;
import defpackage.l7l;
import defpackage.o0o;
import defpackage.o7l;
import defpackage.q2j;
import defpackage.qk5;
import defpackage.rk5;
import defpackage.wce;
import defpackage.y5a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static final i a = new i();

    public final void a(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(333469434);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            fhv fhvVarD = c6a.d(ProfilePremiumBannerUpsell$Type.a, wceVar, 6);
            fer ferVar = (fer) ((y5a) fhvVarD.b.getValue());
            jhv jhvVar = fhvVarD.a;
            eer eerVar = ferVar instanceof eer ? (eer) ferVar : null;
            if (eerVar == null) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new f8q(this, i, (byte) 14);
                    return;
                }
                return;
            }
            boolean zJ = wceVar.j(jhvVar) | wceVar.h(eerVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new o0o(jhvVar, eerVar, (byte) 29);
                wceVar.R0(objO0);
            }
            q2j.q(eerVar, (Function0) objO0, 0.0f, wceVar, 384);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new clo(this, o7lVar, i, (byte) 24);
        }
    }
}
