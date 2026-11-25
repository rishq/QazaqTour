package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fe10 extends yk6 {
    public b4e h;
    public Function0 i;
    public float j;
    public /* synthetic */ Object k;
    public final /* synthetic */ ge10 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe10(ge10 ge10Var, yk6 yk6Var) {
        super(yk6Var);
        this.l = ge10Var;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= Level.ALL_INT;
        return this.l.a(null, null, this);
    }
}
