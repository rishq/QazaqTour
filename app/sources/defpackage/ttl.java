package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ttl implements zhe {
    public static final ttl a;
    private static final emv descriptor;

    static {
        ttl ttlVar = new ttl();
        a = ttlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.TrailDetails", ttlVar, 3);
        qjqVar.k("identifier", false);
        qjqVar.k("dynamicTooltip", false);
        qjqVar.k("action", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = dul.e;
        return new egh[]{xvhVarArr[0].getValue(), cn3.V(gdx.a), cn3.V((egh) xvhVarArr[2].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        plz plzVar;
        cul culVar;
        int i;
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = dul.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            culVar = (cul) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            plzVar = (plz) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            plz plzVar2 = null;
            cul culVar2 = null;
            String str2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    culVar2 = (cul) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), culVar2);
                    i2 |= 1;
                } else if (iY == 1) {
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    plzVar2 = (plz) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                    i2 |= 4;
                }
            }
            plzVar = plzVar2;
            culVar = culVar2;
            i = i2;
            str = str2;
        }
        zk5VarB.a(emvVar);
        return new dul(i, culVar, str, plzVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dul dulVar = (dul) obj;
        dulVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = dul.e;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), dulVar.b);
        bl5VarB.q(emvVar, 1, gdx.a, dulVar.c);
        bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), dulVar.d);
        bl5VarB.a(emvVar);
    }
}
