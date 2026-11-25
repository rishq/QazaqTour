package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uk50 implements nm50 {
    public final Context a;
    public final Bundle b;
    public final String c;
    public final String d;
    public final mp60 e;
    public final String f;
    public final wz40 g;

    public uk50(Context context, Bundle bundle, String str, String str2, mp60 mp60Var, String str3, wz40 wz40Var) {
        this.a = context;
        this.b = bundle;
        this.c = str;
        this.d = str2;
        this.e = mp60Var;
        this.f = str3;
        this.g = wz40Var;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        Bundle bundle = ((k050) obj).b;
        bundle.putBundle("quality_signals", this.b);
        b(bundle);
    }

    public final void b(Bundle bundle) {
        if (((Boolean) qb40.d.c.a(xa40.p5)).booleanValue()) {
            try {
                try {
                    m170 m170Var = g470.A.c;
                    bundle.putString("_app_id", m170.F(this.a));
                } catch (RemoteException e) {
                    e = e;
                    g470.A.g.h("AppStatsSignal_AppId", e);
                }
            } catch (RemoteException | RuntimeException e2) {
                e = e2;
                g470.A.g.h("AppStatsSignal_AppId", e);
            }
        }
    }

    @Override // defpackage.nm50
    public final void c(Object obj) {
        Bundle bundle = ((k050) obj).a;
        bundle.putBundle("quality_signals", this.b);
        bundle.putString("seq_num", this.c);
        mp60 mp60Var = this.e;
        if (!mp60Var.k()) {
            bundle.putString("session_id", this.d);
        }
        bundle.putBoolean("client_purpose_one", !mp60Var.k());
        b(bundle);
        String str = this.f;
        if (str != null) {
            Bundle bundle2 = new Bundle();
            wz40 wz40Var = this.g;
            Long l = (Long) wz40Var.d.get(str);
            bundle2.putLong("dload", l == null ? -1L : l.longValue());
            Integer num = (Integer) wz40Var.b.get(str);
            bundle2.putInt("pcc", num == null ? 0 : num.intValue());
            bundle.putBundle("ad_unit_quality_signals", bundle2);
        }
        if (((Boolean) qb40.d.c.a(xa40.s9)).booleanValue()) {
            g470 g470Var = g470.A;
            if (g470Var.g.k.get() > 0) {
                bundle.putInt("nrwv", g470Var.g.k.get());
            }
        }
    }
}
