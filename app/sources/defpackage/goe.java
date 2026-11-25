package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class goe extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ tcb j;
    public add k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public goe(tcb tcbVar, Continuation continuation) {
        super(continuation);
        this.j = tcbVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
