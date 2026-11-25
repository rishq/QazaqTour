package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zqw extends auy {
    public final /* synthetic */ byte f;
    public final t7k g;
    public final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqw(t7k t7kVar, String str, byte b) {
        super(qlo.SnowDepthOverlay, t7kVar, str);
        this.f = b;
        switch (b) {
            case 1:
                super(qlo.TemperatureOverlay, t7kVar, str);
                this.g = t7kVar;
                this.h = str;
                break;
            default:
                this.g = t7kVar;
                this.h = str;
                break;
        }
    }

    @Override // defpackage.auy
    public final py2 c(String str, boolean z) {
        byte b = this.f;
        str.getClass();
        switch (b) {
            case 0:
                py2 py2Var = new py2("overlay.snowDepth.".concat(str), "overlay.snowDepth.".concat(str), (byte) 6);
                py2Var.h(z ? 0.55d : 0.0d);
                return py2Var;
            default:
                py2 py2Var2 = new py2("overlay.temperature.".concat(str), "overlay.temperature.".concat(str), (byte) 6);
                py2Var2.h(z ? 0.55d : 0.0d);
                return py2Var2;
        }
    }

    @Override // defpackage.auy
    public final mdg d(String str) {
        byte b = this.f;
        String str2 = this.h;
        str.getClass();
        switch (b) {
            case 0:
                Uri uri = Uri.parse("https://" + str2 + "/wmts/weather/" + str + "/snowDepth/{z}/{x}/{y}.webp");
                uri.getClass();
                String string = uri.buildUpon().appendQueryParameter("snodas", "true").build().toString();
                string.getClass();
                return tb20.B("overlay.snowDepth.".concat(str), new nln(string, (byte) 25));
            default:
                return tb20.B("overlay.temperature.".concat(str), new agy(u.k("https://", str2, "/wmts/weather/", str, "/temperature/{z}/{x}/{y}.webp"), (byte) 1));
        }
    }

    @Override // defpackage.auy
    public final t7k g() {
        byte b = this.f;
        return this.g;
    }
}
