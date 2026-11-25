package defpackage;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ck8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ File c;

    public /* synthetic */ ck8(File file, byte b) {
        this.b = b;
        this.c = file;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        byte b = this.b;
        File file = this.c;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                WebView webView = new WebView(context);
                webView.getSettings().setAllowFileAccess(true);
                webView.loadUrl(Uri.fromFile(file).toString());
                return webView;
            default:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                new s5d((byte) 2);
                gvp gvpVar = new gvp("SharingWorker", "retrieveCompositeImage");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                FileOutputStream fileOutputStream = new FileOutputStream(file, false);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                fileOutputStream.close();
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                return ddw.f(file);
        }
    }
}
