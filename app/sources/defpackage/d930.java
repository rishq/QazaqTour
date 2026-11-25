package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class d930 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ e930 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d930(e930 e930Var, Continuation continuation) {
        super(continuation);
        this.j = e930Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
