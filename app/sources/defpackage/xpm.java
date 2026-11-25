package defpackage;

import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xpm implements vpm {
    public final wu9 a;
    public final boolean b;
    public final String c;
    public final String d;

    public xpm(wu9 wu9Var, boolean z, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = wu9Var;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.vpm
    public final cpy a(rk5 rk5Var) {
        vf1 vf1VarI;
        wu9 wu9Var;
        wce wceVar = (wce) rk5Var;
        wceVar.F0(656466937);
        nvw nvwVarT = vlf.T(riy.Size400, wceVar);
        nvw nvwVarT2 = vlf.T(riy.Size100, wceVar);
        if (!this.b || (wu9Var = this.a) == null) {
            wceVar.F0(1821424486);
            wceVar.w(false);
            tf1 tf1Var = new tf1();
            tf1Var.h(nvwVarT);
            tf1Var.e("-");
            vf1VarI = tf1Var.i();
        } else {
            wceVar.F0(1820737929);
            long j = wu9Var.b;
            long jQ = wu9.q(j, cv9.HOURS);
            int iG = wu9.g(j);
            wu9.i(j);
            tf1 tf1Var2 = new tf1();
            tf1Var2.h(nvwVarT);
            tf1Var2.e(String.valueOf(jQ));
            tf1Var2.f();
            tf1Var2.h(nvwVarT2);
            tf1Var2.e(uq50.d0(wceVar, R.string.navigator_stat_label_hours));
            tf1Var2.f();
            tf1Var2.h(nvwVarT);
            tf1Var2.e(ServerSentEventKt.SPACE);
            tf1Var2.e(String.valueOf(iG));
            tf1Var2.f();
            tf1Var2.h(nvwVarT2);
            tf1Var2.e(uq50.d0(wceVar, R.string.navigator_stat_label_minutes));
            vf1VarI = tf1Var2.i();
            wceVar.w(false);
        }
        toy toyVar = new toy(vf1VarI);
        wceVar.w(false);
        return toyVar;
    }

    @Override // defpackage.vpm
    public final apy b(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-2116790237);
        apy apyVarF = dpy.f(this.d);
        wceVar.w(false);
        return apyVarF;
    }

    @Override // defpackage.vpm
    public final String c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpm)) {
            return false;
        }
        xpm xpmVar = (xpm) obj;
        return Intrinsics.f(this.a, xpmVar.a) && this.b == xpmVar.b && Intrinsics.f(this.c, xpmVar.c) && Intrinsics.f(this.d, xpmVar.d);
    }

    @Override // defpackage.vpm
    public final String getLabel() {
        return this.c;
    }

    public final int hashCode() {
        wu9 wu9Var = this.a;
        return this.d.hashCode() + fbu.a(jg3.b((wu9Var == null ? 0 : Long.hashCode(wu9Var.b)) * 31, 961, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorStatTimeRemaining(duration=");
        sb.append(this.a);
        sb.append(", isRouteSelected=");
        sb.append(this.b);
        sb.append(", unitText=null, label=");
        return rr4.r(sb, this.c, ", contentDescription=", this.d, ")");
    }
}
