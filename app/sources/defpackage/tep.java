package defpackage;

import com.qazaqtour.infra.parks.downloads.worker.ParkImagePreCacheWorker;
import java.io.Serializable;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tep extends lwx implements Function2 {
    public oiv h;
    public Object i;
    public Serializable j;
    public AtomicInteger k;
    public Object l;
    public Object m;
    public php n;
    public byte o;
    public final /* synthetic */ siv p;
    public final /* synthetic */ ParkImagePreCacheWorker q;
    public final /* synthetic */ String r;
    public final /* synthetic */ AtomicInteger s;
    public final /* synthetic */ AtomicInteger t;
    public final /* synthetic */ List u;
    public final /* synthetic */ php v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tep(siv sivVar, ParkImagePreCacheWorker parkImagePreCacheWorker, String str, AtomicInteger atomicInteger, AtomicInteger atomicInteger2, List list, php phpVar, Continuation continuation) {
        super(2, continuation);
        this.p = sivVar;
        this.q = parkImagePreCacheWorker;
        this.r = str;
        this.s = atomicInteger;
        this.t = atomicInteger2;
        this.u = list;
        this.v = phpVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new tep(this.p, this.q, this.r, this.s, this.t, this.u, this.v, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((tep) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e3, code lost:
    
        if (r9.c(r1, r4, r12) == r0) goto L33;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tep.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
