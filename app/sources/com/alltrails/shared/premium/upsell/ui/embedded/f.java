package com.alltrails.shared.premium.upsell.ui.embedded;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import defpackage.g2m;
import defpackage.h2m;
import defpackage.i2m;
import defpackage.k530;
import defpackage.xgc;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final void a(xgc xgcVar, i2m i2mVar) {
        if (xgcVar.i instanceof NavigatorAlongTheTrailUpsell$Type) {
            if (i2mVar.equals(g2m.a) || i2mVar.equals(h2m.a)) {
                xgcVar.F6(UpsellTrigger.Feature.Paywall.ClimbsAndSightsCta);
            } else {
                k530.a();
            }
        }
    }
}
