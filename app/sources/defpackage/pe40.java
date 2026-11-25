package defpackage;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.zzbud;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pe40 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zzbud b;

    public /* synthetic */ pe40(zzbud zzbudVar, byte b) {
        this.a = b;
        this.b = zzbudVar;
    }

    @Override // defpackage.g560
    public final lpi a(Object obj) {
        byte b = this.a;
        zzbud zzbudVar = this.b;
        switch (b) {
            case 0:
                qd50 qd50Var = (qd50) obj;
                bg40 bg40Var = new bg40(new JsonReader(new InputStreamReader(qd50Var.a)), qd50Var.b);
                Bundle bundle = zzbudVar.o;
                try {
                    bg40Var.b = ua40.f.a.h(zzbudVar.b).toString();
                    break;
                } catch (JSONException unused) {
                    bg40Var.b = "{}";
                }
                if (!bundle.isEmpty()) {
                    try {
                        bg40Var.c = ua40.f.a.h(bundle).toString();
                        break;
                    } catch (JSONException unused2) {
                    }
                }
                return ha50.e(bg40Var);
            case 1:
                return ha50.e(new qd50((InputStream) obj, zzbudVar));
            case 2:
                return ha50.e(new qd50((InputStream) obj, zzbudVar));
            default:
                zzbudVar.k = new String(a460.a((InputStream) obj), StandardCharsets.UTF_8);
                return ha50.e(zzbudVar);
        }
    }
}
