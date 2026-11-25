package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class x1q extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ qoo j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1q(qoo qooVar, Continuation continuation) {
        super(continuation);
        this.j = qooVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
