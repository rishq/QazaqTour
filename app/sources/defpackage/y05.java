package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y05 {
    public static final y05 a = new y05();

    public final o7l a(o7l o7lVar, ia3 ia3Var) {
        return o7lVar.d(new e0g(ia3Var));
    }

    public final o7l b(float f, o7l o7lVar, boolean z) {
        if (f <= 0.0d) {
            emg.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return o7lVar.d(new uvh(f, z));
    }
}
