package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
public final class idd extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public final /* synthetic */ dm j;
    public add k;
    public Iterator l;
    public int m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idd(dm dmVar, Continuation continuation) {
        super(continuation);
        this.j = dmVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.j.collect(null, this);
    }
}
