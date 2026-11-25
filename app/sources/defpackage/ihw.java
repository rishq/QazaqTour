package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ihw extends unh implements Function1 {
    public final /* synthetic */ long h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ ook k;
    public final /* synthetic */ jdq l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ihw(jhw jhwVar, long j, int i, int i2, ook ookVar, jdq jdqVar) {
        super(1);
        this.h = j;
        this.i = i;
        this.j = i2;
        this.k = ookVar;
        this.l = jdqVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        idq idqVar = (idq) obj;
        long j = (((long) this.i) << 32) | (((long) this.j) & 4294967295L);
        huh layoutDirection = this.k.getLayoutDirection();
        long j2 = this.h;
        float f = (((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f2 = (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        float f3 = layoutDirection == huh.Ltr ? -1.0f : (-1.0f) * (-1.0f);
        float f4 = (1.0f - 1.0f) * f2;
        int iRound = Math.round((f3 + 1.0f) * f);
        idq.n(idqVar, this.l, (((long) Math.round(f4)) & 4294967295L) | (((long) iRound) << 32));
        return Unit.a;
    }
}
