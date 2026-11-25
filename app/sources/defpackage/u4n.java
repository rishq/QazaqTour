package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u4n extends unh implements Function0 {
    public final /* synthetic */ w4n h;
    public final /* synthetic */ n7l i;
    public final /* synthetic */ s4n j;
    public final /* synthetic */ long k;
    public final /* synthetic */ bvf l;
    public final /* synthetic */ int m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ float o;
    public final /* synthetic */ boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4n(w4n w4nVar, n7l n7lVar, s4n s4nVar, long j, bvf bvfVar, int i, boolean z, float f, boolean z2) {
        super(0);
        this.h = w4nVar;
        this.i = n7lVar;
        this.j = s4nVar;
        this.k = j;
        this.l = bvfVar;
        this.m = i;
        this.n = z;
        this.o = f;
        this.p = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.h.w1(oo3.O(this.i, this.j.d()), this.j, this.k, this.l, this.m, this.n, this.o, this.p);
        return Unit.a;
    }
}
