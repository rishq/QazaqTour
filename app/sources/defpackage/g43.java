package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g43 {
    public static i43 a(String str) {
        str.getClass();
        for (i43 i43Var : i43.values()) {
            if (str.equals(i43Var.getLayerUid())) {
                return i43Var;
            }
        }
        return null;
    }

    public static i43 b() {
        return i43.c;
    }
}
