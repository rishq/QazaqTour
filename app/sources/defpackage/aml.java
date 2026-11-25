package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aml extends cml {
    public final /* synthetic */ byte b;

    public /* synthetic */ aml(byte b) {
        this.b = b;
    }

    @Override // defpackage.cml
    public final String b() {
        switch (this.b) {
            case 0:
                return null;
            case 1:
                return "com.facebook.katana.ProxyAuth";
            case 2:
                return null;
            default:
                return "com.facebook.katana.ProxyAuth";
        }
    }

    @Override // defpackage.cml
    public final String c() {
        switch (this.b) {
            case 0:
                return "com.facebook.arstudio.player";
            case 1:
                return "com.facebook.katana";
            case 2:
                return "com.facebook.orca";
            default:
                return "com.facebook.wakizashi";
        }
    }

    @Override // defpackage.cml
    public void e() {
        switch (this.b) {
            case 1:
                if (y8c.a().getApplicationInfo().targetSdkVersion >= 30) {
                    Log.w(qp6.a.contains(dml.class) ? null : "dml", "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
                }
                break;
        }
    }
}
