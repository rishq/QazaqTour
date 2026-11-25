package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u8j {
    public final j6b a;
    public final to6 b;
    public volatile long c;
    public final t8j d;

    public u8j(j6b j6bVar, to6 to6Var, ozq ozqVar) {
        j6bVar.getClass();
        to6Var.getClass();
        ozqVar.getClass();
        this.a = j6bVar;
        this.b = to6Var;
        vu9 vu9Var = wu9.c;
        this.c = wu9.f(bb20.G0(60, cv9.SECONDS));
        t8j t8jVar = new t8j(ozqVar);
        this.d = t8jVar;
        long jLongValue = ((Number) t8jVar.a.getValue(t8jVar, t8j.b[0])).longValue();
        Long lValueOf = Long.valueOf(jLongValue);
        Continuation continuation = null;
        lValueOf = jLongValue <= 0 ? null : lValueOf;
        if (lValueOf != null) {
            this.c = lValueOf.longValue();
        }
        ln1.f0(to6Var, null, null, new ea(this, continuation, (byte) 11), 3);
    }
}
