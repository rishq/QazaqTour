package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class km50 implements nm50 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final String h;

    public km50(boolean z, boolean z2, String str, boolean z3, int i, int i2, int i3, String str2) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = str2;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = ((k050) obj).b;
        bundle.putString("js", this.c);
        bundle.putInt("target_api", this.e);
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        bundle.putString("js", this.c);
        bundle.putBoolean("is_nonagon", true);
        qa40 qa40Var = xa40.H3;
        qb40 qb40Var = qb40.d;
        bundle.putString("extra_caps", (String) qb40Var.c.a(qa40Var));
        bundle.putInt("target_api", this.e);
        bundle.putInt("dv", this.f);
        bundle.putInt("lv", this.g);
        if (((Boolean) qb40Var.c.a(xa40.D5)).booleanValue()) {
            String str = this.h;
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("ev", str);
            }
        }
        Bundle bundleA = iq50.a(bundle, "sdk_env");
        bundleA.putBoolean("mf", ((Boolean) cc40.c.e()).booleanValue());
        bundleA.putBoolean("instant_app", this.a);
        bundleA.putBoolean("lite", this.b);
        bundleA.putBoolean("is_privileged_process", this.d);
        bundle.putBundle("sdk_env", bundleA);
        Bundle bundleA2 = iq50.a(bundleA, "build_meta");
        bundleA2.putString("cl", "726272644");
        bundleA2.putString("rapid_rc", "dev");
        bundleA2.putString("rapid_rollup", "HEAD");
        bundleA.putBundle("build_meta", bundleA2);
    }
}
