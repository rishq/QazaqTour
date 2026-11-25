package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class rwa {
    public static final qwa Companion = new qwa();
    public static final xvh[] l = {null, null, null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new qba(25)), null};
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final wya e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final Integer k;

    public /* synthetic */ rwa(int i, String str, String str2, long j, String str3, wya wyaVar, String str4, String str5, String str6, String str7, List list, Integer num) {
        if (127 != (i & ModuleDescriptor.MODULE_VERSION)) {
            waj.j0(i, ModuleDescriptor.MODULE_VERSION, pwa.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = wyaVar;
        this.f = str4;
        this.g = str5;
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = list;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rwa)) {
            return false;
        }
        rwa rwaVar = (rwa) obj;
        return Intrinsics.f(this.a, rwaVar.a) && Intrinsics.f(this.b, rwaVar.b) && this.c == rwaVar.c && Intrinsics.f(this.d, rwaVar.d) && Intrinsics.f(this.e, rwaVar.e) && Intrinsics.f(this.f, rwaVar.f) && Intrinsics.f(this.g, rwaVar.g) && Intrinsics.f(this.h, rwaVar.h) && Intrinsics.f(this.i, rwaVar.i) && Intrinsics.f(this.j, rwaVar.j) && Intrinsics.f(this.k, rwaVar.k);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a((this.e.hashCode() + fbu.a(u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31, 31, this.f), 31, this.g);
        String str = this.h;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.j;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.k;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("EventApiModel(id=", this.a, ", title=", this.b, ", mapId=");
        jg3.j(this.c, ", mapType=", this.d, sbW);
        sbW.append(", owner=");
        sbW.append(this.e);
        sbW.append(", scheduledDate=");
        sbW.append(this.f);
        rr4.B(sbW, ", scheduledTime=", this.g, ", timeZone=", this.h);
        sbW.append(", notes=");
        sbW.append(this.i);
        sbW.append(", attendees=");
        sbW.append(this.j);
        sbW.append(", attendeeCount=");
        sbW.append(this.k);
        sbW.append(")");
        return sbW.toString();
    }
}
