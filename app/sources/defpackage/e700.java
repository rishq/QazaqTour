package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e700 extends yk6 {
    public lvw h;
    public List i;
    public tb60 j;
    public owm k;
    public cga.a l;
    public Iterator m;
    public int n;
    public long o;
    public /* synthetic */ Object p;
    public final /* synthetic */ m700 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e700(m700 m700Var, yk6 yk6Var) {
        super(yk6Var);
        this.q = m700Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Level.ALL_INT;
        return this.q.a(null, 0, 0L, null, null, null, this);
    }
}
