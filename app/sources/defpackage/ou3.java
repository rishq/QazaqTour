package defpackage;

import com.mapbox.common.HttpHeaders;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ou3 implements zhe {
    public static final ou3 a;
    private static final emv descriptor;

    static {
        ou3 ou3Var = new ou3();
        a = ou3Var;
        qjq qjqVar = new qjq("io.embrace.android.embracesdk.internal.config.cache.CachedConfiguration", ou3Var, 3);
        qjqVar.k("deviceId", false);
        qjqVar.k(HttpHeaders.ETAG, false);
        qjqVar.k("remoteConfig", false);
        qjqVar.l(new nu3());
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), kys.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mys mysVar;
        int i;
        String str;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            mysVar = (mys) ut3Var.A(emvVar, 2, kys.a, null);
            i = 7;
        } else {
            int i2 = 0;
            boolean z = true;
            mys mysVar2 = null;
            String str2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    mysVar2 = (mys) zk5VarB.A(emvVar, 2, kys.a, mysVar2);
                    i2 |= 4;
                }
            }
            mysVar = mysVar2;
            i = i2;
            str = str2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new qu3(i, strB, str, mysVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qu3 qu3Var = (qu3) obj;
        qu3Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, qu3Var.a);
        bl5VarB.q(emvVar, 1, gdx.a, qu3Var.b);
        bl5VarB.k(emvVar, 2, kys.a, qu3Var.c);
        bl5VarB.a(emvVar);
    }
}
