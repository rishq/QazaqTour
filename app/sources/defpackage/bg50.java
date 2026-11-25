package defpackage;

import android.app.AlertDialog;
import android.webkit.WebView;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bg50 extends TimerTask {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Timer c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public bg50(f2w f2wVar, vwh vwhVar, Timer timer) {
        this.e = vwhVar;
        this.c = timer;
        this.d = f2wVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Timer timer = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((AlertDialog) obj2).dismiss();
                timer.cancel();
                eu30 eu30Var = (eu30) obj;
                if (eu30Var != null) {
                    eu30Var.n();
                    return;
                }
                return;
            default:
                WebView webView = (WebView) ((f2w) obj2).d;
                boolean z = h130.a;
                if (!k130.f.b()) {
                    throw k130.a();
                }
                h130.a(webView).a.removeWebMessageListener("omidJsSessionService");
                st40 st40Var = ((pt40) ((vwh) obj).c).b;
                rp50 rp50Var = m170.l;
                Objects.requireNonNull(st40Var);
                rp50Var.post(new ot40(st40Var, (byte) 0));
                timer.cancel();
                return;
        }
    }

    public bg50(AlertDialog alertDialog, Timer timer, eu30 eu30Var) {
        this.d = alertDialog;
        this.c = timer;
        this.e = eu30Var;
    }
}
