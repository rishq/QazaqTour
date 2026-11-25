package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class qw10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ fw10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw10(fw10 fw10Var, Continuation continuation) {
        super(continuation);
        this.j = fw10Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
