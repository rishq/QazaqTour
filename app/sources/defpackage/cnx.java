package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cnx extends yk6 {
    public UpsellTrigger h;
    public y2r i;
    public inx j;
    public /* synthetic */ Object k;
    public final /* synthetic */ hnx l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnx(hnx hnxVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = hnxVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.d(null, null, this);
    }
}
