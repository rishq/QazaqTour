package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface mqt {
    public static final /* synthetic */ lqt g = lqt.a;

    static c9j h() {
        g.getClass();
        return szr.w(lqt.b);
    }

    static void q(lvw lvwVar, lbt lbtVar, Exception exc) {
        kvw kvwVar = lvwVar.d;
        g.getClass();
        tfj.h(kvwVar, lqt.b, "Error parsing response error body - " + lbtVar, exc, null, null, 24);
    }

    default void a(lvw lvwVar, int i, int i2, int i3) {
        lvwVar.g(Integer.valueOf(i), "reviews_deleted");
        lvwVar.g(Integer.valueOf(i2), "reviews_retrieved");
        kvw kvwVar = lvwVar.d;
        g.getClass();
        tfj.i(kvwVar, lqt.b, d6e.q(d6e.s(i, i2, "Processed review sync changes: ", " deleted, ", "/"), " retrieved", i3), null, 12);
    }

    default void n(lvw lvwVar, Throwable th) {
        kvw kvwVar = lvwVar.d;
        g.getClass();
        tfj.k(kvwVar, lqt.b, "Error in sync", th, null, null, 24);
    }
}
