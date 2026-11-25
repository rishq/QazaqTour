package defpackage;

import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzduh;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class od50 implements pd50 {
    public final Map a;
    public final pp40 b;
    public final j250 c;

    public od50(Map map, pp40 pp40Var, j250 j250Var) {
        this.a = map;
        this.b = pp40Var;
        this.c = j250Var;
    }

    @Override // defpackage.pd50
    public final lpi a(zzbud zzbudVar) {
        this.c.q0(zzbudVar);
        x460 x460VarD = ha50.d(new zzduh(3));
        byte b = 0;
        for (String str : ((String) qb40.d.c.a(xa40.R7)).split(",")) {
            wl60 wl60Var = (wl60) this.a.get(str.trim());
            if (wl60Var != null) {
                x460VarD = ha50.c(x460VarD, zzduh.class, new df40(wl60Var, zzbudVar, (byte) 6), this.b);
            }
        }
        x460VarD.k(new d660(x460VarD, new w030((Object) this, (byte) 14), b), qp40.g);
        return x460VarD;
    }
}
