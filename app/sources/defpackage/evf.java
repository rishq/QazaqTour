package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class evf extends w63 {
    public int h;

    @Override // defpackage.x2b
    public final int b() {
        return this.h;
    }

    @Override // defpackage.x2b
    public final Object j() {
        return null;
    }

    @Override // defpackage.x2b
    public final void m(long j, long j2, long j3, List list, dpk[] dpkVarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, jElapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, jElapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            ea20.q();
        }
    }

    @Override // defpackage.x2b
    public final int s() {
        return 0;
    }
}
