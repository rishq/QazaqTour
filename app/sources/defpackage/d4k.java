package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class d4k extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ jn6 k;
    public t1d l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4k(jn6 jn6Var, Continuation continuation) {
        super(continuation);
        this.k = jn6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
