package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class q6j extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ l6j j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6j(l6j l6jVar, Continuation continuation) {
        super(continuation);
        this.j = l6jVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
