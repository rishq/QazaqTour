package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.shared.tooltips.domain.Tooltip;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m5z extends yk6 {
    public Tooltip h;
    public g4z i;
    public Object j;
    public Object k;
    public Object l;
    public int m;
    public int n;
    public boolean o;
    public /* synthetic */ Object p;
    public final /* synthetic */ q5z q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5z(q5z q5zVar, yk6 yk6Var) {
        super(yk6Var);
        this.q = q5zVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.D6(null, null, 0, this);
    }
}
