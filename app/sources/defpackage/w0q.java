package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class w0q extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ zv4 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0q(zv4 zv4Var, Continuation continuation) {
        super(continuation);
        this.j = zv4Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
