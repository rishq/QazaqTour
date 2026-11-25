package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lol implements egh {
    public final gmv a = ut3.T("androidx.navigation.runtime.NavKey", new emv[0], new t9l((byte) 24));

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) throws ClassNotFoundException {
        gmv gmvVar = this.a;
        zk5 zk5VarB = xh8Var.b(gmvVar);
        Object objA = zk5VarB.A(gmvVar, zk5VarB.y(gmvVar), jq6.g0(tos.a.b(Class.forName(zk5VarB.j(gmvVar, zk5VarB.y(gmvVar))))), null);
        objA.getClass();
        kol kolVar = (kol) objA;
        zk5VarB.a(gmvVar);
        return kolVar;
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return this.a;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kol kolVar = (kol) obj;
        gmv gmvVar = this.a;
        bl5 bl5VarB = taaVar.b(gmvVar);
        bl5VarB.p(gmvVar, 0, kolVar.getClass().getName());
        bl5VarB.k(gmvVar, 1, jq6.g0(tos.a.b(kolVar.getClass())), kolVar);
        bl5VarB.a(gmvVar);
    }
}
