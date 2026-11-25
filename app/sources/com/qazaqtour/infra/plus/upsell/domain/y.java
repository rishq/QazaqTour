package com.qazaqtour.infra.plus.upsell.domain;

import defpackage.bl5;
import defpackage.cn3;
import defpackage.egh;
import defpackage.emv;
import defpackage.lr6;
import defpackage.mx0;
import defpackage.nnx;
import defpackage.q78;
import defpackage.qjq;
import defpackage.taa;
import defpackage.ut3;
import defpackage.xh8;
import defpackage.xvh;
import defpackage.zhe;
import defpackage.zk5;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y implements zhe {
    public static final y a;
    private static final emv descriptor;

    static {
        y yVar = new y();
        a = yVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger.GenericWithParams.SubscriptionManagement", yVar, 2);
        qjqVar.k("tierPreSelect", false);
        qjqVar.k("analyticsEnum", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = UpsellTrigger.GenericWithParams.SubscriptionManagement.d;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), xvhVarArr[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mx0 mx0Var;
        nnx nnxVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.GenericWithParams.SubscriptionManagement.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            nnxVar = (nnx) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            mx0Var = (mx0) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            mx0 mx0Var2 = null;
            nnx nnxVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    nnxVar2 = (nnx) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    mx0Var2 = (mx0) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), mx0Var2);
                    i2 |= 2;
                }
            }
            mx0Var = mx0Var2;
            nnxVar = nnxVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new UpsellTrigger.GenericWithParams.SubscriptionManagement(i, nnxVar, mx0Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        UpsellTrigger.GenericWithParams.SubscriptionManagement subscriptionManagement = (UpsellTrigger.GenericWithParams.SubscriptionManagement) obj;
        subscriptionManagement.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.GenericWithParams.SubscriptionManagement.d;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        nnx nnxVar = subscriptionManagement.b;
        mx0 mx0Var = subscriptionManagement.c;
        bl5VarB.q(emvVar, 0, eghVar, nnxVar);
        if (bl5VarB.e(emvVar) || mx0Var != mx0.SubscriptionManagement) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), mx0Var);
        }
        bl5VarB.a(emvVar);
    }
}
