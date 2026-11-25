package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.Purchase;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ni60 extends BroadcastReceiver {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public ni60(d9b d9bVar, boolean z) {
        this.d = d9bVar;
        this.c = z;
    }

    public synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.b) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.c ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.b = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b() {
        ax60 ax60Var = (ax60) this.d;
        ax60Var.f0();
        ax60Var.m().S1();
        ax60Var.m().S1();
        if (this.b) {
            ax60Var.j().p.b("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                ax60Var.m.b.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                ax60Var.j().h.a(e, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    public synchronized void c(Context context) {
        if (!this.b) {
            tq40.h("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.b = false;
        }
    }

    public void d(Bundle bundle, db3 db3Var, int i, ro60 ro60Var, long j, boolean z) {
        in50 in50VarP0;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            d9b d9bVar = (d9b) this.d;
            if (byteArray == null) {
                ((f000) d9b.o(d9bVar)).K(nu40.b(do60.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i, db3Var, null, ro60Var), j, z);
                return;
            }
            zu40 zu40VarO = d9b.o(d9bVar);
            byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            in50 in50Var = in50.b;
            if (in50Var == null) {
                synchronized (in50.class) {
                    try {
                        in50VarP0 = in50.b;
                        if (in50VarP0 == null) {
                            jf60 jf60Var = jf60.c;
                            in50VarP0 = uq50.p0();
                            in50.b = in50VarP0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                in50Var = in50VarP0;
            }
            ((f000) zu40VarO).K(hn60.t(byteArray2, in50Var), j, z);
        } catch (Throwable unused) {
            tq40.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x022a A[Catch: all -> 0x0245, TRY_ENTER, TryCatch #0 {all -> 0x0245, blocks: (B:83:0x01f1, B:87:0x022a, B:88:0x0241), top: B:102:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x024e  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ro60 ro60Var;
        db3 db3VarE;
        long j;
        xo60 xo60Var;
        int iIntValue;
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                ax60 ax60Var = (ax60) obj;
                ax60Var.f0();
                String action = intent.getAction();
                ax60Var.j().p.a(action, "NetworkBroadcastReceiver received action");
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    pe60 pe60Var = ax60Var.c;
                    ax60.A(pe60Var);
                    boolean zL2 = pe60Var.L2();
                    if (this.c != zL2) {
                        this.c = zL2;
                        ax60Var.m().d2(new kd50(this, zL2));
                    }
                } else {
                    ax60Var.j().k.a(action, "NetworkBroadcastReceiver received unknown action");
                }
                break;
            default:
                d9b d9bVar = (d9b) obj;
                String action2 = intent.getAction();
                int iHashCode = action2.hashCode();
                if (iHashCode != -1484087650) {
                    if (iHashCode != -337612916) {
                        if (iHashCode == 345207161 && action2.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                            ro60Var = ro60.ALTERNATIVE_BILLING_ACTION;
                        } else {
                            ro60Var = ro60.BROADCAST_ACTION_UNSPECIFIED;
                        }
                    } else if (action2.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                        ro60Var = ro60.LOCAL_PURCHASES_UPDATED_ACTION;
                    } else {
                        ro60Var = ro60.BROADCAST_ACTION_UNSPECIFIED;
                    }
                } else if (action2.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                    ro60Var = ro60.PURCHASES_UPDATED_ACTION;
                } else {
                    ro60Var = ro60.BROADCAST_ACTION_UNSPECIFIED;
                }
                ro60 ro60Var2 = ro60Var;
                ro60 ro60Var3 = ro60.LOCAL_PURCHASES_UPDATED_ACTION;
                int i = (ro60Var2.equals(ro60Var3) || ro60Var2.equals(ro60.ALTERNATIVE_BILLING_ACTION)) ? 2 : ro60Var2.equals(ro60.PURCHASES_UPDATED_ACTION) ? 32 : 1;
                Bundle extras = intent.getExtras();
                ArrayList arrayList = null;
                if (extras != null) {
                    if (i == 2) {
                        int i2 = tq40.a;
                        cb3 cb3VarA = db3.a();
                        cb3VarA.b = tq40.a(intent.getExtras(), "BillingBroadcastManager");
                        Bundle extras2 = intent.getExtras();
                        if (extras2 == null) {
                            tq40.h("BillingBroadcastManager", "Unexpected null bundle received!");
                        } else {
                            Object obj2 = extras2.get("SUB_RESPONSE_CODE");
                            if (obj2 == null) {
                                tq40.g("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                            } else {
                                if (obj2 instanceof Integer) {
                                    iIntValue = ((Integer) obj2).intValue();
                                } else {
                                    tq40.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj2.getClass().getName()));
                                }
                                cb3VarA.c = iIntValue;
                                cb3VarA.d = tq40.f(intent.getExtras(), "BillingBroadcastManager");
                                db3VarE = cb3VarA.a();
                            }
                        }
                        iIntValue = 0;
                        cb3VarA.c = iIntValue;
                        cb3VarA.d = tq40.f(intent.getExtras(), "BillingBroadcastManager");
                        db3VarE = cb3VarA.a();
                    } else {
                        db3VarE = tq40.e("BillingBroadcastManager", intent);
                    }
                    long j2 = extras.getLong("billingClientTransactionId", 0L);
                    boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
                    if (ro60Var2.equals(ro60.PURCHASES_UPDATED_ACTION) || ro60Var2.equals(ro60Var3)) {
                        db3 db3Var = db3VarE;
                        int i3 = i;
                        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        ArrayList arrayList2 = new ArrayList();
                        if (stringArrayList == null || stringArrayList2 == null) {
                            j = 0;
                            Purchase purchaseJ = tq40.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"));
                            if (purchaseJ == null) {
                                tq40.g("BillingHelper", "Couldn't find single purchase data as well.");
                            } else {
                                arrayList2.add(purchaseJ);
                            }
                            if (db3Var.a == 0) {
                                zu40 zu40VarO = d9b.o(d9bVar);
                                wn60 wn60VarC = nu40.c(i3, ro60Var2);
                                f000 f000Var = (f000) zu40VarO;
                                f000Var.getClass();
                                try {
                                    mn60 mn60Var = (mn60) wn60VarC.i();
                                    qp60 qp60Var = (qp60) wn60VarC.t().i();
                                    qp60Var.b();
                                    bq60.t((bq60) qp60Var.c, z);
                                    mn60Var.b();
                                    wn60.w((wn60) mn60Var.c, (bq60) qp60Var.a());
                                    wn60 wn60Var = (wn60) mn60Var.a();
                                    xo60Var = (xo60) f000Var.c;
                                    if (j2 != j) {
                                        wo60 wo60Var = (wo60) xo60Var.i();
                                        wo60Var.b();
                                        xo60.x((xo60) wo60Var.c, j2);
                                        xo60Var = (xo60) wo60Var.a();
                                    }
                                    f000Var.X(wn60Var, xo60Var);
                                } catch (Throwable th) {
                                    tq40.i("BillingLogger", "Unable to log.", th);
                                }
                            } else {
                                d(extras, db3Var, i3, ro60Var2, j2, z);
                            }
                            ((lng) d9b.p(d9bVar)).D(db3Var, arrayList);
                        } else {
                            j = 0;
                            tq40.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
                            for (int i4 = 0; i4 < stringArrayList.size() && i4 < stringArrayList2.size(); i4++) {
                                Purchase purchaseJ2 = tq40.j(stringArrayList.get(i4), stringArrayList2.get(i4));
                                if (purchaseJ2 != null) {
                                    arrayList2.add(purchaseJ2);
                                }
                            }
                        }
                        arrayList = arrayList2;
                        if (db3Var.a == 0) {
                            zu40 zu40VarO2 = d9b.o(d9bVar);
                            wn60 wn60VarC2 = nu40.c(i3, ro60Var2);
                            f000 f000Var2 = (f000) zu40VarO2;
                            f000Var2.getClass();
                            mn60 mn60Var2 = (mn60) wn60VarC2.i();
                            qp60 qp60Var2 = (qp60) wn60VarC2.t().i();
                            qp60Var2.b();
                            bq60.t((bq60) qp60Var2.c, z);
                            mn60Var2.b();
                            wn60.w((wn60) mn60Var2.c, (bq60) qp60Var2.a());
                            wn60 wn60Var2 = (wn60) mn60Var2.a();
                            xo60Var = (xo60) f000Var2.c;
                            if (j2 != j) {
                                wo60 wo60Var2 = (wo60) xo60Var.i();
                                wo60Var2.b();
                                xo60.x((xo60) wo60Var2.c, j2);
                                xo60Var = (xo60) wo60Var2.a();
                            }
                            f000Var2.X(wn60Var2, xo60Var);
                        } else {
                            d(extras, db3Var, i3, ro60Var2, j2, z);
                        }
                        ((lng) d9b.p(d9bVar)).D(db3Var, arrayList);
                        break;
                    } else if (ro60Var2.equals(ro60.ALTERNATIVE_BILLING_ACTION)) {
                        if (db3VarE.a != 0) {
                            db3 db3Var2 = db3VarE;
                            d(extras, db3Var2, i, ro60Var2, j2, z);
                            ((lng) d9b.p(d9bVar)).D(db3Var2, tl40.t());
                        } else {
                            int i5 = i;
                            tq40.h("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
                            zu40 zu40VarO3 = d9b.o(d9bVar);
                            do60 do60Var = do60.MISSING_USER_CHOICE_BILLING_LISTENER;
                            db3 db3Var3 = cw40.h;
                            ((f000) zu40VarO3).K(nu40.b(do60Var, i5, db3Var3, null, ro60Var2), j2, z);
                            ((lng) d9b.p(d9bVar)).D(db3Var3, tl40.t());
                        }
                    }
                } else {
                    tq40.h("BillingBroadcastManager", "Bundle is null.");
                    zu40 zu40VarO4 = d9b.o(d9bVar);
                    do60 do60Var2 = do60.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
                    db3 db3Var4 = cw40.h;
                    ((f000) zu40VarO4).z(nu40.b(do60Var2, i, db3Var4, null, ro60Var2));
                    if (d9b.p(d9bVar) != null) {
                        ((lng) d9b.p(d9bVar)).D(db3Var4, null);
                    }
                }
                break;
        }
    }

    public ni60(ax60 ax60Var) {
        this.d = ax60Var;
    }
}
