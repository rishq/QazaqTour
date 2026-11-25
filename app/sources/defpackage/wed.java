package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class wed extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ s23 j;
    public Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wed(s23 s23Var, Continuation continuation) {
        super(continuation);
        this.j = s23Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
