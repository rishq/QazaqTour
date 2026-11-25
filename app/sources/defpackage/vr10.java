package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class vr10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ m500 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr10(m500 m500Var, Continuation continuation) {
        super(continuation);
        this.j = m500Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
