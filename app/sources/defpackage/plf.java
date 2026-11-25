package defpackage;

import ch.qos.logback.classic.Level;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class plf extends yk6 {
    public String h;
    public List i;
    public ZonedDateTime j;
    public ZonedDateTime k;
    public ArrayList l;
    public dlf m;
    public /* synthetic */ Object n;
    public final /* synthetic */ qlf o;
    public int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public plf(qlf qlfVar, yk6 yk6Var) {
        super(yk6Var);
        this.o = qlfVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.n = obj;
        this.p |= Level.ALL_INT;
        return this.o.e(this, null, null);
    }
}
