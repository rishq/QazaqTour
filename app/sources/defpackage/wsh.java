package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wsh implements zhe {
    public static final wsh a;
    private static final emv descriptor;

    static {
        wsh wshVar = new wsh();
        a = wshVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.parser.LayerJson", wshVar, 3);
        qjqVar.k(LinkHeader.Parameters.Type, false);
        qjqVar.k("source-layer", false);
        qjqVar.k("paint", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(y1p.a);
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, eghVarV};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        a2p a2pVar;
        int i;
        String strB;
        String strB2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            strB2 = ut3Var.B();
            a2pVar = (a2p) ut3Var.l(emvVar, 2, y1p.a);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            a2p a2pVar2 = null;
            String strJ = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    a2pVar2 = (a2p) zk5VarB.l(emvVar, 2, y1p.a);
                    i2 |= 4;
                }
            }
            a2pVar = a2pVar2;
            i = i2;
            strB = strJ;
            strB2 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new ysh(i, strB, strB2, a2pVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ysh yshVar = (ysh) obj;
        yshVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = yshVar.a;
        a2p a2pVar = yshVar.c;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, yshVar.b);
        if (bl5VarB.e(emvVar) || a2pVar != null) {
            bl5VarB.q(emvVar, 2, y1p.a, a2pVar);
        }
        bl5VarB.a(emvVar);
    }
}
