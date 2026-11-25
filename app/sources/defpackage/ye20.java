package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum ye20 {
    GET(false, false),
    POST(true, true),
    PUT(true, true),
    DELETE(false, true),
    HEAD(false, false),
    OPTIONS(false, false),
    TRACE(false, false),
    PATCH(true, true);

    public final boolean b;
    public final boolean c;

    ye20(boolean z, boolean z2) {
        if (z && !z2) {
            qfu.e();
            throw null;
        }
        this.b = z;
        this.c = z2;
    }

    public boolean isPermitBody() {
        return this.c;
    }

    public boolean isRequiresBody() {
        return this.b;
    }
}
