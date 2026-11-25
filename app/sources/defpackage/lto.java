package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lto extends yk6 {
    public h1j h;
    public aie i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public oil q;
    public int r;
    public int s;
    public /* synthetic */ Object t;
    public final /* synthetic */ sto u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lto(sto stoVar, Continuation continuation) {
        super(continuation);
        this.u = stoVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Level.ALL_INT;
        return this.u.d(null, null, this);
    }
}
