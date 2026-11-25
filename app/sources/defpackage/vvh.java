package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vvh extends n7l implements v3p {
    public float p;
    public boolean q;

    @Override // defpackage.v3p
    public final Object r(j39 j39Var, Object obj) {
        gdu gduVar = obj instanceof gdu ? (gdu) obj : null;
        if (gduVar == null) {
            gduVar = new gdu();
        }
        gduVar.a = this.p;
        gduVar.b = this.q;
        return gduVar;
    }
}
