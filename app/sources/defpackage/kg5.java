package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import androidx.activity.result.IntentSenderRequest;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kg5 extends fk {
    public final /* synthetic */ ComponentActivity h;

    public kg5(ComponentActivity componentActivity) {
        this.h = componentActivity;
    }

    @Override // defpackage.fk
    public final void b(int i, vj vjVar, Object obj, pxm pxmVar) {
        Bundle bundleC;
        int i2;
        vjVar.getClass();
        ComponentActivity componentActivity = this.h;
        n030 n030VarB = vjVar.b(componentActivity, obj);
        if (n030VarB != null) {
            new Handler(Looper.getMainLooper()).post(new gy3(this, i, n030VarB, (byte) 2));
            return;
        }
        Intent intentA = vjVar.a(componentActivity, obj);
        if (intentA.getExtras() != null) {
            Bundle extras = intentA.getExtras();
            extras.getClass();
            if (extras.getClassLoader() == null) {
                intentA.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleC = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleC = pxmVar != null ? pxmVar.C() : null;
        }
        Bundle bundle = bundleC;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            szr.N(componentActivity, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
            componentActivity.startActivityForResult(intentA, i, bundle);
            return;
        }
        IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            intentSenderRequest.getClass();
            i2 = i;
            try {
                componentActivity.startIntentSenderForResult(intentSenderRequest.getB(), i2, intentSenderRequest.getC(), intentSenderRequest.getD(), intentSenderRequest.getE(), 0, bundle);
                Unit unit = Unit.a;
            } catch (IntentSender.SendIntentException e) {
                e = e;
                new Handler(Looper.getMainLooper()).post(new gy3(this, i2, e, (byte) 3));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }
}
