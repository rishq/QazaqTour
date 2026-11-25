package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class sp7 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public Object j;
    public add k;
    public final /* synthetic */ tp7 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp7(tp7 tp7Var, Continuation continuation) {
        super(continuation);
        this.l = tp7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.l.emit(null, this);
    }
}
