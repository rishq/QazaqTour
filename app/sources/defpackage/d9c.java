package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d9c extends m030 {
    public static final /* synthetic */ int p = 0;
    public boolean o;

    public static final void g(d9c d9cVar) {
        super.cancel();
    }

    @Override // defpackage.m030
    public final Bundle c(String str) {
        Bundle bundleR0 = bb20.r0(Uri.parse(str).getQuery());
        String string = bundleR0.getString("bridge_args");
        bundleR0.remove("bridge_args");
        if (!bb20.c0(string)) {
            try {
                bundleR0.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", kp3.a(new JSONObject(string)));
            } catch (JSONException unused) {
                y8c y8cVar = y8c.a;
            }
        }
        String string2 = bundleR0.getString("method_results");
        bundleR0.remove("method_results");
        if (!bb20.c0(string2)) {
            try {
                bundleR0.putBundle("com.facebook.platform.protocol.RESULT_ARGS", kp3.a(new JSONObject(string2)));
            } catch (JSONException unused2) {
                y8c y8cVar2 = y8c.a;
            }
        }
        bundleR0.remove("version");
        bundleR0.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", dml.h());
        return bundleR0;
    }

    @Override // defpackage.m030, android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        l030 l030Var = this.e;
        if (!this.l || this.j || l030Var == null || !l030Var.isShown()) {
            super.cancel();
        } else {
            if (this.o) {
                return;
            }
            this.o = true;
            l030Var.loadUrl(Intrinsics.j("(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();", "javascript:"));
            new Handler(Looper.getMainLooper()).postDelayed(new ig5(this, (byte) 26), 1500L);
        }
    }
}
