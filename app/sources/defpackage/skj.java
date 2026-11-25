package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class skj extends unh implements Function2 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte h;
    public final /* synthetic */ elj i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ o7l k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ s1t p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ zlj r;
    public final /* synthetic */ zy s;
    public final /* synthetic */ zh6 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Map w;
    public final /* synthetic */ h82 x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ skj(elj eljVar, Function0 function0, o7l o7lVar, boolean z, boolean z2, boolean z3, boolean z4, s1t s1tVar, boolean z5, zlj zljVar, zy zyVar, zh6 zh6Var, boolean z6, boolean z7, Map map, h82 h82Var, boolean z8, int i, int i2, int i3, byte b) {
        super(2);
        this.h = b;
        this.i = eljVar;
        this.j = function0;
        this.k = o7lVar;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = s1tVar;
        this.q = z5;
        this.r = zljVar;
        this.s = zyVar;
        this.t = zh6Var;
        this.u = z6;
        this.v = z7;
        this.w = map;
        this.x = h82Var;
        this.y = z8;
        this.z = i;
        this.A = i2;
        this.B = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        int i = this.A;
        int i2 = this.z;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iI0 = p45.i0(i2 | 1);
                int iI1 = p45.i0(i);
                int i3 = this.B;
                e78.c(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, (rk5) obj, iI0, iI1, i3);
                break;
            default:
                ((Number) obj2).intValue();
                int iI2 = p45.i0(i2 | 1);
                int iI3 = p45.i0(i);
                int i4 = this.B;
                e78.c(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, (rk5) obj, iI2, iI3, i4);
                break;
        }
        return Unit.a;
    }
}
