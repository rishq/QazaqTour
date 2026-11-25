package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d6x extends yk6 {
    public add h;
    public f6x i;
    public m7h j;
    public Object k;
    public Object l;
    public /* synthetic */ Object m;
    public final /* synthetic */ e6x n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6x(e6x e6xVar, Continuation continuation) {
        super(continuation);
        this.n = e6xVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.collect(null, this);
    }
}
