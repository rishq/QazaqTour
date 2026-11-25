package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class red extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public int k;
    public final /* synthetic */ s23 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public red(s23 s23Var, Continuation continuation) {
        super(continuation);
        this.l = s23Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.l.emit(null, this);
    }
}
