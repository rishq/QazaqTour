package com.qazaqtour.infra.plus.upsell.domain;

import defpackage.bge;
import defpackage.bl5;
import defpackage.cge;
import defpackage.cn3;
import defpackage.egh;
import defpackage.emv;
import defpackage.ggz;
import defpackage.ig3;
import defpackage.lfe;
import defpackage.lr6;
import defpackage.mx0;
import defpackage.q78;
import defpackage.qjq;
import defpackage.t30;
import defpackage.taa;
import defpackage.ut3;
import defpackage.v30;
import defpackage.xh8;
import defpackage.xvh;
import defpackage.zhe;
import defpackage.zk5;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements zhe {
    public static final k a;
    private static final emv descriptor;

    static {
        k kVar = new k();
        a = kVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta", kVar, 4);
        qjqVar.k("trailId", true);
        qjqVar.k("wentOffline", true);
        qjqVar.k(ggz.FEATURE, true);
        qjqVar.k("analyticsEnum", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(t30.a), cn3.V(ig3.a), cge.a, UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta.f[3].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mx0 mx0Var;
        v30 v30Var;
        bge bgeVar;
        int i;
        Boolean bool;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            v30 v30Var2 = (v30) ut3Var.l(emvVar, 0, t30.a);
            Boolean bool2 = (Boolean) ut3Var.l(emvVar, 1, ig3.a);
            bge bgeVar2 = (bge) ut3Var.A(emvVar, 2, cge.a, null);
            mx0Var = (mx0) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            v30Var = v30Var2;
            bgeVar = bgeVar2;
            i = 15;
            bool = bool2;
        } else {
            boolean z = true;
            int i2 = 0;
            mx0 mx0Var2 = null;
            v30 v30Var3 = null;
            bge bgeVar3 = null;
            Boolean bool3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    v30Var3 = (v30) zk5VarB.l(emvVar, 0, t30.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    bool3 = (Boolean) zk5VarB.l(emvVar, 1, ig3.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    bgeVar3 = (bge) zk5VarB.A(emvVar, 2, cge.a, bgeVar3);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    mx0Var2 = (mx0) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), mx0Var2);
                    i2 |= 8;
                }
            }
            mx0Var = mx0Var2;
            v30Var = v30Var3;
            bgeVar = bgeVar3;
            i = i2;
            bool = bool3;
        }
        zk5VarB.a(emvVar);
        return new UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta(i, v30Var, bool, bgeVar, mx0Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta routeDirectionsEndOfActivityCta = (UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta) obj;
        routeDirectionsEndOfActivityCta.getClass();
        mx0 mx0Var = routeDirectionsEndOfActivityCta.e;
        bge bgeVar = routeDirectionsEndOfActivityCta.d;
        Boolean bool = routeDirectionsEndOfActivityCta.c;
        v30 v30Var = routeDirectionsEndOfActivityCta.b;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.Feature.PaywallWithParams.RouteDirectionsEndOfActivityCta.f;
        if (bl5VarB.e(emvVar) || v30Var != null) {
            bl5VarB.q(emvVar, 0, t30.a, v30Var);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 1, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(bgeVar, lfe.b)) {
            bl5VarB.k(emvVar, 2, cge.a, bgeVar);
        }
        if (bl5VarB.e(emvVar) || mx0Var != mx0.PostNavModal) {
            bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), mx0Var);
        }
        bl5VarB.a(emvVar);
    }
}
