package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qto extends yk6 {
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public sto o;
    public /* synthetic */ Object p;
    public final /* synthetic */ ybk q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qto(ybk ybkVar, Continuation continuation) {
        super(continuation);
        this.q = ybkVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.d(this);
    }
}
