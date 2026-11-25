package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class py2 extends qrh {
    public final /* synthetic */ byte e;
    public final String f;

    public py2(String str, String str2, byte b) {
        this.e = b;
        str.getClass();
        str2.getClass();
        switch (b) {
            case 2:
                this.f = str;
                this.a = str2;
                break;
            case 3:
                this.f = str;
                this.a = str2;
                break;
            case 4:
                this.f = str;
                this.a = str2;
                break;
            case 5:
                this.f = str;
                this.a = str2;
                break;
            case 6:
                this.f = str;
                this.a = str2;
                break;
            case 7:
                this.f = str;
                this.a = str2;
                break;
            default:
                this.f = str;
                this.a = str2;
                break;
        }
    }

    @Override // defpackage.qrh
    public final String e() {
        switch (this.e) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return this.f;
    }

    @Override // defpackage.qrh
    public final String f() {
        switch (this.e) {
            case 0:
                return "background";
            case 1:
                return "clip";
            case 2:
                return "fill-extrusion";
            case 3:
                return "heatmap";
            case 4:
                return "hillshade";
            case 5:
                return "model";
            case 6:
                return "raster";
            case 7:
                return "raster-particle";
            case 8:
                return "sky";
            default:
                return "slot";
        }
    }

    public void h(double d) {
        g(new skr("raster-opacity", Double.valueOf(d)));
    }

    public py2(String str, byte b) {
        this.e = b;
        str.getClass();
        switch (b) {
            case 8:
                this.f = str;
                break;
            case 9:
                this.f = str;
                break;
            default:
                this.f = str;
                break;
        }
    }
}
