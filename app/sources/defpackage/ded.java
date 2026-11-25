package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class ded extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ xdd j;
    public add k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ded(xdd xddVar, Continuation continuation) {
        super(continuation);
        this.j = xddVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
