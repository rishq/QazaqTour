package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oe9 extends yk6 {
    public long h;
    public long i;
    public boolean j;
    public int k;
    public Iterator l;
    public /* synthetic */ Object m;
    public final /* synthetic */ w8 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe9(w8 w8Var, Continuation continuation) {
        super(continuation);
        this.n = w8Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.b(null, this);
    }
}
