package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class um50 implements nm50 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final ArrayList h;
    public final String i;
    public final String j;
    public final boolean k;
    public final long l;
    public final boolean m;
    public final String n;
    public final int o;

    public um50(boolean z, boolean z2, String str, boolean z3, boolean z4, boolean z5, String str2, ArrayList arrayList, String str3, String str4, boolean z6, long j, boolean z7, String str5, int i) {
        String str6 = Build.FINGERPRINT;
        String str7 = Build.MODEL;
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = str2;
        this.h = arrayList;
        this.i = str3;
        this.j = str4;
        this.k = z6;
        this.l = j;
        this.m = z7;
        this.n = str5;
        this.o = i;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = ((k050) obj).b;
        bundle.putBoolean("simulator", this.d);
        bundle.putInt("build_api_level", this.o);
        ArrayList<String> arrayList = this.h;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        bundle.putString("submodel", Build.MODEL);
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        bundle.putBoolean("cog", this.a);
        bundle.putBoolean("coh", this.b);
        bundle.putString("gl", this.c);
        bundle.putBoolean("simulator", this.d);
        bundle.putBoolean("is_latchsky", this.e);
        bundle.putInt("build_api_level", this.o);
        qa40 qa40Var = xa40.Ha;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (!((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            bundle.putBoolean("is_sidewinder", this.f);
        }
        bundle.putString("hl", this.g);
        ArrayList<String> arrayList = this.h;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        bundle.putString("mv", this.i);
        bundle.putString("submodel", Build.MODEL);
        Bundle bundleA = iq50.a(bundle, "device");
        bundle.putBundle("device", bundleA);
        bundleA.putString("build", Build.FINGERPRINT);
        bundleA.putLong("remaining_data_partition_space", this.l);
        Bundle bundleA2 = iq50.a(bundleA, "browser");
        bundleA.putBundle("browser", bundleA2);
        bundleA2.putBoolean("is_browser_custom_tabs_capable", this.k);
        String str = this.j;
        if (!TextUtils.isEmpty(str)) {
            Bundle bundleA3 = iq50.a(bundleA, "play_store");
            bundleA.putBundle("play_store", bundleA3);
            bundleA3.putString("package_version", str);
        }
        if (((Boolean) wa40Var2.a(xa40.Xa)).booleanValue()) {
            bundle.putBoolean("is_bstar", this.m);
        }
        String str2 = this.n;
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("v_unity", str2);
        }
        if (((Boolean) wa40Var2.a(xa40.Ra)).booleanValue()) {
            iq50.g(bundle, "gotmt_l", true, ((Boolean) wa40Var2.a(xa40.Oa)).booleanValue());
            iq50.g(bundle, "gotmt_i", true, ((Boolean) wa40Var2.a(xa40.Na)).booleanValue());
        }
    }
}
