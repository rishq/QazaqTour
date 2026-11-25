package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kdu implements jdu {
    public static final kdu a = new kdu();

    @Override // defpackage.jdu
    public final o7l a(float f, o7l o7lVar, boolean z) {
        if (f <= 0.0d) {
            emg.a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return o7lVar.d(new uvh(f, z));
    }

    @Override // defpackage.jdu
    public final o7l b(o7l o7lVar, ja3 ja3Var) {
        return o7lVar.d(new tf20(ja3Var));
    }
}
