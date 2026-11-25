package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yum extends yk6 {
    public h5n h;
    public evg i;
    public List j;
    public gf00 k;
    public Set l;
    public /* synthetic */ Object m;
    public final /* synthetic */ zum n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yum(zum zumVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = zumVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.E6(null, this);
    }
}
