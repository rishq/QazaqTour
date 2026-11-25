package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ecz extends yk6 {
    public Location h;
    public abz i;
    public lbz j;
    public /* synthetic */ Object k;
    public final /* synthetic */ pcz l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ecz(pcz pczVar, yk6 yk6Var) {
        super(yk6Var);
        this.l = pczVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.p(null, this);
    }
}
