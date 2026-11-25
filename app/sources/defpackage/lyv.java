package defpackage;

import com.appsflyer.AppsFlyerProperties;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyv implements sy0, xa0, bzw {
    public final String a;
    public final Boolean b;
    public final String c;
    public final String d;
    public final String e;
    public final ys0 f;
    public final ss0 g;
    public final ws0 h;
    public final ys0 i;

    public /* synthetic */ lyv(String str, ys0 ys0Var, ss0 ss0Var, ws0 ws0Var, ys0 ys0Var2, int i) {
        this(null, null, null, null, str, (i & 64) != 0 ? null : ys0Var, (i & 128) != 0 ? null : ss0Var, (i & 256) != 0 ? null : ws0Var, ys0Var2);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, AppsFlyerProperties.CHANNEL, linkedHashMapW);
        }
        Boolean bool = this.b;
        if (bool != null) {
            linkedHashMapW.put("owned by user", new gc0(bool.booleanValue()));
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "owner id", linkedHashMapW);
        }
        String str3 = this.d;
        if (str3 != null) {
            u.C(str3, "page slug", linkedHashMapW);
        }
        linkedHashMapW.put("raw channel", new sz0(this.e));
        ys0 ys0Var = this.f;
        if (ys0Var != null) {
            linkedHashMapW.put("share asset", new sz0(ys0Var.getAnalyticsValue()));
        }
        ss0 ss0Var = this.g;
        if (ss0Var != null) {
            linkedHashMapW.put("share layout", new sz0(ss0Var.getAnalyticsValue()));
        }
        ws0 ws0Var = this.h;
        if (ws0Var != null) {
            linkedHashMapW.put("share option", new sz0(ws0Var.getAnalyticsValue()));
        }
        ys0 ys0Var2 = this.i;
        if (ys0Var2 != null) {
            linkedHashMapW.put("source", new sz0(ys0Var2.getAnalyticsValue()));
        }
        gb0Var.b("share channel selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ShareChannelSelected : ", sjk.e(new Pair(AppsFlyerProperties.CHANNEL, this.a), new Pair("inspirational_list_type", null), new Pair("owned_by_user", this.b), new Pair("owner_id", this.c), new Pair("page_slug", this.d), new Pair("raw_channel", this.e), new Pair("share_asset", this.f), new Pair("share_layout", this.g), new Pair("share_option", this.h), new Pair("source", this.i)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.a;
        if (str != null) {
            u.C(str, AppsFlyerProperties.CHANNEL, linkedHashMap);
        }
        Boolean bool = this.b;
        if (bool != null) {
            linkedHashMap.put("owned_by_user", new gc0(bool.booleanValue()));
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "owner_id", linkedHashMap);
        }
        String str3 = this.d;
        if (str3 != null) {
            u.C(str3, "page_slug", linkedHashMap);
        }
        linkedHashMap.put("raw_channel", new sz0(this.e));
        ys0 ys0Var = this.f;
        if (ys0Var != null) {
            linkedHashMap.put("share_asset", new sz0(ys0Var.getAnalyticsValue()));
        }
        ss0 ss0Var = this.g;
        if (ss0Var != null) {
            linkedHashMap.put("share_layout", new sz0(ss0Var.getAnalyticsValue()));
        }
        ws0 ws0Var = this.h;
        if (ws0Var != null) {
            linkedHashMap.put("share_option", new sz0(ws0Var.getAnalyticsValue()));
        }
        ys0 ys0Var2 = this.i;
        if (ys0Var2 != null) {
            linkedHashMap.put("source", new sz0(ys0Var2.getAnalyticsValue()));
        }
        c6jVar.x("Share_Channel_Selected", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyv)) {
            return false;
        }
        lyv lyvVar = (lyv) obj;
        return Intrinsics.f(this.a, lyvVar.a) && Intrinsics.f(this.b, lyvVar.b) && Intrinsics.f(this.c, lyvVar.c) && Intrinsics.f(this.d, lyvVar.d) && Intrinsics.f(this.e, lyvVar.e) && this.f == lyvVar.f && this.g == lyvVar.g && this.h == lyvVar.h && this.i == lyvVar.i;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 961;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iA = fbu.a((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.e);
        ys0 ys0Var = this.f;
        int iHashCode4 = (iA + (ys0Var == null ? 0 : ys0Var.hashCode())) * 31;
        ss0 ss0Var = this.g;
        int iHashCode5 = (iHashCode4 + (ss0Var == null ? 0 : ss0Var.hashCode())) * 31;
        ws0 ws0Var = this.h;
        int iHashCode6 = (iHashCode5 + (ws0Var == null ? 0 : ws0Var.hashCode())) * 31;
        ys0 ys0Var2 = this.i;
        return iHashCode6 + (ys0Var2 != null ? ys0Var2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareChannelSelectedEvent(channel=");
        sb.append(this.a);
        sb.append(", inspirational_list_type=null, owned_by_user=");
        sb.append(this.b);
        sb.append(", owner_id=");
        rr4.B(sb, this.c, ", page_slug=", this.d, ", raw_channel=");
        sb.append(this.e);
        sb.append(", share_asset=");
        sb.append(this.f);
        sb.append(", share_layout=");
        sb.append(this.g);
        sb.append(", share_option=");
        sb.append(this.h);
        sb.append(", source=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }

    public lyv(String str, Boolean bool, String str2, String str3, String str4, ys0 ys0Var, ss0 ss0Var, ws0 ws0Var, ys0 ys0Var2) {
        this.a = str;
        this.b = bool;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = ys0Var;
        this.g = ss0Var;
        this.h = ws0Var;
        this.i = ys0Var2;
    }
}
