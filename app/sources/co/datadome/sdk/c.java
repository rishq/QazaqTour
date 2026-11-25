package co.datadome.sdk;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import defpackage.g7;
import defpackage.rj30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends BroadcastReceiver {
    public final DataDomeSDKListener a;
    public final /* synthetic */ d b;

    public c(d dVar, DataDomeSDKListener dataDomeSDKListener) {
        this.b = dVar;
        this.a = dataDomeSDKListener;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("captcha_result", 0);
        DataDomeSDKListener dataDomeSDKListener = this.a;
        if (intExtra == -1) {
            d dVar = this.b;
            dVar.n.set(false);
            String stringExtra = intent.getStringExtra("cookie");
            String stringExtra2 = intent.getStringExtra("captcha_url");
            String stringExtra3 = intent.getStringExtra("request_url");
            Log.i("DataDome", "Did resolve challenge with cookie " + stringExtra);
            dVar.s.clear();
            dVar.j(stringExtra);
            if (!TextUtils.isEmpty(stringExtra3)) {
                Boolean boolIsValidCookie = DataDomeUtils.isValidCookie(stringExtra);
                boolIsValidCookie.getClass();
                if (boolIsValidCookie.booleanValue()) {
                    try {
                        CookieManager.getInstance().setCookie(stringExtra3, stringExtra);
                    } catch (Exception e) {
                        Log.e("DataDome", "Failed to sync cookie to WebView:", e);
                    }
                }
            }
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onCaptchaDismissed();
                dataDomeSDKListener.onCaptchaSuccess();
            }
            dVar.logEvent(DataDomeSDK.Events.CAPTCHA_SUCCESS.getEvent("sdk"));
            rj30.a("Challenge succeed with url " + stringExtra2);
            if (dVar.a.booleanValue()) {
                d.resetHandlingResponseInProgress();
                Intent intent2 = new Intent();
                intent2.setAction("co.datadome.sdk.CAPTCHA_RESULT");
                intent2.putExtra("captcha_result", 0);
                g7.j(((Application) dVar.h.get()).getApplicationContext()).s(intent2);
            }
            dVar.a = Boolean.FALSE;
            this.b.o = true;
            if (this.b.m != null) {
                int intExtra2 = intent.getIntExtra("request_id", -1);
                this.b.m.onComplete(intExtra2 < 0 ? null : Integer.valueOf(intExtra2));
            }
        } else if (intExtra == 1) {
            if (dataDomeSDKListener != null) {
                dataDomeSDKListener.onCaptchaLoaded();
            }
            this.b.n.set(true);
        } else {
            if (dataDomeSDKListener != null && !this.b.o) {
                this.a.onCaptchaDismissed();
                this.a.onCaptchaCancelled();
            }
            d dVar2 = this.b;
            if (dVar2.m != null && !dVar2.o) {
                this.b.m.onDismiss();
            }
            this.b.n.set(false);
            this.b.a = Boolean.FALSE;
            d.resetHandlingResponseInProgress();
            this.b.logEvent(DataDomeSDK.Events.CAPTCHA_FAILURE.getEvent("sdk"));
            rj30.a("onReceive ->  challenge dismissed");
        }
        if (intExtra == -1 || intExtra == 0) {
            d dVar3 = this.b;
            dVar3.d = Boolean.valueOf(dVar3.o);
            d.x.open();
        }
    }
}
