package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gw8 extends yk6 {
    public List h;
    public vie i;
    public iw8 j;
    public List k;
    public long l;
    public /* synthetic */ Object m;
    public final /* synthetic */ iw8 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw8(iw8 iw8Var, yk6 yk6Var) {
        super(yk6Var);
        this.n = iw8Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.b(this, null, null);
    }
}
