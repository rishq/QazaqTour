package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class evs extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ ywr j;
    public add k;
    public dus l;
    public Map m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evs(ywr ywrVar, Continuation continuation) {
        super(continuation);
        this.j = ywrVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.emit(null, this);
    }
}
