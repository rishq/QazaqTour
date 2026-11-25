package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lny {
    public final fqd a;
    public final j39 b;
    public final huh c;
    public final hys d = new hys((byte) 12);

    public lny(fqd fqdVar, j39 j39Var, huh huhVar) {
        this.a = fqdVar;
        this.b = j39Var;
        this.c = huhVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    public static eny a(lny lnyVar, String str, ioy ioyVar, int i, long j, int i2) {
        eny enyVar;
        eny enyVar2;
        int i3 = (i2 & 4) != 0 ? 1 : 2;
        boolean z = (i2 & 8) != 0;
        int iH = Integer.MAX_VALUE;
        int i4 = (i2 & 16) != 0 ? Integer.MAX_VALUE : i;
        long jB = (i2 & 32) != 0 ? e96.b(0, 0, 0, 0, 15) : j;
        huh huhVar = lnyVar.c;
        j39 j39Var = lnyVar.b;
        fqd fqdVar = lnyVar.a;
        lnyVar.getClass();
        vf1 vf1Var = new vf1(str);
        y9a y9aVar = y9a.b;
        hys hysVar = lnyVar.d;
        dny dnyVar = new dny(vf1Var, ioyVar, y9aVar, i4, z, i3, j39Var, huhVar, fqdVar, jB);
        if (hysVar != null) {
            ku3 ku3Var = new ku3(dnyVar);
            onj onjVar = (onj) hysVar.c;
            if (onjVar != null) {
                enyVar2 = (eny) onjVar.c(ku3Var);
            } else if (Intrinsics.f((ku3) hysVar.d, ku3Var)) {
                enyVar2 = (eny) hysVar.e;
            } else {
                enyVar = null;
            }
            if (enyVar2 == null || enyVar2.b.a.b()) {
                enyVar = null;
            } else {
                enyVar = enyVar2;
            }
        } else {
            enyVar = null;
        }
        if (enyVar != null) {
            tel telVar = enyVar.b;
            return new eny(dnyVar, telVar, e96.d(jB, (((long) ((int) Math.ceil(telVar.e))) & 4294967295L) | (((long) ((int) Math.ceil(telVar.d))) << 32)));
        }
        g7 g7Var = new g7(vf1Var, koy.e(ioyVar, huhVar), y9aVar, j39Var, fqdVar);
        int iJ = b96.j(jB);
        if ((z || i3 == 2) && b96.d(jB)) {
            iH = b96.h(jB);
        }
        int iD = iH;
        int i5 = (z || i3 != 2) ? i4 : 1;
        if (iJ != iD) {
            iD = ixr.d((int) Math.ceil(g7Var.c()), iJ, iD);
        }
        tel telVar2 = new tel(g7Var, a930.D(0, iD, 0, b96.g(jB)), i5, i3);
        eny enyVar3 = new eny(dnyVar, telVar2, e96.d(jB, (((long) ((int) Math.ceil(telVar2.d))) << 32) | (((long) ((int) Math.ceil(telVar2.e))) & 4294967295L)));
        if (hysVar != null) {
            onj onjVar2 = (onj) hysVar.c;
            if (onjVar2 != null) {
                onjVar2.d(new ku3(dnyVar), enyVar3);
                return enyVar3;
            }
            hysVar.d = new ku3(dnyVar);
            hysVar.e = enyVar3;
        }
        return enyVar3;
    }
}
