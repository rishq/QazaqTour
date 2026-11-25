package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ngs {
    public static final ngs i;
    public final String a;
    public final List b;
    public final List c;
    public final String d;
    public final boolean e;
    public final a f;
    public final boolean g;
    public final boolean h;

    static {
        y9a y9aVar = y9a.b;
        i = new ngs("", y9aVar, y9aVar, "", false, a.d.INSTANCE, true, false);
    }

    public ngs(String str, List list, List list2, String str2, boolean z, a aVar, boolean z2, boolean z3) {
        list.getClass();
        list2.getClass();
        aVar.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = str2;
        this.e = z;
        this.f = aVar;
        this.g = z2;
        this.h = z3;
    }

    public static ngs a(ngs ngsVar, String str, ArrayList arrayList, ArrayList arrayList2, String str2, boolean z, a aVar, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            str = ngsVar.a;
        }
        String str3 = str;
        List list = arrayList;
        if ((i2 & 2) != 0) {
            list = ngsVar.b;
        }
        List list2 = list;
        List list3 = arrayList2;
        if ((i2 & 4) != 0) {
            list3 = ngsVar.c;
        }
        List list4 = list3;
        if ((i2 & 8) != 0) {
            str2 = ngsVar.d;
        }
        String str4 = str2;
        if ((i2 & 16) != 0) {
            z = ngsVar.e;
        }
        boolean z3 = z;
        if ((i2 & 32) != 0) {
            aVar = ngsVar.f;
        }
        a aVar2 = aVar;
        boolean z4 = (i2 & 64) != 0 ? ngsVar.g : z2;
        boolean z5 = (i2 & 128) != 0 ? ngsVar.h : false;
        ngsVar.getClass();
        list2.getClass();
        list4.getClass();
        aVar2.getClass();
        return new ngs(str3, list2, list4, str4, z3, aVar2, z4, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ngs)) {
            return false;
        }
        ngs ngsVar = (ngs) obj;
        return this.a.equals(ngsVar.a) && Intrinsics.f(this.b, ngsVar.b) && Intrinsics.f(this.c, ngsVar.c) && this.d.equals(ngsVar.d) && this.e == ngsVar.e && Intrinsics.f(this.f, ngsVar.f) && this.g == ngsVar.g && this.h == ngsVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + jg3.b((this.f.hashCode() + jg3.b(fbu.a(fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingEditViewState(recordingName=");
        sb.append(this.a);
        sb.append(", activityItems=");
        sb.append(this.b);
        sb.append(", conditionItems=");
        sb.append(this.c);
        sb.append(", notes=");
        sb.append(this.d);
        sb.append(", showLoading=");
        sb.append(this.e);
        sb.append(", privacyLevel=");
        sb.append(this.f);
        sb.append(", isEditingRecording=");
        return rr4.m(", isConditionsEnabled=", ")", sb, this.g, this.h);
    }
}
