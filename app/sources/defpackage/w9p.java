package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.parks.downloads.worker.ParkDownloadContentWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w9p extends yk6 {
    public long h;
    public long i;
    public s9p j;
    public ParkDownloadContentWorker k;
    public double l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ParkDownloadContentWorker n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9p(ParkDownloadContentWorker parkDownloadContentWorker, yk6 yk6Var) {
        super(yk6Var);
        this.n = parkDownloadContentWorker;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.a(this);
    }
}
