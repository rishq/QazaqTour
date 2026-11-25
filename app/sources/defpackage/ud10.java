package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class ud10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ a90 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud10(a90 a90Var, Continuation continuation) {
        super(continuation);
        this.j = a90Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
