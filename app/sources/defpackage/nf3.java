package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nf3 extends unh implements Function1 {
    public final /* synthetic */ float h;
    public final /* synthetic */ float i;
    public final /* synthetic */ int j;
    public final /* synthetic */ rwv k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf3(float f, float f2, int i, rwv rwvVar, boolean z) {
        super(1);
        this.h = f;
        this.i = f2;
        this.j = i;
        this.k = rwvVar;
        this.l = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        rdt rdtVar = (rdt) obj;
        float fB = rdtVar.t.b() * this.h;
        float fB2 = rdtVar.t.b() * this.i;
        rdtVar.h((fB <= 0.0f || fB2 <= 0.0f) ? null : new lf3(this.j, fB, fB2));
        rwv rwvVar = this.k;
        if (rwvVar == null) {
            rwvVar = bb20.k;
        }
        rdtVar.x(rwvVar);
        rdtVar.f(this.l);
        return Unit.a;
    }
}
