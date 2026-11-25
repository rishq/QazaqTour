package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tr00 implements zhe {
    public static final tr00 a;
    private static final emv descriptor;

    static {
        tr00 tr00Var = new tr00();
        a = tr00Var;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.envelope.TrendingTrailPhotoDto", tr00Var, 3);
        qjqVar.k(a8k.MAP_MARKER_TYPE, true);
        qjqVar.k("trail", true);
        qjqVar.k("attribution", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(m6q.a), cn3.V(wa00.a), cn3.V(gdx.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        o6q o6qVar;
        String str;
        ya00 ya00Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            o6qVar = (o6q) ut3Var.l(emvVar, 0, m6q.a);
            ya00Var = (ya00) ut3Var.l(emvVar, 1, wa00.a);
            str = (String) ut3Var.l(emvVar, 2, gdx.a);
            i = 7;
        } else {
            o6q o6qVar2 = null;
            String str2 = null;
            ya00 ya00Var2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    o6qVar2 = (o6q) zk5VarB.l(emvVar, 0, m6q.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    ya00Var2 = (ya00) zk5VarB.l(emvVar, 1, wa00.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    str2 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                }
            }
            o6qVar = o6qVar2;
            str = str2;
            ya00Var = ya00Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new vr00(i, o6qVar, ya00Var, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vr00 vr00Var = (vr00) obj;
        vr00Var.getClass();
        String str = vr00Var.c;
        ya00 ya00Var = vr00Var.b;
        o6q o6qVar = vr00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || o6qVar != null) {
            bl5VarB.q(emvVar, 0, m6q.a, o6qVar);
        }
        if (bl5VarB.e(emvVar) || ya00Var != null) {
            bl5VarB.q(emvVar, 1, wa00.a, ya00Var);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
