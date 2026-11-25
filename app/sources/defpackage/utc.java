package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class utc implements zhe {
    public static final utc a;
    private static final emv descriptor;

    static {
        utc utcVar = new utc();
        a = utcVar;
        qjq qjqVar = new qjq("com.alltrails.feature.pets.data.retrofit.FetchTaggedPetsResponse.PetResponse", utcVar, 5);
        qjqVar.k("id", false);
        qjqVar.k("name", false);
        qjqVar.k("petType", true);
        qjqVar.k("profilePhoto", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, cn3.V(gdxVar), cn3.V(auc.a), cn3.V(rtc.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ttc ttcVar;
        cuc cucVar;
        int i;
        String str;
        long j;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            String str3 = (String) ut3Var.l(emvVar, 2, gdx.a);
            cuc cucVar2 = (cuc) ut3Var.l(emvVar, 3, auc.a);
            ttcVar = (ttc) ut3Var.l(emvVar, 4, rtc.a);
            cucVar = cucVar2;
            i = 31;
            str = str3;
            j = jO;
            str2 = strB;
        } else {
            boolean z = true;
            long jR = 0;
            ttc ttcVar2 = null;
            cuc cucVar3 = null;
            int i2 = 0;
            String str4 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    str4 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    cucVar3 = (cuc) zk5VarB.l(emvVar, 3, auc.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    ttcVar2 = (ttc) zk5VarB.l(emvVar, 4, rtc.a);
                    i2 |= 16;
                }
            }
            ttcVar = ttcVar2;
            cucVar = cucVar3;
            i = i2;
            str = str4;
            j = jR;
            str2 = strJ;
        }
        zk5VarB.a(emvVar);
        return new wtc(i, j, str2, str, cucVar, ttcVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wtc wtcVar = (wtc) obj;
        wtcVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = wtcVar.a;
        ttc ttcVar = wtcVar.e;
        cuc cucVar = wtcVar.d;
        String str = wtcVar.c;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.p(emvVar, 1, wtcVar.b);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || cucVar != null) {
            bl5VarB.q(emvVar, 3, auc.a, cucVar);
        }
        if (bl5VarB.e(emvVar) || ttcVar != null) {
            bl5VarB.q(emvVar, 4, rtc.a, ttcVar);
        }
        bl5VarB.a(emvVar);
    }
}
