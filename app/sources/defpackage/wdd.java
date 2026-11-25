package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class wdd extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ xdd j;
    public add k;
    public Serializable l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdd(xdd xddVar, Continuation continuation) {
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
