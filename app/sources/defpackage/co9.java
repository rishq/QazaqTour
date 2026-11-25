package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class co9 {
    public final scn a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public co9(scn scnVar) {
        this.a = scnVar;
    }

    public static /* synthetic */ void b(co9 co9Var, long j, Throwable th, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        co9Var.a(j, th, false);
    }

    public final void a(long j, Throwable th, boolean z) {
        bo9 bo9Var = (bo9) this.b.remove(Long.valueOf(j));
        if (bo9Var == null) {
            bo9Var = this.a;
        }
        bo9Var.b(j, th, z);
    }
}
