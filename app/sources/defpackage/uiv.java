package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uiv extends nbv {
    public final /* synthetic */ AtomicReferenceArray h;

    public uiv(long j, uiv uivVar, int i) {
        super(j, uivVar, i);
        this.h = new AtomicReferenceArray(tiv.f);
    }

    @Override // defpackage.nbv
    public final int g() {
        return tiv.f;
    }

    @Override // defpackage.nbv
    public final void h(int i, CoroutineContext coroutineContext) {
        this.h.set(i, tiv.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.e + ", hashCode=" + hashCode() + ']';
    }
}
