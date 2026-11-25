package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v54 implements pmd {
    public static final v54 a = new v54();
    public static Boolean b;

    @Override // defpackage.pmd
    public final void b(boolean z) {
        b = Boolean.valueOf(z);
    }

    @Override // defpackage.pmd
    public final boolean e() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw u.y("canFocus is read before it is written");
    }
}
