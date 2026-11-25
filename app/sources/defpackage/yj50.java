package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yj50 implements nm50 {
    public final /* synthetic */ byte a;
    public final boolean b;

    public /* synthetic */ yj50(boolean z, byte b) {
        this.a = b;
        this.b = z;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        switch (this.a) {
            case 2:
                ((k050) obj).b.putBoolean("is_gbid", this.b);
                break;
        }
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        byte b = this.a;
        boolean z = this.b;
        switch (b) {
            case 0:
                ((k050) obj).a.putString("adid_p", true != z ? "0" : "1");
                break;
            case 1:
                ((k050) obj).a.putBoolean("ibrr", z);
                break;
            case 2:
                ((k050) obj).a.putBoolean("is_gbid", z);
                break;
            default:
                k050 k050Var = (k050) obj;
                if (z) {
                    k050Var.a.putBoolean("sdk_prefetch", true);
                }
                break;
        }
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void d(Object obj) {
    }

    private final /* synthetic */ void e(Object obj) {
    }
}
