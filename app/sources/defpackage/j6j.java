package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes4.dex */
public final class j6j extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ k6j k;
    public Collection l;
    public Iterator m;
    public Collection n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6j(k6j k6jVar, Continuation continuation) {
        super(continuation);
        this.k = k6jVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
