package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class w72 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ z8 j;
    public j15 k;
    public add l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w72(z8 z8Var, Continuation continuation) {
        super(continuation);
        this.j = z8Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
