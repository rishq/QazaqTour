package defpackage;

import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p3f implements zhe {
    public static final p3f a;
    private static final emv descriptor;

    static {
        p3f p3fVar = new p3f();
        a = p3fVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.GradientRgb", p3fVar, 2);
        qjqVar.k(MapboxMap.QFE_OFFSET, false);
        qjqVar.k("color", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{fcd.a, gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        float fQ;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            fQ = ut3Var.q();
            strB = ut3Var.B();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            float fX = 0.0f;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    fX = zk5VarB.x(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                }
            }
            strB = strJ;
            fQ = fX;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new r3f(fQ, i, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        r3f r3fVar = (r3f) obj;
        r3fVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.H(emvVar, 0, r3fVar.a);
        bl5VarB.p(emvVar, 1, r3fVar.b);
        bl5VarB.a(emvVar);
    }
}
