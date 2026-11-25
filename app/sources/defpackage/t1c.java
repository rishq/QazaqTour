package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class t1c extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ l1c j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1c(l1c l1cVar, Continuation continuation) {
        super(continuation);
        this.j = l1cVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
