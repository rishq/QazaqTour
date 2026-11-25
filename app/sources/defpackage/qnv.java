package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface qnv {
    Object a();

    default Object b(y20 y20Var) {
        y20Var.getClass();
        if (y20Var instanceof e20) {
            return d();
        }
        if (y20Var instanceof u20) {
            return c();
        }
        if (y20Var instanceof x20) {
            return a();
        }
        k530.a();
        return null;
    }

    Object c();

    Object d();
}
