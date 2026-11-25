package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.model.filter.Filter;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j1d extends yk6 {
    public Filter h;
    public Collection i;
    public Iterator j;
    public Collection k;
    public /* synthetic */ Object l;
    public final /* synthetic */ k1d m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1d(k1d k1dVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = k1dVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.b(null, this);
    }
}
