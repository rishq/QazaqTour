package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class rr10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ gv6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr10(gv6 gv6Var, Continuation continuation) {
        super(continuation);
        this.j = gv6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
