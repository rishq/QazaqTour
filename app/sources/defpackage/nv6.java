package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class nv6 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ qv6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv6(qv6 qv6Var, Continuation continuation) {
        super(continuation);
        this.j = qv6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
