package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wul {
    public final mth a;
    public final AtomicReference b = new AtomicReference(null);
    public final LinkedHashMap c = new LinkedHashMap();
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();

    public wul(mth mthVar) {
        this.a = mthVar;
    }

    public final void a(uul uulVar, long j, String str) {
        uul uulVar2 = (uul) this.b.getAndSet(uulVar);
        if (uulVar2 != null && uulVar2.b == uulVar.b && Intrinsics.f(uulVar2.a, uulVar.a)) {
            return;
        }
        this.a.invoke(Long.valueOf(j), str);
    }
}
