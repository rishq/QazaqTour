package com.alltrails.infra.plus.upsell.domain;

import defpackage.afe;
import defpackage.bge;
import defpackage.bl5;
import defpackage.cge;
import defpackage.egh;
import defpackage.emv;
import defpackage.ggz;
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
public final /* synthetic */ class m implements zhe {
    public static final m a;
    private static final emv descriptor;

    static {
        m mVar = new m();
        a = mVar;
        qjq qjqVar = new qjq("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta", mVar, 3);
        qjqVar.k("trailId", false);
        qjqVar.k(ggz.FEATURE, true);
        qjqVar.k("analyticsEnum", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{t30.a, cge.a, UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta.e[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mx0 mx0Var;
        v30 v30Var;
        int i;
        bge bgeVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            v30Var = (v30) ut3Var.A(emvVar, 0, t30.a, null);
            bgeVar = (bge) ut3Var.A(emvVar, 1, cge.a, null);
            mx0Var = (mx0) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            mx0 mx0Var2 = null;
            v30 v30Var2 = null;
            bge bgeVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    v30Var2 = (v30) zk5VarB.A(emvVar, 0, t30.a, v30Var2);
                    i2 |= 1;
                } else if (iY == 1) {
                    bgeVar2 = (bge) zk5VarB.A(emvVar, 1, cge.a, bgeVar2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    mx0Var2 = (mx0) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), mx0Var2);
                    i2 |= 4;
                }
            }
            mx0Var = mx0Var2;
            v30Var = v30Var2;
            i = i2;
            bgeVar = bgeVar2;
        }
        zk5VarB.a(emvVar);
        return new UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta(i, v30Var, mx0Var, bgeVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta trailCardLowCellServiceCta = (UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta) obj;
        trailCardLowCellServiceCta.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta.e;
        t30 t30Var = t30.a;
        long j = trailCardLowCellServiceCta.b;
        mx0 mx0Var = trailCardLowCellServiceCta.d;
        bge bgeVar = trailCardLowCellServiceCta.c;
        bl5VarB.k(emvVar, 0, t30Var, new v30(j));
        if (bl5VarB.e(emvVar) || !Intrinsics.f(bgeVar, afe.b)) {
            bl5VarB.k(emvVar, 1, cge.a, bgeVar);
        }
        if (bl5VarB.e(emvVar) || mx0Var != mx0.CellCoverageCallout) {
            bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), mx0Var);
        }
        bl5VarB.a(emvVar);
    }
}
