package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.icu.text.DateTimePatternGenerator;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.embrace.android.embracesdk.spans.ErrorCode;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.EOFException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d8j {
    public static final /* synthetic */ int a = 0;

    public static final int A(int i, List list) {
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            r9x r9xVar = (r9x) it.next();
            p9x p9xVar = r9xVar.a;
            if (p9xVar != null) {
                if (p9xVar.b == i) {
                    break;
                }
                i2++;
            }
            Iterator it2 = r9xVar.b.iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((q9x) it2.next()).c.iterator();
                while (it3.hasNext()) {
                    if (((Number) it3.next()).intValue() == i) {
                        return i2;
                    }
                }
                i2++;
            }
        }
        return i2;
    }

    public static final f020 B(f020 f020Var, b120 b120Var, boolean z) {
        if (f020Var != null) {
            if (f020Var instanceof e020) {
                return e020.c((e020) f020Var, null, null, null, null, null, false, null, false, b120Var, z, 1023);
            }
            if ((f020Var instanceof d020) || (f020Var instanceof c020)) {
                return f020Var;
            }
        }
        k530.a();
        return null;
    }

    public static final f020 C(f020 f020Var, tf5 tf5Var) {
        if (f020Var != null) {
            if (f020Var instanceof e020) {
                return e020.c((e020) f020Var, null, null, null, null, null, false, tf5Var, false, null, false, 3839);
            }
            if ((f020Var instanceof d020) || (f020Var instanceof c020)) {
                return f020Var;
            }
        }
        k530.a();
        return null;
    }

    public static final f020 D(f020 f020Var, y0k y0kVar) {
        if (f020Var != null) {
            if (f020Var instanceof d020) {
                d020 d020Var = (d020) f020Var;
                return new d020(d020Var.a, y0kVar, d020Var.c);
            }
            if (f020Var instanceof e020) {
                return e020.c((e020) f020Var, null, null, null, null, y0kVar, false, null, false, null, false, 4063);
            }
            if (f020Var instanceof c020) {
                c020 c020Var = (c020) f020Var;
                return new c020(c020Var.a, y0kVar, c020Var.c);
            }
        }
        k530.a();
        return null;
    }

    public static final f020 E(f020 f020Var, boolean z) {
        if (f020Var != null) {
            if (f020Var instanceof e020) {
                return e020.c((e020) f020Var, null, null, null, null, null, false, null, z, null, false, 3583);
            }
            if ((f020Var instanceof d020) || (f020Var instanceof c020)) {
                return f020Var;
            }
        }
        k530.a();
        return null;
    }

    public static boolean F(Context context) {
        Display.HdrCapabilities hdrCapabilities;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
            return false;
        }
        for (int i : hdrCapabilities.getSupportedHdrTypes()) {
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static final quq G(quq quqVar, int i) {
        quqVar.getClass();
        b1l b1lVar = quqVar.a;
        z0l z0lVar = (z0l) CollectionsKt.W(i, b1lVar.c);
        if (z0lVar != null) {
            if (z0lVar.a.isEmpty()) {
                z0lVar = null;
            }
            if (z0lVar != null) {
                List list = z0lVar.a;
                double d = ((y0l) CollectionsKt.U(list)).b;
                double d2 = ((y0l) CollectionsKt.d0(list)).b;
                Iterator it = CollectionsKt.F0(i, b1lVar.c).iterator();
                int size = 0;
                while (it.hasNext()) {
                    size += ((z0l) it.next()).a.size();
                }
                ucv ucvVar = new ucv(d, b1l.k(b1lVar, size), d2 - d);
                List<y0l> list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                for (y0l y0lVar : list2) {
                    double d3 = y0lVar.b - d;
                    vie vieVar = y0lVar.a;
                    double d4 = y0lVar.c;
                    vieVar.getClass();
                    arrayList.add(new y0l(vieVar, d3, d4));
                }
                b1l b1lVarF = b1l.f(b1lVar, a.c(z0l.a(z0lVar, arrayList, null, 2)));
                List list3 = quqVar.b.a;
                ArrayList<xmm> arrayList2 = new ArrayList();
                for (Object obj : list3) {
                    xmm xmmVar = (xmm) obj;
                    if (Double.compare(xmmVar.e.b, d2) <= 0 && Double.compare(xmmVar.f.b, d) >= 0) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                for (xmm xmmVar2 : arrayList2) {
                    umm ummVarR = R(xmmVar2.e, ucvVar);
                    umm ummVarR2 = R(xmmVar2.f, ucvVar);
                    String str = xmmVar2.a;
                    tmm tmmVar = xmmVar2.b;
                    double d5 = xmmVar2.c;
                    double d6 = xmmVar2.d;
                    wmm wmmVar = xmmVar2.g;
                    str.getClass();
                    tmmVar.getClass();
                    wmmVar.getClass();
                    arrayList3.add(new xmm(str, tmmVar, d5, d6, ummVarR, ummVarR2, wmmVar));
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    xmm xmmVar3 = (xmm) obj2;
                    if (Double.compare(xmmVar3.e.b, xmmVar3.f.b) < 0) {
                        arrayList4.add(obj2);
                    }
                }
                return new quq(b1lVarF, new ymm(arrayList4));
            }
        }
        return null;
    }

    public static final DateTimeFormatter H(String str, Locale locale) {
        locale.getClass();
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(DateTimePatternGenerator.getInstance(locale).getBestPattern(str), locale);
        dateTimeFormatterOfPattern.getClass();
        return dateTimeFormatterOfPattern;
    }

    public static final kk20 I(ViewGroup viewGroup) {
        return new kk20(viewGroup);
    }

    public static Set J() {
        return g2k.f;
    }

    public static int K(int i) {
        return i & 15;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    public static final hps L(l1o l1oVar, String str) {
        Object fctVar;
        String str2;
        l1oVar.getClass();
        str.getClass();
        try {
            ect ectVar = gct.c;
            fctVar = thj.M(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        k1o k1oVar = null;
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        ogk ogkVar = (ogk) fctVar;
        String str3 = (String) l1oVar.b.get(str);
        if (ogkVar == null) {
            str2 = null;
        } else {
            ogk ogkVar2 = ogkVar.d == njk.Zoom0to16 ? ogkVar : null;
            if (ogkVar2 != null) {
                str2 = (String) l1oVar.c.get(Long.valueOf(ogkVar2.a));
            } else {
                str2 = null;
            }
        }
        if (ogkVar != null) {
            ogk ogkVar3 = ogkVar.d == njk.Zoom0to16 ? null : ogkVar;
            if (ogkVar3 != null) {
                k1oVar = (k1o) l1oVar.d.get(Long.valueOf(ogkVar3.a));
            }
        }
        return new hps(ogkVar, str3, str2, k1oVar);
    }

    public static final boolean M(c220 c220Var) {
        vn9 vn9Var;
        if (c220Var instanceof b220) {
            vn9Var = ((pm9) ((b220) c220Var).d.j.getValue()).b;
        } else if (c220Var instanceof z120) {
            vn9Var = ((pm9) ((z120) c220Var).f.h.getValue()).b;
        } else if (c220Var instanceof a220) {
            vn9Var = ((pm9) ((a220) c220Var).e.g.getValue()).b;
        } else {
            if (!Intrinsics.f(c220Var, y120.a)) {
                k530.a();
                return false;
            }
            vn9Var = null;
        }
        return Intrinsics.f(vn9Var, pn9.a);
    }

    public static final byte[] N(ssw sswVar) {
        sswVar.getClass();
        return P(sswVar, -1);
    }

    public static final byte[] O(ssw sswVar, int i) {
        sswVar.getClass();
        long j = i;
        if (j >= 0) {
            return P(sswVar, i);
        }
        wg3.l(d6e.j(j, "byteCount (", ") < 0"));
        return null;
    }

    public static final byte[] P(ssw sswVar, int i) {
        if (i == -1) {
            for (long j = 2147483647L; sswVar.getBuffer().d < 2147483647L && sswVar.request(j); j *= 2) {
            }
            if (sswVar.getBuffer().d >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + sswVar.getBuffer().d).toString());
            }
            i = (int) sswVar.getBuffer().d;
        } else {
            sswVar.n(i);
        }
        byte[] bArr = new byte[i];
        Q(sswVar.getBuffer(), bArr, 0, i);
        return bArr;
    }

    public static final void Q(ssw sswVar, byte[] bArr, int i, int i2) {
        sswVar.getClass();
        bArr.getClass();
        eg4.A(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            int iZ0 = sswVar.z0(bArr, i3, i2);
            if (iZ0 == -1) {
                throw new EOFException("Source exhausted before reading " + (i2 - i) + " bytes. Only " + iZ0 + " bytes were read.");
            }
            i3 += iZ0;
        }
    }

    public static final umm R(umm ummVar, ucv ucvVar) {
        double d;
        double d2 = ummVar.b;
        double d3 = ucvVar.a;
        double d4 = ucvVar.c;
        double d5 = d2 - d3;
        if (d5 < 0.0d) {
            d = 0.0d;
        } else {
            d = Double.compare(d5, d4) > 0 ? d4 : d5;
        }
        return new umm(d4 > 0.0d ? ixr.c((float) (d / d4), 0.0f, 1.0f) : 0.0f, d, ummVar.c - ucvVar.b);
    }

    public static void S(Fragment fragment, ppy ppyVar) {
        fragment.getClass();
        if (fragment.getView() == null) {
            return;
        }
        Context contextRequireContext = fragment.requireContext();
        contextRequireContext.getClass();
        CharSequence charSequenceJ = ppyVar.j(contextRequireContext);
        View view = fragment.getView();
        view.getClass();
        gow gowVarO = gow.o(view, charSequenceJ, -1);
        l73 l73Var = gowVarO.c;
        l73Var.getClass();
        l73Var.setBackgroundResource(R.drawable.error_snackbar_background);
        TextView textView = (TextView) l73Var.findViewById(R.id.snackbar_text);
        textView.setTextColor(textView.getResources().getColor(R.color.color_neutral_white, null));
        textView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.error_icon_outline, 0, 0, 0);
        textView.setCompoundDrawablePadding(textView.getResources().getDimensionPixelOffset(R.dimen.snackbar_error_icon_padding));
        gowVarO.k();
    }

    public static final hta T(ErrorCode errorCode) {
        errorCode.getClass();
        int i = qor.a[errorCode.ordinal()];
        if (i == 1) {
            return gta.c;
        }
        if (i == 2) {
            return gta.e;
        }
        if (i == 3) {
            return gta.d;
        }
        k530.a();
        return null;
    }

    public static final qou U(b40 b40Var) {
        long localId = b40Var.getLocalId();
        long remoteId = b40Var.getRemoteId();
        String name = b40Var.getName();
        if (name == null) {
            name = "";
        }
        String str = name;
        boolean zIsRecording = b40Var.isRecording();
        boolean zIsEmpty = b40Var.getRoutes().isEmpty();
        k8j location = b40Var.getLocation();
        String city = location != null ? location.getCity() : null;
        k8j location2 = b40Var.getLocation();
        String regionName = location2 != null ? location2.getRegionName() : null;
        k8j location3 = b40Var.getLocation();
        String strB0 = CollectionsKt.b0(w52.v(new String[]{city, regionName, location3 != null ? location3.getCountryName() : null}), ServerSentEventKt.SPACE, null, null, null, 62);
        if (zIsRecording) {
            return new jou(localId, remoteId, str, strB0);
        }
        return !zIsEmpty ? new lou(localId, remoteId, str, strB0) : new mou(localId, remoteId, str, strB0);
    }

    public static final udz V(b40 b40Var) {
        List<abz> tracks;
        abz abzVar;
        List<lci> lineTimedSegments;
        lci lciVar;
        List<lbz> trackPointLocationList;
        lbz lbzVar;
        List<abz> tracks2;
        abz abzVar2;
        List<lci> lineTimedSegments2;
        lci lciVar2;
        List<lbz> trackPointLocationList2;
        lbz lbzVar2;
        vie vieVar = null;
        vie vieVar2 = (b40Var == null || (tracks2 = b40Var.getTracks()) == null || (abzVar2 = (abz) CollectionsKt.firstOrNull(tracks2)) == null || (lineTimedSegments2 = abzVar2.getLineTimedSegments()) == null || (lciVar2 = (lci) CollectionsKt.firstOrNull(lineTimedSegments2)) == null || (trackPointLocationList2 = lciVar2.getTrackPointLocationList()) == null || (lbzVar2 = (lbz) CollectionsKt.firstOrNull(trackPointLocationList2)) == null) ? null : new vie(lbzVar2.getLatitude(), lbzVar2.getLongitude(), (n3l) null);
        if (b40Var != null && (tracks = b40Var.getTracks()) != null && (abzVar = (abz) CollectionsKt.f0(tracks)) != null && (lineTimedSegments = abzVar.getLineTimedSegments()) != null && (lciVar = (lci) CollectionsKt.f0(lineTimedSegments)) != null && (trackPointLocationList = lciVar.getTrackPointLocationList()) != null && (lbzVar = (lbz) CollectionsKt.f0(trackPointLocationList)) != null) {
            vieVar = new vie(lbzVar.getLatitude(), lbzVar.getLongitude(), (n3l) null);
        }
        return new udz(vieVar2, vieVar);
    }

    public static final Context W(boolean z, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        Configuration configuration = new Configuration((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a));
        configuration.uiMode = z ? 32 : 16;
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        return contextCreateConfigurationContext;
    }

    public static void X(int i) {
        boolean z = true;
        if (i != 100 && i != 102 && i != 104) {
            if (i == 105) {
                i = 105;
            } else {
                z = false;
            }
        }
        cn1.q(z, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i));
    }

    public static String Y(int i) {
        if (i == 100) {
            return "HIGH_ACCURACY";
        }
        if (i == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i == 104) {
            return "LOW_POWER";
        }
        if (i == 105) {
            return "PASSIVE";
        }
        qfu.e();
        return null;
    }

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        int i2;
        o7l o7lVarX;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1452274954);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-1517345071);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new ti5((byte) 26);
                    wceVar.R0(objO0);
                }
                o7lVarX = isg.X(hzg.i(l7lVar, new kie((y3e) objO0)), 4.0f, null, false, 30);
                wceVar.w(false);
            } else {
                wceVar.F0(-1516942660);
                wceVar.w(false);
                o7lVarX = l7lVar;
            }
            o7l o7lVarD = o7lVarE.d(o7lVarX);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.f);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarA, y29.G, y29.C, 0.0f, y29.E, 4);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            vlfVar.r(bx8.D, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), o7lVarJ0, false, a8g.SMALL, null, null, function0, wceVar, ((i2 << 24) & 234881024) | 196608, 208);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx2(function0, z, o7lVar, i, (byte) 3);
        }
    }

    public static final void b(q9x q9xVar, m1i m1iVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(92097476);
        int i2 = i | (wceVar.h(q9xVar) ? 4 : 2) | (wceVar.j(m1iVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarQ = yg8.Q(phw.g(phw.e(l7l.b, 1.0f), 162.0f), q9xVar.d, new o1r((byte) 14), wceVar, 0);
            idu iduVarA = hdu.a(new j42(2.0f, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarQ);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(35417126);
            Iterator it = q9xVar.c.iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                Object objB = m1iVar.b(((Number) it.next()).intValue());
                Integer numValueOf = null;
                w9v w9vVar = objB instanceof w9v ? (w9v) objB : null;
                if (w9vVar == null) {
                    wceVar.F0(279702126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(279702127);
                    c9e c9eVarB = w9vVar.b();
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    o7l o7lVarC = phw.c(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f);
                    boolean zH = ((i2 & 896) == 256) | wceVar.h(w9vVar);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new g9v(function1, w9vVar, b);
                        wceVar.R0(objO0);
                    }
                    s7j.t(c9eVarB, b.c(o7lVarC, false, null, null, (Function0) objO0, 15), wceVar, 0);
                    wceVar.w(false);
                    numValueOf = Integer.valueOf(iIntValue + 1);
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                }
            }
            wceVar.w(false);
            int i3 = 3 - iIntValue;
            if (i3 > 0) {
                wceVar.F0(1098461845);
                float f = i3;
                if (f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                rj3.a(phw.c(new uvh(f > Float.MAX_VALUE ? Float.MAX_VALUE : f, true), 1.0f), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1098620410);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) q9xVar, (Object) m1iVar, (Object) function1, i, (byte) 5);
        }
    }

    public static final void c(final ydl ydlVar, final Function1 function1, final o7l o7lVar, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(492632821);
        int i2 = i | (wceVar.h(ydlVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            xdl xdlVar = (xdl) CollectionsKt.firstOrNull(ydlVar.a);
            if (xdlVar == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                function2 = new Function2(ydlVar, function1, o7lVar, i, b) { // from class: gdl
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ ydl c;
                    public final /* synthetic */ Function1 d;
                    public final /* synthetic */ o7l e;

                    {
                        this.b = b;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = this.b;
                        o7l o7lVar2 = this.e;
                        Function1 function3 = this.d;
                        ydl ydlVar2 = this.c;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).getClass();
                        switch (b2) {
                            case 0:
                                d8j.c(ydlVar2, function3, o7lVar2, rk5Var2, p45.i0(1));
                                break;
                            default:
                                d8j.c(ydlVar2, function3, o7lVar2, rk5Var2, p45.i0(1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                String strH = cy3.h(R.string.multi_day_child_to_parent_title, 0, wceVar);
                String str = xdlVar.c;
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                g42 g42Var = al6.d;
                ia3 ia3Var = jy9.o;
                x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar, x05VarA, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                ja3 ja3Var = jy9.m;
                l7l l7lVar = l7l.b;
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(xdlVar);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zJ || objO0 == pk5Var) {
                    objO0 = new xfi((Object) function1, (Object) xdlVar, (byte) 24);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC = b.c(o7lVarE2, false, null, null, (Function0) objO0, 15);
                boolean zH = wceVar.h(strH) | wceVar.h(str);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new uf(strH, str, (byte) 6);
                    wceVar.R0(objO1);
                }
                o7l o7lVarB = yhv.b(o7lVarC, (Function1) objO1);
                zfx.b.getClass();
                o7l o7lVarH0 = ut3.H0(o7lVarB, 0.0f, y29.E, 1);
                idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                o7l o7lVarN = yg8.n(phw.n(l7lVar, 36.0f), vy8.d.d(wceVar), pwt.a);
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                ofj ofjVar = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.m;
                l29 l29Var = l29.d;
                ofjVar.o(bx8Var, null, null, m8g.Small, l29Var, wceVar, 3120, 4);
                wceVar.w(true);
                o7l o7lVarH1 = ut3.H0(new uvh(1.0f, true), y29.D, 0.0f, 2);
                x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarH1);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, wa1Var);
                h7z.f(wceVar, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF4, wa1Var4);
                vlf vlfVar = vlf.u;
                wceVar = wceVar;
                vlfVar.I(new bpy(R.string.multi_day_child_to_parent_title), null, null, l29Var, uiy.Size200, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
                e78.d(wceVar, phw.g(l7lVar, 2.0f));
                vlfVar.I(dpy.f(str), null, null, o29.d, uiy.Size100, 2, 2, null, null, null, wceVar, 1794048, 0, 902);
                wceVar.w(true);
                ofjVar.o(bx8.z, null, null, m8g.Medium, l29Var, wceVar, 3120, 4);
                wceVar.w(true);
                wceVar.w(true);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            function2 = new Function2(ydlVar, function1, o7lVar, i, b2) { // from class: gdl
                public final /* synthetic */ byte b;
                public final /* synthetic */ ydl c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ o7l e;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = this.b;
                    o7l o7lVar2 = this.e;
                    Function1 function3 = this.d;
                    ydl ydlVar2 = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            d8j.c(ydlVar2, function3, o7lVar2, rk5Var2, p45.i0(1));
                            break;
                        default:
                            d8j.c(ydlVar2, function3, o7lVar2, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void d(bs bsVar, boq boqVar, boolean z, ks ksVar, dpm dpmVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Object qcmVar;
        pk5 pk5Var;
        dpm dpmVar2;
        uhl uhlVar;
        boq boqVar2 = boqVar;
        boqVar2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(867018488);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(boqVar2) : wceVar.j(boqVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(ksVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(dpmVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            uhl uhlVarD0 = ut3.d0(boqVar2.n, wceVar, 0);
            boolean zH = ((57344 & i3) == 16384) | wceVar.h(uhlVarD0) | ((i3 & SyslogConstants.LOG_ALERT) == 32 || ((i3 & 64) != 0 && wceVar.j(boqVar2)));
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (zH || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                qcmVar = new qcm((Object) dpmVar, (Object) uhlVarD0, (Object) boqVar2, (Continuation) null, (byte) 3);
                dpmVar2 = dpmVar;
                boqVar2 = boqVar2;
                uhlVar = uhlVarD0;
                wceVar.R0(qcmVar);
            } else {
                qcmVar = objO0;
                pk5Var = pk5Var2;
                uhlVar = uhlVarD0;
                dpmVar2 = dpmVar;
            }
            isg.k(wceVar, dpmVar2, (Function2) qcmVar);
            m9v m9vVar = new m9v(0.5f);
            int i4 = i3 & 7168;
            boolean z2 = i4 == 2048;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new gr(ksVar, (byte) 12);
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            boolean z3 = i4 == 2048;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new gr(ksVar, HttpConstants.CR);
                wceVar.R0(objO2);
            }
            cpm.a(bsVar, true, m9vVar, function1, (Function0) objO2, szr.K(-1005870334, wceVar, new psi(function0, boqVar2, uhlVar)), szr.K(165338337, wceVar, new k4m(boqVar2, uhlVar, (byte) 4)), szr.K(1336547008, wceVar, new dy(z, (Object) boqVar2, (Object) uhlVar, (byte) 21)), wceVar, 14352816 | (i3 & 14), 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq(bsVar, boqVar, z, ksVar, dpmVar, function0, i);
        }
    }

    public static final void e(boolean z, Function0 function0, cqn cqnVar, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        boolean z2;
        int i2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1051413069);
        if ((i & 6) == 0) {
            z2 = z;
            i2 = (wceVar.i(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(cqnVar) : wceVar.j(cqnVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vmd();
                wceVar.R0(objO0);
            }
            vmd vmdVar = (vmd) objO0;
            int i3 = i2;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.j, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i4 = i3 & 14;
            j740.g(z2, l7lVar, bpa.f(null, 3), bpa.g(uq50.o0(0, 200, null, 5), 2), null, szr.K(2096860207, wceVar, new gnf(uq50.d0(wceVar, R.string.observation_empty_area_to_dismiss_modal_content_description), function0)), wceVar, i4 | 200112, 16);
            wceVar = wceVar;
            j210 j210VarO0 = uq50.o0(0, 200, null, 5);
            Object objO1 = wceVar.o0();
            byte b = 6;
            if (objO1 == pk5Var) {
                objO1 = new z9(b);
                wceVar.R0(objO1);
            }
            ipa ipaVarO = bpa.o(j210VarO0, (Function1) objO1);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new z9(b);
                wceVar.R0(objO2);
            }
            w1b w1bVarT = bpa.t(1, (Function1) objO2);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new c3n(b);
                wceVar.R0(objO3);
            }
            j740.g(z, b.c(l7lVar, false, null, null, (Function0) objO3, 14), ipaVarO, w1bVarT, null, szr.K(663167896, wceVar, new e3b(cqnVar, z, function1, function2, vmdVar)), wceVar, i4 | 199680, 16);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5(z, function0, cqnVar, function1, function2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x012b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void f(gb4 gb4Var, r1w r1wVar, Function1 function1, o7l o7lVar, boolean z, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        boolean z2;
        boolean z3;
        o7l o7lVar3;
        f6s f6sVarE;
        fc3 fc3VarU;
        boolean z4;
        boolean zH;
        Object objO0;
        fc3 fc3Var;
        int i5;
        int i6;
        gb4Var.getClass();
        r1wVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1391202079);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(gb4Var) : wceVar.j(gb4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(r1wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (wceVar.i(z)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i & 196608) == 0) {
                if (wceVar.j(gh5Var)) {
                    i5 = 131072;
                } else {
                    i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i5;
            }
            i4 = i3;
            z2 = false;
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i7 != 0) {
                    o7lVar2 = l7l.b;
                }
                fc3VarU = sao.U(false, false, wceVar, 48, 1);
                k84 k84Var = r1wVar.g;
                if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i4 & 14) != 4 || ((i4 & 8) != 0 && wceVar.j(gb4Var))) {
                    z2 = true;
                }
                zH = z4 | z2 | wceVar.h(fc3VarU);
                objO0 = wceVar.o0();
                if (!zH || objO0 == qk5.a) {
                    fc3Var = fc3VarU;
                    n4l n4lVar = new n4l(r1wVar, gb4Var, fc3Var, null, (byte) 7);
                    wceVar.R0(n4lVar);
                    objO0 = n4lVar;
                } else {
                    fc3Var = fc3VarU;
                }
                isg.k(wceVar, k84Var, (Function2) objO0);
                o2o.b(phw.d(o7lVar2, 1.0f), fc3Var, false, z, function1, szr.K(699571510, wceVar, new l9(gh5Var, (byte) 8)), wceVar, ((i4 >> 3) & 7168) | 196608 | (57344 & (i4 << 6)), 4);
                o7lVar3 = o7lVar2;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(gb4Var, r1wVar, function1, o7lVar3, z, gh5Var, i, i2);
            }
        }
        i3 |= 3072;
        o7lVar2 = o7lVar;
        if ((i & 24576) == 0) {
            if (wceVar.i(z)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i & 196608) == 0) {
            if (wceVar.j(gh5Var)) {
                i5 = 131072;
            } else {
                i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i3 |= i5;
        }
        i4 = i3;
        z2 = false;
        if ((74899 & i4) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i7 != 0) {
                o7lVar2 = l7l.b;
            }
            fc3VarU = sao.U(false, false, wceVar, 48, 1);
            k84 k84Var2 = r1wVar.g;
            if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i4 & 14) != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            zH = z4 | z2 | wceVar.h(fc3VarU);
            objO0 = wceVar.o0();
            if (zH) {
                fc3Var = fc3VarU;
                n4l n4lVar2 = new n4l(r1wVar, gb4Var, fc3Var, null, (byte) 7);
                wceVar.R0(n4lVar2);
                objO0 = n4lVar2;
            } else {
                fc3Var = fc3VarU;
                n4l n4lVar3 = new n4l(r1wVar, gb4Var, fc3Var, null, (byte) 7);
                wceVar.R0(n4lVar3);
                objO0 = n4lVar3;
            }
            isg.k(wceVar, k84Var2, (Function2) objO0);
            o2o.b(phw.d(o7lVar2, 1.0f), fc3Var, false, z, function1, szr.K(699571510, wceVar, new l9(gh5Var, (byte) 8)), wceVar, ((i4 >> 3) & 7168) | 196608 | (57344 & (i4 << 6)), 4);
            o7lVar3 = o7lVar2;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j71(gb4Var, r1wVar, function1, o7lVar3, z, gh5Var, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void g(cpy cpyVar, int i, ntk ntkVar, i1r i1rVar, rk5 rk5Var, int i2) {
        wce wceVar;
        ?? r2;
        boolean z;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-607105742);
        int i3 = i2 | (wceVar2.h(cpyVar) ? 4 : 2) | (wceVar2.f(i) ? 32 : 16) | (wceVar2.j(ntkVar) ? 256 : 128) | (wceVar2.f(i1rVar.ordinal()) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            i1r.Companion.getClass();
            h1r.a(i1rVar).e(k1r.Large, wceVar2, 6);
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            e78.d(wceVar2, phw.g(l7lVar, f));
            vlf vlfVar = vlf.u;
            cpy bpyVar = new bpy(R.string.park_download_education_download);
            riy riyVar = riy.Size400;
            vlfVar.y(bpyVar, null, new uhy(3), l29.d, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 994);
            float f2 = y29.C;
            e78.d(wceVar2, phw.g(l7lVar, f2));
            vlfVar.y(cpyVar, null, new uhy(3), o29.d, riyVar, null, null, 0, 0, null, wceVar2, (i3 & 14) | 24576, 0, 994);
            e78.d(wceVar2, phw.g(l7lVar, y29.E));
            int iA = gmk.a(ntkVar.a);
            if (i == 0 && iA == 0) {
                wceVar2.F0(-177706960);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-178677570);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar2, 0);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, l7lVar);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF, ik5.d);
                if (i != 0) {
                    wceVar2.F0(1079031123);
                    r2 = 0;
                    vlfVar.I(dpy.f(uq50.V(R.plurals.park_download_education_trail_count, i, new Object[]{Integer.valueOf(i)}, wceVar2)), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                    wceVar2.w(false);
                } else {
                    r2 = 0;
                    wceVar2.F0(1079398225);
                    wceVar2.w(false);
                }
                if (i == 0 || iA == 0) {
                    wceVar2.F0(1079575793);
                    wceVar2.w(r2);
                } else {
                    vlfVar.I(yjx.h(1079461434, R.string.list_item_separator_one_space, wceVar2), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                    wceVar2.w(r2);
                }
                if (iA != 0) {
                    wceVar2.F0(1079625052);
                    cpy[] cpyVarArr = new cpy[1];
                    cpyVarArr[r2] = dpy.f(String.valueOf(iA));
                    z = true;
                    vlfVar.I(dpy.e(R.string.park_download_education_dl_size_in_mb, cpyVarArr), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                    wceVar2.w(r2);
                } else {
                    z = true;
                    wceVar2.F0(1079891249);
                    wceVar2.w(r2);
                }
                wceVar2.w(z);
                e78.d(wceVar2, phw.g(l7lVar, f2));
                wceVar2.w(r2);
            }
            vlfVar.C(new bpy(R.string.park_download_education_description), tiy.Size200, ut3.H0(l7lVar, f2, 0.0f, 2), null, new uhy(3), null, 0, 0, null, wceVar2, 48, 0, 1000);
            wceVar = wceVar2;
        } else {
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m(cpyVar, i, ntkVar, i1rVar, i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void h(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, boolean z) {
        Function0 function1;
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1698733580);
        if ((i & 6) == 0) {
            function1 = function0;
            i2 = (wceVar2.j(function1) ? 4 : 2) | i;
        } else {
            function1 = function0;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar2);
            Object[] objArr = new Object[0];
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vpo((byte) 19);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar2, 48);
            o7l o7lVarE = phw.e(yg8.m(o7lVar, ofj.N(new Pair[]{new Pair(Float.valueOf(0.0f), new vz4(vz4.c(jD, 0.0f))), new Pair(Float.valueOf(0.15f), new vz4(vz4.c(jD, 0.8f))), new Pair(Float.valueOf(0.35f), new vz4(vz4.c(jD, 1.0f)))}, 0.0f, 0.0f, 14), null, 0.0f, 6), 1.0f);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, f, 0.0f, 2);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar2.F0(617920801);
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                boolean zH = wceVar2.h(uhlVar);
                Object objO1 = wceVar2.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new edc(uhlVar, (byte) 28);
                    wceVar2.R0(objO1);
                }
                c5q.m(zBooleanValue, (Function1) objO1, o7lVarJ0, wceVar2, 0);
                wceVar2.w(false);
            } else {
                wceVar2.F0(618141180);
                wceVar2.w(false);
            }
            jy9.r.t(new bpy(R.string.park_download_education_download_park), null, function1, phw.e(ut3.J0(fk3.a.a(l7lVar, jy9.g), 0.0f, 76.0f, 0.0f, 48.0f, 5), 1.0f), null, false, false, null, null, 0, 0, wceVar2, ((i2 << 6) & 896) | 48, 0, 4080);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xx2(function0, z, o7lVar, i, (byte) 2);
        }
    }

    public static final void i(vap vapVar, Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(266166504);
        int i2 = (wceVar.j(vapVar) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1189223367, wceVar, new p0o(function0, vapVar, ut3.d0(vapVar.s, wceVar, 0), (byte) 14)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(vapVar, function0, i, (byte) 5);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void j(xap xapVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        Function0 function3;
        Function0 function4 = function2;
        vlf vlfVar = vlf.t;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1272316312);
        int i2 = (wceVar.j(xapVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function4) ? 2048 : 1024;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(new fp9(0.0f), vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.d(new fp9(0.0f), vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            zyu zyuVarL = szr.L(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarO = o41.O(o41.Y(phw.d(l7lVar, 1.0f)));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarO, py8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            zfx.b.getClass();
            o7l o7lVarV = szr.V(ut3.F0(l7lVar, y29.G), zyuVarL, 14);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarV);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            e78.d(wceVar, phw.g(l7lVar, ((fp9) uhlVar.getValue()).b + y29.H));
            k(xapVar.a, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar, y29.I));
            g(xapVar.b, xapVar.c, xapVar.d, xapVar.f, wceVar, 0);
            e78.d(wceVar, phw.g(l7lVar, ((fp9) uhlVar2.getValue()).b));
            wceVar.w(true);
            boolean zH = wceVar.h(j39Var);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new lvb(j39Var, uhlVar, (byte) 2);
                wceVar.R0(objO2);
            }
            a((i3 >> 3) & 14, wceVar, eo1.F(l7lVar, (Function1) objO2), function0, zyuVarL.d() || zyuVarL.c());
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
            boolean zH2 = wceVar.h(j39Var);
            Object objO3 = wceVar.o0();
            byte b = 3;
            if (zH2 || objO3 == pk5Var) {
                objO3 = new lvb(j39Var, uhlVar2, b);
                wceVar.R0(objO3);
            }
            function3 = function1;
            h((i3 >> 6) & 14, wceVar, eo1.F(o7lVarA, (Function1) objO3), function3, xapVar.g);
            int i4 = rap.a[xapVar.e.ordinal()];
            if (i4 == 1) {
                function4 = function2;
                wceVar.F0(691138732);
                c8j.d(function4, wceVar, (i3 >> 9) & 14);
                wceVar.w(false);
                Unit unit = Unit.a;
            } else if (i4 == 2) {
                wceVar.F0(691143480);
                function4 = function2;
                z7j.f(function4, wceVar, (i3 >> 9) & 14);
                wceVar.w(false);
                Unit unit2 = Unit.a;
            } else {
                if (i4 != 3) {
                    throw yjx.p(wceVar, 691135984, false);
                }
                wceVar.F0(-49262831);
                wceVar.w(false);
                Unit unit3 = Unit.a;
                function4 = function2;
            }
            wceVar.w(true);
        } else {
            function3 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) xapVar, (Object) function0, (Object) function3, (Object) function4, i, (byte) 8);
        }
    }

    public static final void k(long j, rk5 rk5Var, int i) {
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1771712299);
        int i2 = (wceVar.g(j) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarO = phw.o(l7lVar, 220.5f, 197.5f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarO);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            o7l o7lVarO2 = phw.o(a930.P(l7lVar, -5.0f), 127.0f, 157.0f);
            zfx.b.getClass();
            float f = y29.m;
            o7l o7lVarI = hzg.i(o7lVarO2, pwt.b(f));
            ka3 ka3Var = new ka3(-0.5f, -1.0f);
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(o7lVarI, ka3Var);
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            String strI = s7j.I(j, (Context) wceVar.n(bx9Var));
            yh6 yh6Var = ofj.g;
            p45.c(strI, null, o7lVarA, null, yh6Var, wceVar, 1572912, 4024);
            p45.c(s7j.H(j, (Context) wceVar.n(bx9Var)), null, fk3Var.a(hzg.i(phw.o(a930.P(l7lVar, 5.0f), 127.0f, 157.0f), pwt.b(f)), jy9.k), null, yh6Var, wceVar, 1572912, 4024);
            o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.f);
            owt owtVar = pwt.a;
            o7l o7lVarN = yg8.n(phw.k(hzg.i(isg.X(o7lVarA2, 4.0f, owtVar, false, 28), owtVar), 60.0f), e19.d.d(wceVar), owtVar);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new vpo((byte) 18);
                wceVar.R0(objO0);
            }
            cn1.a((Function0) objO0, o7lVarN, false, v5g.e, wceVar, 24966, 8);
            wceVar = wceVar;
            b = 1;
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qf9(j, i, b);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void l(int i, rk5 rk5Var, o7l o7lVar, String str) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-768223912);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            byte b = 29;
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vpo(b);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            gjk gjkVar = gjk.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            apy apyVarF = dpy.f(str);
            bpy bpyVar = new bpy(R.string.permit_information_expand);
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            tiy tiyVar = tiy.Size200;
            boolean zH = wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new dmf(uhlVar, b);
                wceVar.R0(objO1);
            }
            gjkVar.T0(apyVarF, bpyVar, zBooleanValue, (Function0) objO1, tiyVar, tiyVar, o7lVarE, null, null, null, 3, null, wceVar, 221184, 2944);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar2, i, (byte) 4);
        }
    }

    public static final void m(izp izpVar, Function1 function1, Function0 function0, Function1 function2, Function2 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        izpVar.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1605266736);
        int i2 = i | (wceVar.h(izpVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            if (izpVar.equals(ezp.a) || izpVar.equals(fzp.a)) {
                wceVar.F0(768088062);
                s9j.f(wceVar, 6);
                wceVar.w(false);
            } else if (izpVar.equals(hzp.a)) {
                wceVar.F0(768091169);
                o(wceVar, 6);
                wceVar.w(false);
            } else {
                if (!(izpVar instanceof gzp)) {
                    throw yjx.p(wceVar, 768085025, false);
                }
                wceVar.F0(-1958868353);
                gzp gzpVar = (gzp) izpVar;
                n(gzpVar, function1, function0, function2, function3, wceVar, (65534 & i2) | 196608);
                if (gzpVar.g) {
                    wceVar.F0(-1958520781);
                    egj.t(function4, wceVar, (i2 >> 15) & 14);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1958429486);
                    wceVar.w(false);
                }
                wceVar.w(false);
            }
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) izpVar, (Object) function1, (Object) function0, (Object) function2, (Object) function3, (b4e) function4, (Object) o7lVar2, i, (byte) 12);
        }
    }

    public static final void n(gzp gzpVar, Function1 function1, Function0 function0, Function1 function2, Function2 function3, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-269570249);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(gzpVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function3) ? 16384 : 8192;
        }
        int i3 = 196608 & i;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, f, 0.0f, 2), 0.0f, 0.0f, 0.0f, f, 7);
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            String str = gzpVar.a;
            if (str == null) {
                wceVar.F0(1967574339);
            } else {
                wceVar.F0(1967574340);
                l(0, wceVar, null, str);
            }
            wceVar.w(false);
            ayp aypVar = gzpVar.c;
            p0q p0qVar = gzpVar.f;
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, y29.D, 0.0f, 0.0f, 13);
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            int i5 = i2 << 3;
            s7j.k(aypVar, function1, p0qVar, function0, function2, function3, o7lVarJ1, wceVar, i4 | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
            tfg tfgVar = gzpVar.d;
            if (tfgVar.b.isEmpty()) {
                tfgVar = null;
            }
            if (tfgVar == null) {
                wceVar.F0(1968032736);
            } else {
                wceVar.F0(1968032737);
                mbj.t(tfgVar, null, wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s6p(gzpVar, function1, function0, function2, function3, i);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void o(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-810434301);
        int i3 = i & 6;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 = (wceVar.h(l7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            zfx.b.getClass();
            vlfVar.C(new bpy(R.string.permit_information_unavailable), tiy.Size200, ut3.H0(l7lVar, y29.G, 0.0f, 2), null, null, o29.d, 0, 0, null, wceVar, 48, 0, 984);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, (byte) 8);
        }
    }

    public static final void p(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        int i2;
        gh5 gh5Var2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(790527681);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(null, jy9.B);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new vyp(uhlVar, (byte) 7);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) objO1;
            fwq fwqVar = lr8.a;
            n83 n83VarB = d0f.B(wv7.e, wceVar, 6);
            gh5Var2 = gh5Var;
            o7lVar2 = o7lVar;
            isg.c(new cor[]{ojy.b.a(doj.J(function0, wceVar, 2)), ojy.a.a(n83VarB)}, szr.K(1070596993, wceVar, new bli((Object) o7lVar2, (Object) uhlVar, (Object) gh5Var2, (Object) n83VarB, (Object) function0, (byte) 14)), wceVar, 56);
        } else {
            gh5Var2 = gh5Var;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s91(o7lVar2, gh5Var2, i, (byte) 5);
        }
    }

    public static final void q(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(155925518);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = wceVar.n(ojy.a) != null;
            boolean z2 = wceVar.n(ojy.b) != null;
            if (z && z2) {
                wceVar.F0(-1977187922);
                mok mokVarC = rj3.c(jy9.c, true);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                gh5Var.invoke(wceVar, Integer.valueOf((i2 >> 3) & 14));
                wceVar.w(true);
                wceVar.w(false);
            } else if (z) {
                wceVar.F0(-1976997706);
                doj.t(i2 & 126, gh5Var, wceVar, o7lVar);
                wceVar.w(false);
            } else if (z2) {
                wceVar.F0(-1976846922);
                lr8.d(i2 & 126, gh5Var, wceVar, o7lVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-1976716505);
                p(i2 & 126, gh5Var, wceVar, o7lVar);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s91(o7lVar, gh5Var, i, b);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void r(String str, String str2, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        str2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1360309250);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        byte b = 1;
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (!z || str == null || StringsKt.T(str)) {
            wceVar.F0(-1953808124);
            wceVar.w(false);
        } else {
            wceVar.F0(-1956145276);
            o7l o7lVarN = yg8.n(phw.e(o7lVar, 1.0f), ry8.d.d(wceVar), pwt.b(y29.l));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            wceVar.F0(-1003410150);
            wceVar.F0(212064437);
            wceVar.w(false);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new xok(j39Var);
                wceVar.R0(objO0);
            }
            xok xokVar = (xok) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new x76();
                wceVar.R0(objO1);
            }
            x76 x76Var = (x76) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new n86(x76Var);
                wceVar.R0(objO3);
            }
            n86 n86Var = (n86) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = androidx.compose.runtime.b.d(Unit.a, jy9.B);
                wceVar.R0(objO4);
            }
            uhl uhlVar2 = (uhl) objO4;
            boolean zJ = wceVar.j(xokVar) | wceVar.f(257);
            Object objO5 = wceVar.o0();
            if (zJ || objO5 == pk5Var) {
                objO5 = new bk7(uhlVar2, xokVar, n86Var, uhlVar, (byte) 1);
                wceVar.R0(objO5);
            }
            mok mokVar = (mok) objO5;
            Object objO6 = wceVar.o0();
            if (objO6 == pk5Var) {
                objO6 = new ck7(uhlVar, n86Var, b);
                wceVar.R0(objO6);
            }
            Function0 function0 = (Function0) objO6;
            boolean zJ2 = wceVar.j(xokVar);
            Object objO7 = wceVar.o0();
            if (zJ2 || objO7 == pk5Var) {
                objO7 = new dk7(xokVar, b);
                wceVar.R0(objO7);
            }
            bb20.e(yhv.c(o7lVarE, false, (Function1) objO7), szr.K(1200550679, wceVar, new qet(uhlVar2, x76Var, function0, str, str2)), mokVar, wceVar, 48);
            jwo.r(wceVar, false, true, false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new blp(str, str2, z, o7lVar, i, (byte) 1);
        }
    }

    public static final void s(qxt qxtVar, lf7 lf7Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        qxtVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1118602405);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(qxtVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(lf7Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            oo3.b(qxtVar, null, null, null, null, null, szr.K(61767031, wceVar, new zf(lf7Var)), wceVar, (i3 & 14) | 1572864, 62);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 3, i, o7lVar2, (Object) qxtVar, (Object) lf7Var);
        }
    }

    public static final void t(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, Function1 function1) {
        Function1 function2;
        Function1 function3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1243409258);
        int i2 = i | (wceVar.j(function1) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.m)), ry8.d.d(wceVar), bb20.k);
            float f = y29.D;
            o7l o7lVarF0 = ut3.F0(o7lVarN, f);
            byte b = 25;
            j42 j42Var = new j42(f, true, new b31(b));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            x05 x05VarA2 = v05.a(new j42(y29.A, true, new b31(b)), ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            float f2 = y29.C;
            idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.J(new bpy(R.string.custom_routes_route_assistant_feedback_title), new uvh(1.0f, true), null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1004);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            vlfVar2.x(bx8Var, uq50.d0(wceVar, R.string.close_button_content_description), uq50.d0(wceVar, R.string.close_button_content_description), null, false, a8gVar, null, null, function0, wceVar, ((i2 << 21) & 234881024) | 196608, 216);
            wceVar.w(true);
            vlfVar.C(new bpy(R.string.custom_routes_route_assistant_feedback_subtitle), tiy.Size100, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar = wceVar;
            wceVar.w(true);
            idu iduVarA2 = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            hx8 hx8Var = hx8.k;
            String strD0 = uq50.d0(wceVar, R.string.custom_routes_route_assistant_feedback_helpful);
            String strD1 = uq50.d0(wceVar, R.string.custom_routes_route_assistant_feedback_helpful);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                function3 = function1;
                objO0 = new jrr(function3, (byte) 16);
                wceVar.R0(objO0);
            } else {
                function3 = function1;
            }
            Function0 function4 = (Function0) objO0;
            function2 = function3;
            vlfVar2.O(hx8Var, strD0, strD1, null, false, a8gVar, null, function4, wceVar, 196608, 88);
            hx8 hx8Var2 = hx8.j;
            String strD2 = uq50.d0(wceVar, R.string.custom_routes_route_assistant_feedback_not_helpful);
            String strD3 = uq50.d0(wceVar, R.string.custom_routes_route_assistant_feedback_not_helpful);
            boolean z2 = i3 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new jrr(function2, (byte) 17);
                wceVar.R0(objO1);
            }
            vlfVar2.O(hx8Var2, strD2, strD3, null, false, a8gVar, null, (Function0) objO1, wceVar, 196608, 88);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            function2 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kxt(function2, function0, o7lVar, i, (byte) 0);
        }
    }

    public static final void u(e1i e1iVar, m1i m1iVar, Function1 function1, Integer num, boolean z, Function0 function0, o7l o7lVar, aso asoVar, rk5 rk5Var, int i) {
        int i2;
        Integer num2 = num;
        m1iVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2093670017);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(e1iVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(m1iVar) : wceVar.j(m1iVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(num2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar.h(asoVar) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i2 & 1, (i2 & 4793491) != 4793490)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kmt(uhlVar, b);
                wceVar.R0(objO1);
            }
            int i3 = i2 & 14;
            zvz.o(e1iVar, (Function0) objO1, wceVar, i3 | 48);
            y3h y3hVarD = m1iVar.d();
            boolean zH = wceVar.h(y3hVarD);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = pqw.b(new lju(y3hVarD, (byte) 17));
                wceVar.R0(objO2);
            }
            w5x w5xVar = (w5x) objO2;
            if (m1iVar.c() > 1) {
                wceVar.F0(-1007701814);
                int i4 = i2 & SyslogConstants.LOG_ALERT;
                int i5 = i2;
                boolean zH2 = ((i2 & 896) == 256) | (i4 == 32 || ((i2 & 64) != 0 && wceVar.j(m1iVar))) | wceVar.h(w5xVar);
                Object objO3 = wceVar.o0();
                if (zH2 || objO3 == pk5Var) {
                    wbl wblVar = new wbl(m1iVar, uhlVar, w5xVar, function1, (byte) 17);
                    wceVar.R0(wblVar);
                    objO3 = wblVar;
                }
                p45.d(o7lVar, e1iVar, asoVar, null, null, null, false, null, (Function1) objO3, wceVar, ((i5 >> 18) & 14) | ((i5 << 3) & SyslogConstants.LOG_ALERT) | ((i5 >> 15) & 896), 504);
                Boolean boolValueOf = Boolean.valueOf(z);
                boolean zH3 = ((57344 & i5) == 16384) | ((i5 & 7168) == 2048) | (i4 == 32 || ((i5 & 64) != 0 && wceVar.j(m1iVar))) | wceVar.h(w5xVar) | (i3 == 4) | ((458752 & i5) == 131072);
                Object objO4 = wceVar.o0();
                if (zH3 || objO4 == pk5Var) {
                    gav gavVar = new gav(num, z, m1iVar, w5xVar, e1iVar, function0, null);
                    num2 = num;
                    wceVar.R0(gavVar);
                    objO4 = gavVar;
                } else {
                    num2 = num;
                }
                isg.m(num2, boolValueOf, (Function2) objO4, wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(-1005432893);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(e1iVar, m1iVar, function1, num2, z, function0, o7lVar, asoVar, i);
        }
    }

    public static final void v(t3w t3wVar, o7l o7lVar, gh5 gh5Var, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(437732110);
        int i2 = i | (wceVar.h(t3wVar) ? 4 : 2) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            boolean z = t3wVar instanceof p3w;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(-1094864500);
                r9j.v((p3w) t3wVar, phw.e(l7lVar, 1.0f), wceVar, (i2 & 14) | 48);
                wceVar.w(false);
            } else if (t3wVar instanceof q3w) {
                wceVar.F0(419118887);
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                zfx.b.getClass();
                x9j.q((q3w) t3wVar, gh5Var, hzg.i(o7lVarD, pwt.b(y29.m)), function1, wceVar, (i2 & 14) | 48 | (i2 & 7168), 0);
                wceVar.w(false);
            } else if (t3wVar instanceof r3w) {
                wceVar.F0(-1094846500);
                baj.A((r3w) t3wVar, gh5Var, wceVar, (i2 & 14) | 48);
                wceVar.w(false);
            } else {
                if (!(t3wVar instanceof s3w)) {
                    throw yjx.p(wceVar, -1094865626, false);
                }
                wceVar.F0(-1094839968);
                baj.C((s3w) t3wVar, gh5Var, wceVar, (i2 & 14) | 48);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) t3wVar, (Object) o7lVar, (Object) gh5Var, (Object) function1, i, (byte) 21);
        }
    }

    public static final void w(t3w t3wVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-852134930);
        int i2 = i | (wceVar.h(t3wVar) ? 4 : 2);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (t3wVar instanceof p3w) {
            wceVar.F0(1437093963);
            r9j.v((p3w) t3wVar, o7lVar, wceVar, i2 & 126);
            wceVar.w(false);
        } else {
            boolean z = t3wVar instanceof q3w;
            l7l l7lVar = l7l.b;
            if (z) {
                wceVar.F0(1437098783);
                mok mokVarC = rj3.c(jy9.g, false);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVar);
                jk5.j0.getClass();
                vuh vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                x9j.q((q3w) t3wVar, gh5Var, phw.d(l7lVar, 1.0f), null, wceVar, (i2 & 14) | 432, 8);
                wceVar = wceVar;
                wceVar.w(true);
                wceVar.w(false);
            } else if (t3wVar instanceof r3w) {
                wceVar.F0(1437110189);
                baj.B((r3w) t3wVar, gh5Var, o7lVar, null, wceVar, (i2 & 14) | 432);
                wceVar.w(false);
            } else {
                if (!(t3wVar instanceof s3w)) {
                    throw yjx.p(wceVar, 1437093161, false);
                }
                wceVar.F0(1437121706);
                zfx.b.getClass();
                baj.z((s3w) t3wVar, gh5Var, null, ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13), wceVar, (i2 & 14) | 48, 4);
                wceVar.w(false);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) t3wVar, (Object) o7lVar, (Object) gh5Var, i, (byte) 10);
        }
    }

    public static final void x(final lg4 lg4Var, final Function1 function1, final iom iomVar, final Function1 function2, final Function0 function0, final o7l o7lVar, rk5 rk5Var, final int i) {
        Function1 function3;
        Function1 function4;
        f6s f6sVarE;
        Function2 function5;
        int i2;
        Object ylxVar;
        lg4Var.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-730031768);
        byte b = 2;
        int i3 = (wceVar.j(function0) ? 16384 : 8192) | i | (wceVar.j(lg4Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(iomVar) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            uhl uhlVarU = hvo.u(lg4Var.k, wceVar, 0);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Boolean bool = (Boolean) uhlVarU.getValue();
            bool.booleanValue();
            boolean zH = wceVar.h(uhlVarU);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO1 == pk5Var) {
                objO1 = new pu7(uhlVarU, uhlVar, continuation, b);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, bool, (Function2) objO1);
            if (((Boolean) uhlVar.getValue()).booleanValue() || ((Boolean) uhlVarU.getValue()).booleanValue()) {
                function3 = function1;
                function4 = function2;
                boolean zBooleanValue = ((Boolean) uhlVarU.getValue()).booleanValue();
                int i4 = i3 & 14;
                boolean z = i4 == 4 || wceVar.j(lg4Var);
                Object objO2 = wceVar.o0();
                if (z || objO2 == pk5Var) {
                    objO2 = new h0x(lg4Var, (byte) 5);
                    wceVar.R0(objO2);
                }
                yg8.b(0, 0, wceVar, (Function0) objO2, zBooleanValue);
                Unit unit = Unit.a;
                boolean z2 = (i4 == 4 || wceVar.j(lg4Var)) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
                Object objO3 = wceVar.o0();
                if (z2 || objO3 == pk5Var) {
                    objO3 = new mtv((Object) lg4Var, (Object) function3, continuation, (byte) 27);
                    wceVar.R0(objO3);
                }
                isg.k(wceVar, unit, (Function2) objO3);
                uhl uhlVarU2 = hvo.u(lg4Var.l, wceVar, 0);
                boolean zBooleanValue2 = ((Boolean) uhlVarU.getValue()).booleanValue();
                zg4 zg4Var = (zg4) uhlVarU2.getValue();
                boolean z3 = i4 == 4 || wceVar.j(lg4Var);
                Object objO4 = wceVar.o0();
                if (z3 || objO4 == pk5Var) {
                    i2 = i4;
                    jxw jxwVar = new jxw(0, lg4Var, lg4.class, "dismissSwitchRouteSheet", "dismissSwitchRouteSheet()V", 0, (byte) 9);
                    wceVar.R0(jxwVar);
                    objO4 = jxwVar;
                } else {
                    i2 = i4;
                }
                Function0 function6 = (Function0) ((dfh) objO4);
                boolean z4 = (i2 == 4 || wceVar.j(lg4Var)) | ((i3 & 7168) == 2048);
                Object objO5 = wceVar.o0();
                if (z4 || objO5 == pk5Var) {
                    objO5 = new mdw((Object) lg4Var, (Object) function4, (byte) 14);
                    wceVar.R0(objO5);
                }
                Function1 function7 = (Function1) objO5;
                boolean z5 = i2 == 4 || wceVar.j(lg4Var);
                Object objO6 = wceVar.o0();
                if (z5 || objO6 == pk5Var) {
                    mtw mtwVar = new mtw(2, lg4Var, lg4.class, "onTrailMapClicked", "onTrailMapClicked(Lcom/alltrails/navigator/ui/activation/SelectionTrailMapItemIdentifier;Lcom/alltrails/navigator/ui/activation/SectionHeaderType;)V", 0, (byte) 2);
                    wceVar.R0(mtwVar);
                    objO6 = mtwVar;
                }
                Function2 function8 = (Function2) ((dfh) objO6);
                boolean z6 = i2 == 4 || wceVar.j(lg4Var);
                Object objO7 = wceVar.o0();
                if (z6 || objO7 == pk5Var) {
                    ylx ylxVar2 = new ylx(1, lg4Var, lg4.class, "onListItemClicked", "onListItemClicked(Lcom/alltrails/navigator/ui/activation/SelectionListIdentifier;)V", 0, (byte) 4);
                    wceVar.R0(ylxVar2);
                    objO7 = ylxVar2;
                }
                Function1 function9 = (Function1) ((dfh) objO7);
                boolean z7 = i2 == 4 || wceVar.j(lg4Var);
                Object objO8 = wceVar.o0();
                if (z7 || objO8 == pk5Var) {
                    ylxVar = new ylx(1, lg4Var, lg4.class, "onSectionHeaderClicked", "onSectionHeaderClicked(Lcom/alltrails/navigator/ui/activation/SectionHeaderType;)V", 0, (byte) 5);
                    wceVar.R0(ylxVar);
                } else {
                    ylxVar = objO8;
                }
                Function1 function10 = (Function1) ((dfh) ylxVar);
                boolean z8 = ((57344 & i3) == 16384) | (i2 == 4 || wceVar.j(lg4Var));
                Object objO9 = wceVar.o0();
                if (z8 || objO9 == pk5Var) {
                    objO9 = new ycv((Object) function0, (Object) r2, (byte) 22);
                    wceVar.R0(objO9);
                }
                oy2.v(zBooleanValue2, zg4Var, iomVar, function6, function7, function8, function9, function10, (Function0) objO9, o7lVar, wceVar, (i3 & 896) | 805306368);
            } else {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function5 = new Function2(lg4Var, function1, iomVar, function2, function0, o7lVar, i, b2) { // from class: xxx
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ lg4 c;
                    public final /* synthetic */ Function1 d;
                    public final /* synthetic */ iom e;
                    public final /* synthetic */ Function1 f;
                    public final /* synthetic */ Function0 g;
                    public final /* synthetic */ o7l h;

                    {
                        this.b = b2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(196617);
                                d8j.x(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(196617);
                                d8j.x(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function5;
        }
        function3 = function1;
        function4 = function2;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            final Function1 function11 = function3;
            final Function1 function12 = function4;
            function5 = new Function2(lg4Var, function11, iomVar, function12, function0, o7lVar, i, b3) { // from class: xxx
                public final /* synthetic */ byte b;
                public final /* synthetic */ lg4 c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ iom e;
                public final /* synthetic */ Function1 f;
                public final /* synthetic */ Function0 g;
                public final /* synthetic */ o7l h;

                {
                    this.b = b3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(196617);
                            d8j.x(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(196617);
                            d8j.x(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function5;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void y(e9v e9vVar, rk5 rk5Var, int i) {
        int i2;
        e9vVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-733142373);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(e9vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i & 48;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(e9vVar.a);
            yiy yiyVar = e9vVar.b;
            uiy uiyVar = yiyVar instanceof uiy ? (uiy) yiyVar : null;
            if (uiyVar == null) {
                uiyVar = uiy.Size50;
            }
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            vlfVar.I(apyVarF, ut3.H0(o7lVarE, y29.E, 0.0f, 2), null, null, uiyVar, 0, 0, null, null, null, wceVar, 0, 0, 1004);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(e9vVar, i);
        }
    }

    public static final void z(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1845618403);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            isg.b(AndroidCompositionLocals_androidKt.b.a(W(!szr.D(wceVar), wceVar)), szr.K(156543523, wceVar, new zom(gh5Var, (byte) 14)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zom(gh5Var, i, (byte) 15);
        }
    }
}
