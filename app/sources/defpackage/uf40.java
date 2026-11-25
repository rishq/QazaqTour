package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uf40 extends dn30 {
    public final zxm c;
    public final zu40 d;
    public final int e;

    public uf40(zxm zxmVar, f000 f000Var, int i) {
        super("com.android.vending.billing.IInAppBillingGetBillingConfigCallback", (byte) 1);
        this.c = zxmVar;
        this.d = f000Var;
        this.e = i;
    }

    @Override // defpackage.dn30
    public final boolean U2(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) u140.a(parcel);
        u140.b(parcel);
        int i2 = this.e;
        zu40 zu40Var = this.d;
        zxm zxmVar = this.c;
        if (bundle == null) {
            do60 do60Var = do60.NULL_BUNDLE_FROM_GET_BILLING_CONFIG_SERVICE_CALL;
            db3 db3Var = cw40.h;
            int i3 = nu40.a;
            ((f000) zu40Var).D(nu40.b(do60Var, 13, db3Var, null, ro60.BROADCAST_ACTION_UNSPECIFIED), i2);
            zxmVar.Q(db3Var, null);
        } else {
            int iA = tq40.a(bundle, "BillingClient");
            String strF = tq40.f(bundle, "BillingClient");
            cb3 cb3VarA = db3.a();
            cb3VarA.b = iA;
            cb3VarA.d = strF;
            if (iA != 0) {
                tq40.h("BillingClient", "getBillingConfig() failed. Response code: " + iA);
                db3 db3VarA = cb3VarA.a();
                do60 do60Var2 = do60.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                int i4 = nu40.a;
                ((f000) zu40Var).D(nu40.b(do60Var2, 13, db3VarA, null, ro60.BROADCAST_ACTION_UNSPECIFIED), i2);
                zxmVar.Q(db3VarA, null);
            } else if (bundle.containsKey("BILLING_CONFIG")) {
                try {
                    zxmVar.Q(cb3VarA.a(), new x860(bundle.getString("BILLING_CONFIG"), (byte) 1));
                } catch (JSONException e) {
                    tq40.i("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e);
                    do60 do60Var3 = do60.ERROR_DECODING_BILLING_CONFIG_DATA;
                    db3 db3Var2 = cw40.h;
                    int i5 = nu40.a;
                    ((f000) zu40Var).D(nu40.b(do60Var3, 13, db3Var2, null, ro60.BROADCAST_ACTION_UNSPECIFIED), i2);
                    zxmVar.Q(db3Var2, null);
                }
            } else {
                tq40.h("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
                cb3VarA.b = 6;
                db3 db3VarA2 = cb3VarA.a();
                do60 do60Var4 = do60.MISSING_BILLING_CONFIG_IN_GET_BILLING_CONFIG_RESPONSE;
                int i6 = nu40.a;
                ((f000) zu40Var).D(nu40.b(do60Var4, 13, db3VarA2, null, ro60.BROADCAST_ACTION_UNSPECIFIED), i2);
                zxmVar.Q(db3VarA2, null);
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
