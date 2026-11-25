package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class n810 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ mt6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n810(mt6 mt6Var, Continuation continuation) {
        super(continuation);
        this.j = mt6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
