package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class par {
    public final long a;
    public final hct b;

    public par(long j, hct hctVar) {
        this.a = j;
        this.b = hctVar;
    }

    public final Long a() {
        hct hctVar = this.b;
        boolean z = hctVar.z(33);
        long j = this.a;
        if (z) {
            return Long.valueOf(Process.getStartRequestedElapsedRealtime() + j);
        }
        if (hctVar.z(24)) {
            return Long.valueOf(Process.getStartElapsedRealtime() + j);
        }
        return null;
    }
}
