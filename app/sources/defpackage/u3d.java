package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u3d extends uup {
    public static final b71 b = b71.d();
    public final xp1 a;

    public u3d(xp1 xp1Var) {
        this.a = xp1Var;
    }

    @Override // defpackage.uup
    public final boolean a() {
        b71 b71Var = b;
        xp1 xp1Var = this.a;
        if (xp1Var == null) {
            b71Var.f("ApplicationInfo is null");
        } else if (!xp1Var.B()) {
            b71Var.f("GoogleAppId is null");
        } else if (!xp1Var.z()) {
            b71Var.f("AppInstanceId is null");
        } else if (!xp1Var.A()) {
            b71Var.f("ApplicationProcessState is null");
        } else {
            if (!xp1Var.y()) {
                return true;
            }
            if (!xp1Var.w().x()) {
                b71Var.f("AndroidAppInfo.packageName is null");
            } else {
                if (xp1Var.w().y()) {
                    return true;
                }
                b71Var.f("AndroidAppInfo.sdkVersion is null");
            }
        }
        b71Var.f("ApplicationInfo is invalid");
        return false;
    }
}
