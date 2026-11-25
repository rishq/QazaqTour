package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class nej {
    public static final jej Companion = new jej();
    public static final xvh[] g;
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final Map e;
    public final Integer f;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        g = new xvh[]{null, null, null, myh.a(f2iVar, new v5j((byte) 7)), myh.a(f2iVar, new v5j((byte) 8)), null};
    }

    public nej(int i, String str, String str2, String str3, List list, Map map, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = y9a.b;
        } else {
            this.d = list;
        }
        if ((i & 16) == 0) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            this.e = aaaVar;
        } else {
            this.e = map;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nej)) {
            return false;
        }
        nej nejVar = (nej) obj;
        return Intrinsics.f(this.a, nejVar.a) && Intrinsics.f(this.b, nejVar.b) && Intrinsics.f(this.c, nejVar.c) && Intrinsics.f(this.d, nejVar.d) && Intrinsics.f(this.e, nejVar.e) && Intrinsics.f(this.f, nejVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iA = yjx.a(fbu.b((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.d), 31, this.e);
        Integer num = this.f;
        return iA + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("LogManifest(userID=", this.a, ", deviceModel=", this.b, ", deviceMemory=");
        yjx.w(sbW, this.c, ", sessions=", this.d, ", navigatorRecordingFileNames=");
        sbW.append(this.e);
        sbW.append(", dbDumpBytes=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }

    public nej(String str, String str2, String str3, List list, LinkedHashMap linkedHashMap) {
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = linkedHashMap;
        this.f = null;
    }
}
