package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.map.area.download.AreaDownloadWorker;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m12 extends yk6 {
    public o02 h;
    public /* synthetic */ Object i;
    public final /* synthetic */ AreaDownloadWorker j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m12(AreaDownloadWorker areaDownloadWorker, Continuation continuation) {
        super(continuation);
        this.j = areaDownloadWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Level.ALL_INT;
        return this.j.h(null, this);
    }
}
