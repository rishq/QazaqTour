package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fs8 {
    public final /* synthetic */ gw7 a;

    public fs8(gw7 gw7Var) {
        this.a = gw7Var;
    }

    public static void a(fs8 fs8Var, float f, long j, long j2, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 8) != 0) {
            j2 = 0;
        }
        ((yvq) fs8Var.a.c).invoke(Float.valueOf(f), new z1o(j), Float.valueOf(0.0f), new z1o(j2));
    }
}
