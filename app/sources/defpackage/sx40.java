package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sx40 implements sl60 {
    public final /* synthetic */ byte a = 2;
    public final rl60 b;
    public final wl60 c;
    public final wl60 d;

    public sx40(su40 su40Var, rl60 rl60Var, wl60 wl60Var) {
        this.c = su40Var;
        this.b = rl60Var;
        this.d = wl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        rl60 rl60Var = this.b;
        wl60 wl60Var = this.d;
        wl60 wl60Var2 = this.c;
        switch (b) {
            case 0:
                VersionInfoParcel versionInfoParcelA = ((su40) wl60Var2).a();
                JSONObject jSONObject = (JSONObject) rl60Var.g();
                String str = (String) wl60Var.g();
                boolean zEquals = "native".equals(str);
                m170 m170Var = g470.A.c;
                return new q540(UUID.randomUUID().toString(), versionInfoParcelA, str, jSONObject, zEquals);
            case 1:
                return new d050((Context) rl60Var.g(), ((su40) wl60Var2).a(), ((q050) wl60Var).a(), (byte) 0);
            default:
                return new ea50((ia50) wl60Var2.g(), (sa50) wl60Var.g(), ((Integer) rl60Var.g()).intValue());
        }
    }

    public sx40(rl60 rl60Var, su40 su40Var, q050 q050Var) {
        this.b = rl60Var;
        this.c = su40Var;
        this.d = q050Var;
    }

    public sx40(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3) {
        this.c = rl60Var;
        this.d = rl60Var2;
        this.b = rl60Var3;
    }
}
