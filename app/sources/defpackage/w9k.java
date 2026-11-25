package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w9k extends unh implements Function2 {
    public final /* synthetic */ x9k h;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ aso j;
    public final /* synthetic */ zy k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;
    public final /* synthetic */ long n;
    public final /* synthetic */ float o;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;
    public final /* synthetic */ float r;
    public final /* synthetic */ long s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ long u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ float w;
    public final /* synthetic */ int x;
    public final /* synthetic */ char y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public w9k(x9k x9kVar, o7l o7lVar, aso asoVar, zy zyVar, long j, long j2, long j3, float f, float f2, float f3, float f4, long j4, boolean z, long j5, boolean z2, float f5, int i, int i2, int i3) {
        super(2);
        this.h = x9kVar;
        this.i = o7lVar;
        this.j = asoVar;
        this.k = zyVar;
        this.l = j;
        this.m = j2;
        this.n = j3;
        this.o = f;
        this.p = f2;
        this.q = f3;
        this.r = f4;
        this.s = j4;
        this.t = z;
        this.u = j5;
        this.v = z2;
        this.w = f5;
        this.x = i2;
        this.y = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i = this.x;
        char c = this.y;
        this.h.a(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, (rk5) obj, 1, i, c);
        return Unit.a;
    }
}
