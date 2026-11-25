package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class lle extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ pm k;
    public mf8 l;
    public ggc m;
    public pv5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lle(pm pmVar, Continuation continuation) {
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
