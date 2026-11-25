package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hai {
    public final ufx a;
    public final jci b;
    public final z340 c;
    public final tai d;
    public final rai e;
    public final float f;
    public final float g;
    public final ufx h;
    public final ufx i;
    public final uiy j;
    public final aso k;
    public final aso l;

    public hai(ufx ufxVar, jci jciVar, z340 z340Var, tai taiVar, rai raiVar, float f, uiy uiyVar, cso csoVar, cso csoVar2, int i) {
        ufx ufxVar2;
        rai raiVar2;
        ufx ufxVar3 = d19.d;
        if ((i & 1) != 0) {
            mx8 mx8Var = zfx.a;
            ufxVar2 = ufxVar3;
        } else {
            ufxVar2 = ufxVar;
        }
        jci iciVar = (i & 2) != 0 ? new ici(ufxVar2) : jciVar;
        z340 z340Var2 = (i & 4) != 0 ? new z340((Object) new jv1(2, fa3.a, fa3.class, "default", "default(Landroid/graphics/PointF;Landroid/graphics/PointF;)Lkotlin/Pair;", 0, (byte) 4), (byte) 8) : z340Var;
        tai taiVar2 = (i & 8) != 0 ? new tai(0.0f, 0.0f) : taiVar;
        if ((i & 16) != 0) {
            mx8 mx8Var2 = zfx.a;
            raiVar2 = new rai(ufxVar3, ufxVar3, 1.0f);
        } else {
            raiVar2 = raiVar;
        }
        float f2 = (i & 32) != 0 ? 2.0f : f;
        float f3 = (i & 64) != 0 ? 2.0f : 1.0f;
        mx8 mx8Var3 = zfx.a;
        this(ufxVar2, iciVar, z340Var2, taiVar2, raiVar2, f2, f3, o29.d, (i & 256) != 0 ? hz8.d : ufxVar3, (i & 512) != 0 ? uiy.Size100 : uiyVar, (i & 1024) != 0 ? null : csoVar, (i & 2048) != 0 ? null : csoVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hai)) {
            return false;
        }
        hai haiVar = (hai) obj;
        return Intrinsics.f(this.a, haiVar.a) && Intrinsics.f(this.b, haiVar.b) && Intrinsics.f(this.c, haiVar.c) && Intrinsics.f(this.d, haiVar.d) && Intrinsics.f(this.e, haiVar.e) && fp9.b(this.f, haiVar.f) && fp9.b(this.g, haiVar.g) && Intrinsics.f(this.h, haiVar.h) && Intrinsics.f(this.i, haiVar.i) && this.j == haiVar.j && Intrinsics.f(this.k, haiVar.k) && Intrinsics.f(this.l, haiVar.l);
    }

    public final int hashCode() {
        int iHashCode = (this.j.hashCode() + h18.c(this.i, h18.c(this.h, h18.b(h18.b((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, this.f, 31), this.g, 31), 31), 31)) * 31;
        aso asoVar = this.k;
        int iHashCode2 = (iHashCode + (asoVar == null ? 0 : asoVar.hashCode())) * 31;
        aso asoVar2 = this.l;
        return iHashCode2 + (asoVar2 != null ? asoVar2.hashCode() : 0);
    }

    public final String toString() {
        return "Graph(lineColor=" + this.a + ", lineStyle=" + this.b + ", lineCurve=" + this.c + ", markerSize=" + this.d + ", markerColors=" + this.e + ", lineWidth=" + fp9.c(this.f) + ", dividerWidth=" + fp9.c(this.g) + ", labelColor=" + this.h + ", dividerColor=" + this.i + ", labelTextStyle=" + this.j + ", xAxisLabelPadding=" + this.k + ", yAxisLabelPadding=" + this.l + ")";
    }

    public hai(ufx ufxVar, jci jciVar, z340 z340Var, tai taiVar, rai raiVar, float f, float f2, ufx ufxVar2, ufx ufxVar3, uiy uiyVar, aso asoVar, aso asoVar2) {
        ufxVar.getClass();
        jciVar.getClass();
        z340Var.getClass();
        taiVar.getClass();
        raiVar.getClass();
        ufxVar2.getClass();
        ufxVar3.getClass();
        uiyVar.getClass();
        this.a = ufxVar;
        this.b = jciVar;
        this.c = z340Var;
        this.d = taiVar;
        this.e = raiVar;
        this.f = f;
        this.g = f2;
        this.h = ufxVar2;
        this.i = ufxVar3;
        this.j = uiyVar;
        this.k = asoVar;
        this.l = asoVar2;
    }
}
