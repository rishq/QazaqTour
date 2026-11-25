package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cf40 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw40 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cf40(yw40 yw40Var, String str, byte b) {
        this.a = b;
        this.b = yw40Var;
        this.c = str;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) {
        byte b = this.a;
        String str = this.c;
        yw40 yw40Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                ze40 ze40Var = if40.a;
                return (((Boolean) qb40.d.c.a(xa40.H9)).booleanValue() && yw40Var != null && yw40.b(str)) ? yw40Var.a(str2, ua40.f.e) : ha50.e(str2);
            default:
                yw40Var.e.a(new d660(yw40Var, (Throwable) obj, (byte) 29));
                return ha50.e(str);
        }
    }
}
