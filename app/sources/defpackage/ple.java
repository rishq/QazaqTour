package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ple extends yk6 {
    public long h;
    public Map i;
    public /* synthetic */ Object j;
    public final /* synthetic */ anc k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ple(anc ancVar, yk6 yk6Var) {
        super(yk6Var);
        this.k = ancVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Level.ALL_INT;
        return this.k.q(0L, this);
    }
}
