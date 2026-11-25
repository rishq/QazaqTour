package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i120 {
    public static final r020.b a(x120 x120Var) {
        x120Var.getClass();
        int i = h120.a[x120Var.ordinal()];
        if (i == 1) {
            return r020.b.Map;
        }
        if (i == 2) {
            return r020.b.Trail;
        }
        if (i == 3) {
            return r020.b.Recording;
        }
        k530.a();
        return null;
    }
}
