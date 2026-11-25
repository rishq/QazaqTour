package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c4d implements dor {
    public final /* synthetic */ byte a;
    public final m930 b;

    public /* synthetic */ c4d(m930 m930Var, byte b) {
        this.a = b;
        this.b = m930Var;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        m930 m930Var = this.b;
        switch (b) {
            case 0:
                a3d a3dVar = (a3d) m930Var.b;
                cn3.C(a3dVar, "Cannot return null from a non-@Nullable @Provides method");
                return a3dVar;
            case 1:
                n3d n3dVar = (n3d) m930Var.c;
                cn3.C(n3dVar, "Cannot return null from a non-@Nullable @Provides method");
                return n3dVar;
            case 2:
                Cfor cfor = (Cfor) m930Var.d;
                cn3.C(cfor, "Cannot return null from a non-@Nullable @Provides method");
                return cfor;
            default:
                Cfor cfor2 = (Cfor) m930Var.e;
                cn3.C(cfor2, "Cannot return null from a non-@Nullable @Provides method");
                return cfor2;
        }
    }
}
