package defpackage;

import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hy00 implements zhe {
    public static final hy00 a;
    private static final emv descriptor;

    static {
        hy00 hy00Var = new hy00();
        a = hy00Var;
        qjq qjqVar = new qjq("com.alltrails.feature.trip.assistant.data.model.TripPlannerTaskResponse.Completed.Error.ErrorDetail", hy00Var, 2);
        qjqVar.k(LinkHeader.Parameters.Type, true);
        qjqVar.k(ContentType.Message.TYPE, true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            str2 = (String) ut3Var.l(emvVar, 0, gdxVar);
            str = (String) ut3Var.l(emvVar, 1, gdxVar);
            i = 3;
        } else {
            String str3 = null;
            String str4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str4 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    str3 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                }
            }
            str = str3;
            i = i2;
            str2 = str4;
        }
        zk5VarB.a(emvVar);
        return new jy00(i, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jy00 jy00Var = (jy00) obj;
        jy00Var.getClass();
        String str = jy00Var.b;
        String str2 = jy00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
