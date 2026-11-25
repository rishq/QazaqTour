package defpackage;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fw40 implements dw40 {
    public final /* synthetic */ byte a;
    public final ec50 b;

    public /* synthetic */ fw40(ec50 ec50Var, byte b) {
        this.a = b;
        this.b = ec50Var;
    }

    @Override // defpackage.dw40
    public final void a(HashMap map) {
        byte b = this.a;
        ec50 ec50Var = this.b;
        switch (b) {
            case 0:
                String str = (String) map.get("gesture");
                if (!TextUtils.isEmpty(str)) {
                    int iHashCode = str.hashCode();
                    if (iHashCode == 97520651) {
                        if (str.equals("flick")) {
                            ec50Var.k(bc50.zzc, true);
                        }
                    } else if (iHashCode == 109399814 && str.equals("shake")) {
                        ec50Var.k(bc50.zzb, true);
                    }
                    ec50Var.k(bc50.zza, true);
                    break;
                }
                break;
            default:
                String str2 = (String) map.get("test_mode_enabled");
                if (!TextUtils.isEmpty(str2)) {
                    ec50Var.f(str2.equals("true"));
                    break;
                }
                break;
        }
    }
}
