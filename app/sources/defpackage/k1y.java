package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.sync.task.SyncTaskWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k1y extends yk6 {
    public laz h;
    public s1y i;
    public /* synthetic */ Object j;
    public final /* synthetic */ SyncTaskWorker k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1y(SyncTaskWorker syncTaskWorker, yk6 yk6Var) {
        super(yk6Var);
        this.k = syncTaskWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.c(null, null, null, this);
    }
}
