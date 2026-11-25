package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class l4x extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ e2k j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4x(e2k e2kVar, Continuation continuation) {
        super(continuation);
        this.j = e2kVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
