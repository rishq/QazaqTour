package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class zx1 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ cy1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx1(cy1 cy1Var, Continuation continuation) {
        super(continuation);
        this.j = cy1Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
