package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class rbp extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ sbp j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbp(sbp sbpVar, Continuation continuation) {
        super(continuation);
        this.j = sbpVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
