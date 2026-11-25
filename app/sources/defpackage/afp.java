package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class afp {
    public static final DecimalFormat a;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMinimumFractionDigits(0);
        decimalFormat.setMaximumFractionDigits(1);
        a = decimalFormat;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    public static final void a(Integer num, Double d, o7l o7lVar, rk5 rk5Var, int i) {
        String quantityString;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1982408020);
        int i2 = i | (wceVar.h(num) ? 4 : 2) | (wceVar.h(d) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Resources resources = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
            String string = null;
            if (num == null) {
                quantityString = null;
            } else {
                Integer num2 = num.intValue() > 0 ? num : null;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    quantityString = resources.getQuantityString(R.plurals.park_download_education_trail_count, iIntValue, Integer.valueOf(iIntValue));
                } else {
                    quantityString = null;
                }
            }
            if (d != null) {
                Double d2 = d.doubleValue() > 0.0d ? d : null;
                if (d2 != null) {
                    string = resources.getString(R.string.park_download_education_dl_size_in_mb, a.format(d2.doubleValue()));
                }
            }
            String strB0 = CollectionsKt.b0(w52.v(new String[]{quantityString, string}), " · ", null, null, null, 62);
            if (StringsKt.T(strB0)) {
                wceVar.F0(-2116061418);
                wceVar.w(false);
            } else {
                wceVar.F0(-2116306659);
                vlf vlfVar = vlf.u;
                apy apyVar = new apy(strB0);
                uiy uiyVar = uiy.Size200;
                mx8 mx8Var = zfx.a;
                vlfVar.I(apyVar, o7lVar, new uhy(3), o29.d, uiyVar, 0, 0, null, null, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 24576, 0, 992);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) num, (Object) d, (Object) o7lVar, i, (byte) 19);
        }
    }

    public static final void b(vn9 vn9Var, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        dx8 dx8Var = dx8.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1196631620);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(vn9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (vn9Var instanceof rn9) {
            wceVar.F0(-623773722);
            bpy bpyVar = new bpy(R.string.downloading);
            float f = ((rn9) vn9Var).a;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            int i3 = i2 >> 3;
            r2j.m(new efr(bpyVar, f, dx8Var, 16), function0, o7lVar, wceVar, (i3 & 896) | (i3 & SyslogConstants.LOG_ALERT) | 8);
            wceVar.w(false);
        } else {
            boolean zF = Intrinsics.f(vn9Var, pn9.a);
            a9g a9gVar = a9g.b;
            if (zF) {
                bpy bpyVarH = yjx.h(-623275366, R.string.downloaded, wceVar);
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                zvz.d(bpyVarH, function0, false, o7lVar, dx8Var, a9gVar, false, false, null, wceVar, 196992 | ((i2 >> 3) & SyslogConstants.LOG_ALERT) | (i2 & 7168), 448);
                wceVar.w(false);
            } else if (Intrinsics.f(vn9Var, tn9.a)) {
                bpy bpyVarH2 = yjx.h(-622904234, R.string.park_download_education_download, wceVar);
                zfx.a.getClass();
                mx8 mx8Var3 = mx8.a;
                zvz.d(bpyVarH2, function0, true, o7lVar, dx8Var, a9gVar, z, false, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 196992 | (i2 & 7168) | ((i2 << 15) & 3670016), 384);
                wceVar.w(false);
            } else {
                bpy bpyVarH3 = yjx.h(-622498971, R.string.park_download_education_download, wceVar);
                zfx.a.getClass();
                mx8 mx8Var4 = mx8.a;
                zvz.d(bpyVarH3, function0, true, o7lVar, dx8Var, a9gVar, false, false, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 196992 | (i2 & 7168), 448);
                wceVar.w(false);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) vn9Var, z, (Object) function0, (Object) o7lVar, i, (byte) 18);
        }
    }

    public static final void c(b9p b9pVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        b9pVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1079619831);
        int i2 = i | (wceVar2.h(b9pVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128) | 3072;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            egc egcVar = egc.w;
            f7w f7wVar = f7w.MidExpanded;
            Map mapE = sjk.e(new Pair(f7wVar, new l6w(420.0f + fA)), new Pair(f7w.Hidden, m6w.b));
            o7lVar2 = l7l.b;
            wceVar = wceVar2;
            egcVar.j(o7lVar2, szr.K(1976776101, wceVar2, new xun(b9pVar, function0, (byte) 3)), mapE, false, f7wVar, null, null, null, null, null, function1, null, null, wceVar, 24630, (i2 >> 6) & 14, 7144);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) b9pVar, function0, (Object) function1, (Object) o7lVar2, i, (byte) 6);
        }
    }

    public static final void d(b9p b9pVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-541824226);
        int i2 = i | (wceVar.h(b9pVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            l7l l7lVar = l7l.b;
            o7l o7lVarV = szr.V(phw.d(l7lVar, 1.0f), szr.L(wceVar), 14);
            zfx.b.getClass();
            float f = y29.G;
            float f2 = y29.H;
            o7l o7lVarJ0 = ut3.J0(o7lVarV, f, 0.0f, f, f2, 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            String strI = s7j.I(b9pVar.a, context);
            String strH = s7j.H(b9pVar.a, context);
            float f3 = y29.C;
            ml6.e(strI, strH, ut3.J0(l7lVar, 0.0f, f3, 0.0f, f2, 5), wceVar, 0, 0);
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = b9pVar.f;
            h1rVar.getClass();
            h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_details_cell_service_drawer_headline);
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 992);
            vlfVar.I(new bpy(R.string.park_highlight_low_cell_service_sheet_body), ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            a(b9pVar.d, b9pVar.e, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), wceVar, 0);
            b(b9pVar.b, b9pVar.c, function0, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.I, 0.0f, 0.0f, 13), wceVar, (i2 << 3) & 896);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) b9pVar, (Object) function0, (Object) o7lVar2, i, (byte) 18);
        }
    }
}
