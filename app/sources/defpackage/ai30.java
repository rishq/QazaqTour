package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ai30 extends yk6 {
    public tnt h;
    public String i;
    public t6t j;
    public m330 k;
    public String l;
    public vkf m;
    public int n;
    public int o;
    public long p;
    public long q;
    public /* synthetic */ Object r;
    public final /* synthetic */ tnt s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai30(tnt tntVar, yk6 yk6Var) {
        super(yk6Var);
        this.s = tntVar;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Level.ALL_INT;
        return this.s.b(null, null, null, null, null, null, this);
    }
}
