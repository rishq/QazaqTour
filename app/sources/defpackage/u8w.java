package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class u8w extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ v8w j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8w(v8w v8wVar, Continuation continuation) {
        super(continuation);
        this.j = v8wVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
