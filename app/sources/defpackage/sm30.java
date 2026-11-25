package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.ParcelableSpan;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.QuoteSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.URLSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.b;
import ch.qos.logback.classic.net.SyslogAppender;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import defpackage.o0n;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sm30 {
    public static qvy a;
    public static final gh5 b = new gh5(false, -1487808541, new rh5(5));
    public static final gh5 c = new gh5(false, 502224894, new rh5(6));
    public static final gh5 d = new gh5(false, 724170522, new yh5(3));
    public static final gh5 e = new gh5(false, -526413059, new gi5(17));
    public static final gh5 f = new gh5(false, -1793933520, new ti5(0));
    public static final Object g = new Object();
    public static final i650 h = new i650(28);

    public static Object A(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static final void B(SpannableString spannableString, ParcelableSpan parcelableSpan, Object... objArr) {
        int spanStart = spannableString.getSpanStart(parcelableSpan);
        int spanEnd = spannableString.getSpanEnd(parcelableSpan);
        spannableString.removeSpan(parcelableSpan);
        for (Object obj : objArr) {
            spannableString.setSpan(obj, spanStart, spanEnd, 33);
        }
    }

    public static final vie C(rie rieVar) {
        double d2 = rieVar.a.c;
        vie vieVar = rieVar.d;
        return new vie((rieVar.a.b + vieVar.b) / 2.0d, L((L(vieVar.c - d2) / 2.0d) + d2), (n3l) null);
    }

    public static final cuq D(cuq cuqVar, List list, int i) {
        double[][] dArr;
        cuqVar.getClass();
        list.getClass();
        double[][] dArr2 = cuqVar.a;
        List list2 = list;
        Iterator it = list2.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((cuq) it.next()).a.length;
        }
        cuq cuqVar2 = (cuq) CollectionsKt.W(i, list);
        int length2 = (cuqVar2 == null || (dArr = cuqVar2.a) == null) ? 0 : dArr.length;
        Iterator it2 = CollectionsKt.F0(i, list2).iterator();
        int length3 = 0;
        while (it2.hasNext()) {
            length3 += ((cuq) it2.next()).a.length;
        }
        double[] dArrI0 = null;
        if (dArr2.length == 0 || length <= 0 || length2 <= 0) {
            dArr2 = null;
        }
        if (dArr2 != null) {
            int length4 = dArr2.length - 1;
            int iA = cuqVar.b.a(fg9.ELEVATION);
            double d2 = length;
            double d3 = length4;
            int iD = ixr.d(gmk.a((((double) length3) / d2) * d3), 0, length4);
            int iD2 = ixr.d(gmk.a((((double) (length3 + length2)) / d2) * d3), 0, length4);
            if (iD2 < iD) {
                iD2 = iD;
            }
            IntRange intRange = new IntRange(iD, iD2, 1);
            ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
            Iterator it3 = intRange.iterator();
            while (((oug) it3).d) {
                arrayList.add(Double.valueOf(dArr2[((hug) it3).nextInt()][iA]));
            }
            dArrI0 = CollectionsKt.I0(arrayList);
        }
        if (dArrI0 == null) {
            return cuqVar;
        }
        int length5 = dArrI0.length;
        double[][] dArr3 = new double[length5][];
        for (int i2 = 0; i2 < length5; i2++) {
            dArr3[i2] = new double[]{dArrI0[i2]};
        }
        return new cuq(dArr3, new guq(a.c(fg9.ELEVATION), a.c(Double.valueOf(100000.0d))));
    }

    public static final sf9 E(Integer num) {
        if (num != null && num.intValue() == 1) {
            return sf9.Easy;
        }
        if (num != null && num.intValue() == 3) {
            return sf9.Moderate;
        }
        if (num != null && num.intValue() == 5) {
            return sf9.Hard;
        }
        return (num != null && num.intValue() == 7) ? sf9.Strenuous : sf9.Hard;
    }

    public static final SpannableString F(String str, final Context context, int i, final Function2 function2) {
        context.getClass();
        function2.getClass();
        SpannableString spannableString = new SpannableString(Html.fromHtml(str, 0));
        QuoteSpan[] quoteSpanArr = (QuoteSpan[]) spannableString.getSpans(0, spannableString.length(), QuoteSpan.class);
        quoteSpanArr.getClass();
        for (QuoteSpan quoteSpan : quoteSpanArr) {
            if (quoteSpan != null) {
                B(spannableString, quoteSpan, new TextAppearanceSpan(context, R.style.DenaliText_Heading400), new ForegroundColorSpan(i));
            }
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
        uRLSpanArr.getClass();
        for (URLSpan uRLSpan : uRLSpanArr) {
            final String url = uRLSpan.getURL();
            B(spannableString, uRLSpan, new URLSpan(url) { // from class: com.qazaqtour.guides.ui.shared.GuideSpannableFromHtmlKt$replaceUrlSpans$1$newUrlSpan$1
                @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
                public final void onClick(View view) {
                    OnClickBytecodeEntrypoint.onClick(view);
                    view.getClass();
                    super.onClick(view);
                    String url2 = getURL();
                    url2.getClass();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < url2.length(); i2++) {
                        char cCharAt = url2.charAt(i2);
                        if (cCharAt != 8221) {
                            sb.append(cCharAt);
                        }
                    }
                    Uri uri = Uri.parse(sb.toString());
                    TextView textView = view instanceof TextView ? (TextView) view : null;
                    CharSequence text = textView != null ? textView.getText() : null;
                    Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
                    String string = spanned != null ? spanned.subSequence(spanned.getSpanStart(this), spanned.getSpanEnd(this)).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    o0n o0nVar = new o0n();
                    o0nVar.e(true);
                    o0nVar.f();
                    o0nVar.d(1);
                    o0nVar.a().w(context, uri);
                    String url3 = getURL();
                    url3.getClass();
                    function2.invoke(string, url3);
                }
            });
        }
        return spannableString;
    }

    public static final SpannableString G(int i, String str) {
        str.getClass();
        SpannableString spannableString = new SpannableString(Html.fromHtml(str, 0));
        Object[] spans = spannableString.getSpans(0, spannableString.length(), StyleSpan.class);
        spans.getClass();
        ArrayList<StyleSpan> arrayList = new ArrayList();
        for (Object obj : spans) {
            if (((StyleSpan) obj).getStyle() == 2) {
                arrayList.add(obj);
            }
        }
        for (StyleSpan styleSpan : arrayList) {
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
            styleSpan.getClass();
            B(spannableString, styleSpan, foregroundColorSpan);
        }
        return spannableString;
    }

    public static String H(String str) {
        return d6e.B("Name(name=", str, ")");
    }

    public static void I(String str, String str2) {
        synchronized (g) {
            Log.w(str, o(str2, null));
        }
    }

    public static void J(String str, String str2, Throwable th) {
        synchronized (g) {
            Log.w(str, o(str2, th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    public static final List K(List list, cuq cuqVar) {
        list.getClass();
        int i = 0;
        if (cuqVar == null) {
            cuqVar = null;
        } else if (cuqVar.a.length == 0) {
            cuqVar = null;
        }
        if (cuqVar != null && !list.isEmpty()) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return list;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((cci) it.next()).c == null) {
                    ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((cci) it2.next()).a);
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                    for (Object obj : list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        cci cciVar = (cci) obj;
                        if (cciVar.c == null) {
                            cuq cuqVarD = D(cuqVar, arrayList, i);
                            cuq cuqVar2 = cciVar.a;
                            boolean z = cciVar.b;
                            cuqVar2.getClass();
                            cciVar = new cci(cuqVar2, z, cuqVarD);
                        }
                        arrayList2.add(cciVar);
                        i = i2;
                    }
                    return arrayList2;
                }
            }
        }
        return list;
    }

    public static final double L(double d2) {
        double d3 = (d2 + 180.0d) % 360.0d;
        if (d3 != 0.0d && Math.signum(d3) != Math.signum(360.0d)) {
            d3 += 360.0d;
        }
        return d3 - 180.0d;
    }

    public static o7l M(o7l o7lVar, z2s z2sVar) {
        pw7 pw7Var = new pw7();
        o7lVar.getClass();
        z2sVar.getClass();
        l7l l7lVar = l7l.b;
        o7l o7lVarD = cn3.n0(o7lVar.d(hzg.j(l7lVar)), new mng(z2sVar, (byte) 21)).d(new nf30(z2sVar, pw7Var));
        uhl uhlVar = z2sVar.f;
        if (((wif) ((nqw) uhlVar).getValue()).a) {
            o7lVarD = o7lVarD.d(o41.x(new sif(z2sVar, (wif) ((nqw) uhlVar).getValue()), null, 3));
        }
        return ((Boolean) ((nqw) z2sVar.b).getValue()).booleanValue() ? o7lVarD.d(ln1.Z(l7lVar, new mng(new zb10(z2sVar, (byte) 8), (byte) 20))) : o7lVarD;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void a(di diVar, Function0 function0, Function0 function1, o7l o7lVar, xtx xtxVar, rk5 rk5Var, int i, int i2) {
        int i3;
        xtx xtxVar2;
        boolean z;
        f6s f6sVarE;
        xtx xtxVar3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO0;
        pk5 pk5Var;
        Object objO1;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-604037676);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(diVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 == 0) {
            if ((i & 24576) == 0) {
                xtxVar2 = xtxVar;
                i3 |= wceVar.h(xtxVar2) ? 16384 : 8192;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i4 != 0) {
                    xtxVar3 = null;
                } else {
                    xtxVar3 = xtxVar2;
                }
                if ((i3 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z6 = z2 | z3;
                if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z6 | z4 | ((i3 & 896) == 256);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z5 || objO0 == pk5Var) {
                    ai aiVar = new ai((Object) diVar, (Object) xtxVar3, (Object) function0, (Object) function1, (byte) 0);
                    wceVar.R0(aiVar);
                    objO0 = aiVar;
                }
                Function1 function2 = (Function1) objO0;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new z9((byte) 5);
                    wceVar.R0(objO1);
                }
                szr.d(function2, o7lVar, null, (Function1) objO1, null, wceVar, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | 3072, 20);
                xtxVar2 = xtxVar3;
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi((byte) 0, i, i2, (Object) diVar, (Object) function0, (Object) function1, (Object) o7lVar, (Object) xtxVar2);
            }
        }
        i3 |= 24576;
        xtxVar2 = xtxVar;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i4 != 0) {
                xtxVar3 = null;
            } else {
                xtxVar3 = xtxVar2;
            }
            if ((i3 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((57344 & i3) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z7 = z2 | z3;
            if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z7 | z4 | ((i3 & 896) == 256);
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (z5) {
                ai aiVar2 = new ai((Object) diVar, (Object) xtxVar3, (Object) function0, (Object) function1, (byte) 0);
                wceVar.R0(aiVar2);
                objO0 = aiVar2;
            } else {
                ai aiVar3 = new ai((Object) diVar, (Object) xtxVar3, (Object) function0, (Object) function1, (byte) 0);
                wceVar.R0(aiVar3);
                objO0 = aiVar3;
            }
            Function1 function3 = (Function1) objO0;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new z9((byte) 5);
                wceVar.R0(objO1);
            }
            szr.d(function3, o7lVar, null, (Function1) objO1, null, wceVar, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | 3072, 20);
            xtxVar2 = xtxVar3;
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi((byte) 0, i, i2, (Object) diVar, (Object) function0, (Object) function1, (Object) o7lVar, (Object) xtxVar2);
        }
    }

    public static final void b(cnj cnjVar, String str, String str2, float f2, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1789938757);
        int i2 = i | (wceVar.h(cnjVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(str2) ? 256 : 128) | (wceVar.e(f2) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            bqj bqjVar = new bqj();
            f7w f7wVar = f7w.MidExpanded;
            bqjVar.put(f7wVar, new l6w(480.0f));
            bqjVar.put(f7w.Hidden, m6w.b);
            bqj bqjVarB = bqjVar.b();
            egc egcVar = egc.w;
            l7l l7lVar = l7l.b;
            egcVar.j(o41.O(l7lVar), szr.K(1601605279, wceVar, new dc4(cnjVar, str, str2, f2, function0)), bqjVarB, false, f7wVar, null, null, null, null, null, function1, null, null, wceVar, 24624, (i2 >> 15) & 14, 7144);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ec4(cnjVar, str, str2, f2, function0, function1, o7lVar2, i, (byte) 0);
        }
    }

    public static final void c(cnj cnjVar, String str, String str2, float f2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function1;
        Object obj;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(495909464);
        int i2 = i | (wceVar.h(cnjVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(str2) ? 256 : 128) | (wceVar.e(f2) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | 196608;
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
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
            o7l o7lVarV = szr.V(sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true), szr.L(wceVar), 14);
            zfx.b.getClass();
            float f3 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarV, f3, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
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
            float f4 = y29.E;
            e78.d(wceVar, phw.g(l7lVar, f4));
            ml6.e(str == null ? str2 : str, str2, null, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT, 4);
            float f5 = y29.H;
            e78.d(wceVar, phw.g(l7lVar, f5));
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = cnjVar.c;
            h1rVar.getClass();
            h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trail_details_cell_service_drawer_headline);
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            l7l l7lVar2 = l7lVar;
            vlfVar.y(bpyVar, null, new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar2, f4));
            vlfVar.C(cnjVar.d >= 1.0f ? new bpy(R.string.trail_details_cell_service_drawer_body_downloaded) : new bpy(R.string.trail_details_cell_service_drawer_body_not_downloaded), tiy.Size200, null, null, new uhy(3), l29Var, 0, 0, null, wceVar, 48, 0, 972);
            wceVar = wceVar;
            jwo.t(l7lVar2, f5, wceVar, true);
            o7l o7lVarH1 = ut3.H0(l7lVar2, f3, 0.0f, 2);
            x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarH1);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            function1 = function0;
            g(f2, function1, null, wceVar, (i2 >> 9) & 126);
            e78.d(wceVar, phw.g(l7lVar2, f5));
            wceVar.w(true);
            wceVar.w(true);
            obj = l7lVar2;
        } else {
            function1 = function0;
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hq3(cnjVar, str, str2, f2, function1, obj, i, (byte) 1);
        }
    }

    public static final void d(final w5x w5xVar, final rj7 rj7Var, final ii7 ii7Var, final w5x w5xVar2, final w5x w5xVar3, final w5x w5xVar4, final w5x w5xVar5, final w5x w5xVar6, final w5x w5xVar7, final w5x w5xVar8, final foq foqVar, final du20 du20Var, final lf7 lf7Var, final uad uadVar, final br7 br7Var, final w5x w5xVar9, final ejo ejoVar, final yho yhoVar, final Function1 function1, final w5x w5xVar10, final Function0 function0, final w5x w5xVar11, final boolean z, final w5x w5xVar12, final boolean z2, final boolean z3, final boolean z4, final vh7 vh7Var, final wf7 wf7Var, oh7 oh7Var, final Function0 function2, final Function0 function3, final Function0 function4, final boolean z5, e2v e2vVar, o6v o6vVar, Function0 function5, final Function1 function6, final xq1 xq1Var, final boolean z6, rk5 rk5Var, final int i) {
        oh7 oh7Var2;
        o6v o6vVar2;
        wce wceVar;
        lf7 lf7Var2;
        int i2;
        int i3;
        pk5 pk5Var;
        qj7 qj7Var;
        e2v e2vVar2 = e2vVar;
        Function0 function7 = function5;
        w5xVar.getClass();
        rj7Var.getClass();
        ii7Var.getClass();
        w5xVar2.getClass();
        w5xVar3.getClass();
        w5xVar4.getClass();
        w5xVar5.getClass();
        w5xVar6.getClass();
        w5xVar7.getClass();
        w5xVar8.getClass();
        foqVar.getClass();
        du20Var.getClass();
        lf7Var.getClass();
        uadVar.getClass();
        br7Var.getClass();
        w5xVar9.getClass();
        function1.getClass();
        w5xVar10.getClass();
        function0.getClass();
        w5xVar11.getClass();
        w5xVar12.getClass();
        vh7Var.getClass();
        wf7Var.getClass();
        oh7Var.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        e2vVar2.getClass();
        o6vVar.getClass();
        function7.getClass();
        function6.getClass();
        xq1Var.getClass();
        cr1 cr1Var = xq1Var.b;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1840784474);
        int i4 = i | (wceVar2.h(w5xVar) ? 4 : 2) | (wceVar2.h(rj7Var) ? 32 : 16) | (wceVar2.h(ii7Var) ? 256 : 128) | (wceVar2.h(w5xVar2) ? 2048 : 1024) | (wceVar2.h(w5xVar3) ? 16384 : 8192);
        boolean zH = wceVar2.h(w5xVar4);
        int i5 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i6 = i4 | (zH ? 131072 : 65536) | (wceVar2.h(w5xVar5) ? 1048576 : 524288) | (wceVar2.h(w5xVar6) ? 8388608 : 4194304) | (wceVar2.h(w5xVar7) ? 67108864 : 33554432) | (wceVar2.h(w5xVar8) ? 536870912 : 268435456);
        int i7 = 2101248 | (wceVar2.h(foqVar) ? 4 : 2) | (wceVar2.h(du20Var) ? 32 : 16) | (wceVar2.h(lf7Var) ? 256 : 128) | (wceVar2.j(uadVar) ? 2048 : 1024) | (wceVar2.h(br7Var) ? 16384 : 8192) | (wceVar2.h(w5xVar9) ? 131072 : 65536) | (wceVar2.j(ejoVar) ? 1048576 : 524288) | (wceVar2.h(yhoVar) ? 8388608 : 4194304) | (wceVar2.j(function1) ? 67108864 : 33554432) | (wceVar2.h(w5xVar10) ? 536870912 : 268435456);
        int i8 = (wceVar2.j(function0) ? 4 : 2) | (wceVar2.h(w5xVar11) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.h(w5xVar12) ? 2048 : 1024) | (wceVar2.i(z2) ? 16384 : 8192) | (wceVar2.i(z3) ? 131072 : 65536) | (wceVar2.i(z4) ? 1048576 : 524288) | (wceVar2.h(vh7Var) ? 8388608 : 4194304) | (wceVar2.h(wf7Var) ? 67108864 : 33554432) | (wceVar2.h(oh7Var) ? 536870912 : 268435456);
        int i9 = 294912 | (wceVar2.j(function2) ? 4 : 2) | (wceVar2.j(function3) ? 32 : 16) | (wceVar2.j(function4) ? 256 : 128) | (wceVar2.i(z5) ? 2048 : 1024) | (wceVar2.j(e2vVar2) ? 16384 : 8192);
        if (wceVar2.j(o6vVar)) {
            i5 = 131072;
        }
        int i10 = i9 | i5 | (wceVar2.j(function7) ? 1048576 : 524288) | (wceVar2.j(function6) ? 8388608 : 4194304) | (wceVar2.h(xq1Var) ? 67108864 : 33554432) | (wceVar2.i(z6) ? 536870912 : 268435456);
        if (wceVar2.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 306783379) == 306783378 && (i10 & 306783379) == 306783378) ? false : true)) {
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar);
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
            ks ksVarL = doj.L(f7w.Collapsed, wceVar2, 0);
            kf60.d(rj7Var, ii7Var, w5xVar2, w5xVar3, w5xVar4, foqVar, w5xVar12, du20Var, w5xVar5, w5xVar7, w5xVar8, w5xVar10, yhoVar, ejoVar.a.b.contains(qlo.FallFoliageOverlay), function1, function0, lf7Var, cr1Var.b(), cr1Var.c(), szr.K(2109801677, wceVar2, new y3e() { // from class: pf7
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    s6w s6wVar = (s6w) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    s6wVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var2).h(s6wVar) : ((wce) rk5Var2).j(s6wVar) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        j39 j39Var = (j39) wceVar3.n(lm5.h);
                        WeakHashMap weakHashMap = p530.x;
                        float fA = uq50.j(wsy.a(wceVar3).e, wceVar3).a();
                        uhl uhlVarN0 = al6.N0(Float.valueOf(s6wVar.e()), wceVar3);
                        uhl uhlVarN1 = al6.N0(Float.valueOf(s6wVar.c()), wceVar3);
                        Object objO0 = wceVar3.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO0 == pk5Var2) {
                            objO0 = pqw.b(new s03(j39Var, fA, uhlVarN0, uhlVarN1));
                            wceVar3.R0(objO0);
                        }
                        w5x w5xVar13 = (w5x) objO0;
                        Object objO1 = wceVar3.o0();
                        if (objO1 == pk5Var2) {
                            objO1 = pqw.b(new rd1(w5xVar8, (byte) 5));
                            wceVar3.R0(objO1);
                        }
                        w5x w5xVar14 = (w5x) objO1;
                        Object objO2 = wceVar3.o0();
                        if (objO2 == pk5Var2) {
                            objO2 = b.d(nci.b, vlf.t);
                            wceVar3.R0(objO2);
                        }
                        uhl uhlVar = (uhl) objO2;
                        lf7 lf7Var3 = lf7Var;
                        lf7Var3.V(s6wVar);
                        mok mokVarC2 = rj3.c(jy9.c, false);
                        int iHashCode2 = Long.hashCode(wceVar3.T);
                        q2q q2qVarP2 = wceVar3.p();
                        o7l o7lVarF2 = e78.F(wceVar3, l7l.b);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar2);
                        } else {
                            wceVar3.U0();
                        }
                        h7z.f(wceVar3, mokVarC2, ik5.g);
                        h7z.f(wceVar3, q2qVarP2, ik5.f);
                        h7z.b(wceVar3, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar3, ik5.k);
                        h7z.f(wceVar3, o7lVarF2, ik5.d);
                        boolean zBooleanValue = ((Boolean) w5xVar14.getValue()).booleanValue();
                        boolean z7 = !((Boolean) w5xVar14.getValue()).booleanValue() && (w5xVar4.getValue() instanceof bcv);
                        Object objO3 = wceVar3.o0();
                        if (objO3 == pk5Var2) {
                            objO3 = new rd1(w5xVar13, (byte) 6);
                            wceVar3.R0(objO3);
                        }
                        Function0 function8 = (Function0) objO3;
                        Object objO4 = wceVar3.o0();
                        if (objO4 == pk5Var2) {
                            objO4 = new vf(uhlVar, (byte) 16);
                            wceVar3.R0(objO4);
                        }
                        Function1 function9 = (Function1) objO4;
                        int i11 = uad.t;
                        wq60.f(uadVar, br7Var, z2, z3, z4, vh7Var, function8, function2, function3, function4, w5xVar, lf7Var3, w5xVar9, w5xVar11, z, uhlVar, zBooleanValue, function9, ejoVar, w5xVar6, w5xVar3, z7, function6, z6, xq1Var, wceVar3, 1572872);
                        wceVar3.w(true);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar2, ((i6 >> 3) & 65534) | ((i7 << 15) & 458752) | ((i8 << 9) & 3670016) | ((i7 << 18) & 29360128) | (234881024 & (i6 << 6)) | ((i6 << 3) & 1879048192), ((i6 >> 27) & 14) | 805306368 | ((i7 >> 24) & SyslogConstants.LOG_ALERT) | ((i7 >> 15) & 896) | ((i7 >> 12) & 57344) | ((i8 << 15) & 458752) | ((i7 << 12) & 3670016));
            boolean zF = Intrinsics.f(rj7Var.c, ij7.a);
            ipa ipaVarF = bpa.f(null, 3);
            w1b w1bVarG = bpa.g(null, 3);
            ka3 ka3Var = jy9.j;
            fk3 fk3Var = fk3.a;
            j740.g(zF, fk3Var.a(l7lVar, ka3Var), ipaVarF, w1bVarG, null, szr.K(-199711864, wceVar2, new pk(w5xVar7, rj7Var, lf7Var, (byte) 11)), wceVar2, 200064, 16);
            bti.G(w5xVar11, rj7Var.c, w5xVar7, lf7Var, fk3Var.a(l7lVar, ka3Var), wceVar2, ((i7 << 3) & 7168) | ((i8 >> 3) & 14) | ((i6 >> 18) & 896));
            int i11 = (i7 >> 3) & SyslogConstants.LOG_ALERT;
            e(wf7Var, lf7Var, wceVar2, ((i8 >> 24) & 14) | i11);
            if (br7Var.e) {
                wceVar2.F0(1130256122);
                i2 = 0;
                s2j.h(wceVar2, 0);
                wceVar2.w(false);
            } else {
                i2 = 0;
                wceVar2.F0(1130294562);
                wceVar2.w(false);
            }
            qj7 qj7Var2 = rj7Var.c;
            int i12 = (i7 & 896) == 256 ? 1 : i2;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (i12 != 0 || objO0 == pk5Var2) {
                i3 = i2;
                pk5Var = pk5Var2;
                qj7Var = qj7Var2;
                h87 h87Var = new h87(0, lf7Var, lf7.class, "onAddToRouteCtaClick", "onAddToRouteCtaClick()V", 0, (byte) 18);
                lf7Var2 = lf7Var;
                wceVar2.R0(h87Var);
                objO0 = h87Var;
            } else {
                i3 = i2;
                pk5Var = pk5Var2;
                lf7Var2 = lf7Var;
                qj7Var = qj7Var2;
            }
            zi3.b(qj7Var, (Function0) ((dfh) objO0), wceVar2, i3);
            oh7Var2 = oh7Var;
            b0f.c(oh7Var2, lf7Var2, wceVar2, ((i8 >> 27) & 14) | i11);
            gsv gsvVar = gsv.l;
            int i13 = i7 >> 18;
            byte b2 = 12;
            wceVar = wceVar2;
            q0k q0kVarV = cm60.v(xq1Var, yhoVar, function1, (uor) w5xVar10.getValue(), function0, wceVar, ((i10 >> 24) & 14) | (i13 & SyslogConstants.LOG_ALERT) | (i13 & 896) | ((i8 << 12) & 57344));
            zq1 zq1Var = xq1Var.c;
            boolean zJ = wceVar.j(zq1Var);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                h87 h87Var2 = new h87(0, zq1Var, zq1.class, "collapseAppliedOverlays", "collapseAppliedOverlays()V", 0, (byte) 19);
                wceVar.R0(h87Var2);
                objO1 = h87Var2;
            }
            gsvVar.w(q0kVarV, (Function0) ((dfh) objO1), ksVarL, null, null, null, 0.0f, wceVar, 12582912, SyslogConstants.LOG_CLOCK);
            e2vVar2 = e2vVar;
            o6vVar2 = o6vVar;
            function7 = function5;
            j740.g(z5, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(519857649, wceVar, new pk(e2vVar2, o6vVar2, function7, b2)), wceVar, ((i10 >> 9) & 14) | 200064, 18);
            wceVar.w(true);
        } else {
            oh7Var2 = oh7Var;
            o6vVar2 = o6vVar;
            wceVar = wceVar2;
            lf7Var2 = lf7Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final o6v o6vVar3 = o6vVar2;
            final e2v e2vVar3 = e2vVar2;
            final Function0 function8 = function7;
            final lf7 lf7Var3 = lf7Var2;
            final oh7 oh7Var3 = oh7Var2;
            f6sVarE.d = new Function2(rj7Var, ii7Var, w5xVar2, w5xVar3, w5xVar4, w5xVar5, w5xVar6, w5xVar7, w5xVar8, foqVar, du20Var, lf7Var3, uadVar, br7Var, w5xVar9, ejoVar, yhoVar, function1, w5xVar10, function0, w5xVar11, z, w5xVar12, z2, z3, z4, vh7Var, wf7Var, oh7Var3, function2, function3, function4, z5, e2vVar3, o6vVar3, function8, function6, xq1Var, z6, i) { // from class: qf7
                public final /* synthetic */ boolean A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ vh7 C;
                public final /* synthetic */ wf7 D;
                public final /* synthetic */ oh7 E;
                public final /* synthetic */ Function0 F;
                public final /* synthetic */ Function0 G;
                public final /* synthetic */ Function0 H;
                public final /* synthetic */ boolean I;
                public final /* synthetic */ e2v J;
                public final /* synthetic */ o6v K;
                public final /* synthetic */ Function0 L;
                public final /* synthetic */ Function1 M;
                public final /* synthetic */ xq1 N;
                public final /* synthetic */ boolean O;
                public final /* synthetic */ rj7 c;
                public final /* synthetic */ ii7 d;
                public final /* synthetic */ w5x e;
                public final /* synthetic */ w5x f;
                public final /* synthetic */ w5x g;
                public final /* synthetic */ w5x h;
                public final /* synthetic */ w5x i;
                public final /* synthetic */ w5x j;
                public final /* synthetic */ w5x k;
                public final /* synthetic */ foq l;
                public final /* synthetic */ du20 m;
                public final /* synthetic */ lf7 n;
                public final /* synthetic */ uad o;
                public final /* synthetic */ br7 p;
                public final /* synthetic */ w5x q;
                public final /* synthetic */ ejo r;
                public final /* synthetic */ yho s;
                public final /* synthetic */ Function1 t;
                public final /* synthetic */ w5x u;
                public final /* synthetic */ Function0 v;
                public final /* synthetic */ w5x w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ w5x y;
                public final /* synthetic */ boolean z;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    sm30.d(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void e(final wf7 wf7Var, final lf7 lf7Var, rk5 rk5Var, int i) {
        int i2;
        lf7 lf7Var2;
        wce wceVar;
        byte b2;
        final byte b3;
        byte b4;
        pk5 pk5Var;
        int i3;
        w2l w2lVar = w2l.g;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-257903742);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(wf7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(lf7Var) ? 32 : 16;
        }
        final byte b5 = 0;
        if (!wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            lf7Var2 = lf7Var;
            wceVar = wceVar2;
            b2 = 14;
            wceVar.w0();
        } else if (Intrinsics.f(wf7Var, vf7.a)) {
            wceVar2.F0(1262613798);
            wceVar2.w(false);
            lf7Var2 = lf7Var;
            wceVar = wceVar2;
            b2 = 14;
        } else {
            boolean zF = Intrinsics.f(wf7Var, uf7.a);
            pk5 pk5Var2 = qk5.a;
            if (zF) {
                wceVar2.F0(486400227);
                int i4 = i2 & SyslogConstants.LOG_ALERT;
                boolean z = i4 == 32;
                Object objO0 = wceVar2.o0();
                if (z || objO0 == pk5Var2) {
                    pk5Var = pk5Var2;
                    i3 = i4;
                    b2 = 14;
                    h87 h87Var = new h87(0, lf7Var, lf7.class, "onDialogPrimaryButtonClick", "onDialogPrimaryButtonClick()V", 0, (byte) 20);
                    wceVar2.R0(h87Var);
                    objO0 = h87Var;
                } else {
                    i3 = i4;
                    pk5Var = pk5Var2;
                    b2 = 14;
                }
                Function0 function0 = (Function0) ((dfh) objO0);
                boolean z2 = i3 == 32;
                Object objO1 = wceVar2.o0();
                if (z2 || objO1 == pk5Var) {
                    h87 h87Var2 = new h87(0, lf7Var, lf7.class, "onDialogSecondaryButtonClick", "onDialogSecondaryButtonClick()V", 0, (byte) 21);
                    wceVar2.R0(h87Var2);
                    objO1 = h87Var2;
                }
                Function0 function1 = (Function0) ((dfh) objO1);
                boolean z3 = i3 == 32;
                Object objO2 = wceVar2.o0();
                if (z3 || objO2 == pk5Var) {
                    objO2 = new h87(0, lf7Var, lf7.class, "onDialogDismissClick", "onDialogDismissClick()V", 0, (byte) 22);
                    lf7Var2 = lf7Var;
                    wceVar2.R0(objO2);
                } else {
                    lf7Var2 = lf7Var;
                }
                wceVar = wceVar2;
                w2lVar.L0(function0, function1, (Function0) ((dfh) objO2), wceVar, 3072);
                wceVar.w(false);
            } else {
                b2 = 14;
                if (wf7Var instanceof tf7) {
                    wceVar2.F0(486783604);
                    elv elvVar = elv.v;
                    int i5 = i2 & SyslogConstants.LOG_ALERT;
                    boolean z4 = ((i2 & 14) == 4) | (i5 == 32);
                    Object objO3 = wceVar2.o0();
                    if (z4 || objO3 == pk5Var2) {
                        objO3 = new Function0() { // from class: rf7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b5;
                                wf7 wf7Var2 = wf7Var;
                                lf7 lf7Var3 = lf7Var;
                                switch (b6) {
                                    case 0:
                                        tf7 tf7Var = (tf7) wf7Var2;
                                        lf7Var3.w5(tf7Var.a, tf7Var.b);
                                        break;
                                    default:
                                        lf7Var3.d3(((sf7) wf7Var2).a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO3);
                    }
                    Function0 function2 = (Function0) objO3;
                    boolean z5 = i5 == 32;
                    Object objO4 = wceVar2.o0();
                    if (z5 || objO4 == pk5Var2) {
                        h87 h87Var3 = new h87(0, lf7Var, lf7.class, "onDialogSecondaryButtonClick", "onDialogSecondaryButtonClick()V", 0, (byte) 23);
                        wceVar2.R0(h87Var3);
                        objO4 = h87Var3;
                    }
                    Function0 function3 = (Function0) ((dfh) objO4);
                    boolean z6 = i5 == 32;
                    Object objO5 = wceVar2.o0();
                    if (z6 || objO5 == pk5Var2) {
                        objO5 = new h87(0, lf7Var, lf7.class, "onDialogDismissClick", "onDialogDismissClick()V", 0, (byte) 24);
                        lf7Var2 = lf7Var;
                        wceVar2.R0(objO5);
                    } else {
                        lf7Var2 = lf7Var;
                    }
                    wceVar = wceVar2;
                    elvVar.y(function2, function3, (Function0) ((dfh) objO5), wceVar, 3072);
                    wceVar2.w(false);
                } else {
                    if (!(wf7Var instanceof sf7)) {
                        throw yjx.p(wceVar2, 1262613032, false);
                    }
                    wceVar2.F0(487329297);
                    int i6 = i2 & SyslogConstants.LOG_ALERT;
                    boolean z7 = ((i2 & 14) == 4) | (i6 == 32);
                    Object objO6 = wceVar2.o0();
                    if (z7 || objO6 == pk5Var2) {
                        b3 = 1;
                        objO6 = new Function0() { // from class: rf7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b6 = b3;
                                wf7 wf7Var2 = wf7Var;
                                lf7 lf7Var3 = lf7Var;
                                switch (b6) {
                                    case 0:
                                        tf7 tf7Var = (tf7) wf7Var2;
                                        lf7Var3.w5(tf7Var.a, tf7Var.b);
                                        break;
                                    default:
                                        lf7Var3.d3(((sf7) wf7Var2).a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar2.R0(objO6);
                    } else {
                        b3 = 1;
                    }
                    Function0 function4 = (Function0) objO6;
                    byte b6 = i6 == 32 ? b3 : (byte) 0;
                    Object objO7 = wceVar2.o0();
                    if (b6 != 0 || objO7 == pk5Var2) {
                        b4 = b3;
                        h87 h87Var4 = new h87(0, lf7Var, lf7.class, "onDialogSecondaryButtonClick", "onDialogSecondaryButtonClick()V", 0, (byte) 25);
                        wceVar2.R0(h87Var4);
                        objO7 = h87Var4;
                    } else {
                        b4 = b3;
                    }
                    Function0 function5 = (Function0) ((dfh) objO7);
                    if (i6 != 32) {
                        b4 = 0;
                    }
                    Object objO8 = wceVar2.o0();
                    if (b4 != 0 || objO8 == pk5Var2) {
                        objO8 = new h87(0, lf7Var, lf7.class, "onDialogDismissClick", "onDialogDismissClick()V", 0, (byte) 26);
                        lf7Var2 = lf7Var;
                        wceVar2.R0(objO8);
                    } else {
                        lf7Var2 = lf7Var;
                    }
                    wceVar = wceVar2;
                    w2lVar.K0(function4, function5, (Function0) ((dfh) objO8), wceVar, 3072);
                    wceVar.w(false);
                }
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(wf7Var, lf7Var2, i, b2);
        }
    }

    public static final void f(Double d2, n3l n3lVar, rk5 rk5Var, int i) {
        String str;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(60534378);
        int i2 = (wceVar.h(d2) ? 4 : 2) | i | (wceVar.h(n3lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String str2 = null;
            if (d2 != null) {
                str = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2.doubleValue())}, 1));
            } else {
                str = null;
            }
            if (n3lVar != null) {
                double d3 = n3lVar.a;
                str2 = String.format(Locale.getDefault(), "%.2fm / %.2fft", Arrays.copyOf(new Object[]{Double.valueOf(d3), Double.valueOf(n3l.h(d3))}, 2));
            }
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(l7l.b, py8.d.d(wceVar), pwt.b(12.0f));
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(o7lVarN, y29.C);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.I(new apy(u.j("POI popularity: ", str, "\nDistance away: ", str2)), null, null, l29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(d2, n3lVar, i, (byte) 7);
        }
    }

    public static final void g(float f2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2016406968);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.e(f2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            bpy bpyVar = new bpy(R.string.trail_details_button_text_download);
            mx8 mx8Var = mx8.a;
            efr efrVar = new efr(bpyVar, f2, dx8.r, c9g.b, new gfr(new bpy(R.string.trail_details_button_text_download), new bpy(R.string.downloading), new bpy(R.string.trail_details_button_text_downloaded)));
            l7l l7lVar = l7l.b;
            r2j.m(efrVar, function0, phw.e(l7lVar, 1.0f), wceVar, (i3 & SyslogConstants.LOG_ALERT) | 8);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4(f2, (Object) function0, o7lVar2, i, (byte) 0);
        }
    }

    public static final void h(cpy cpyVar, List list, rk5 rk5Var, int i) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1647501452);
        int i2 = i | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(list) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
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
            vlf vlfVar = vlf.u;
            viy viyVar = viy.Size150;
            mx8 mx8Var = zfx.a;
            vlfVar.J(cpyVar, null, null, o29.d, viyVar, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 998);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, y29.G));
            wv7.m(list, wceVar, (i2 >> 3) & 14);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(cpyVar, list, i);
        }
    }

    public static final void i(ttd ttdVar, e1i e1iVar, p8v p8vVar, osd osdVar, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        e1i e1iVar2;
        wce wceVar;
        p8vVar.getClass();
        osdVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-722152413);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(ttdVar) : wceVar2.j(ttdVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            e1iVar2 = e1iVar;
            i2 |= wceVar2.h(e1iVar2) ? 32 : 16;
        } else {
            e1iVar2 = e1iVar;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(p8vVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(osdVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            Unit unit = Unit.a;
            boolean z = (458752 & i2) == 131072;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new mc5(function0, null, b2);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            wceVar = wceVar2;
            hvo.m(ttdVar.a, p8vVar, function1, osdVar, ttdVar.b, ttdVar.c, o7lVar, e1iVar2, e250.I(wceVar2), null, null, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | ((i2 >> 6) & 896) | (i2 & 7168) | (3670016 & i2) | ((i2 << 18) & 29360128), 0, 1536);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) ttdVar, (Object) e1iVar, (Object) p8vVar, (Object) osdVar, (Object) function1, (Object) function0, (Object) o7lVar, i, (byte) 6);
        }
    }

    public static final void j(jqg jqgVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(869083437);
        int i2 = (wceVar.h(jqgVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            c8j.y(szr.K(-216708014, wceVar, new epg(jqgVar, o7lVar)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new epg(jqgVar, o7lVar, i);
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
    public static final void k(k4k k4kVar, rk5 rk5Var, int i) {
        final k4k k4kVar2;
        k4k k4kVar3 = k4kVar;
        k4kVar3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(382791608);
        int i2 = i | (wceVar.h(k4kVar3) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            float fC = ixr.c(((Number) k4kVar3.a.invoke()).floatValue(), 0.0f, 1.0f);
            int iB = gmk.b(100.0f * fC);
            String strD0 = uq50.d0(wceVar, R.string.map_overlay_card_opacity);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(strD0);
            viy viyVar = viy.Size100;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            vlfVar.J(apyVarF, null, null, l29Var, viyVar, 0, 0, null, null, null, wceVar, 24576, 998);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = Float.valueOf(fC);
                wceVar.R0(objO0);
            }
            float fFloatValue = ((Number) objO0).floatValue();
            elv elvVar = elv.r;
            or4 or4Var = new or4(0.0f, 1.0f);
            final byte b2 = 1;
            uvh uvhVar = new uvh(1.0f, true);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(uvhVar, y29.D, 0.0f, 2);
            boolean zH = wceVar.h(strD0);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new zac(strD0, (byte) 20);
                wceVar.R0(objO1);
            }
            o7l o7lVarC = yhv.c(o7lVarH0, false, (Function1) objO1);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                final byte b3 = 0;
                k4kVar2 = k4kVar;
                objO2 = new Function1() { // from class: oth
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b4 = b3;
                        k4k k4kVar4 = k4kVar2;
                        float fFloatValue2 = ((Float) obj).floatValue();
                        switch (b4) {
                            case 0:
                                k4kVar4.c.invoke(Float.valueOf(gmk.b(fFloatValue2 * 100.0f) / 100.0f));
                                break;
                            default:
                                k4kVar4.b.invoke(Float.valueOf(gmk.b(fFloatValue2 * 100.0f) / 100.0f));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO2);
            } else {
                k4kVar2 = k4kVar;
            }
            Function1 function1 = (Function1) objO2;
            boolean z2 = i3 == 4;
            Object objO3 = wceVar.o0();
            if (z2 || objO3 == pk5Var) {
                objO3 = new Function1() { // from class: oth
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        byte b4 = b2;
                        k4k k4kVar4 = k4kVar2;
                        float fFloatValue2 = ((Float) obj).floatValue();
                        switch (b4) {
                            case 0:
                                k4kVar4.c.invoke(Float.valueOf(gmk.b(fFloatValue2 * 100.0f) / 100.0f));
                                break;
                            default:
                                k4kVar4.b.invoke(Float.valueOf(gmk.b(fFloatValue2 * 100.0f) / 100.0f));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO3);
            }
            k4kVar3 = k4kVar2;
            elvVar.K(fFloatValue, or4Var, 0, function1, o7lVarC, (Function1) objO3, wceVar, 3462, 0);
            o7l o7lVarR = phw.r(l7lVar, ((j39) wceVar.n(lm5.h)).u0() * y29.I);
            mok mokVarC = rj3.c(jy9.h, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarR);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlfVar.I(new apy(iB + "%"), null, null, l29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(k4kVar3, i, (byte) 12);
        }
    }

    public static final LinkedHashMap l(int i) {
        return new LinkedHashMap((int) Math.ceil(i / 0.75f));
    }

    public static final LinkedHashSet m(int i) {
        return new LinkedHashSet((int) Math.ceil(i / 0.75f));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0026 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0027  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0015, code lost:
    
        return r2 - r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int n(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L8
            if (r5 == 0) goto L6
            return r0
        L6:
            int r4 = r4 - r3
            return r4
        L8:
            if (r5 != 0) goto Ld
            if (r3 > r2) goto L16
            goto L11
        Ld:
            int r1 = r4 - r3
            if (r1 <= r2) goto L16
        L11:
            if (r5 == 0) goto L14
            goto L21
        L14:
            int r2 = r2 - r3
            return r2
        L16:
            if (r5 == 0) goto L1b
            if (r3 > r2) goto L24
            goto L1f
        L1b:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L1f:
            if (r5 != 0) goto L22
        L21:
            return r2
        L22:
            int r2 = r2 - r3
            return r2
        L24:
            if (r5 != 0) goto L27
            return r0
        L27:
            int r4 = r4 - r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm30.n(int, int, int, boolean):int");
    }

    public static String o(String str, Throwable th) {
        String strX = x(th);
        if (TextUtils.isEmpty(strX)) {
            return str;
        }
        StringBuilder sbV = d6e.v(str, "\n  ");
        sbV.append(strX.replace("\n", "\n  "));
        sbV.append('\n');
        return sbV.toString();
    }

    public static final void p(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    yjx.v(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    lza.a(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else {
                    qfu.e();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void q(String str) {
        str.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    public static pgh r(fgh fghVar) {
        boolean z;
        p3 p3Var = fghVar instanceof p3 ? (p3) fghVar : null;
        if (p3Var != null) {
            z = p3Var.H();
        }
        if (z) {
            fghVar = eg4.G(fghVar, fghVar, false);
        }
        gjk gjkVar = gjk.o;
        z210 z210VarH0 = gjkVar.h0((p3) fghVar);
        int iD = gjkVar.D(z210VarH0);
        ArrayList arrayList = new ArrayList(iD);
        for (int i = 0; i < iD; i++) {
            arrayList.add((igh) gjkVar.J(z210VarH0, i));
        }
        if (arrayList.size() == fghVar.getArguments().size()) {
            return arrayList.isEmpty() ? pgh.c.a(z) : new pgh(sjk.l(CollectionsKt.U0(arrayList, fghVar.getArguments())), z);
        }
        throw new IllegalStateException(("Params vs args count mismatch (" + arrayList.size() + " != " + fghVar.getArguments().size() + ") for type '" + fghVar + CoreConstants.SINGLE_QUOTE_CHAR).toString());
    }

    public static void s(String str, String str2) {
        synchronized (g) {
            Log.d(str, o(str2, null));
        }
    }

    public static void t(String str, String str2) {
        synchronized (g) {
            Log.e(str, o(str2, null));
        }
    }

    public static void u(String str, String str2, Throwable th) {
        synchronized (g) {
            Log.e(str, o(str2, th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    public static gj3 v(String str) throws JSONException {
        str.getClass();
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.has(LinkHeader.Parameters.Type) || !jSONObject.has("coordinates")) {
            if (jSONObject.has("features")) {
                JSONArray jSONArray = jSONObject.getJSONArray("features");
                if (jSONArray.length() == 0) {
                    str = "";
                } else {
                    str = jSONArray.getJSONObject(0).getJSONObject("geometry").toString();
                    str.getClass();
                }
            } else {
                str = "";
            }
        }
        return new gj3(str);
    }

    public static void w(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i = configuration.colorMode & 3;
        int i2 = configuration2.colorMode & 3;
        if (i != i2) {
            configuration3.colorMode |= i2;
        }
        int i3 = configuration.colorMode & 12;
        int i4 = configuration2.colorMode & 12;
        if (i3 != i4) {
            configuration3.colorMode |= i4;
        }
    }

    public static String x(Throwable th) {
        boolean z;
        if (th == null) {
            return null;
        }
        synchronized (g) {
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    z = false;
                    break;
                }
                try {
                    if (cause instanceof UnknownHostException) {
                        z = true;
                        break;
                    }
                    cause = cause.getCause();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z) {
                return "UnknownHostException (no network)";
            }
            return Log.getStackTraceString(th).trim().replace(SyslogAppender.DEFAULT_STACKTRACE_PATTERN, "    ");
        }
    }

    public static void y(String str, String str2) {
        synchronized (g) {
            Log.i(str, o(str2, null));
        }
    }

    public static final void z(mgl mglVar, l8i l8iVar, mtk mtkVar) {
        l8iVar.getClass();
        mtkVar.e(l8iVar, new ixd(new kpi(mglVar, (byte) 0), (byte) 2));
    }
}
