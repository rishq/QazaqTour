package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class ex5 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ bx5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex5(bx5 bx5Var, Continuation continuation) {
        super(continuation);
        this.j = bx5Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
