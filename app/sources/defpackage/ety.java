package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ety {
    public final String a;
    public final ArrayList b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final cty f;
    public final List g;

    public ety(String str, ArrayList arrayList, Integer num, Integer num2, Integer num3, cty ctyVar, List list) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = arrayList;
        this.c = num;
        this.d = num2;
        this.e = num3;
        this.f = ctyVar;
        this.g = list;
    }

    public final String a() {
        List list = djk.a;
        String str = this.a;
        str.getClass();
        if (StringsKt.m0(CoreConstants.DOT, str, str).equals("qazaqtour")) {
            return d6e.B("https://console.mapbox.com/studio/tilesets/", str, "/");
        }
        return null;
    }

    public final boolean b() {
        cty ctyVar = this.f;
        return (ctyVar != null ? ctyVar.b : 0L) > 0;
    }

    public final boolean c() {
        return this.b.isEmpty() && b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ety)) {
            return false;
        }
        ety etyVar = (ety) obj;
        return Intrinsics.f(this.a, etyVar.a) && this.b.equals(etyVar.b) && Intrinsics.f(this.c, etyVar.c) && Intrinsics.f(this.d, etyVar.d) && Intrinsics.f(this.e, etyVar.e) && Intrinsics.f(this.f, etyVar.f) && Intrinsics.f(this.g, etyVar.g);
    }

    public final int hashCode() {
        int iC = jwo.c(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        int iHashCode = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        cty ctyVar = this.f;
        return this.g.hashCode() + ((iHashCode3 + (ctyVar != null ? ctyVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TilesetEntry(tilesetId=");
        sb.append(this.a);
        sb.append(", referencedBy=");
        sb.append(this.b);
        sb.append(", sourceMinZoom=");
        sh5.x(sb, this.c, ", sourceMaxZoom=", this.d, ", appliedMaxZoom=");
        sb.append(this.e);
        sb.append(", onDisk=");
        sb.append(this.f);
        sb.append(", nameMatchedSourceLayers=");
        return u.l(")", sb, this.g);
    }
}
