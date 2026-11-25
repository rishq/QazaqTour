package defpackage;

import android.os.Bundle;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sc50 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zzbud b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sc50(Object obj, zzbud zzbudVar, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = zzbudVar;
        this.c = i;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) {
        Bundle bundle;
        byte b = this.a;
        int i = this.c;
        zzbud zzbudVar = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gi40 gi40Var = (gi40) obj2;
                if (zzbudVar != null && (bundle = zzbudVar.n) != null) {
                    bundle.putBoolean("ls", true);
                }
                return ha50.h(((ce50) ((pl60) gi40Var.f).g()).c4(zzbudVar, i), new pe40(zzbudVar, (byte) 1), (pp40) gi40Var.d);
            default:
                f2w f2wVar = (f2w) obj2;
                Bundle bundle2 = zzbudVar.n;
                if (bundle2 != null) {
                    bundle2.putBoolean("ls", true);
                }
                return ha50.h(((ce50) ((pl60) f2wVar.g).g()).d4(zzbudVar, i), new pe40(zzbudVar, (byte) 2), (pp40) f2wVar.d);
        }
    }
}
