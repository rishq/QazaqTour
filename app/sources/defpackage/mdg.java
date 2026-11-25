package defpackage;

import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mdg extends rsw {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mdg(String str, byte b) {
        super(str);
        this.e = b;
    }

    @Override // defpackage.rsw
    public final String e() {
        switch (this.e) {
            case 0:
                return ContentType.Image.TYPE;
            case 1:
                return "raster-array";
            case 2:
                return "raster";
            default:
                return "vector";
        }
    }
}
