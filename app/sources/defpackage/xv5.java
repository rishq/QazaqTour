package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class xv5 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ wv5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv5(wv5 wv5Var, Continuation continuation) {
        super(continuation);
        this.j = wv5Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
