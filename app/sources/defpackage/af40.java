package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class af40 implements iz50 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;

    public /* synthetic */ af40(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // defpackage.iz50
    public final Object apply(Object obj) {
        byte b = this.a;
        String strReplace = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ze40 ze40Var = if40.a;
                if (str == null) {
                    return strReplace;
                }
                if (((Boolean) bc40.f.e()).booleanValue()) {
                    String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                    String host = Uri.parse(strReplace).getHost();
                    for (int i = 0; i < 3; i++) {
                        if (!host.endsWith(strArr[i])) {
                        }
                    }
                    return strReplace;
                }
                String str2 = (String) bc40.a.e();
                String str3 = (String) bc40.b.e();
                if (!TextUtils.isEmpty(str2)) {
                    strReplace = strReplace.replace(str2, str);
                }
                if (TextUtils.isEmpty(str3)) {
                    return strReplace;
                }
                Uri uri = Uri.parse(strReplace);
                return TextUtils.isEmpty(uri.getQueryParameter(str3)) ? uri.buildUpon().appendQueryParameter(str3, str).toString() : strReplace;
            case 1:
                Throwable th = (Throwable) obj;
                ze40 ze40Var2 = if40.a;
                if (((Boolean) bc40.i.e()).booleanValue()) {
                    g470.A.g.h("prepareClickUrl.attestation2", th);
                }
                return strReplace;
            case 2:
                return new w750(strReplace, (yc40) obj);
            default:
                Throwable th2 = (Throwable) obj;
                gl50 gl50Var = hm50.k;
                zvz.T("Error calling adapter: ".concat(String.valueOf(strReplace)));
                if (((Boolean) qb40.d.c.a(xa40.Dc)).booleanValue()) {
                    g470.A.g.g("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(strReplace)), th2);
                    return null;
                }
                g470.A.g.h("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(strReplace)), th2);
                return null;
        }
    }
}
