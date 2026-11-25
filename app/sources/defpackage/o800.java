package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class o800 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ on7 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o800(on7 on7Var, Continuation continuation) {
        super(continuation);
        this.j = on7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
