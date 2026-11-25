package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pdl implements Function1 {
    public final /* synthetic */ ftg b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ mr4 e;

    public pdl(ftg ftgVar, long j, long j2, mr4 mr4Var) {
        this.b = ftgVar;
        this.c = j;
        this.d = j2;
        this.e = mr4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((am9) obj).getClass();
        return oo3.U(((om9) this.b.f).a(this.c, this.d), this.e, new t4x(5000L, Long.MAX_VALUE), pm9.c);
    }
}
