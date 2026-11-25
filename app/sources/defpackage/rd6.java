package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rd6 extends yk6 {
    public qzi h;
    public List i;
    public q4i j;
    public List k;
    public List l;
    public Collection m;
    public boolean n;
    public boolean o;
    public boolean p;
    public /* synthetic */ Object q;
    public final /* synthetic */ re6 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd6(re6 re6Var, yk6 yk6Var) {
        super(yk6Var);
        this.r = re6Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Level.ALL_INT;
        return this.r.F6(null, null, false, null, false, false, null, this);
    }
}
