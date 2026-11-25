package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class tj4 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ z8 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj4(z8 z8Var, Continuation continuation) {
        super(continuation);
        this.k = z8Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
