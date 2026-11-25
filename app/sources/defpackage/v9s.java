package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class v9s extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ y9s j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9s(y9s y9sVar, Continuation continuation) {
        super(continuation);
        this.j = y9sVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
