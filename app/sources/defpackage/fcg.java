package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.image.precache.ImagePreCacheWorker;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fcg extends yk6 {
    public AtomicInteger h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ImagePreCacheWorker j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcg(ImagePreCacheWorker imagePreCacheWorker, yk6 yk6Var) {
        super(yk6Var);
        this.j = imagePreCacheWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.b(null, this);
    }
}
