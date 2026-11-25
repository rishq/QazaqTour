package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class rre extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ le6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rre(le6 le6Var, Continuation continuation) {
        super(continuation);
        this.j = le6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
