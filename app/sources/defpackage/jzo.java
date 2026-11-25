package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jzo extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ o7l j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ long l;
    public final /* synthetic */ long m;
    public final /* synthetic */ float n;
    public final /* synthetic */ float o;
    public final /* synthetic */ float p;
    public final /* synthetic */ rwv q;
    public final /* synthetic */ int r;
    public final /* synthetic */ Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jzo(Object obj, int i, o7l o7lVar, Function1 function1, long j, long j2, float f, float f2, float f3, rwv rwvVar, int i2, byte b) {
        super(2);
        this.h = b;
        this.s = obj;
        this.i = i;
        this.j = o7lVar;
        this.k = function1;
        this.l = j;
        this.m = j2;
        this.n = f;
        this.o = f2;
        this.p = f3;
        this.q = rwvVar;
        this.r = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.r;
        Object obj3 = this.s;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iI0 = p45.i0(i | 1);
                uhj.c((yp8) obj3, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, (rk5) obj, iI0);
                break;
            default:
                ((Number) obj2).intValue();
                int iI1 = p45.i0(i | 1);
                uhj.d((lzo) obj3, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }
}
