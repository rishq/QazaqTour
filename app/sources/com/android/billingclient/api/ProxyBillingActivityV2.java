package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import com.android.billingclient.api.ProxyBillingActivityV2;
import defpackage.tq40;
import defpackage.uj;
import defpackage.wj;
import defpackage.yj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class ProxyBillingActivityV2 extends ComponentActivity {
    public yj c;
    public yj d;
    public yj e;
    public ResultReceiver f;
    public ResultReceiver g;
    public ResultReceiver h;

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        final byte b = 2;
        final byte b2 = 0;
        this.c = registerForActivityResult(new wj((byte) 2), new uj(this) { // from class: h050
            public final /* synthetic */ ProxyBillingActivityV2 c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b3 = b2;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.c;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (b3) {
                    case 0:
                        Intent intent = activityResult.c;
                        int i = tq40.e("ProxyBillingActivityV2", intent).a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.f;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = activityResult.b;
                        if (i2 != -1 || i != 0) {
                            tq40.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = activityResult.c;
                        int i3 = tq40.e("ProxyBillingActivityV2", intent2).a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.g;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i3, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i4 = activityResult.b;
                        if (i4 != -1 || i3 != 0) {
                            tq40.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i4 + " and billing's responseCode: " + i3);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = activityResult.c;
                        int i5 = activityResult.b;
                        Bundle extras = intent3 != null ? intent3.getExtras() : null;
                        if (i5 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            tq40.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i5);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", do60.ERROR_IN_ACTIVITY_RESULT.zza());
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i5);
                        }
                        int i6 = tq40.e("ProxyBillingActivityV2", intent3).a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.h;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i6, extras);
                        } else {
                            tq40.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i6 != 0) {
                            tq40.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i6);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        final byte b3 = 1;
        this.d = registerForActivityResult(new wj((byte) 2), new uj(this) { // from class: h050
            public final /* synthetic */ ProxyBillingActivityV2 c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b4 = b3;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.c;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (b4) {
                    case 0:
                        Intent intent = activityResult.c;
                        int i = tq40.e("ProxyBillingActivityV2", intent).a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.f;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = activityResult.b;
                        if (i2 != -1 || i != 0) {
                            tq40.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = activityResult.c;
                        int i3 = tq40.e("ProxyBillingActivityV2", intent2).a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.g;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i3, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i4 = activityResult.b;
                        if (i4 != -1 || i3 != 0) {
                            tq40.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i4 + " and billing's responseCode: " + i3);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = activityResult.c;
                        int i5 = activityResult.b;
                        Bundle extras = intent3 != null ? intent3.getExtras() : null;
                        if (i5 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            tq40.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i5);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", do60.ERROR_IN_ACTIVITY_RESULT.zza());
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i5);
                        }
                        int i6 = tq40.e("ProxyBillingActivityV2", intent3).a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.h;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i6, extras);
                        } else {
                            tq40.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i6 != 0) {
                            tq40.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i6);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        this.e = registerForActivityResult(new wj((byte) 2), new uj(this) { // from class: h050
            public final /* synthetic */ ProxyBillingActivityV2 c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                byte b4 = b;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.c;
                ActivityResult activityResult = (ActivityResult) obj;
                switch (b4) {
                    case 0:
                        Intent intent = activityResult.c;
                        int i = tq40.e("ProxyBillingActivityV2", intent).a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.f;
                        if (resultReceiver != null) {
                            resultReceiver.send(i, intent != null ? intent.getExtras() : null);
                        }
                        int i2 = activityResult.b;
                        if (i2 != -1 || i != 0) {
                            tq40.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = activityResult.c;
                        int i3 = tq40.e("ProxyBillingActivityV2", intent2).a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.g;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i3, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i4 = activityResult.b;
                        if (i4 != -1 || i3 != 0) {
                            tq40.h("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + i4 + " and billing's responseCode: " + i3);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent3 = activityResult.c;
                        int i5 = activityResult.b;
                        Bundle extras = intent3 != null ? intent3.getExtras() : null;
                        if (i5 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            tq40.h("ProxyBillingActivityV2", "External offer flow finished with resultCode: " + i5);
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", do60.ERROR_IN_ACTIVITY_RESULT.zza());
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i5);
                        }
                        int i6 = tq40.e("ProxyBillingActivityV2", intent3).a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.h;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i6, extras);
                        } else {
                            tq40.h("ProxyBillingActivityV2", "External offer flow result receiver is null");
                        }
                        if (i6 != 0) {
                            tq40.h("ProxyBillingActivityV2", "External offer flow finished with billing responseCode: " + i6);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.g = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.h = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
                return;
            }
            return;
        }
        tq40.g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            yj yjVar = this.c;
            pendingIntent.getClass();
            IntentSender intentSender = pendingIntent.getIntentSender();
            intentSender.getClass();
            yjVar.a(new IntentSenderRequest(intentSender, null, 0, 0), null);
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.g = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            yj yjVar2 = this.d;
            pendingIntent2.getClass();
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            intentSender2.getClass();
            yjVar2.a(new IntentSenderRequest(intentSender2, null, 0, 0), null);
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.h = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            yj yjVar3 = this.e;
            pendingIntent3.getClass();
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            intentSender3.getClass();
            yjVar3.a(new IntentSenderRequest(intentSender3, null, 0, 0), null);
        }
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.g;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.h;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
    }
}
