package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rd8 {
    public final bvt a;
    public final hd8 b = new hd8(this);
    public final hd8 c = new hd8((byte) 2);

    public rd8(bvt bvtVar) {
        this.a = bvtVar;
    }

    public static rpa a(String str) {
        if (Intrinsics.f(str, "PublicLandPartner")) {
            return rpa.PublicLandPartner;
        }
        k530.l(rr4.l("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static spa b(String str) {
        if (Intrinsics.f(str, "UserGroundReport")) {
            return spa.UserGroundReport;
        }
        if (Intrinsics.f(str, "DsGroundReport")) {
            return spa.DsGroundReport;
        }
        k530.l(rr4.l("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public final int c(long j) {
        return ((Number) khg.x0(this.a, false, true, new jc8(j, (byte) 9))).intValue();
    }

    public final List d(long j) {
        return (List) khg.x0(this.a, true, false, new jc8(j, this));
    }

    public final List e(ArrayList arrayList) {
        return (List) khg.x0(this.a, false, true, new od8(this, arrayList, (byte) 1));
    }
}
