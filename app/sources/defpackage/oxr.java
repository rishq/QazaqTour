package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oxr {
    public final String a;
    public final HashMap b;
    public final HashMap c;

    public oxr(String str) {
        str.getClass();
        this.a = str;
        this.b = new HashMap();
        this.c = new HashMap();
    }

    public final mdg a() {
        mdg mdgVar = new mdg(this.a, (byte) 2);
        mdgVar.d().putAll(this.b);
        mdgVar.f().putAll(this.c);
        return mdgVar;
    }

    public final void b(long j) {
        this.b.put("maxzoom", new skr("maxzoom", uny.e(Long.valueOf(j))));
    }

    public final void c() {
        this.b.put("minzoom", new skr("minzoom", uny.e(0L)));
    }

    public final void d() {
        this.c.put("prefetch-zoom-delta", new skr("prefetch-zoom-delta", uny.e(0L)));
    }

    public final void e() {
        this.b.put("tileSize", new skr("tileSize", uny.e(256L)));
    }
}
