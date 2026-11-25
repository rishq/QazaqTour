package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class cmu extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ zjp k;
    public Map l;
    public Map m;
    public Iterator n;
    public s0k o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmu(zjp zjpVar, Continuation continuation) {
        super(continuation);
        this.k = zjpVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.i |= Level.ALL_INT;
        return this.k.emit(null, this);
    }
}
