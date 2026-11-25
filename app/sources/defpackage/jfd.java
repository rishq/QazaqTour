package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class jfd extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ qm j;
    public add k;
    public els l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfd(qm qmVar, Continuation continuation) {
        super(continuation);
        this.j = qmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
