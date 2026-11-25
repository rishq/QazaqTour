package defpackage;

import android.os.Parcel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cn40 implements u7w {
    public byte b;
    public Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cn40(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    public ArrayList a(long j) {
        byte b = this.b;
        ArrayList arrayList = new ArrayList(b);
        for (int i = 0; i < b; i++) {
            arrayList.add((u7f) ((Function1) this.c).invoke(Long.valueOf(((long) i) + j)));
        }
        return arrayList;
    }

    @Override // defpackage.u7w
    public ArrayList b() {
        return a(1000L);
    }

    public String c(wy60 wy60Var) {
        String str;
        nt40 nt40Var = (nt40) this.c;
        byte b = this.b;
        try {
            if (nt40Var.F == null) {
                throw null;
            }
            u340 u340Var = nt40Var.F;
            String packageName = nt40Var.D.getPackageName();
            if (b == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (b == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (b == 4) {
                str = "CONSUME_ASYNC";
            } else if (b != 5) {
                str = b != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            ur40 ur40Var = new ur40(wy60Var);
            k240 k240Var = (k240) u340Var;
            Parcel parcelC2 = k240Var.C2();
            parcelC2.writeString(packageName);
            parcelC2.writeString(str);
            int i = u140.a;
            parcelC2.writeStrongBinder(ur40Var);
            try {
                k240Var.c.transact(1, parcelC2, null, 1);
                return "billingOverrideService.getBillingOverride";
            } finally {
                parcelC2.recycle();
            }
        } catch (Exception e) {
            nt40Var.G(do60.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, cw40.s);
            tq40.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            wy60Var.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    @Override // defpackage.u7w
    public ArrayList o() {
        return a(0L);
    }

    @Override // defpackage.u7w
    public ArrayList p() {
        return a(2000L);
    }
}
