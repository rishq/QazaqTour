package defpackage;

import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.joran.action.Action;
import io.ktor.http.ContentDisposition;
import java.net.URI;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oeg {
    public final String a;
    public final String b;
    public final leg c;
    public final vdg d;
    public final String e;
    public final boolean f;
    public final k92 g;
    public final boolean h;
    public final boolean i;
    public final Boolean j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final leg o;
    public final String p;

    public oeg(String str, String str2, leg legVar, vdg vdgVar, String str3, boolean z, k92 k92Var, boolean z2, boolean z3, Boolean bool, String str4, String str5, String str6, String str7, leg legVar2) {
        Object fctVar;
        leg legVar3 = legVar;
        vdg vdgVar2 = vdgVar;
        k92 k92Var2 = k92Var;
        leg legVar4 = legVar2;
        str.getClass();
        legVar3.getClass();
        this.a = str;
        this.b = str2;
        this.c = legVar3;
        this.d = vdgVar2;
        this.e = str3;
        this.f = z;
        this.g = k92Var2;
        this.h = z2;
        this.i = z3;
        this.j = bool;
        this.k = str4;
        this.l = str5;
        this.m = str6;
        this.n = str7;
        this.o = legVar4;
        vei veiVarB = a.b();
        if (vdgVar2 != null) {
            vdgVar2 = vdgVar2.equals(tdg.b) ? null : vdgVar2;
            if (vdgVar2 != null) {
                veiVarB.add(new Pair("scale", String.valueOf((int) vdgVar2.a)));
            }
        }
        wdg wdgVar = wdg.c;
        legVar3 = legVar3.equals(wdgVar) ? null : legVar3;
        if (legVar3 != null) {
            veiVarB.add(new Pair(ContentDisposition.Parameters.Size, legVar3.a));
        }
        if (legVar4 != null) {
            legVar4 = legVar4.equals(wdgVar) ? null : legVar4;
            if (legVar4 != null) {
                veiVarB.add(new Pair("static_map_size", legVar4.a));
            }
        }
        if (str3 != null) {
            if ((str3.length() > 0 ? str3 : null) != null) {
                veiVarB.add(new Pair(Action.KEY_ATTRIBUTE, str3));
            }
        }
        if ((z ? Boolean.valueOf(z) : null) != null) {
            veiVarB.add(new Pair("show_3d", "yes"));
        }
        if (k92Var2 != null) {
            k92Var2 = k92Var2.equals(meg.b) ? null : k92Var2;
            if (k92Var2 != null) {
                veiVarB.add(new Pair("style", k92Var2.e()));
            }
        }
        if ((z2 ? Boolean.valueOf(z2) : null) != null) {
            veiVarB.add(new Pair("show_placeholder", "yes"));
        }
        if ((z3 ? Boolean.valueOf(z3) : null) != null) {
            veiVarB.add(new Pair("pois", "true"));
        }
        if (bool != null) {
            veiVarB.add(new Pair("landscape", String.valueOf(bool.booleanValue())));
        }
        if (str4 != null) {
            veiVarB.add(new Pair("polygon", str4));
        }
        if (str5 != null) {
            veiVarB.add(new Pair("map_id", str5));
        }
        if (str6 != null) {
            veiVarB.add(new Pair("border_stroke_width", str6));
        }
        if (str7 != null) {
            veiVarB.add(new Pair("fill_stroke_width", str7));
        }
        Unit unit = Unit.a;
        vei veiVarA = a.a(veiVarB);
        veiVarA.getClass();
        try {
            ect ectVar = gct.c;
            URI uri = new URI(c.q(c.q(c.q(str, "%3F", CallerData.NA, false), "%26", "&", false), "%3D", "=", false));
            String scheme = uri.getScheme();
            String userInfo = uri.getUserInfo();
            String host = uri.getHost();
            int port = uri.getPort();
            String path = uri.getPath();
            String str8 = (path != null ? StringsKt.Z(path, "/") : "") + "/" + str2;
            if (str8.length() <= 0) {
                str8 = null;
            }
            String strA = u9z.a(uri.getQuery(), veiVarA);
            fctVar = new URI(scheme, userInfo, host, port, str8, strA.length() > 0 ? strA : null, uri.getFragment());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        hzg.W(fctVar);
        String string = ((URI) fctVar).toString();
        string.getClass();
        this.p = string;
    }

    public static oeg a(oeg oegVar, leg legVar) {
        String str = oegVar.a;
        String str2 = oegVar.b;
        vdg vdgVar = oegVar.d;
        String str3 = oegVar.e;
        boolean z = oegVar.f;
        k92 k92Var = oegVar.g;
        boolean z2 = oegVar.h;
        boolean z3 = oegVar.i;
        Boolean bool = oegVar.j;
        String str4 = oegVar.k;
        String str5 = oegVar.l;
        oegVar.getClass();
        String str6 = oegVar.m;
        String str7 = oegVar.n;
        leg legVar2 = oegVar.o;
        oegVar.getClass();
        str.getClass();
        str2.getClass();
        return new oeg(str, str2, legVar, vdgVar, str3, z, k92Var, z2, z3, bool, str4, str5, str6, str7, legVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oeg)) {
            return false;
        }
        oeg oegVar = (oeg) obj;
        return Intrinsics.f(this.a, oegVar.a) && Intrinsics.f(this.b, oegVar.b) && Intrinsics.f(this.c, oegVar.c) && Intrinsics.f(this.d, oegVar.d) && Intrinsics.f(this.e, oegVar.e) && this.f == oegVar.f && Intrinsics.f(this.g, oegVar.g) && this.h == oegVar.h && this.i == oegVar.i && Intrinsics.f(this.j, oegVar.j) && Intrinsics.f(this.k, oegVar.k) && Intrinsics.f(this.l, oegVar.l) && Intrinsics.f(this.m, oegVar.m) && Intrinsics.f(this.n, oegVar.n) && Intrinsics.f(this.o, oegVar.o);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31;
        vdg vdgVar = this.d;
        int iHashCode2 = (iHashCode + (vdgVar == null ? 0 : vdgVar.hashCode())) * 31;
        String str = this.e;
        int iB = jg3.b((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f);
        k92 k92Var = this.g;
        int iB2 = jg3.b(jg3.b((iB + (k92Var == null ? 0 : k92Var.hashCode())) * 31, 31, this.h), 31, this.i);
        Boolean bool = this.j;
        int iHashCode3 = (iB2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.k;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.l;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 961;
        String str4 = this.m;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        leg legVar = this.o;
        return iHashCode7 + (legVar != null ? legVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ImageUrlGeneric(baseUrl=", d6e.B("BaseUrl(value=", this.a, ")"), ", path=", this.b, ", imageSize=");
        sbW.append(this.c);
        sbW.append(", scale=");
        sbW.append(this.d);
        sbW.append(", token=");
        hza.j(this.e, ", show3d=", ", style=", sbW, this.f);
        sbW.append(this.g);
        sbW.append(", showPlaceholder=");
        sbW.append(this.h);
        sbW.append(", showPois=");
        sbW.append(this.i);
        sbW.append(", landscape=");
        sbW.append(this.j);
        sbW.append(", polygon=");
        rr4.B(sbW, this.k, ", mapId=", this.l, ", trailId=null, pathBorderStrokeWidth=");
        rr4.B(sbW, this.m, ", pathFillStrokeWidth=", this.n, ", staticMapSize=");
        sbW.append(this.o);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ oeg(String str, String str2, leg legVar, vdg vdgVar, String str3, boolean z, k92 k92Var, boolean z2, boolean z3, Boolean bool, String str4, String str5, String str6, String str7, ydg ydgVar, int i) {
        this(str, str2, legVar, (i & 8) != 0 ? null : vdgVar, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : k92Var, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? null : bool, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : str5, (i & 8192) != 0 ? null : str6, (i & 16384) != 0 ? null : str7, (i & 32768) != 0 ? null : ydgVar);
    }
}
