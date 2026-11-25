package defpackage;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ysy {
    public final String a;
    public final String b;
    public final byte c;
    public final byte d;
    public final Long e;
    public final boolean f;
    public final Map g;
    public final Long h;
    public final Long i;
    public final wu9 j;
    public final m3j k;

    /* JADX WARN: Type inference failed for: r9v1, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r9v2, types: [byte, int] */
    public ysy(String str, String str2, long j, long j2, Long l, Map map, wu9 wu9Var, m3j m3jVar, int i) {
        Map map2;
        Long l2 = (i & 16) != 0 ? null : l;
        boolean z = (i & 32) == 0;
        if ((i & 64) != 0) {
            map2 = aaa.b;
            map2.getClass();
        } else {
            map2 = map;
        }
        Long l3 = (i & 128) != 0 ? null : 0L;
        Long l4 = (i & 256) != 0 ? null : 1L;
        wu9 wu9Var2 = (i & 512) == 0 ? wu9Var : null;
        m3j m3jVar2 = (i & 1024) != 0 ? m3j.None : m3jVar;
        map2.getClass();
        m3jVar2.getClass();
        this.a = str;
        this.b = str2;
        this.c = (int) j;
        this.d = (int) j2;
        this.e = l2;
        this.f = z;
        this.g = map2;
        this.h = l3;
        this.i = l4;
        this.j = wu9Var2;
        this.k = m3jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ysy)) {
            return false;
        }
        ysy ysyVar = (ysy) obj;
        return this.a.equals(ysyVar.a) && this.b.equals(ysyVar.b) && ((long) this.c) == ((long) ysyVar.c) && ((long) this.d) == ((long) ysyVar.d) && Intrinsics.f(this.e, ysyVar.e) && this.f == ysyVar.f && this.g.equals(ysyVar.g) && Intrinsics.f(this.h, ysyVar.h) && Intrinsics.f(this.i, ysyVar.i) && Intrinsics.f(this.j, ysyVar.j) && this.k == ysyVar.k;
    }

    public final int hashCode() {
        int iB = u.b(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Long l = this.e;
        int iA = yjx.a(jg3.b((iB + (l == null ? 0 : l.hashCode())) * 31, 31, this.f), 31, this.g);
        Long l2 = this.h;
        int iHashCode = (iA + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.i;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        wu9 wu9Var = this.j;
        return this.k.hashCode() + ((iHashCode2 + (wu9Var != null ? Long.hashCode(wu9Var.b) : 0)) * 31);
    }

    public final String toString() {
        long j = this.c;
        long j2 = this.d;
        StringBuilder sbW = rr4.w("TileSourceConfig(sourceId=", this.a, ", pathTemplate=", this.b, ", minZoom=");
        sbW.append(j);
        u.B(j2, ", maxZoom=", ", tileSize=", sbW);
        sbW.append(this.e);
        sbW.append(", requiresApiKey=");
        sbW.append(this.f);
        sbW.append(", extraQuery=");
        sbW.append(this.g);
        sbW.append(", prefetchZoomDelta=");
        sbW.append(this.h);
        sbW.append(", maxOverscaleFactorForParentTiles=");
        sbW.append(this.i);
        sbW.append(", tileRequestDelay=");
        sbW.append(this.j);
        sbW.append(", loadingTracking=");
        sbW.append(this.k);
        sbW.append(")");
        return sbW.toString();
    }
}
