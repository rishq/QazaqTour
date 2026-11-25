package com.alltrails.infra.plus.upsell.domain;

import defpackage.bl5;
import defpackage.egh;
import defpackage.emv;
import defpackage.ig3;
import defpackage.lr6;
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
public final /* synthetic */ class c implements zhe {
    public static final c a;
    private static final emv descriptor;

    static {
        c cVar = new c();
        a = cVar;
        qjq qjqVar = new qjq("com.alltrails.infra.plus.upsell.domain.UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap", cVar, 2);
        qjqVar.k("wentOffline", false);
        qjqVar.k("behavioralTrigger", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ig3.a, UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap.d[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        UpsellTrigger.Behavioral behavioral;
        int i;
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            zV = ut3Var.v();
            behavioral = (UpsellTrigger.Behavioral) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            int i2 = 0;
            boolean zE = false;
            boolean z = true;
            UpsellTrigger.Behavioral behavioral2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    zE = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    behavioral2 = (UpsellTrigger.Behavioral) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), behavioral2);
                    i2 |= 2;
                }
            }
            behavioral = behavioral2;
            i = i2;
            zV = zE;
        }
        zk5VarB.a(emvVar);
        return new UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap(i, zV, behavioral);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap postNavCachedOfflineMap = (UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap) obj;
        postNavCachedOfflineMap.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = UpsellTrigger.BehavioralWithParams.PostNavCachedOfflineMap.d;
        boolean z = postNavCachedOfflineMap.b;
        UpsellTrigger.Behavioral behavioral = postNavCachedOfflineMap.c;
        bl5VarB.j(emvVar, 0, z);
        if (bl5VarB.e(emvVar) || behavioral != UpsellTrigger.Behavioral.PostNavCachedOfflineMap) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), behavioral);
        }
        bl5VarB.a(emvVar);
    }
}
