package defpackage;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rex {
    public final kfx a;
    public final String b;
    public final String c;
    public final Long d;
    public final Instant e;
    public final String f;
    public final ArrayList g;
    public final bpp h;
    public final String i;
    public final List j;

    public rex(kfx kfxVar, String str, String str2, Long l, Instant instant, String str3, ArrayList arrayList, bpp bppVar, String str4, List list) {
        kfxVar.getClass();
        str.getClass();
        str2.getClass();
        bppVar.getClass();
        list.getClass();
        this.a = kfxVar;
        this.b = str;
        this.c = str2;
        this.d = l;
        this.e = instant;
        this.f = str3;
        this.g = arrayList;
        this.h = bppVar;
        this.i = str4;
        this.j = list;
    }

    public final boolean a() {
        ArrayList arrayListB = b();
        ArrayList arrayList = new ArrayList(jz4.q(10, arrayListB));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(((tex) it.next()).b);
        }
        return CollectionsKt.M0(CollectionsKt.P0(arrayList)).size() > 1;
    }

    public final ArrayList b() {
        bpp bppVar = this.h;
        nfx nfxVar = bppVar.a;
        tex texVar = nfxVar != null ? new tex(y9g.DeclaredFields, nfxVar) : null;
        nfx nfxVar2 = bppVar.b;
        tex texVar2 = nfxVar2 != null ? new tex(y9g.Sprite, nfxVar2) : null;
        nfx nfxVarB = djk.b(this.b);
        return w52.v(new tex[]{texVar, texVar2, nfxVarB != null ? new tex(y9g.FileName, nfxVarB) : null});
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rex)) {
            return false;
        }
        rex rexVar = (rex) obj;
        return this.a == rexVar.a && Intrinsics.f(this.b, rexVar.b) && Intrinsics.f(this.c, rexVar.c) && Intrinsics.f(this.d, rexVar.d) && Intrinsics.f(this.e, rexVar.e) && Intrinsics.f(this.f, rexVar.f) && this.g.equals(rexVar.g) && Intrinsics.f(this.h, rexVar.h) && Intrinsics.f(this.i, rexVar.i) && Intrinsics.f(this.j, rexVar.j);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Long l = this.d;
        int iHashCode = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Instant instant = this.e;
        int iHashCode2 = (iHashCode + (instant == null ? 0 : instant.hashCode())) * 31;
        String str = this.f;
        int iHashCode3 = (this.h.hashCode() + jwo.c(this.g, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31)) * 31;
        String str2 = this.i;
        return this.j.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "StyleEntry(origin=" + this.a + ", fileName=" + this.b + ", filePath=" + this.c + ", fileSizeBytes=" + this.d + ", lastModified=" + this.e + ", variantSuffix=" + this.f + ", siblingVariants=" + this.g + ", parsed=" + this.h + ", parseError=" + this.i + ", stylePackUris=" + this.j + ")";
    }
}
