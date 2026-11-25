package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class r1k extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ q1k j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1k(q1k q1kVar, Continuation continuation) {
        super(continuation);
        this.j = q1kVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
