package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class wd7 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ zd7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd7(zd7 zd7Var, Continuation continuation) {
        super(continuation);
        this.j = zd7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
