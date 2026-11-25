package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qu40 implements sl60 {
    public final /* synthetic */ byte a;
    public final iu40 b;
    public final rl60 c;

    public /* synthetic */ qu40(iu40 iu40Var, rl60 rl60Var, byte b) {
        this.a = b;
        this.b = iu40Var;
        this.c = rl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        rl60 rl60Var = this.c;
        iu40 iu40Var = this.b;
        switch (b) {
            case 0:
                try {
                    return va30.a(iu40Var.a()).c(0, ((ApplicationInfo) rl60Var.g()).packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            default:
                Context contextA = iu40Var.a();
                sa50 sa50Var = (sa50) rl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new rx60(contextA, sa50Var, pp40Var);
        }
    }
}
