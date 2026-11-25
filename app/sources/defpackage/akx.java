package defpackage;

import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class akx implements zhe {
    public static final akx a;
    private static final emv descriptor;

    static {
        akx akxVar = new akx();
        a = akxVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.SubscriptionInfo", akxVar, 11);
        qjqVar.k("renewalOrEndDate", false);
        qjqVar.k("subscriptionTier", false);
        qjqVar.k("status", false);
        qjqVar.k("pricingInfo", false);
        qjqVar.k("productId", false);
        qjqVar.k("currentOfferId", true);
        qjqVar.k("lastAppliedOfferId", true);
        qjqVar.k("subscriptionPlatform", false);
        qjqVar.k("startDate", false);
        qjqVar.k("discountSource", true);
        qjqVar.k("isPromo", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = rkx.l;
        ze30 ze30Var = ze30.a;
        gdx gdxVar = gdx.a;
        return new egh[]{ze30Var, xvhVarArr[1].getValue(), xvhVarArr[2].getValue(), fkx.a, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), xvhVarArr[7].getValue(), ze30Var, cn3.V((egh) xvhVarArr[9].getValue()), ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        dkx dkxVar;
        qkx qkxVar;
        ZonedDateTime zonedDateTime;
        ZonedDateTime zonedDateTime2;
        int i;
        smx smxVar;
        nnx nnxVar;
        hkx hkxVar;
        String str;
        String str2;
        boolean zV;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = rkx.l;
        int i2 = 6;
        int i3 = 5;
        char c = 3;
        int i4 = 8;
        hkx hkxVar2 = null;
        if (zk5VarB instanceof q78) {
            ze30 ze30Var = ze30.a;
            ut3 ut3Var = (ut3) zk5VarB;
            ZonedDateTime zonedDateTime3 = (ZonedDateTime) ut3Var.A(emvVar, 0, ze30Var, null);
            nnx nnxVar2 = (nnx) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            qkx qkxVar2 = (qkx) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            hkx hkxVar3 = (hkx) ut3Var.A(emvVar, 3, fkx.a, null);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 6, gdxVar);
            smx smxVar2 = (smx) ut3Var.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), null);
            ZonedDateTime zonedDateTime4 = (ZonedDateTime) ut3Var.A(emvVar, 8, ze30Var, null);
            dkxVar = (dkx) ut3Var.l(emvVar, 9, (egh) xvhVarArr[9].getValue());
            zonedDateTime2 = zonedDateTime4;
            str = str6;
            str2 = str5;
            hkxVar = hkxVar3;
            zV = ut3Var.v();
            str3 = str4;
            nnxVar = nnxVar2;
            smxVar = smxVar2;
            qkxVar = qkxVar2;
            i = 2047;
            zonedDateTime = zonedDateTime3;
        } else {
            int i5 = 2;
            int i6 = 1;
            boolean z = true;
            int i7 = 0;
            boolean zE = false;
            dkx dkxVar2 = null;
            ZonedDateTime zonedDateTime5 = null;
            smx smxVar3 = null;
            nnx nnxVar3 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            qkx qkxVar3 = null;
            ZonedDateTime zonedDateTime6 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        i2 = 6;
                        i3 = 5;
                        i4 = 8;
                        i6 = 1;
                        i5 = 2;
                        break;
                    case 0:
                        zonedDateTime6 = (ZonedDateTime) zk5VarB.A(emvVar, 0, ze30.a, zonedDateTime6);
                        i7 |= 1;
                        i2 = 6;
                        i3 = 5;
                        c = 3;
                        i4 = 8;
                        i6 = 1;
                        i5 = 2;
                        break;
                    case 1:
                        nnxVar3 = (nnx) zk5VarB.A(emvVar, i6, (egh) xvhVarArr[i6].getValue(), nnxVar3);
                        i7 |= 2;
                        i2 = 6;
                        i3 = 5;
                        c = 3;
                        i5 = 2;
                        break;
                    case 2:
                        i7 |= 4;
                        qkxVar3 = (qkx) zk5VarB.A(emvVar, i5, (egh) xvhVarArr[i5].getValue(), qkxVar3);
                        i2 = 6;
                        i3 = 5;
                        c = 3;
                        break;
                    case 3:
                        hkxVar2 = (hkx) zk5VarB.A(emvVar, 3, fkx.a, hkxVar2);
                        i7 |= 8;
                        c = 3;
                        i2 = 6;
                        break;
                    case 4:
                        str9 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i7 |= 16;
                        c = 3;
                        break;
                    case 5:
                        str8 = (String) zk5VarB.l(emvVar, i3, gdx.a);
                        i7 |= 32;
                        c = 3;
                        break;
                    case 6:
                        str7 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i7 |= 64;
                        c = 3;
                        break;
                    case 7:
                        smxVar3 = (smx) zk5VarB.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), smxVar3);
                        i7 |= 128;
                        c = 3;
                        break;
                    case 8:
                        zonedDateTime5 = (ZonedDateTime) zk5VarB.A(emvVar, i4, ze30.a, zonedDateTime5);
                        i7 |= 256;
                        c = 3;
                        break;
                    case 9:
                        dkxVar2 = (dkx) zk5VarB.l(emvVar, 9, (egh) xvhVarArr[9].getValue());
                        i7 |= 512;
                        c = 3;
                        break;
                    case 10:
                        zE = zk5VarB.E(emvVar, 10);
                        i7 |= 1024;
                        c = 3;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            dkxVar = dkxVar2;
            qkxVar = qkxVar3;
            zonedDateTime = zonedDateTime6;
            zonedDateTime2 = zonedDateTime5;
            i = i7;
            smxVar = smxVar3;
            nnxVar = nnxVar3;
            hkxVar = hkxVar2;
            str = str7;
            str2 = str8;
            zV = zE;
            str3 = str9;
        }
        zk5VarB.a(emvVar);
        return new rkx(i, zonedDateTime, nnxVar, qkxVar, hkxVar, str3, str2, str, smxVar, zonedDateTime2, dkxVar, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rkx rkxVar = (rkx) obj;
        rkxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = rkx.l;
        ze30 ze30Var = ze30.a;
        ZonedDateTime zonedDateTime = rkxVar.a;
        boolean z = rkxVar.k;
        dkx dkxVar = rkxVar.j;
        String str = rkxVar.g;
        String str2 = rkxVar.f;
        bl5VarB.k(emvVar, 0, ze30Var, zonedDateTime);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), rkxVar.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), rkxVar.c);
        fkx fkxVar = fkx.a;
        hkx hkxVar = rkxVar.d;
        bl5VarB.k(emvVar, 3, fkxVar, hkxVar);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 4, gdxVar, rkxVar.e);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdxVar, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 6, gdxVar, str);
        }
        bl5VarB.k(emvVar, 7, (egh) xvhVarArr[7].getValue(), rkxVar.h);
        bl5VarB.k(emvVar, 8, ze30Var, rkxVar.i);
        if (bl5VarB.e(emvVar) || dkxVar != null) {
            bl5VarB.q(emvVar, 9, (egh) xvhVarArr[9].getValue(), dkxVar);
        }
        if (bl5VarB.e(emvVar)) {
            bl5VarB.j(emvVar, 10, z);
        } else {
            if (z != ((hkxVar.f == null && hkxVar.e == null) ? false : true)) {
                bl5VarB.j(emvVar, 10, z);
            }
        }
        bl5VarB.a(emvVar);
    }
}
