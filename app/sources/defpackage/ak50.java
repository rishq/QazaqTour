package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ak50 implements om50 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ak50(Context context, pp40 pp40Var, dq50 dq50Var, VersionInfoParcel versionInfoParcel) {
        this.a = (byte) 6;
        this.c = context;
        this.d = pp40Var;
        this.b = dq50Var;
        this.e = versionInfoParcel;
    }

    @Override // defpackage.om50
    public final int b() {
        switch (this.a) {
            case 0:
                return 3;
            case 1:
                return 7;
            case 2:
                return 1;
            case 3:
                return 17;
            case 4:
                return 22;
            case 5:
                return 26;
            case 6:
                return 53;
            default:
                return 35;
        }
    }

    @Override // defpackage.om50
    public final lpi g() {
        kk50 kk50Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                xa40.a((Context) this.c);
                return ((pp40) obj).b(new mh9(this, (byte) 14));
            case 1:
                return ha50.g(((dl50) obj).g(), new dx30((Object) this, (byte) 4), qp40.g);
            case 2:
                lk50 lk50Var = (lk50) this.e;
                qa40 qa40Var = xa40.lb;
                qb40 qb40Var = qb40.d;
                wa40 wa40Var = qb40Var.c;
                wa40 wa40Var2 = qb40Var.c;
                if (((Boolean) wa40Var.a(qa40Var)).booleanValue() && (kk50Var = lk50Var.b) != null) {
                    return ha50.e(kk50Var);
                }
                if (nz50.c((String) wa40Var2.a(xa40.q1)) || (!((Boolean) wa40Var2.a(qa40Var)).booleanValue() && (lk50Var.a.get() || !((pb50) this.b).b))) {
                    return ha50.e(new kk50(new Bundle(), (byte) 0));
                }
                lk50Var.a.set(true);
                return ((pp40) obj).b(new mh9(this, (byte) 16));
            case 3:
                return ((pp40) obj).b(new mh9(this, (byte) 22));
            case 4:
                return ((pp40) obj).b(new mh9(this, (byte) 26));
            case 5:
                return ((pp40) obj).b(new mh9(this, (byte) 28));
            case 6:
                return ((pp40) obj).b(new mh9(this, (byte) 29));
            default:
                return ((pp40) obj).b(new im50(this, b2));
        }
    }

    public /* synthetic */ ak50(Object obj, dq50 dq50Var, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = dq50Var;
        this.c = obj2;
        this.e = obj3;
    }

    public ak50(pp40 pp40Var, ViewGroup viewGroup, Context context, Set set) {
        this.a = (byte) 4;
        this.d = pp40Var;
        this.b = set;
        this.e = viewGroup;
        this.c = context;
    }

    public /* synthetic */ ak50(pp40 pp40Var, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = pp40Var;
        this.c = obj;
        this.b = obj2;
        this.e = obj3;
    }
}
