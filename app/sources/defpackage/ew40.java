package defpackage;

import android.content.SharedPreferences;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ew40 implements dw40 {
    public final /* synthetic */ byte a;
    public final mp60 b;

    public /* synthetic */ ew40(mp60 mp60Var, byte b) {
        this.a = b;
        this.b = mp60Var;
    }

    @Override // defpackage.dw40
    public final void a(HashMap map) {
        switch (this.a) {
            case 0:
                boolean z = Boolean.parseBoolean((String) map.get("content_url_opted_out"));
                mp60 mp60Var = this.b;
                mp60Var.l();
                synchronized (mp60Var.a) {
                    try {
                        if (mp60Var.u == z) {
                            return;
                        }
                        mp60Var.u = z;
                        SharedPreferences.Editor editor = mp60Var.g;
                        if (editor != null) {
                            editor.putBoolean("content_url_opted_out", z);
                            mp60Var.g.apply();
                        }
                        mp60Var.m();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                boolean z2 = Boolean.parseBoolean((String) map.get("content_vertical_opted_out"));
                mp60 mp60Var2 = this.b;
                mp60Var2.l();
                synchronized (mp60Var2.a) {
                    try {
                        if (mp60Var2.v == z2) {
                            return;
                        }
                        mp60Var2.v = z2;
                        SharedPreferences.Editor editor2 = mp60Var2.g;
                        if (editor2 != null) {
                            editor2.putBoolean("content_vertical_opted_out", z2);
                            mp60Var2.g.apply();
                        }
                        mp60Var2.m();
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
