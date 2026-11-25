package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class sr10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ g96 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr10(g96 g96Var, Continuation continuation) {
        super(continuation);
        this.j = g96Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
