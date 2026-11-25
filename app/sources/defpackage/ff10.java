package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class ff10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public Object j;
    public add k;
    public final /* synthetic */ gf10 l;
    public oil m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff10(gf10 gf10Var, Continuation continuation) {
        super(continuation);
        this.l = gf10Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.l.emit(null, this);
    }
}
