package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pi00 extends yk6 {
    public ofy h;
    public caz i;
    public laz j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ti00 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi00(ti00 ti00Var, Continuation continuation) {
        super(continuation);
        this.l = ti00Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.b(null, this);
    }
}
