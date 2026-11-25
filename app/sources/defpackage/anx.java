package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class anx extends yk6 {
    public UpsellTrigger h;
    public els i;
    public els j;
    public els k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ hnx n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anx(hnx hnxVar, yk6 yk6Var) {
        super(yk6Var);
        this.n = hnxVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Level.ALL_INT;
        return this.n.b(null, this);
    }
}
