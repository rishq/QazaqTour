package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.filter.Filter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yqc extends yk6 {
    public sob h;
    public Filter i;
    public psb j;
    public wc5 k;
    public vie l;
    public fqb m;
    public rie n;
    public boolean o;
    public boolean p;
    public /* synthetic */ Object q;
    public final /* synthetic */ iu r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yqc(iu iuVar, yk6 yk6Var) {
        super(yk6Var);
        this.r = iuVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Level.ALL_INT;
        return this.r.h(null, null, null, false, null, this);
    }
}
