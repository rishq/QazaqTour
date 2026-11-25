package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
public final class ase extends yk6 {
    public /* synthetic */ Object h;
    public int i;
    public add j;
    public final /* synthetic */ pm k;
    public Collection l;
    public Iterator m;
    public s0k n;
    public b40 o;
    public e60 p;
    public t60 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ase(pm pmVar, Continuation continuation) {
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
