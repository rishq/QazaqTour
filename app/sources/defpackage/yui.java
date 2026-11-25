package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes.dex */
public final class yui extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ s23 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yui(s23 s23Var, Continuation continuation) {
        super(continuation);
        this.k = s23Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
