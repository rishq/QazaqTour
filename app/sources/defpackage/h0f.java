package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h0f implements ThreadFactory {
    public final String b;
    public final boolean c;
    public final AtomicInteger d = new AtomicInteger();

    public h0f(ud udVar, String str, boolean z) {
        this.b = str;
        this.c = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        g0f g0fVar = new g0f(new a6e(this, runnable, false, (byte) 7));
        g0fVar.setName("glide-" + this.b + "-thread-" + this.d.getAndIncrement());
        return g0fVar;
    }
}
