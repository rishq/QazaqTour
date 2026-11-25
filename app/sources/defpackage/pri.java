package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pri {
    public final bvt a;
    public final hd8 b = new hd8((byte) 3);
    public final za5 c = new za5((byte) 14);
    public final za5 d = new za5((byte) 15);

    public pri(bvt bvtVar) {
        this.a = bvtVar;
    }

    public final void a(uri uriVar) {
        uriVar.getClass();
        khg.x0(this.a, false, true, new ori(this, uriVar, (byte) 1));
    }

    public final List b() {
        return (List) khg.x0(this.a, true, false, new y5i((byte) 27));
    }

    public final uri c(String str) {
        str.getClass();
        return (uri) khg.x0(this.a, true, false, new zac(str, (byte) 22));
    }

    public final uri d(long j) {
        return (uri) khg.x0(this.a, true, false, new jc8(j, (byte) 20));
    }

    public final uri e(long j) {
        return (uri) khg.x0(this.a, true, false, new jc8(j, (byte) 19));
    }

    public final dgd f() {
        y5i y5iVar = new y5i((byte) 26);
        return mwr.F(this.a, false, new String[]{"lifelines"}, y5iVar);
    }

    public final long g(uri uriVar) {
        return ((Number) khg.x0(this.a, false, true, new ori(this, uriVar, (byte) 0))).longValue();
    }

    public final int h(uri uriVar) {
        return ((Number) khg.x0(this.a, false, true, new ori(this, uriVar, (byte) 2))).intValue();
    }
}
