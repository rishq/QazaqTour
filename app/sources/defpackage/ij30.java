package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import co.datadome.sdk.ChallengeActivity;
import co.datadome.sdk.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ij30 {
    public final zk60 a;

    public ij30(zk60 zk60Var) {
        this.a = zk60Var;
    }

    @JavascriptInterface
    public void onAdditionalChallengeRedirection(int i) {
        rj30.a("onAdditionalChallengeRedirection with xddb: " + i);
        ChallengeActivity challengeActivity = (ChallengeActivity) this.a.d;
        boolean zBooleanValue = d.l(i).booleanValue() ^ true;
        dgh[] dghVarArr = ChallengeActivity.n;
        challengeActivity.m.setValue(challengeActivity, ChallengeActivity.n[1], Boolean.valueOf(zBooleanValue));
    }

    @JavascriptInterface
    public void onCaptchaSuccess(String str) {
        zk60 zk60Var = this.a;
        ChallengeActivity challengeActivity = (ChallengeActivity) zk60Var.d;
        rj30.a("Captcha challenge resolved and got cookie: " + str);
        if (TextUtils.isEmpty(str) || Intrinsics.f((String) zk60Var.c, str)) {
            return;
        }
        str.getClass();
        if (c.t(str, "datadome=", false)) {
            try {
                CookieManager.getInstance().setCookie(challengeActivity.i, str);
            } catch (Exception e) {
                Log.e("DataDome", "Failed to save post-challenge resolution cookie: ", e);
            }
            Intent intent = new Intent();
            intent.setAction("co.datadome.sdk.CAPTCHA_RESULT");
            intent.putExtra("captcha_result", -1);
            intent.putExtra("cookie", str);
            intent.putExtra("captcha_url", challengeActivity.d);
            intent.putExtra("request_url", challengeActivity.i);
            int intExtra = challengeActivity.getIntent().getIntExtra("request_id", -1);
            if (intExtra >= 0) {
                intent.putExtra("request_id", intExtra);
            }
            g7.j(challengeActivity).s(intent);
            challengeActivity.finish();
        }
    }
}
