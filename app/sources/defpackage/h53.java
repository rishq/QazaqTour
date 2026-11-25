package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class h53 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ k53 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h53(k53 k53Var, Continuation continuation) {
        super(continuation);
        this.j = k53Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
