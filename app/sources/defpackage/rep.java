package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.parks.downloads.worker.ParkImagePreCacheWorker;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rep extends yk6 {
    public ofy h;
    public eaz i;
    public laz j;
    public laz k;
    public String l;
    public s9p m;
    public List n;
    public /* synthetic */ Object o;
    public final /* synthetic */ ParkImagePreCacheWorker p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rep(ParkImagePreCacheWorker parkImagePreCacheWorker, yk6 yk6Var) {
        super(yk6Var);
        this.p = parkImagePreCacheWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.a(this);
    }
}
