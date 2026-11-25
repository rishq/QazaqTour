package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class czn extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ dzn j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czn(dzn dznVar, Continuation continuation) {
        super(continuation);
        this.j = dznVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
