package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import co.datadome.sdk.DataDomeWebView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k78 extends swd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ k78(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // defpackage.swd
    public void a(y yVar, Fragment fragment) {
        switch (this.a) {
            case 0:
                DataDomeWebView dataDomeWebView = (DataDomeWebView) this.b;
                String str = dataDomeWebView.e;
                str.getClass();
                dataDomeWebView.e(str);
                break;
        }
    }

    @Override // defpackage.swd
    public final void b(y yVar, Fragment fragment) {
        View view;
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                DataDomeWebView dataDomeWebView = (DataDomeWebView) callback;
                String str = dataDomeWebView.e;
                str.getClass();
                dataDomeWebView.e(str);
                break;
            default:
                try {
                    if (fragment.isAdded() && !fragment.isDetached() && (view = fragment.getView()) != null && view.isAttachedToWindow()) {
                        si30 si30Var = si30.a;
                        pi30 pi30Var = pi30.b;
                        si30.c("Activity state changed (" + String.valueOf(fragment.getLifecycle().b()) + ") for: " + fragment, null, 0, 6);
                        pi30.i((Activity) callback);
                        break;
                    }
                } catch (Exception e) {
                    si30 si30Var2 = si30.a;
                    si30.c(rr4.l("Error notifying listener: ", e.getMessage()), ezw.ERROR, 0, 4);
                }
                break;
        }
    }
}
