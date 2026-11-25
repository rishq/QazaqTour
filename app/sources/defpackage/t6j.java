package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class t6j extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ qj4 k;
    public List l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6j(qj4 qj4Var, Continuation continuation) {
        super(continuation);
        this.k = qj4Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
