package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class dx10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ yw10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx10(yw10 yw10Var, Continuation continuation) {
        super(continuation);
        this.j = yw10Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
