package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ke4 {
    public static final je4 Companion = new je4();
    public static final xvh[] d = {myh.a(f2i.PUBLICATION, new au1(28)), null, null};
    public final List a;
    public final String b;
    public final Integer c;

    public /* synthetic */ ke4(int i, List list, String str, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ke4)) {
            return false;
        }
        ke4 ke4Var = (ke4) obj;
        return Intrinsics.f(this.a, ke4Var.a) && Intrinsics.f(this.b, ke4Var.b) && Intrinsics.f(this.c, ke4Var.c);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SocialProof(avatarUrls=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", participantCount=");
        return jwo.l(sb, this.c, ")");
    }
}
