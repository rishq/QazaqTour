package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.model.filter.Filter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uqc extends yk6 {
    public boolean h;
    public Filter i;
    public vie j;
    public rie k;
    public osb l;
    public rie m;
    public rie n;
    public /* synthetic */ Object o;
    public final /* synthetic */ iu p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uqc(iu iuVar, yk6 yk6Var) {
        super(yk6Var);
        this.p = iuVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Level.ALL_INT;
        return this.p.a(false, false, null, null, null, null, this);
    }
}
