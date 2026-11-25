package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class gmz extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ m7x j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmz(m7x m7xVar, Continuation continuation) {
        super(continuation);
        this.j = m7xVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
