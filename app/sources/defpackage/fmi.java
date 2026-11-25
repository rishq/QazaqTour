package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class fmi extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ qj4 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmi(qj4 qj4Var, Continuation continuation) {
        super(continuation);
        this.k = qj4Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
