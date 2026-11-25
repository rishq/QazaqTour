package defpackage;

import java.time.Instant;
import java.time.ZoneOffset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zj9 implements xyg {
    public static final v6i g = b0f.r(1000000);
    public final Instant a;
    public final ZoneOffset b;
    public final Instant c;
    public final ZoneOffset d;
    public final v6i e;
    public final l2l f;

    static {
        uw uwVar = uw.TOTAL;
        o6i o6iVar = v6i.d;
        p9q.y("Distance", uwVar, "distance", new vi7((byte) 15));
    }

    public zj9(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, v6i v6iVar) {
        l2l l2lVar = l2l.d;
        instant.getClass();
        instant2.getClass();
        l2lVar.getClass();
        this.a = instant;
        this.b = zoneOffset;
        this.c = instant2;
        this.d = zoneOffset2;
        this.e = v6iVar;
        this.f = l2lVar;
        mri.S(v6iVar, v6iVar.b(), "distance");
        mri.T(v6iVar, g, "distance");
        if (instant.isBefore(instant2)) {
            return;
        }
        k530.l("startTime must be before endTime.");
        throw null;
    }

    @Override // defpackage.r6s
    public final l2l a() {
        return this.f;
    }

    @Override // defpackage.xyg
    public final ZoneOffset b() {
        return this.b;
    }

    @Override // defpackage.xyg
    public final Instant c() {
        return this.a;
    }

    @Override // defpackage.xyg
    public final Instant d() {
        return this.c;
    }

    @Override // defpackage.xyg
    public final ZoneOffset e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj9)) {
            return false;
        }
        zj9 zj9Var = (zj9) obj;
        v6i v6iVar = zj9Var.e;
        v6i v6iVar2 = this.e;
        return v6iVar2.equals(v6iVar) && Intrinsics.f(this.a, zj9Var.a) && Intrinsics.f(this.b, zj9Var.b) && Intrinsics.f(this.c, zj9Var.c) && Intrinsics.f(this.d, zj9Var.d) && this.f.equals(zj9Var.f) && v6iVar2.a() == v6iVar.a();
    }

    public final int hashCode() {
        v6i v6iVar = this.e;
        int iHashCode = (this.a.hashCode() + (v6iVar.hashCode() * 31)) * 31;
        ZoneOffset zoneOffset = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (zoneOffset != null ? zoneOffset.hashCode() : 0)) * 31)) * 31;
        ZoneOffset zoneOffset2 = this.d;
        int iHashCode3 = zoneOffset2 != null ? zoneOffset2.hashCode() : 0;
        return Double.hashCode(v6iVar.a()) + ((this.f.hashCode() + ((iHashCode2 + iHashCode3) * 31)) * 31);
    }
}
