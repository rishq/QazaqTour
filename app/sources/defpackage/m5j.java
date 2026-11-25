package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class m5j extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ pm k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5j(pm pmVar, Continuation continuation) {
        super(continuation);
        this.k = pmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
