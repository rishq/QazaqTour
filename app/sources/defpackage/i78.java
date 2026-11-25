package defpackage;

import android.webkit.ValueCallback;
import co.datadome.sdk.DataDomeWebView;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i78 implements ValueCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataDomeWebView b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i78(DataDomeWebView dataDomeWebView, String str, Object obj, byte b) {
        this.a = b;
        this.b = dataDomeWebView;
        this.c = str;
        this.d = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        byte b = this.a;
        Object obj2 = this.d;
        String str = this.c;
        DataDomeWebView dataDomeWebView = this.b;
        switch (b) {
            case 0:
                DataDomeWebView.c(dataDomeWebView, str, (Map) obj2);
                break;
            default:
                DataDomeWebView.d(dataDomeWebView, str, (byte[]) obj2);
                break;
        }
    }
}
