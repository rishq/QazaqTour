package defpackage;

import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uz00 implements egh {
    public final egh a;
    public final egh b;
    public final egh c;
    public final gmv d;

    public uz00(egh eghVar, egh eghVar2, egh eghVar3) {
        eghVar.getClass();
        eghVar2.getClass();
        eghVar3.getClass();
        this.a = eghVar;
        this.b = eghVar2;
        this.c = eghVar3;
        this.d = ut3.T("kotlin.Triple", new emv[0], new tc00(this, (byte) 6));
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        gmv gmvVar = this.d;
        zk5 zk5VarB = xh8Var.b(gmvVar);
        boolean z = zk5VarB instanceof q78;
        egh eghVar = this.c;
        egh eghVar2 = this.b;
        egh eghVar3 = this.a;
        if (z) {
            ut3 ut3Var = (ut3) zk5VarB;
            Object objA = ut3Var.A(gmvVar, 0, eghVar3, null);
            Object objA2 = ut3Var.A(gmvVar, 1, eghVar2, null);
            Object objA3 = ut3Var.A(gmvVar, 2, eghVar, null);
            ut3Var.a(gmvVar);
            return new tz00(objA, objA2, objA3);
        }
        Object obj = cvt.g;
        Object objA4 = obj;
        Object objA5 = objA4;
        Object objA6 = objA5;
        while (true) {
            int iY = zk5VarB.y(gmvVar);
            if (iY == -1) {
                zk5VarB.a(gmvVar);
                if (objA4 == obj) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objA5 == obj) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objA6 != obj) {
                    return new tz00(objA4, objA5, objA6);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iY == 0) {
                objA4 = zk5VarB.A(gmvVar, 0, eghVar3, null);
            } else if (iY == 1) {
                objA5 = zk5VarB.A(gmvVar, 1, eghVar2, null);
            } else {
                if (iY != 2) {
                    throw new SerializationException(fbu.f(iY, "Unexpected index "));
                }
                objA6 = zk5VarB.A(gmvVar, 2, eghVar, null);
            }
        }
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.d;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tz00 tz00Var = (tz00) obj;
        tz00Var.getClass();
        gmv gmvVar = this.d;
        bl5 bl5VarB = taaVar.b(gmvVar);
        bl5VarB.k(gmvVar, 0, this.a, tz00Var.b);
        bl5VarB.k(gmvVar, 1, this.b, tz00Var.c);
        bl5VarB.k(gmvVar, 2, this.c, tz00Var.d);
        bl5VarB.a(gmvVar);
    }
}
