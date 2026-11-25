package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class c6b extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ f6b j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6b(f6b f6bVar, Continuation continuation) {
        super(continuation);
        this.j = f6bVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
