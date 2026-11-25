package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xj50 implements om50 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ xj50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.om50
    public final int b() {
        switch (this.a) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 58;
            case 3:
                return 15;
            case 4:
                return 25;
            case 5:
                return 30;
            default:
                return 49;
        }
    }

    @Override // defpackage.om50
    public final lpi g() {
        byte b = this.a;
        char c = 1;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ha50.e(new yj50(szr.n((Context) obj, "com.google.android.gms.permission.AD_ID") == 0, (byte) 0));
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Set) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add((String) it.next());
                }
                return ha50.e(new jk50(arrayList, (byte) 0));
            case 2:
                return ha50.e(new yj50(((dq50) obj).p, (byte) 1));
            case 3:
                co50 co50Var = (co50) obj;
                String str = null;
                if (co50Var == null) {
                    return ha50.e(new gk50(str, b2));
                }
                String str2 = co50Var.a;
                return ldx.a(str2) ? ha50.e(new gk50(str, b2)) : ha50.e(new gk50(str2, b2));
            case 4:
                return ha50.e(new ql50((ep50) obj, c == true ? 1 : 0));
            case 5:
                return ha50.e(new kk50((Bundle) obj, (byte) 2));
            default:
                return ha50.g(ha50.i(ha50.e(new Bundle()), ((Long) qb40.d.c.a(xa40.c4)).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) obj), new ew30((byte) 15), qp40.a);
        }
    }
}
