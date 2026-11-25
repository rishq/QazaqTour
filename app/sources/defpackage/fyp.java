package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class fyp {
    public static final eyp Companion = new eyp();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new vpo(28))};
    public final String a;
    public final List b;

    public fyp(int i, String str, List list) {
        this.a = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.b = y9a.b;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fyp)) {
            return false;
        }
        fyp fypVar = (fyp) obj;
        return Intrinsics.f(this.a, fypVar.a) && Intrinsics.f(this.b, fypVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return coi.h("PermitContactsApiModel(phone=", this.a, ", addresses=", this.b, ")");
    }

    public fyp(String str, List list) {
        list.getClass();
        this.a = str;
        this.b = list;
    }
}
