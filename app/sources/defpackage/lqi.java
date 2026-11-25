package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lqi extends yk6 {
    public long h;
    public List i;
    public z30 j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ov9 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqi(ov9 ov9Var, yk6 yk6Var) {
        super(yk6Var);
        this.m = ov9Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Level.ALL_INT;
        return this.m.q0(0L, null, false, this);
    }
}
