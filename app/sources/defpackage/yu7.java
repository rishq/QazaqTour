package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yu7 extends yk6 {
    public long h;
    public long i;
    public Collection j;
    public Iterator k;
    public Collection l;
    public /* synthetic */ Object m;
    public final /* synthetic */ jv7 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu7(jv7 jv7Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = jv7Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.b(0L, null, this);
    }
}
