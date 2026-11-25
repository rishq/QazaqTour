package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class aoo extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ k1a j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoo(k1a k1aVar, Continuation continuation) {
        super(continuation);
        this.j = k1aVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
