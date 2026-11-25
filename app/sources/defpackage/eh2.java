package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eh2 extends yk6 {
    public fr10 h;
    public dh2 i;
    public Function1 j;
    public /* synthetic */ Object k;
    public final /* synthetic */ fh2 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh2(fh2 fh2Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = fh2Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.a(null, null, null, this);
    }
}
