package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class g1w extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ inu j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1w(inu inuVar, Continuation continuation) {
        super(continuation);
        this.j = inuVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
