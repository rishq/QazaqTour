package defpackage;

import com.google.android.gms.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bm60 {
    public ln60 a;

    public boolean a() {
        ln60 ln60Var = this.a;
        try {
            return va30.a(ln60Var.b).c(128, a.GOOGLE_PLAY_STORE_PACKAGE).versionCode >= 80837300;
        } catch (Exception e) {
            qc60 qc60Var = ln60Var.j;
            ln60.e(qc60Var);
            qc60Var.p.a(e, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
