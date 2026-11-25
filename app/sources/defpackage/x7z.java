package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class x7z extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ ywr k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7z(ywr ywrVar, Continuation continuation) {
        super(continuation);
        this.k = ywrVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
