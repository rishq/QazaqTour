package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class gx10 extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ ew10 k;
    public Collection l;
    public Iterator m;
    public zjn n;
    public uun o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx10(ew10 ew10Var, Continuation continuation) {
        super(continuation);
        this.k = ew10Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
