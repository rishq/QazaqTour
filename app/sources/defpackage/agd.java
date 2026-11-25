package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class agd implements jdu {
    public static final agd a = new agd();

    @Override // defpackage.jdu
    public final o7l a(float f, o7l o7lVar, boolean z) {
        if (f <= 0.0d) {
            emg.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return o7lVar.d(new uvh(f, true));
    }

    @Override // defpackage.jdu
    public final o7l b(o7l o7lVar, ja3 ja3Var) {
        return new tf20(ja3Var);
    }
}
