package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class y4m extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ mnl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4m(mnl mnlVar, Continuation continuation) {
        super(continuation);
        this.j = mnlVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
