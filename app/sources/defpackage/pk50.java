package defpackage;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzx;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pk50 implements nm50 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final boolean c;

    public /* synthetic */ pk50(Object obj, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        switch (this.a) {
            case 1:
                ((k050) obj).b.putString("gct", (String) this.b);
                break;
        }
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                String str = (String) obj2;
                k050 k050Var = (k050) obj;
                if (str != null) {
                    Bundle bundleA = iq50.a(k050Var.a, "pii");
                    bundleA.putString("afai", str);
                    bundleA.putBoolean("is_afai_lat", z);
                }
                break;
            case 1:
                Bundle bundle = ((k050) obj).a;
                bundle.putString("gct", (String) obj2);
                if (z) {
                    bundle.putString("de", "1");
                }
                break;
            default:
                Bundle bundle2 = ((k050) obj).a;
                if (((Boolean) qb40.d.c.a(xa40.e5)).booleanValue()) {
                    bundle2.putBoolean("app_switched", z);
                }
                zzx zzxVar = (zzx) obj2;
                if (zzxVar != null) {
                    int i = zzxVar.b;
                    if (i == 1) {
                        bundle2.putString("avo", "p");
                    } else if (i == 2) {
                        bundle2.putString("avo", "l");
                    }
                }
                break;
        }
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void d(Object obj) {
    }
}
