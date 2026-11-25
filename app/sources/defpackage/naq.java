package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class naq implements zhe {
    public static final naq a;
    private static final emv descriptor;

    static {
        naq naqVar = new naq();
        a = naqVar;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.domain.photostory.nav.PhotoStoryKey.PlaceholderPhoto", naqVar, 2);
        qjqVar.k("photoId", false);
        qjqVar.k("thumbHash", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, cn3.V(gdx.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        long jO;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jO = ut3Var.o();
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            i = 3;
        } else {
            boolean z = true;
            long jR = 0;
            String str2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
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
            str = str2;
            i = i2;
            jO = jR;
        }
        zk5VarB.a(emvVar);
        return new paq(i, jO, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        paq paqVar = (paq) obj;
        paqVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, paqVar.a);
        bl5VarB.q(emvVar, 1, gdx.a, paqVar.b);
        bl5VarB.a(emvVar);
    }
}
