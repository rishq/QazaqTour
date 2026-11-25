package defpackage;

import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bda implements zhe {
    public static final bda a;
    private static final emv descriptor;

    static {
        bda bdaVar = new bda();
        a = bdaVar;
        qjq qjqVar = new qjq("com.alltrails.landmark.lens.data.service.EndpointExploreLandmarks.ArFinderLandmarksRequestApiModel", bdaVar, 3);
        qjqVar.k(MapboxMap.QFE_LIMIT, false);
        qjqVar.k("page", false);
        qjqVar.k("location", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{sugVar, sugVar, dda.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ida idaVar;
        int i;
        int iK;
        int iK2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            iK = ut3Var.k();
            iK2 = ut3Var.k();
            idaVar = (ida) ut3Var.A(emvVar, 2, dda.a, null);
            i = 7;
        } else {
            boolean z = true;
            ida idaVar2 = null;
            int i2 = 0;
            int iN = 0;
            int iN2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    iN = zk5VarB.n(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    iN2 = zk5VarB.n(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    idaVar2 = (ida) zk5VarB.A(emvVar, 2, dda.a, idaVar2);
                    i2 |= 4;
                }
            }
            idaVar = idaVar2;
            i = i2;
            iK = iN;
            iK2 = iN2;
        }
        zk5VarB.a(emvVar);
        return new jda(i, iK, iK2, idaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jda jdaVar = (jda) obj;
        jdaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.B(0, jdaVar.a, emvVar);
        bl5VarB.B(1, jdaVar.b, emvVar);
        bl5VarB.k(emvVar, 2, dda.a, jdaVar.c);
        bl5VarB.a(emvVar);
    }
}
