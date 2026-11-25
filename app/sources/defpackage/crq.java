package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class crq extends yk6 {
    public pqq h;
    public List i;
    public List j;
    public rie k;
    public /* synthetic */ Object l;
    public final /* synthetic */ erq m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crq(erq erqVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = erqVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.J6(null, null, null, null, this);
    }
}
