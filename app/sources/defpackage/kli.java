package defpackage;

import com.mapbox.common.MapboxServices;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kli implements qli {
    public final bpy a;
    public final cpy b;
    public final bpy c;
    public final Long d;

    public kli(bpy bpyVar, cpy cpyVar, bpy bpyVar2, Long l) {
        this.a = bpyVar;
        this.b = cpyVar;
        this.c = bpyVar2;
        this.d = l;
    }

    @Override // defpackage.qli
    public final cpy a() {
        return this.b;
    }

    @Override // defpackage.sli
    public final String b() {
        return MapboxServices.MAPS;
    }

    @Override // defpackage.qli
    public final cpy c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kli)) {
            return false;
        }
        kli kliVar = (kli) obj;
        return this.a.equals(kliVar.a) && this.b.equals(kliVar.b) && this.c.equals(kliVar.c) && Intrinsics.f(this.d, kliVar.d);
    }

    @Override // defpackage.qli
    public final cpy getTitle() {
        return this.a;
    }

    public final int hashCode() {
        int iA = d6e.a(this.c.a, rr4.b(this.b, Integer.hashCode(this.a.a) * 31, 31), 31);
        Long l = this.d;
        return iA + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "CustomRoutesAndMapsTile(title=" + this.a + ", subtitle=" + this.b + ", imageContentDescription=" + this.c + ", mapRemoteId=" + this.d + ")";
    }
}
