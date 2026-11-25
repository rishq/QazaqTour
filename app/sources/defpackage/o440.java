package defpackage;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o440 implements AppOpsManager$OnOpActiveChangedListener {
    public final /* synthetic */ p440 a;

    public o440(p440 p440Var) {
        this.a = p440Var;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        p440 p440Var = this.a;
        if (z) {
            p440Var.a = System.currentTimeMillis();
            p440Var.d = true;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (p440Var.b > 0) {
            long j = p440Var.b;
            if (jCurrentTimeMillis >= j) {
                p440Var.c = jCurrentTimeMillis - j;
            }
        }
        p440Var.d = false;
    }
}
