package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class q0t extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ t0t j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0t(t0t t0tVar, Continuation continuation) {
        super(continuation);
        this.j = t0tVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
