package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class xbp extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ sbp k;
    public Collection l;
    public Iterator m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbp(sbp sbpVar, Continuation continuation) {
        super(continuation);
        this.k = sbpVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
