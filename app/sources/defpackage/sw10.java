package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class sw10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ nrv j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw10(nrv nrvVar, Continuation continuation) {
        super(continuation);
        this.j = nrvVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
