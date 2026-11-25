package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vc0 {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public vc0(abo aboVar) {
        dh9 dh9Var = new dh9();
        zgx zgxVar = new zgx((byte) 4);
        this.c = dh9Var;
        this.b = new ArrayList();
        this.a = zgxVar;
        aboVar.a(new uc0(this));
    }

    public boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            tq40.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public /* synthetic */ vc0(Object obj) {
        this.b = obj;
    }
}
