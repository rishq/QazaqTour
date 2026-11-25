package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.zzaud;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x070 extends AsyncTask {
    public final /* synthetic */ k370 a;

    public /* synthetic */ x070(k370 k370Var) {
        this.a = k370Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        k370 k370Var = this.a;
        try {
            k370Var.i = (x340) k370Var.d.get(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e = e;
            zvz.X("", e);
        } catch (ExecutionException e2) {
            e = e2;
            zvz.X("", e);
        } catch (TimeoutException e3) {
            zvz.X("", e3);
        }
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https://").appendEncodedPath((String) ob40.d.e());
        sb60 sb60Var = k370Var.f;
        builder.appendQueryParameter("query", (String) sb60Var.f);
        builder.appendQueryParameter("pubId", (String) sb60Var.c);
        builder.appendQueryParameter("mappver", (String) sb60Var.h);
        TreeMap treeMap = (TreeMap) sb60Var.e;
        for (String str : treeMap.keySet()) {
            builder.appendQueryParameter(str, (String) treeMap.get(str));
        }
        Uri uriBuild = builder.build();
        x340 x340Var = k370Var.i;
        if (x340Var != null) {
            try {
                uriBuild = x340.d(uriBuild, x340Var.b.b(k370Var.e));
            } catch (zzaud e4) {
                zvz.X("Unable to process ad data", e4);
            }
        }
        return d6e.B(k370Var.q(), "#", uriBuild.getEncodedQuery());
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        String str = (String) obj;
        WebView webView = this.a.g;
        if (webView == null || str == null) {
            return;
        }
        webView.loadUrl(str);
    }
}
