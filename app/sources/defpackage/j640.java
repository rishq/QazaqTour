package defpackage;

import android.content.Context;
import com.google.android.gms.common.a;
import com.google.android.gms.internal.ads.zzaoy;
import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j640 extends gfz {
    public final Context d;

    public j640(Context context, xpu xpuVar) {
        super(xpuVar);
        this.d = context;
    }

    public static i60 o(Context context) {
        i60 i60Var = new i60(new w040(new File(new File(context.getCacheDir(), "admob_volley").getPath())), new j640(context, new xpu((byte) 12)));
        i60Var.q();
        return i60Var;
    }

    @Override // defpackage.gfz, defpackage.h040
    public final j040 e(k040 k040Var) throws zzaoy {
        boolean z = k040Var.c;
        String str = k040Var.d;
        if (!z) {
            if (Pattern.matches((String) qb40.d.c.a(xa40.p4), str)) {
                sp50 sp50Var = ua40.f.a;
                a aVar = a.getInstance();
                Context context = this.d;
                if (aVar.isGooglePlayServicesAvailable(context, 13400000) == 0) {
                    j040 j040VarE = new yna(context, (byte) 4).e(k040Var);
                    if (j040VarE != null) {
                        zvz.N("Got gmscore asset response: ".concat(String.valueOf(str)));
                        return j040VarE;
                    }
                    zvz.N("Failed to get gmscore asset response: ".concat(String.valueOf(str)));
                }
            }
        }
        return super.e(k040Var);
    }
}
