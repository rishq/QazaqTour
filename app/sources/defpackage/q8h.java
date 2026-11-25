package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q8h implements zhe {
    public static final q8h a;
    private static final emv descriptor;

    static {
        q8h q8hVar = new q8h();
        a = q8hVar;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.payload.JsException", q8hVar, 4);
        qjqVar.k("n", false);
        qjqVar.k("m", false);
        qjqVar.k("t", false);
        qjqVar.k("st", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            str2 = (String) ut3Var.l(emvVar, 2, gdxVar);
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            i = 15;
        } else {
            boolean z = true;
            i = 0;
            str = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str7 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i |= 1;
                } else if (iY == 1) {
                    str6 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i |= 2;
                } else if (iY == 2) {
                    str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i |= 8;
                }
            }
            str2 = str5;
            str3 = str6;
            str4 = str7;
        }
        zk5VarB.a(emvVar);
        if (15 != (i & 15)) {
            waj.j0(i, 15, descriptor);
            throw null;
        }
        s8h s8hVar = new s8h();
        s8hVar.a = str4;
        s8hVar.b = str3;
        s8hVar.c = str2;
        s8hVar.d = str;
        return s8hVar;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        s8h s8hVar = (s8h) obj;
        s8hVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 0, gdxVar, s8hVar.a);
        bl5VarB.q(emvVar, 1, gdxVar, s8hVar.b);
        bl5VarB.q(emvVar, 2, gdxVar, s8hVar.c);
        bl5VarB.q(emvVar, 3, gdxVar, s8hVar.d);
        bl5VarB.a(emvVar);
    }
}
