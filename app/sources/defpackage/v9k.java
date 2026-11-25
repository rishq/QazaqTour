package defpackage;

import com.mapbox.maps.plugin.DistanceUnits;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v9k extends unh implements Function1 {
    public final /* synthetic */ j39 h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ float l;
    public final /* synthetic */ float m;
    public final /* synthetic */ float n;
    public final /* synthetic */ float o;
    public final /* synthetic */ long p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ long r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ float t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9k(j39 j39Var, long j, long j2, long j3, float f, float f2, float f3, float f4, long j4, boolean z, long j5, boolean z2, float f5) {
        super(1);
        this.h = j39Var;
        this.i = j;
        this.j = j2;
        this.k = j3;
        this.l = f;
        this.m = f2;
        this.n = f3;
        this.o = f4;
        this.p = j4;
        this.q = z;
        this.r = j5;
        this.s = z2;
        this.t = f5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        cuu cuuVar = (cuu) obj;
        cuuVar.getClass();
        euu euuVarA = cuuVar.getSettings().a();
        euuVarA.g = uq50.g0(this.i);
        euuVarA.h = uq50.g0(this.j);
        euuVarA.i = uq50.g0(this.k);
        j39 j39Var = this.h;
        euuVarA.j = j39Var.x0(this.l);
        euuVarA.k = j39Var.x0(this.m);
        euuVarA.l = j39Var.x0(this.n);
        euuVarA.m = j39Var.x0(this.o);
        euuVarA.n = j39Var.R(this.p);
        boolean z = this.q;
        euuVarA.o = z;
        euuVarA.t = z ? DistanceUnits.d : DistanceUnits.e;
        euuVarA.p = wu9.q(this.r, cv9.MILLISECONDS);
        euuVarA.q = this.s;
        euuVarA.r = this.t;
        euuVarA.s = false;
        cuuVar.setSettings(euuVarA.a());
        return Unit.a;
    }
}
