package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ctl implements zhe {
    public static final ctl a;
    private static final emv descriptor;

    static {
        ctl ctlVar = new ctl();
        a = ctlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.RecordingDetail", ctlVar, 10);
        qjqVar.k("identifier", false);
        qjqVar.k("isFreshRecording", false);
        qjqVar.k("newRecordingName", false);
        qjqVar.k("loadedTrailId", false);
        qjqVar.k("shouldSkipReviewFlow", false);
        qjqVar.k("showReviewEdit", false);
        qjqVar.k("isDeepLink", false);
        qjqVar.k("showMemory", false);
        qjqVar.k("tagalongInvitationHash", false);
        qjqVar.k("mapSlug", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        gdx gdxVar = gdx.a;
        return new egh[]{etl.l[0].getValue(), ig3Var, cn3.V(gdxVar), cn3.V(ojj.a), ig3Var, ig3Var, ig3Var, ig3Var, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        tcs tcsVar;
        String str;
        int i;
        Long l;
        String str2;
        String str3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = etl.l;
        int i2 = 9;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            tcs tcsVar2 = (tcs) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            boolean zV = ut3Var.v();
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 2, gdxVar);
            Long l2 = (Long) ut3Var.l(emvVar, 3, ojj.a);
            boolean zV2 = ut3Var.v();
            boolean zV3 = ut3Var.v();
            boolean zV4 = ut3Var.v();
            boolean zV5 = ut3Var.v();
            String str5 = (String) ut3Var.l(emvVar, 8, gdxVar);
            tcsVar = tcsVar2;
            str = (String) ut3Var.l(emvVar, 9, gdxVar);
            i = 1023;
            l = l2;
            str2 = str5;
            str3 = str4;
            z = zV;
            z2 = zV2;
            z3 = zV3;
            z4 = zV4;
            z5 = zV5;
        } else {
            boolean z6 = true;
            int i3 = 0;
            boolean zE = false;
            boolean zE2 = false;
            boolean zE3 = false;
            boolean zE4 = false;
            boolean zE5 = false;
            tcs tcsVar3 = null;
            String str6 = null;
            Long l3 = null;
            String str7 = null;
            String str8 = null;
            while (z6) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z6 = false;
                        continue;
                    case 0:
                        tcsVar3 = (tcs) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), tcsVar3);
                        i3 |= 1;
                        break;
                    case 1:
                        zE = zk5VarB.E(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        str8 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        l3 = (Long) zk5VarB.l(emvVar, 3, ojj.a);
                        i3 |= 8;
                        break;
                    case 4:
                        zE2 = zk5VarB.E(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        zE3 = zk5VarB.E(emvVar, 5);
                        i3 |= 32;
                        break;
                    case 6:
                        zE4 = zk5VarB.E(emvVar, 6);
                        i3 |= 64;
                        break;
                    case 7:
                        zE5 = zk5VarB.E(emvVar, 7);
                        i3 |= 128;
                        break;
                    case 8:
                        str7 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                        i3 |= 256;
                        continue;
                    case 9:
                        str6 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 512;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 9;
            }
            tcsVar = tcsVar3;
            str = str6;
            i = i3;
            l = l3;
            str2 = str7;
            str3 = str8;
            z = zE;
            z2 = zE2;
            z3 = zE3;
            z4 = zE4;
            z5 = zE5;
        }
        zk5VarB.a(emvVar);
        return new etl(i, tcsVar, z, str3, l, z2, z3, z4, z5, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        etl etlVar = (etl) obj;
        etlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) etl.l[0].getValue(), etlVar.b);
        bl5VarB.j(emvVar, 1, etlVar.c);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 2, gdxVar, etlVar.d);
        bl5VarB.q(emvVar, 3, ojj.a, etlVar.e);
        bl5VarB.j(emvVar, 4, etlVar.f);
        bl5VarB.j(emvVar, 5, etlVar.g);
        bl5VarB.j(emvVar, 6, etlVar.h);
        bl5VarB.j(emvVar, 7, etlVar.i);
        bl5VarB.q(emvVar, 8, gdxVar, etlVar.j);
        bl5VarB.q(emvVar, 9, gdxVar, etlVar.k);
        bl5VarB.a(emvVar);
    }
}
