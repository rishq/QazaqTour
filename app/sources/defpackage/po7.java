package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class po7 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ jt6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po7(jt6 jt6Var, Continuation continuation) {
        super(continuation);
        this.j = jt6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
