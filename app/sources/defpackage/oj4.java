package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class oj4 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ rj4 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj4(rj4 rj4Var, Continuation continuation) {
        super(continuation);
        this.j = rj4Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
