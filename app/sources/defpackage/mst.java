package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class mst extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ d1o j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mst(d1o d1oVar, Continuation continuation) {
        super(continuation);
        this.j = d1oVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
