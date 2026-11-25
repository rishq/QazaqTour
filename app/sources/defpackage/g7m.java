package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g7m extends yk6 {
    public List h;
    public laz i;
    public String j;
    public lvw k;
    public lvw l;
    public /* synthetic */ Object m;
    public final /* synthetic */ i7m n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7m(i7m i7mVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = i7mVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.b(null, null, this);
    }
}
