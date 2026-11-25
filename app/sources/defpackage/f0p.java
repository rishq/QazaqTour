package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f0p extends yk6 {
    public h0p h;
    public fil i;
    public lwx j;
    public /* synthetic */ Object k;
    public final /* synthetic */ h0p l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0p(h0p h0pVar, Continuation continuation) {
        super(continuation);
        this.l = h0pVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return h0p.s(this.l, null, null, this);
    }
}
