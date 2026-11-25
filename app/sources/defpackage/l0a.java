package defpackage;

import java.time.Instant;
import java.time.ZoneOffset;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l0a implements xyg {
    public static final v6i g = b0f.r(1000000);
    public static final v6i h = b0f.r(-1000000);
    public final Instant a;
    public final ZoneOffset b;
    public final Instant c;
    public final ZoneOffset d;
    public final v6i e;
    public final l2l f;

    static {
        uw uwVar = uw.TOTAL;
        o6i o6iVar = v6i.d;
        p9q.y("ElevationGained", uwVar, "elevation", new vi7((byte) 18));
    }

    public l0a(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, v6i v6iVar) {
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
        mri.S(v6iVar, h, "elevation");
        mri.T(v6iVar, g, "elevation");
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
        if (!(obj instanceof l0a)) {
            return false;
        }
        l0a l0aVar = (l0a) obj;
        return this.e.equals(l0aVar.e) && Intrinsics.f(this.a, l0aVar.a) && Intrinsics.f(this.b, l0aVar.b) && Intrinsics.f(this.c, l0aVar.c) && Intrinsics.f(this.d, l0aVar.d) && this.f.equals(l0aVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + (this.e.hashCode() * 31)) * 31;
        ZoneOffset zoneOffset = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (zoneOffset != null ? zoneOffset.hashCode() : 0)) * 31)) * 31;
        ZoneOffset zoneOffset2 = this.d;
        return this.f.hashCode() + ((iHashCode2 + (zoneOffset2 != null ? zoneOffset2.hashCode() : 0)) * 31);
    }
}
