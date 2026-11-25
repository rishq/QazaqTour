package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bql extends yk6 {
    public vie h;
    public Set i;
    public boolean j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ eql m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bql(eql eqlVar, yk6 yk6Var) {
        super(yk6Var);
        this.m = eqlVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.e(null, null, null, null, false, false, this);
    }
}
