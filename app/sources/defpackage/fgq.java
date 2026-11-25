package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fgq extends yk6 {
    public List h;
    public Map i;
    public Iterator j;
    public y2r k;
    public Map l;
    public y2r m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ mgq p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgq(mgq mgqVar, yk6 yk6Var) {
        super(yk6Var);
        this.p = mgqVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.e(null, this);
    }
}
