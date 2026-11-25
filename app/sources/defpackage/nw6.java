package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.canhub.cropper.CropImageActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class nw6 implements DialogInterface.OnKeyListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nw6(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                CropImageActivity cropImageActivity = (CropImageActivity) obj;
                int i2 = CropImageActivity.j;
                if (i == 4 && keyEvent.getAction() == 1) {
                    cropImageActivity.u();
                    cropImageActivity.finish();
                }
                return true;
            default:
                gj30 gj30Var = (gj30) obj;
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                WebView webView = gj30Var.d;
                if (webView == null || !webView.canGoBack()) {
                    ai3 ai3Var = gj30Var.c;
                    if (ai3Var == null) {
                        return true;
                    }
                    ai3Var.dismiss();
                    return true;
                }
                WebView webView2 = gj30Var.d;
                if (webView2 == null) {
                    return true;
                }
                webView2.goBack();
                return true;
        }
    }
}
