package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yz40 implements sl60 {
    public final /* synthetic */ byte a;
    public final iu40 b;
    public final su40 c;
    public final rl60 d;

    public yz40(iu40 iu40Var, rl60 rl60Var, su40 su40Var) {
        this.a = (byte) 0;
        this.b = iu40Var;
        this.d = rl60Var;
        this.c = su40Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        fi40 fi40Var;
        switch (this.a) {
            case 0:
                Context contextA = this.b.a();
                is50 is50Var = (is50) this.d.g();
                VersionInfoParcel versionInfoParcelA = this.c.a();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new xz40(contextA, is50Var, versionInfoParcelA, pp40Var);
            case 1:
                Context contextA2 = this.b.a();
                VersionInfoParcel versionInfoParcelA2 = this.c.a();
                is50 is50Var2 = (is50) this.d.g();
                synchronized (new Object()) {
                    Context applicationContext = contextA2.getApplicationContext();
                    if (applicationContext != null) {
                        contextA2 = applicationContext;
                    }
                    fi40Var = new fi40(contextA2, versionInfoParcelA2, (String) qb40.d.c.a(xa40.a), is50Var2);
                    break;
                }
                return fi40Var;
            default:
                return new is50(this.b.a(), this.c.a(), (n950) this.d.g(), new u4u((byte) 16));
        }
    }

    public /* synthetic */ yz40(iu40 iu40Var, su40 su40Var, rl60 rl60Var, byte b) {
        this.a = b;
        this.b = iu40Var;
        this.c = su40Var;
        this.d = rl60Var;
    }
}
