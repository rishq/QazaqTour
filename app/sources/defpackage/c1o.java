package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes5.dex */
public final class c1o extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ ybk k;
    public Collection l;
    public Iterator m;
    public Collection n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1o(ybk ybkVar, Continuation continuation) {
        super(continuation);
        this.k = ybkVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
