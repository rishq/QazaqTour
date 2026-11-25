package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import defpackage.cb3;
import defpackage.db3;
import defpackage.do60;
import defpackage.nu40;
import defpackage.ro60;
import defpackage.tq40;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ProxyBillingActivity extends Activity {
    public ResultReceiver b;
    public boolean c;
    public boolean d;
    public int e;
    public long f;
    public boolean g;

    public final Intent a(do60 do60Var, long j) {
        Intent intentB = b();
        intentB.putExtra("RESPONSE_CODE", 6);
        intentB.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        cb3 cb3VarA = db3.a();
        cb3VarA.b = 6;
        cb3VarA.d = "An internal error occurred.";
        db3 db3VarA = cb3VarA.a();
        int i = nu40.a;
        intentB.putExtra("FAILURE_LOGGING_PAYLOAD", nu40.b(do60Var, 2, db3VarA, null, ro60.BROADCAST_ACTION_UNSPECIFIED).a());
        intentB.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentB.putExtra("billingClientTransactionId", j);
        intentB.putExtra("wasServiceAutoReconnected", this.g);
        return intentB;
    }

    public final Intent b() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        do60 do60Var;
        Intent intentA;
        int i3;
        ResultReceiver resultReceiver;
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 100 || i == 110) {
            int i4 = tq40.e("ProxyBillingActivity", intent).a;
            if (i2 != -1) {
                tq40.h("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + i4);
            } else if (i4 != 0) {
                i2 = -1;
                tq40.h("ProxyBillingActivity", "Activity finished with resultCode " + i2 + " and billing's responseCode: " + i4);
            } else {
                i2 = -1;
            }
            if (intent == null) {
                tq40.h("ProxyBillingActivity", "Got null data with resultCode " + i2 + "!");
                if (i2 == -1) {
                    do60Var = do60.NULL_DATA_WITH_OK_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
                } else if (i2 == 0) {
                    do60Var = do60.NULL_DATA_WITH_CANCELLED_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT;
                } else if (i2 == 3) {
                    do60Var = do60.NULL_DATA_WITH_PLAY_CANCELED_RESULT_CODE;
                } else if (i2 != 4) {
                    do60Var = i2 != 5 ? do60.NULL_DATA_WITH_OTHER_RESULT_CODE_IN_PROXY_BILLING_ACTIVITY_RESULT : do60.NULL_DATA_WITH_ON_CREATE_RUNTIME_EXCEPTION_RESULT_CODE;
                } else {
                    do60Var = do60.NULL_DATA_WITH_PLAY_CANCELED_WITHOUT_COMPLETE_ACTION_RESULT_CODE;
                }
                intentA = a(do60Var, this.f);
            } else if (intent.getExtras() != null) {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentA = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intentA.setPackage(getApplicationContext().getPackageName());
                    intentA.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intentA.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    Intent intentB = b();
                    intentB.putExtras(intent.getExtras());
                    intentB.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentA = intentB;
                }
                intentA.putExtra("billingClientTransactionId", this.f);
                intentA.putExtra("wasServiceAutoReconnected", this.g);
            } else {
                tq40.h("ProxyBillingActivity", "Got null bundle!");
                intentA = a(do60.NULL_BUNDLE_IN_ACTIVITY_RESULT, this.f);
            }
            if (i == 110) {
                intentA.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentA);
        } else if (i == 101) {
            if (intent == null) {
                tq40.h("ProxyBillingActivity", "Got null intent!");
            } else {
                int i5 = tq40.a;
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    tq40.h("ProxyBillingActivity", "Unexpected null bundle received!");
                } else {
                    i3 = extras2.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
                }
                resultReceiver = this.b;
                if (resultReceiver != null) {
                    if (intent == null) {
                        extras = null;
                    } else {
                        extras = intent.getExtras();
                    }
                    resultReceiver.send(i3, extras);
                }
            }
            i3 = 0;
            resultReceiver = this.b;
            if (resultReceiver != null) {
                if (intent == null) {
                    extras = null;
                } else {
                    extras = intent.getExtras();
                }
                resultReceiver.send(i3, extras);
            }
        } else {
            tq40.h("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i + "; skipping...");
        }
        this.c = false;
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            tq40.g("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.c = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.b = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.d = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.e = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.g = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        tq40.g("ProxyBillingActivity", "Launching Play Store billing flow");
        this.e = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.d = true;
                this.e = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.b = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.e = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.g = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.c = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.e, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e) {
            tq40.i("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e);
            ResultReceiver resultReceiver = this.b;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentA = a(do60.INTENT_SENDER_EXCEPTION, this.f);
                if (this.d) {
                    intentA.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentA);
            }
            this.c = false;
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.c) {
            Intent intentB = b();
            intentB.putExtra("RESPONSE_CODE", 1);
            intentB.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.d) {
                intentB.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i = this.e;
            if (i == 110 || i == 100) {
                intentB.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentB.putExtra("billingClientTransactionId", this.f);
            }
            sendBroadcast(intentB);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.b;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.c);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.d);
        bundle.putInt("activity_code", this.e);
        bundle.putLong("billingClientTransactionId", this.f);
        bundle.putBoolean("wasServiceAutoReconnected", this.g);
    }
}
