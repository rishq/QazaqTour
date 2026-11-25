package com.amplitude.android.plugins;

import android.content.Context;
import com.amplitude.core.platform.Plugin;
import com.appsflyer.AdRevenueScheme;
import defpackage.b51;
import defpackage.d33;
import defpackage.dfz;
import defpackage.dl5;
import defpackage.dnh;
import defpackage.e250;
import defpackage.eo1;
import defpackage.hw;
import defpackage.jt5;
import defpackage.myh;
import defpackage.njq;
import defpackage.s2l;
import defpackage.ua0;
import defpackage.va0;
import defpackage.vxr;
import defpackage.w52;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/amplitude/android/plugins/AndroidContextPlugin;", "Lcom/amplitude/core/platform/Plugin;", "<init>", "()V", "eo1", "android"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class AndroidContextPlugin implements Plugin {
    public static final Set e = w52.a0(new String[]{"", "9774d56d682e549c", "unknown", "000000000000000", "Android", "DEFACE", "00000000-0000-0000-0000-000000000000"});
    public final njq b = njq.Before;
    public va0 c;
    public b51 d;

    @Override // com.amplitude.core.platform.Plugin
    public final void a(va0 va0Var) {
        super.a(va0Var);
        jt5 jt5Var = va0Var.a;
        Context context = jt5Var.b;
        boolean zA = jt5Var.i.a("adid");
        boolean zA2 = jt5Var.i.a("app_set_id");
        context.getClass();
        b51 b51Var = new b51();
        b51Var.c = context;
        b51Var.a = zA;
        b51Var.b = zA2;
        b51Var.d = myh.b(new hw(b51Var, (byte) 4));
        this.d = b51Var;
        String str = g().b.b;
        String strJ = (str == null || !eo1.O(str) || c.m(str, "S", false)) ? e250.J() : null;
        if (strJ != null) {
            va0 va0VarG = g();
            strJ.getClass();
            va0VarG.n.R(strJ);
            ArrayList arrayListL = va0VarG.l();
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListL) {
                if (obj instanceof Plugin) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                va0VarG.o((Plugin) it.next(), new ua0(va0VarG, (byte) 0));
            }
            s2l s2lVar = new s2l(va0VarG);
            Iterator it2 = arrayListL.iterator();
            while (it2.hasNext()) {
                va0VarG.o((Plugin) it2.next(), new vxr((Object) s2lVar, (byte) 16));
            }
        }
        va0Var.c().h("sdk.amplitude-analytics-android.version", "1.34.0");
        boolean zH = dl5.H(va0Var.f());
        va0Var.c().h("lib.compose.available", String.valueOf(zH));
        if (zH) {
            String strE = dl5.E(va0Var.f());
            if (strE != null) {
                va0Var.c().h("lib.compose.runtime.version", strE);
            }
            String strF = dl5.F(va0Var.f());
            if (strF != null) {
                va0Var.c().h("lib.compose.ui.version", strF);
            }
            Integer numD = dl5.D(va0Var.f());
            if (numD != null) {
                va0Var.c().h("lib.compose.runtime.compatibility.version", String.valueOf(numD.intValue()));
            }
        }
        va0Var.c().h("lib.kotlin.version", dnh.g.toString());
    }

    @Override // com.amplitude.core.platform.Plugin
    public final d33 c(d33 d33Var) {
        jt5 jt5Var = g().a;
        if (d33Var.c == null) {
            d33Var.c = Long.valueOf(System.currentTimeMillis());
            Unit unit = Unit.a;
        }
        if (d33Var.f == null) {
            d33Var.f = UUID.randomUUID().toString();
            Unit unit2 = Unit.a;
        }
        if (d33Var.B == null) {
            d33Var.B = "amplitude-analytics-android/1.34.0";
            Unit unit3 = Unit.a;
        }
        if (d33Var.a == null) {
            d33Var.a = g().b.a;
            Unit unit4 = Unit.a;
        }
        if (d33Var.b == null) {
            d33Var.b = g().b.b;
            Unit unit5 = Unit.a;
        }
        dfz dfzVar = jt5Var.i;
        if (dfzVar.a("version_name")) {
            b51 b51Var = this.d;
            if (b51Var == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.j = b51Var.d().c;
        }
        if (dfzVar.a("os_name")) {
            b51 b51Var2 = this.d;
            if (b51Var2 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            b51Var2.d().getClass();
            d33Var.l = "android";
        }
        if (dfzVar.a("os_version")) {
            b51 b51Var3 = this.d;
            if (b51Var3 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.m = b51Var3.d().d;
        }
        if (dfzVar.a("device_brand")) {
            b51 b51Var4 = this.d;
            if (b51Var4 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.n = b51Var4.d().e;
        }
        if (dfzVar.a("device_manufacturer")) {
            b51 b51Var5 = this.d;
            if (b51Var5 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.o = b51Var5.d().f;
        }
        if (dfzVar.a("device_model")) {
            b51 b51Var6 = this.d;
            if (b51Var6 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.p = b51Var6.d().g;
        }
        if (dfzVar.a("carrier")) {
            b51 b51Var7 = this.d;
            if (b51Var7 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.q = b51Var7.d().h;
        }
        if (dfzVar.a("ip_address") && d33Var.C == null) {
            d33Var.C = "$remote";
            Unit unit6 = Unit.a;
        }
        if (dfzVar.a(AdRevenueScheme.COUNTRY) && d33Var.C != "$remote") {
            b51 b51Var8 = this.d;
            if (b51Var8 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.r = b51Var8.d().b;
        }
        if (dfzVar.a("language")) {
            b51 b51Var9 = this.d;
            if (b51Var9 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            d33Var.A = b51Var9.d().i;
        }
        if (dfzVar.a("platform")) {
            d33Var.k = "Android";
        }
        if (dfzVar.a("lat_lng") && this.d == null) {
            Intrinsics.l("contextProvider");
            throw null;
        }
        if (dfzVar.a("adid")) {
            b51 b51Var10 = this.d;
            if (b51Var10 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            String str = b51Var10.d().a;
            if (str != null) {
                d33Var.x = str;
            }
        }
        if (dfzVar.a("app_set_id")) {
            b51 b51Var11 = this.d;
            if (b51Var11 == null) {
                Intrinsics.l("contextProvider");
                throw null;
            }
            String str2 = b51Var11.d().j;
            if (str2 != null) {
                d33Var.y = str2;
            }
        }
        if (d33Var.M == null) {
            g();
        }
        if (d33Var.D == null) {
            g();
        }
        if (d33Var.E == null) {
            g();
        }
        return d33Var;
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void e(va0 va0Var) {
        this.c = va0Var;
    }

    public final va0 g() {
        va0 va0Var = this.c;
        if (va0Var != null) {
            return va0Var;
        }
        Intrinsics.l("amplitude");
        throw null;
    }

    @Override // com.amplitude.core.platform.Plugin
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final njq getB() {
        return this.b;
    }
}
