package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class c5i extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ p2d j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5i(p2d p2dVar, Continuation continuation) {
        super(continuation);
        this.j = p2dVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
