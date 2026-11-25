package defpackage;

import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qoj implements wtj {
    public static final v2y c = myh.b(new v5j((byte) 14));
    public final w7i b;

    public qoj(xak xakVar, w7i w7iVar) {
        xakVar.getClass();
        this.b = w7iVar;
    }

    @Override // defpackage.wtj
    public final void a(Style style) {
        pi9 pi9Var = pi9.a;
        ln1.f0(this.b, boj.a, null, new poj(style, null, (byte) 0), 2);
    }

    @Override // defpackage.wtj
    public final void b(Style style) {
        pi9 pi9Var = pi9.a;
        ln1.f0(this.b, boj.a, null, new poj(style, null, (byte) 1), 2);
    }
}
