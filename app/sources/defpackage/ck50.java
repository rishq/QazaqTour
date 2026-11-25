package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ck50 implements om50 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ck50(VersionInfoParcel versionInfoParcel, pp40 pp40Var) {
        this.a = (byte) 2;
        this.c = versionInfoParcel;
        this.b = pp40Var;
    }

    @Override // defpackage.om50
    public final int b() {
        switch (this.a) {
            case 0:
                return 4;
            case 1:
                return 10;
            case 2:
                return 54;
            case 3:
                return 21;
            case 4:
                return 60;
            case 5:
                return 23;
            case 6:
                return 41;
            default:
                return 48;
        }
    }

    @Override // defpackage.om50
    public final lpi g() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((vl8) obj2).getClass();
                return ha50.e(new dk50((dq50) obj, System.currentTimeMillis()));
            case 1:
                return ((Boolean) qb40.d.c.a(xa40.O2)).booleanValue() ? ha50.e(new jk50(null, (byte) 1)) : ha50.g(((lp40) obj).e(), new ew30((byte) 12), (pp40) obj2);
            case 2:
                return ((pp40) obj2).b(new mh9(this, (byte) 19));
            case 3:
                return ((pp40) obj2).b(new mh9(this, (byte) 25));
            case 4:
                zvz.N("HsdpMigrationSignal.produce");
                if (!((Boolean) qb40.d.c.a(xa40.sc)).booleanValue()) {
                    return ha50.e(new rl50(null, (byte) 1));
                }
                boolean z = false;
                try {
                    if (((Intent) obj).resolveActivity(((Context) obj2).getPackageManager()) != null) {
                        zvz.N("HSDP intent is supported");
                        z = true;
                    }
                } catch (Exception e) {
                    g470.A.g.h("HsdpMigrationSignal.isHsdpMigrationSupported", e);
                }
                return ha50.e(new rl50(Boolean.valueOf(z), (byte) 1));
            case 5:
                return ((pp40) obj2).b(new mh9(this, (byte) 27));
            case 6:
                byte b2 = 14;
                pp40 pp40Var = (pp40) obj2;
                return ha50.c(ha50.g(ha50.e((String) obj), new ew30(b2), pp40Var), Throwable.class, new jg40(this, b2), pp40Var);
            default:
                return ((pp40) obj2).b(new im50(this, (byte) 7));
        }
    }

    public /* synthetic */ ck50(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
