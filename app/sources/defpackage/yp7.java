package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class yp7 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ a9 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp7(a9 a9Var, Continuation continuation) {
        super(continuation);
        this.j = a9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
