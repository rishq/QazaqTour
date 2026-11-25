package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.filter.Filter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oo4 extends yk6 {
    public Filter h;
    public String i;
    public /* synthetic */ Object j;
    public final /* synthetic */ n030 k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo4(n030 n030Var, yk6 yk6Var) {
        super(yk6Var);
        this.k = n030Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.n(null, null, this);
    }
}
