package defpackage;

import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzdwr;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class go50 implements iz50 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi40 b;

    public /* synthetic */ go50(gi40 gi40Var, byte b) {
        this.a = b;
        this.b = gi40Var;
    }

    @Override // defpackage.iz50
    public final /* bridge */ /* synthetic */ Object apply(Object obj) {
        byte b = this.a;
        gi40 gi40Var = this.b;
        switch (b) {
            case 0:
                zvz.U("", (zzdwr) obj);
                zvz.N("Failed to get a cache key, reverting to legacy flow.");
                ho50 ho50Var = new ho50(null, gi40Var.G());
                gi40Var.f = ho50Var;
                return ho50Var;
            default:
                zzbud zzbudVar = (zzbud) obj;
                ho50 ho50Var2 = new ho50(zzbudVar, new er50(zzbudVar.k));
                gi40Var.f = ho50Var2;
                return ho50Var2;
        }
    }
}
