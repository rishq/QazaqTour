package defpackage;

import ch.qos.logback.classic.Level;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nk30 extends yk6 {
    public qk30 h;
    public File i;
    public List j;
    public Iterator k;
    public File l;
    public int m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ qk30 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk30(qk30 qk30Var, yk6 yk6Var) {
        super(yk6Var);
        this.p = qk30Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.e(null, null, 0, 0, this);
    }
}
