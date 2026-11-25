package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o9j extends qrh {
    public final String e;

    public o9j(String str) {
        str.getClass();
        this.e = str;
    }

    @Override // defpackage.qrh
    public final String e() {
        return this.e;
    }

    @Override // defpackage.qrh
    public final String f() {
        return "location-indicator";
    }

    public final void h(double d) {
        g(new skr("location-indicator-opacity", Double.valueOf(d)));
    }

    public final void i(String str) {
        g(new skr("top-image", str));
    }
}
