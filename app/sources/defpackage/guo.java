package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class guo implements zhe {
    public static final guo a;
    private static final emv descriptor;

    static {
        guo guoVar = new guo();
        a = guoVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.hike.together.data.model.PageInfoApiModel", guoVar, 2);
        qjqVar.k("hasNextPage", true);
        qjqVar.k("nextCursor", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(ig3.a), cn3.V(gdx.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Boolean bool;
        String str;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            bool = (Boolean) ut3Var.l(emvVar, 0, ig3.a);
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            i = 3;
        } else {
            Boolean bool2 = null;
            String str2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    bool2 = (Boolean) zk5VarB.l(emvVar, 0, ig3.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                }
            }
            bool = bool2;
            str = str2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new iuo(i, bool, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iuo iuoVar = (iuo) obj;
        iuoVar.getClass();
        String str = iuoVar.b;
        Boolean bool = iuoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 0, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
