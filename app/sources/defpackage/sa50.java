package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sa50 {
    public final HashMap a;
    public final Context b;
    public final pp40 c;
    public final g370 d;
    public final boolean e;
    public final m860 f;
    public final boolean g;
    public final boolean h;
    public final AtomicBoolean i;
    public final AtomicReference j;

    public sa50(pp40 pp40Var, g370 g370Var, pl40 pl40Var, m860 m860Var, Context context) {
        HashMap map = new HashMap();
        this.a = map;
        this.i = new AtomicBoolean();
        this.j = new AtomicReference(new Bundle());
        this.c = pp40Var;
        this.d = g370Var;
        qa40 qa40Var = xa40.W1;
        qb40 qb40Var = qb40.d;
        this.e = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        this.f = m860Var;
        qa40 qa40Var2 = xa40.Z1;
        wa40 wa40Var = qb40Var.c;
        this.g = ((Boolean) wa40Var.a(qa40Var2)).booleanValue();
        this.h = ((Boolean) wa40Var.a(xa40.C6)).booleanValue();
        this.b = context;
        map.put("s", "gmob_sdk");
        map.put("v", "3");
        map.put("os", Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        g470 g470Var = g470.A;
        m170 m170Var = g470Var.c;
        lp40 lp40Var = g470Var.g;
        map.put("device", m170.H());
        map.put("app", (String) pl40Var.d);
        Context context2 = (Context) pl40Var.c;
        map.put("is_lite_sdk", true != m170.e(context2) ? "0" : "1");
        ArrayList arrayListB = qb40Var.a.b();
        if (((Boolean) wa40Var.a(xa40.x6)).booleanValue()) {
            arrayListB.addAll(lp40Var.d().n().i);
        }
        map.put("e", TextUtils.join(",", arrayListB));
        map.put("sdkVersion", (String) pl40Var.e);
        if (((Boolean) wa40Var.a(xa40.Wa)).booleanValue()) {
            map.put("is_bstar", true != m170.c(context2) ? "0" : "1");
        }
        if (((Boolean) wa40Var.a(xa40.c9)).booleanValue() && ((Boolean) wa40Var.a(xa40.k2)).booleanValue()) {
            String str = lp40Var.g;
            map.put("plugin", str == null ? "" : str);
        }
    }

    public final void a(Map map) {
        Bundle bundleR0;
        if (map == null || map.isEmpty()) {
            zvz.R("Empty or null paramMap.");
            return;
        }
        boolean andSet = this.i.getAndSet(true);
        AtomicReference atomicReference = this.j;
        if (!andSet) {
            String str = (String) qb40.d.c.a(xa40.ga);
            to40 to40Var = new to40((byte) 2, this, str);
            if (TextUtils.isEmpty(str)) {
                bundleR0 = Bundle.EMPTY;
            } else {
                Context context = this.b;
                PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(to40Var);
                bundleR0 = x2j.r0(context, str);
            }
            atomicReference.set(bundleR0);
        }
        Bundle bundle = (Bundle) atomicReference.get();
        for (String str2 : bundle.keySet()) {
            map.put(str2, String.valueOf(bundle.get(str2)));
        }
    }

    public final void b(Map map, boolean z) {
        if (map.isEmpty()) {
            zvz.R("Empty paramMap.");
            return;
        }
        a(map);
        String strB = this.f.b(map);
        zvz.N(strB);
        boolean z2 = Boolean.parseBoolean((String) map.get("scar"));
        if (this.e) {
            if (!z || this.g) {
                if (!z2 || this.h) {
                    this.c.execute(new z250(this, strB, (byte) 2));
                }
            }
        }
    }
}
