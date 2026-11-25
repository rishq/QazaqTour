package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class auo implements zhe {
    public static final auo a;
    private static final emv descriptor;

    static {
        auo auoVar = new auo();
        a = auoVar;
        qjq qjqVar = new qjq("com.alltrails.observations.data.models.PageInfo", auoVar, 5);
        qjqVar.k("itemCount", true);
        qjqVar.k("totalItemCount", true);
        qjqVar.k("hasNextPage", true);
        qjqVar.k("prevCursor", true);
        qjqVar.k("nextCursor", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        egh eghVarV = cn3.V(sugVar);
        egh eghVarV2 = cn3.V(sugVar);
        egh eghVarV3 = cn3.V(ig3.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        String str;
        String str2;
        Boolean bool;
        int i;
        Integer num2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            sug sugVar = sug.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Integer num3 = (Integer) ut3Var.l(emvVar, 0, sugVar);
            Integer num4 = (Integer) ut3Var.l(emvVar, 1, sugVar);
            Boolean bool2 = (Boolean) ut3Var.l(emvVar, 2, ig3.a);
            gdx gdxVar = gdx.a;
            num = num4;
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            str2 = (String) ut3Var.l(emvVar, 4, gdxVar);
            bool = bool2;
            i = 31;
            num2 = num3;
        } else {
            boolean z = true;
            int i2 = 0;
            Integer num5 = null;
            String str3 = null;
            String str4 = null;
            Boolean bool3 = null;
            Integer num6 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    num6 = (Integer) zk5VarB.l(emvVar, 0, sug.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    num5 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    bool3 = (Boolean) zk5VarB.l(emvVar, 2, ig3.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    str3 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                    i2 |= 16;
                }
            }
            num = num5;
            str = str3;
            str2 = str4;
            bool = bool3;
            i = i2;
            num2 = num6;
        }
        zk5VarB.a(emvVar);
        return new fuo(i, num2, num, bool, str, str2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fuo fuoVar = (fuo) obj;
        fuoVar.getClass();
        String str = fuoVar.e;
        String str2 = fuoVar.d;
        Boolean bool = fuoVar.c;
        Integer num = fuoVar.b;
        Integer num2 = fuoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 0, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 1, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 2, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
