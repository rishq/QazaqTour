package defpackage;

import android.net.TrafficStats;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gi30 implements nvg {
    public int a;

    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) {
        int i = this.a;
        if (i > 0) {
            TrafficStats.setThreadStatsTag(i);
        }
        return ((w1s) mvgVar).b(((w1s) mvgVar).e);
    }
}
