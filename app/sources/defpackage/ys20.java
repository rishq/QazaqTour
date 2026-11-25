package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class ys20 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ aw4 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys20(aw4 aw4Var, Continuation continuation) {
        super(continuation);
        this.j = aw4Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
