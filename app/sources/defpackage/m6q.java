package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m6q implements zhe {
    public static final m6q a;
    private static final emv descriptor;

    static {
        m6q m6qVar = new m6q();
        a = m6qVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.envelope.PhotoDto", m6qVar, 3);
        qjqVar.k("id", true);
        qjqVar.k("thumbHash", true);
        qjqVar.k("user", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(ojj.a), cn3.V(gdx.a), cn3.V(pbq.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        rbq rbqVar;
        String str;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            l = (Long) ut3Var.l(emvVar, 0, ojj.a);
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            rbqVar = (rbq) ut3Var.l(emvVar, 2, pbq.a);
            i = 7;
        } else {
            Long l2 = null;
            rbq rbqVar2 = null;
            String str2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l2 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    rbqVar2 = (rbq) zk5VarB.l(emvVar, 2, pbq.a);
                    i2 |= 4;
                }
            }
            l = l2;
            rbqVar = rbqVar2;
            str = str2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new o6q(i, l, str, rbqVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        o6q o6qVar = (o6q) obj;
        o6qVar.getClass();
        rbq rbqVar = o6qVar.c;
        String str = o6qVar.b;
        Long l = o6qVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || rbqVar != null) {
            bl5VarB.q(emvVar, 2, pbq.a, rbqVar);
        }
        bl5VarB.a(emvVar);
    }
}
