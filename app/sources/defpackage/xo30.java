package defpackage;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xo30 {
    public int d;
    public final j52 b = new j52(0);
    public final hey c = new hey();
    public boolean e = false;
    public final j52 a = new j52(0);

    public xo30(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.a.put(((gjf) it.next()).getApiKey(), null);
        }
        this.d = this.a.d;
    }

    public final e52 a() {
        return (e52) this.a.keySet();
    }

    public final w470 b() {
        return this.c.a;
    }

    public final void c(ti1 ti1Var, ConnectionResult connectionResult, String str) {
        j52 j52Var = this.a;
        j52Var.put(ti1Var, connectionResult);
        j52 j52Var2 = this.b;
        j52Var2.put(ti1Var, str);
        this.d--;
        if (!connectionResult.isSuccess()) {
            this.e = true;
        }
        if (this.d == 0) {
            boolean z = this.e;
            hey heyVar = this.c;
            if (z) {
                heyVar.a(new AvailabilityException(j52Var));
            } else {
                heyVar.b(j52Var2);
            }
        }
    }
}
