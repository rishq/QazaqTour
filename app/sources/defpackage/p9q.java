package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.alltrails.R;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.KTypeProjection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p9q {
    public static final gh5 a = new gh5(false, -75669119, new if4(25));
    public static final gh5 b = new gh5(false, -318455437, new if4(26));
    public static final gh5 c = new gh5(false, 1978281459, new qh5(25));
    public static final gh5 d = new gh5(false, -575264034, new gi5(9));
    public static final gh5 e = new gh5(false, -77721397, new ji5((byte) 15));
    public static final String[] f = {"base", "basefont", "bgsound", "command", "link"};
    public static final String[] g = {"noframes", "style"};
    public static final String[] h = {"body", "br", "html"};
    public static final String[] i = {"body", "br", "html"};
    public static final String[] j = {"body", "br", "head", "html"};
    public static final String[] k = {"basefont", "bgsound", "link", "meta", "noframes", "style"};
    public static final String[] l = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", LinkHeader.Parameters.Title};
    public static final String[] m = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
    public static final String[] n = {"h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6"};
    public static final String[] o = {"address", "div", "p"};
    public static final String[] p = {"dd", "dt"};
    public static final String[] q = {"applet", "marquee", "object"};
    public static final String[] r = {"param", "source", "track"};
    public static final String[] s = {"action", "name", "prompt"};
    public static final String[] t = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] u = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
    public static final String[] v = {"a", "b", "big", "code", "em", ContentType.Font.TYPE, IntegerTokenConverter.CONVERTER_KEY, "nobr", "s", "small", "strike", "strong", "tt", "u"};
    public static final String[] w = {"table", "tbody", "tfoot", "thead", "tr"};
    public static final String[] x = {"tbody", "tfoot", "thead"};
    public static final String[] y = {"td", "th", "tr"};
    public static final String[] z = {"script", "style", "template"};
    public static final String[] A = {"td", "th"};
    public static final String[] B = {"body", "caption", "col", "colgroup", "html"};
    public static final String[] C = {"table", "tbody", "tfoot", "thead", "tr"};
    public static final String[] D = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] E = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] F = {"table", "tbody", "tfoot", "thead", "tr"};
    public static final String[] G = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
    public static final String[] H = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
    public static final String[] I = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
    public static final String[] J = {"body", "caption", "col", "colgroup", "html", "td", "th"};
    public static final String[] K = {"input", "keygen", "textarea"};
    public static final String[] L = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] M = {"tbody", "tfoot", "thead"};
    public static final String[] N = {"head", "noscript"};
    public static final String[] O = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
    public static final String[] P = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", LinkHeader.Parameters.Title};
    public static final String[] Q = {"caption", "colgroup", "tbody", "tfoot", "thead"};
    public static final Object R = new Object();
    public static char[] S = new char[24];
    public static final i650 T = new i650(HttpConstants.CR);

    public static q230 A(w86 w86Var, int i2, ArrayList arrayList, q230 q230Var) {
        int i3;
        int i4 = i2 == 0 ? w86Var.s0 : w86Var.t0;
        if (i4 != -1 && (q230Var == null || i4 != q230Var.b)) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                q230 q230Var2 = (q230) arrayList.get(i5);
                if (q230Var2.b == i4) {
                    if (q230Var != null) {
                        q230Var.d(i2, q230Var2);
                        arrayList.remove(q230Var);
                    }
                    q230Var = q230Var2;
                    break;
                }
            }
        } else if (i4 != -1) {
            return q230Var;
        }
        if (q230Var == null) {
            if (w86Var instanceof knf) {
                knf knfVar = (knf) w86Var;
                int i6 = 0;
                while (true) {
                    if (i6 >= knfVar.v0) {
                        i3 = -1;
                        break;
                    }
                    w86 w86Var2 = knfVar.u0[i6];
                    if ((i2 == 0 && (i3 = w86Var2.s0) != -1) || (i2 == 1 && (i3 = w86Var2.t0) != -1)) {
                        break;
                    }
                    i6++;
                }
                if (i3 != -1) {
                    for (int i7 = 0; i7 < arrayList.size(); i7++) {
                        q230 q230Var3 = (q230) arrayList.get(i7);
                        if (q230Var3.b == i3) {
                            q230Var = q230Var3;
                            break;
                        }
                    }
                }
            }
            if (q230Var == null) {
                q230Var = new q230();
                q230Var.a = new ArrayList();
                q230Var.d = null;
                q230Var.e = -1;
                int i8 = q230.f;
                q230.f = i8 + 1;
                q230Var.b = i8;
                q230Var.c = i2;
            }
            arrayList.add(q230Var);
        }
        if (q230Var.a(w86Var)) {
            if (w86Var instanceof ldf) {
                ldf ldfVar = (ldf) w86Var;
                ldfVar.x0.c(ldfVar.y0 == 0 ? 1 : 0, q230Var, arrayList);
            }
            int i9 = q230Var.b;
            if (i2 == 0) {
                w86Var.s0 = i9;
                w86Var.J.c(i2, q230Var, arrayList);
                w86Var.L.c(i2, q230Var, arrayList);
            } else {
                w86Var.t0 = i9;
                w86Var.K.c(i2, q230Var, arrayList);
                w86Var.N.c(i2, q230Var, arrayList);
                w86Var.M.c(i2, q230Var, arrayList);
            }
            w86Var.Q.c(i2, q230Var, arrayList);
        }
        return q230Var;
    }

    public static void B(long j2, StringBuilder sb) {
        synchronized (R) {
            sb.append(S, 0, C(j2));
        }
    }

    public static int C(long j2) {
        char c2;
        int i2;
        int i3;
        int i4;
        char[] cArr = S;
        if (cArr.length < 0) {
            cArr = new char[0];
            S = cArr;
        }
        char[] cArr2 = cArr;
        if (j2 == 0) {
            cArr2[0] = '0';
            return 1;
        }
        if (j2 > 0) {
            c2 = '+';
        } else {
            j2 = -j2;
            c2 = CoreConstants.DASH_CHAR;
        }
        int i5 = (int) (j2 % 1000);
        int iFloor = (int) Math.floor(j2 / 1000);
        if (iFloor > 86400) {
            i2 = iFloor / 86400;
            iFloor -= 86400 * i2;
        } else {
            i2 = 0;
        }
        if (iFloor > 3600) {
            i3 = iFloor / 3600;
            iFloor -= i3 * 3600;
        } else {
            i3 = 0;
        }
        if (iFloor > 60) {
            int i6 = iFloor / 60;
            iFloor -= i6 * 60;
            i4 = i6;
        } else {
            i4 = 0;
        }
        cArr2[0] = c2;
        int I2 = I(cArr2, i2, GMTDateParser.DAY_OF_MONTH, 1, false, 0);
        int I3 = I(cArr2, i3, GMTDateParser.HOURS, I2, I2 != 1, 0);
        int I4 = I(cArr2, i4, GMTDateParser.MINUTES, I3, I3 != 1, 0);
        int I5 = I(cArr2, i5, GMTDateParser.MINUTES, I(cArr2, iFloor, GMTDateParser.SECONDS, I4, I4 != 1, 0), true, 0);
        cArr2[I5] = GMTDateParser.SECONDS;
        return I5 + 1;
    }

    public static final ArrayList D(Intent intent) {
        ArrayList arrayList = new ArrayList();
        Uri data = intent.getData();
        if (data != null) {
            arrayList.add(data);
        }
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            int itemCount = clipData.getItemCount();
            for (int i2 = 0; i2 < itemCount; i2++) {
                Uri uri = clipData.getItemAt(i2).getUri();
                uri.getClass();
                arrayList.add(uri);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((Uri) obj).toString())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static i0b E(lba lbaVar, Integer num, qyn qynVar, Throwable th) {
        Long lP0;
        lbaVar.getClass();
        if (num == null) {
            if (th == null) {
                th = new IllegalStateException("Unknown execution error");
            }
            return new c0b(th, true);
        }
        if (num.intValue() == 200) {
            return g0b.c;
        }
        if (num.intValue() == 429) {
            String str = (String) ((Map) qynVar.invoke()).get("Retry-After");
            return new h0b(lbaVar, (str == null || (lP0 = StringsKt.p0(10, str)) == null) ? null : Long.valueOf(lP0.longValue() * 1000));
        }
        IntRange intRange = i0b.b;
        int i2 = intRange.b;
        int i3 = intRange.c;
        int iIntValue = num.intValue();
        return (i2 > iIntValue || iIntValue > i3) ? new f0b(num.intValue()) : new b0b(num.intValue());
    }

    public static final String F(long j2, rk5 rk5Var) {
        Context context = (Context) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.b);
        ri1.a.getClass();
        return new oeg(ri1.a(context), d6e.j(j2, "v3/profile_photos/", "/image"), heg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
    }

    public static final void G(Fragment fragment, int i2, int i3, Intent intent, Function1 function1) {
        if (i2 == 36 && i3 == -1) {
            function1.invoke(intent != null ? D(intent) : y9a.b);
        }
    }

    public static final void H(Fragment fragment, boolean z2) {
        fragment.getClass();
        Intent intent = new Intent("android.intent.action.PICK");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z2);
        intent.setType("image/*");
        fragment.startActivityForResult(intent, 36);
    }

    public static int I(char[] cArr, int i2, char c2, int i3, boolean z2, int i4) {
        int i5;
        if (!z2 && i2 <= 0) {
            return i3;
        }
        if ((!z2 || i4 < 3) && i2 <= 99) {
            i5 = i3;
        } else {
            int i6 = i2 / 100;
            cArr[i3] = (char) (i6 + 48);
            i5 = i3 + 1;
            i2 -= i6 * 100;
        }
        if ((z2 && i4 >= 2) || i2 > 9 || i3 != i5) {
            int i7 = i2 / 10;
            cArr[i5] = (char) (i7 + 48);
            i5++;
            i2 -= i7 * 10;
        }
        cArr[i5] = (char) (i2 + 48);
        cArr[i5 + 1] = c2;
        return i5 + 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object J(k98 k98Var, d0r d0rVar, Object obj, Function1 function1, yk6 yk6Var) {
        ud8 ud8Var;
        if (yk6Var instanceof ud8) {
            ud8Var = (ud8) yk6Var;
            int i2 = ud8Var.l;
            if ((i2 & Level.ALL_INT) != 0) {
                ud8Var.l = i2 - Level.ALL_INT;
            } else {
                ud8Var = new ud8(yk6Var);
            }
        } else {
            ud8Var = new ud8(yk6Var);
        }
        Object objM = ud8Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = ud8Var.l;
        Object objC = null;
        try {
            if (i3 == 0) {
                hzg.W(objM);
                ycd data = k98Var.getData();
                ud8Var.h = d0rVar;
                ud8Var.i = obj;
                ud8Var.j = function1;
                ud8Var.l = 1;
                objM = cn3.M(data, ud8Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = ud8Var.j;
                obj = ud8Var.i;
                d0rVar = ud8Var.h;
                hzg.W(objM);
            }
            objC = ((ghl) objM).c(d0rVar);
        } catch (Exception e2) {
            function1.invoke(e2);
        }
        return objC == null ? obj : objC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object L(k98 k98Var, d0r d0rVar, Object obj, Function1 function1, Continuation continuation) {
        wd8 wd8Var;
        if (continuation instanceof wd8) {
            wd8Var = (wd8) continuation;
            int i2 = wd8Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                wd8Var.j = i2 - Level.ALL_INT;
            } else {
                wd8Var = new wd8(continuation);
            }
        } else {
            wd8Var = new wd8(continuation);
        }
        Object obj2 = wd8Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = wd8Var.j;
        Continuation continuation2 = null;
        try {
            if (i3 == 0) {
                hzg.W(obj2);
                qs qsVar = new qs((Object) d0rVar, obj, continuation2, (byte) 16);
                wd8Var.h = function1;
                wd8Var.j = 1;
                if (jq6.x(k98Var, qsVar, wd8Var) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i3 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = wd8Var.h;
                hzg.W(obj2);
            }
        } catch (IOException e2) {
            function1.invoke(e2);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:192:0x034f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0387  */
    public static boolean N(x86 x86Var, e83 e83Var) {
        q230 q230Var;
        q230 q230Var2;
        int iC;
        int iC2;
        q230 q230Var3;
        q230 q230Var4;
        boolean z2;
        ArrayList arrayList = x86Var.u0;
        xci xciVar = x86Var.A0;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i3 >= size) {
                int i5 = 0;
                ArrayList arrayList2 = null;
                ArrayList<knf> arrayList3 = null;
                ArrayList arrayList4 = null;
                ArrayList<knf> arrayList5 = null;
                ArrayList arrayList6 = null;
                ArrayList arrayList7 = null;
                while (i5 < size) {
                    w86 w86Var = (w86) arrayList.get(i5);
                    v86[] v86VarArr = x86Var.U;
                    int i6 = i2;
                    v86 v86Var = v86VarArr[i6];
                    v86 v86Var2 = v86VarArr[i4];
                    v86[] v86VarArr2 = w86Var.U;
                    int i7 = i4;
                    if (!U(v86Var, v86Var2, v86VarArr2[i6], v86VarArr2[i7])) {
                        x86.c0(w86Var, e83Var, x86Var.P0);
                    }
                    boolean z3 = w86Var instanceof ldf;
                    if (z3) {
                        ldf ldfVar = (ldf) w86Var;
                        if (ldfVar.y0 == 0) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(ldfVar);
                        }
                        z2 = z3;
                        if (ldfVar.y0 == i7) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(ldfVar);
                        }
                    } else {
                        z2 = z3;
                    }
                    if (w86Var instanceof knf) {
                        if (w86Var instanceof o13) {
                            o13 o13Var = (o13) w86Var;
                            if (o13Var.Z() == 0) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(o13Var);
                            }
                            if (o13Var.Z() == 1) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(o13Var);
                            }
                        } else {
                            knf knfVar = (knf) w86Var;
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(knfVar);
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            arrayList5.add(knfVar);
                        }
                    }
                    if (w86Var.J.f == null && w86Var.L.f == null && !z2 && !(w86Var instanceof o13)) {
                        if (arrayList6 == null) {
                            arrayList6 = new ArrayList();
                        }
                        arrayList6.add(w86Var);
                    }
                    if (w86Var.K.f == null && w86Var.M.f == null && w86Var.N.f == null && !z2 && !(w86Var instanceof o13)) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                        }
                        arrayList7.add(w86Var);
                    }
                    i5++;
                    i2 = i6;
                    i4 = 1;
                }
                int i8 = i2;
                ArrayList<q230> arrayList8 = new ArrayList();
                if (arrayList2 != null) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        A((ldf) it.next(), i8, arrayList8, null);
                    }
                }
                int i9 = i8;
                q230 q230Var5 = null;
                if (arrayList3 != null) {
                    for (knf knfVar2 : arrayList3) {
                        q230 q230VarA = A(knfVar2, i9, arrayList8, q230Var5);
                        knfVar2.X(i9, q230VarA, arrayList8);
                        q230VarA.b(arrayList8);
                        q230Var5 = null;
                        i9 = 0;
                    }
                }
                HashSet hashSet = x86Var.k(i76.LEFT).a;
                if (hashSet != null) {
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        A(((j76) it2.next()).d, 0, arrayList8, null);
                    }
                }
                HashSet hashSet2 = x86Var.k(i76.RIGHT).a;
                if (hashSet2 != null) {
                    Iterator it3 = hashSet2.iterator();
                    while (it3.hasNext()) {
                        A(((j76) it3.next()).d, 0, arrayList8, null);
                    }
                }
                HashSet hashSet3 = x86Var.k(i76.CENTER).a;
                if (hashSet3 != null) {
                    Iterator it4 = hashSet3.iterator();
                    while (it4.hasNext()) {
                        A(((j76) it4.next()).d, 0, arrayList8, null);
                    }
                }
                q230 q230Var6 = null;
                if (arrayList6 != null) {
                    Iterator it5 = arrayList6.iterator();
                    while (it5.hasNext()) {
                        A((w86) it5.next(), 0, arrayList8, null);
                    }
                }
                if (arrayList4 != null) {
                    Iterator it6 = arrayList4.iterator();
                    while (it6.hasNext()) {
                        A((ldf) it6.next(), 1, arrayList8, null);
                    }
                }
                int i10 = 1;
                if (arrayList5 != null) {
                    for (knf knfVar3 : arrayList5) {
                        q230 q230VarA2 = A(knfVar3, i10, arrayList8, q230Var6);
                        knfVar3.X(i10, q230VarA2, arrayList8);
                        q230VarA2.b(arrayList8);
                        q230Var6 = null;
                        i10 = 1;
                    }
                }
                HashSet hashSet4 = x86Var.k(i76.TOP).a;
                if (hashSet4 != null) {
                    Iterator it7 = hashSet4.iterator();
                    while (it7.hasNext()) {
                        A(((j76) it7.next()).d, 1, arrayList8, null);
                    }
                }
                HashSet hashSet5 = x86Var.k(i76.BASELINE).a;
                if (hashSet5 != null) {
                    Iterator it8 = hashSet5.iterator();
                    while (it8.hasNext()) {
                        A(((j76) it8.next()).d, 1, arrayList8, null);
                    }
                }
                HashSet hashSet6 = x86Var.k(i76.BOTTOM).a;
                if (hashSet6 != null) {
                    Iterator it9 = hashSet6.iterator();
                    while (it9.hasNext()) {
                        A(((j76) it9.next()).d, 1, arrayList8, null);
                    }
                }
                HashSet hashSet7 = x86Var.k(i76.CENTER).a;
                if (hashSet7 != null) {
                    Iterator it10 = hashSet7.iterator();
                    while (it10.hasNext()) {
                        A(((j76) it10.next()).d, 1, arrayList8, null);
                    }
                }
                if (arrayList7 != null) {
                    Iterator it11 = arrayList7.iterator();
                    while (it11.hasNext()) {
                        A((w86) it11.next(), 1, arrayList8, null);
                    }
                }
                for (int i11 = 0; i11 < size; i11++) {
                    w86 w86Var2 = (w86) arrayList.get(i11);
                    v86[] v86VarArr3 = w86Var2.U;
                    v86 v86Var3 = v86VarArr3[0];
                    v86 v86Var4 = v86.MATCH_CONSTRAINT;
                    if (v86Var3 == v86Var4 && v86VarArr3[1] == v86Var4) {
                        int i12 = w86Var2.s0;
                        int size2 = arrayList8.size();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= size2) {
                                q230Var3 = null;
                                break;
                            }
                            q230Var3 = (q230) arrayList8.get(i13);
                            if (i12 == q230Var3.b) {
                                break;
                            }
                            i13++;
                        }
                        int i14 = w86Var2.t0;
                        int size3 = arrayList8.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size3) {
                                q230Var4 = null;
                                break;
                            }
                            q230Var4 = (q230) arrayList8.get(i15);
                            if (i14 == q230Var4.b) {
                                break;
                            }
                            i15++;
                        }
                        if (q230Var3 != null && q230Var4 != null) {
                            q230Var3.d(0, q230Var4);
                            q230Var4.c = 2;
                            arrayList8.remove(q230Var3);
                        }
                    }
                }
                if (arrayList8.size() > 1) {
                    if (x86Var.U[0] == v86.WRAP_CONTENT) {
                        q230Var = null;
                        int i16 = 0;
                        for (q230 q230Var7 : arrayList8) {
                            if (q230Var7.c != 1 && (iC2 = q230Var7.c(xciVar, 0)) > i16) {
                                q230Var = q230Var7;
                                i16 = iC2;
                            }
                        }
                        if (q230Var != null) {
                            x86Var.P(v86.FIXED);
                            x86Var.T(i16);
                        } else {
                            q230Var = null;
                        }
                    } else {
                        q230Var = null;
                    }
                    if (x86Var.U[1] == v86.WRAP_CONTENT) {
                        q230 q230Var8 = null;
                        int i17 = 0;
                        for (q230 q230Var9 : arrayList8) {
                            if (q230Var9.c != 0 && (iC = q230Var9.c(xciVar, 1)) > i17) {
                                q230Var8 = q230Var9;
                                i17 = iC;
                            }
                        }
                        if (q230Var8 != null) {
                            x86Var.R(v86.FIXED);
                            x86Var.O(i17);
                            q230Var2 = q230Var8;
                        } else {
                            q230Var2 = null;
                        }
                    } else {
                        q230Var2 = null;
                    }
                    if (q230Var != null || q230Var2 != null) {
                        return true;
                    }
                }
                return false;
            }
            w86 w86Var3 = (w86) arrayList.get(i3);
            v86[] v86VarArr4 = x86Var.U;
            v86 v86Var5 = v86VarArr4[0];
            v86 v86Var6 = v86VarArr4[1];
            v86[] v86VarArr5 = w86Var3.U;
            if (!U(v86Var5, v86Var6, v86VarArr5[0], v86VarArr5[1]) || (w86Var3 instanceof zcd)) {
                return false;
            }
            i3++;
        }
    }

    public static final jb O(za zaVar, vok vokVar, pdg pdgVar) {
        vokVar.getClass();
        pdgVar.getClass();
        int i2 = ab.a[zaVar.a.ordinal()];
        if (i2 == 1) {
            return ib.a;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return fb.a;
            }
            k530.a();
            return null;
        }
        tfg tfgVar = zaVar.g;
        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
        Iterator it = tfgVar.b.iterator();
        while (it.hasNext()) {
            arrayList.add(mwr.P((n720) it.next(), vokVar, pdgVar));
        }
        return new eb(isg.c0(arrayList));
    }

    public static void P(p14 p14Var, ArrayList arrayList) {
        if (p14Var instanceof q14) {
            Iterator it = ((q14) p14Var).a.iterator();
            while (it.hasNext()) {
                P((p14) it.next(), arrayList);
            }
        } else if (p14Var instanceof x74) {
            arrayList.add(((x74) p14Var).a);
        } else {
            arrayList.add(new dz3(p14Var));
        }
    }

    public static a36 Q(d26 d26Var, Context context, boolean z2, boolean z3, boolean z4, int i2) {
        boolean z5 = false;
        boolean z6 = (i2 & 4) != 0 ? false : z3;
        boolean z7 = (i2 & 8) != 0 ? false : z4;
        d26Var.getClass();
        context.getClass();
        gn3 gn3Var = new gn3(context, z5);
        if (z2 && d26Var.getConnection().getConnectionStatuses().contains(u26.Dismissed)) {
            return null;
        }
        x0 x0VarY = k4q.Y(d26Var.getConnection(), context, z6, z7);
        sdi dismissLink = z2 ? d26Var.getConnection().getDismissLink() : null;
        String strO = d6e.o(d26Var.getConnection().getUser().getFirstName(), ServerSentEventKt.SPACE, d26Var.getConnection().getUser().getLastName());
        boolean zIsPro = d26Var.getConnection().getUser().isPro();
        String suggestionContextText = kpx.toSuggestionContextText(d26Var.getConnection(), gn3Var);
        jpx suggestionContext = d26Var.getConnection().getSuggestionContext();
        ri1.a.getClass();
        return new a36(strO, zIsPro, suggestionContextText, suggestionContext, new oeg(ri1.a(context), d6e.j(d26Var.getConnection().getUser().getRemoteId(), "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p, d26Var.getConnection().getUser().getRemoteId(), x0VarY, d26Var.getConnection().getActionLink(), d26Var.isLoading(), dismissLink);
    }

    public static final Integer R(n6p n6pVar, Context context) {
        n6pVar.getClass();
        context.getClass();
        int identifier = context.getResources().getIdentifier(d6e.o(n6pVar.a, "_", n6pVar.b.getPostFix()), "drawable", context.getPackageName());
        if (identifier == 0) {
            return null;
        }
        return Integer.valueOf(identifier);
    }

    public static final ArrayList S(List list) {
        list.getClass();
        List<k0x> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (k0x k0xVar : list2) {
            arrayList.add(new d1x(k0xVar.a, k0xVar.b, k0xVar.c));
        }
        return arrayList;
    }

    public static final toy T(qf1 qf1Var, yiy yiyVar, rk5 rk5Var, int i2) {
        String strB;
        qf1Var.getClass();
        yiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-463168868);
        nvw nvwVarT = vlf.T(yiyVar, wceVar);
        gf1 label = qf1Var.getLabel();
        if (label == null) {
            tf1 tf1Var = new tf1();
            tf1Var.h(nvwVarT);
            tf1Var.e(CollectionsKt.b0(qf1Var.getArguments(), ServerSentEventKt.SPACE, null, null, null, 62));
            toy toyVar = new toy(tf1Var.i());
            wceVar.w(false);
            return toyVar;
        }
        if (label instanceof ef1) {
            wceVar.F0(1571329906);
            int i3 = ((ef1) label).a;
            String[] strArr = (String[]) qf1Var.getArguments().toArray(new String[0]);
            strB = uq50.c0(i3, Arrays.copyOf(strArr, strArr.length), wceVar);
            wceVar.w(false);
        } else {
            if (!(label instanceof ff1)) {
                throw yjx.p(wceVar, 1571328093, false);
            }
            wceVar.F0(1571333047);
            wceVar.w(false);
            strB = d6e.B(CollectionsKt.b0(qf1Var.getArguments(), ServerSentEventKt.SPACE, null, null, null, 62), ServerSentEventKt.SPACE, ((ff1) label).a);
        }
        List listB0 = CollectionsKt.B0(qf1Var.getArguments(), new gp6(HttpConstants.CR));
        cps cpsVar = Regex.c;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            z0 z0Var = new z0(1, cpsVar, cps.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 9);
            wceVar.R0(z0Var);
            objO0 = z0Var;
        }
        String strB0 = CollectionsKt.b0(listB0, "|", null, null, (Function1) ((dfh) objO0), 30);
        if (strB0.length() <= 0) {
            strB0 = null;
        }
        StringBuilder sb = new StringBuilder(16);
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        sb.append(strB);
        if (strB0 != null) {
            bie bieVar = new bie(Regex.c(new Regex(d6e.B("(", strB0, ")")), strB));
            while (bieVar.hasNext()) {
                MatchResult matchResult = (MatchResult) bieVar.next();
                arrayList.add(new sf1(nvwVarT, matchResult.c().b, matchResult.c().c + 1, 8));
            }
        }
        String string = sb.toString();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList2.add(((sf1) arrayList.get(i4)).a(sb.length()));
        }
        toy toyVar2 = new toy(new vf1(string, arrayList2));
        wceVar.w(false);
        return toyVar2;
    }

    public static boolean U(v86 v86Var, v86 v86Var2, v86 v86Var3, v86 v86Var4) {
        v86 v86Var5;
        v86 v86Var6;
        v86 v86Var7 = v86.FIXED;
        return (v86Var3 == v86Var7 || v86Var3 == (v86Var6 = v86.WRAP_CONTENT) || (v86Var3 == v86.MATCH_PARENT && v86Var != v86Var6)) || (v86Var4 == v86Var7 || v86Var4 == (v86Var5 = v86.WRAP_CONTENT) || (v86Var4 == v86.MATCH_PARENT && v86Var2 != v86Var5));
    }

    public static final void a(Function0 function0, xsk xskVar, dk2 dk2Var, int i2, Function1 function1, Function0 function2, Function1 function3, rk5 rk5Var, int i3) {
        int i4;
        Function1 function4;
        Function0 function5;
        wce wceVar;
        function0.getClass();
        xskVar.getClass();
        dk2Var.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(58753774);
        if ((i3 & 6) == 0) {
            i4 = (wceVar2.j(function0) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? wceVar2.h(xskVar) : wceVar2.j(xskVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar2.h(dk2Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar2.f(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            function4 = function1;
            i4 |= wceVar2.j(function4) ? 16384 : 8192;
        } else {
            function4 = function1;
        }
        if ((196608 & i3) == 0) {
            function5 = function2;
            i4 |= wceVar2.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function5 = function2;
        }
        if ((1572864 & i3) == 0) {
            i4 |= wceVar2.j(function3) ? 1048576 : 524288;
        }
        byte b2 = 0;
        if (wceVar2.t0(i4 & 1, (599187 & i4) != 599186)) {
            zvz zvzVar = dk2Var.j;
            boolean z2 = zvzVar instanceof yj2;
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar2.F0(-2012490506);
                mm2 mm2Var = ((yj2) zvzVar).j;
                boolean zJ = ((i4 & 3670016) == 1048576) | wceVar2.j(mm2Var);
                Object objO0 = wceVar2.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new pb(function3, mm2Var, (byte) 14);
                    wceVar2.R0(objO0);
                }
                mbj.Q(mm2Var, (Function0) objO0, function3, wceVar2, (i4 >> 12) & 896);
                wceVar2.w(false);
            } else if (zvzVar instanceof xj2) {
                wceVar2.F0(-2012163518);
                g((xj2) zvzVar, function3, wceVar2, (i4 >> 15) & SyslogConstants.LOG_ALERT);
                wceVar2.w(false);
            } else {
                if (!Intrinsics.f(zvzVar, wj2.j) && zvzVar != null) {
                    throw yjx.p(wceVar2, 627815078, false);
                }
                wceVar2.F0(-2012008983);
                wceVar2.w(false);
            }
            int I2 = yg8.I(wceVar2, i2);
            zfx.b.getClass();
            float f2 = y29.G;
            float f3 = y29.L;
            o7l o7lVarJ0 = ut3.J0(l7l.b, f3, 0.0f, f3, f2, 2);
            dol dolVar = (dol) function0.invoke();
            boolean zF = wceVar2.f(I2);
            Object objO1 = wceVar2.o0();
            if (zF || objO1 == pk5Var) {
                objO1 = new ng2(I2, b2);
                wceVar2.R0(objO1);
            }
            Function1 function6 = (Function1) objO1;
            boolean zF2 = wceVar2.f(I2);
            Object objO2 = wceVar2.o0();
            if (zF2 || objO2 == pk5Var) {
                objO2 = new ng2(I2, (byte) 1);
                wceVar2.R0(objO2);
            }
            Function1 function7 = (Function1) objO2;
            boolean zF3 = wceVar2.f(I2);
            Object objO3 = wceVar2.o0();
            if (zF3 || objO3 == pk5Var) {
                objO3 = new ng2(I2, (byte) 2);
                wceVar2.R0(objO3);
            }
            Function1 function8 = (Function1) objO3;
            boolean zF4 = wceVar2.f(I2);
            Object objO4 = wceVar2.o0();
            if (zF4 || objO4 == pk5Var) {
                objO4 = new ng2(I2, (byte) 3);
                wceVar2.R0(objO4);
            }
            Function1 function9 = (Function1) objO4;
            boolean zH = ((57344 & i4) == 16384) | ((i4 & SyslogConstants.LOG_ALERT) == 32 || ((i4 & 64) != 0 && wceVar2.j(xskVar))) | wceVar2.h(o7lVarJ0) | ((i4 & 3670016) == 1048576) | ((i4 & 896) == 256) | ((i4 & 458752) == 131072);
            Object objO5 = wceVar2.o0();
            if (zH || objO5 == pk5Var) {
                nw1 nw1Var = new nw1(xskVar, function4, o7lVarJ0, function3, dk2Var, function5);
                wceVar2.R0(nw1Var);
                objO5 = nw1Var;
            }
            wceVar = wceVar2;
            p45.i(dolVar, "auth_initial_screen", null, null, function6, function7, function8, function9, (Function1) objO5, wceVar, 0, 540);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ew1(function0, xskVar, dk2Var, i2, function1, function2, function3, i3);
        }
    }

    public static final void b(ex4 ex4Var, float f2, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1;
        Object next;
        ex4Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1268284953);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(ex4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.e(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            String strF = F(ex4Var.d, wceVar);
            String str = String.format(uq50.d0(wceVar, R.string.user_full_name), Arrays.copyOf(new Object[]{ex4Var.a, ex4Var.b}, 2));
            qw2.Companion.getClass();
            Iterator<E> it = qw2.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!fp9.b(((qw2) next).m634getImageSizeD9Ej5fM(), f2));
            qw2 qw2Var = (qw2) next;
            if (qw2Var == null) {
                qw2Var = qw2.Small;
            }
            qw2 qw2Var2 = qw2Var;
            strF.getClass();
            qw2Var2.getClass();
            o7l o7lVarN = phw.n(l7l.b, qw2Var2.m634getImageSizeD9Ej5fM());
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarM = uq50.m(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), qw2Var2.m633getBorderStrokeD9Ej5fM(), py8.d.d(wceVar), owtVar);
            function1 = function0;
            cm60.b(new sw2(strF), str, qw2Var2, o7lVarM, function1, false, wceVar, (i3 << 6) & 57344, 32);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4(ex4Var, f2, function1, i2);
        }
    }

    public static final void c(n87 n87Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1686932476);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(n87Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9.r.y(n87Var.getText(), n87Var.a(), function0, new uvh(1.0f, true), null, false, false, null, n87Var.getIcon(), 0, 0, wceVar, (i4 << 3) & 896, 3824);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) n87Var, (Object) function0, (Object) o7lVar2, i2, (byte) 20);
        }
    }

    public static final void d(o87 o87Var, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(822816519);
        int i3 = i2 | (wceVar.h(o87Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarJ0 = ut3.J0(o7lVar, 0.0f, y29.H, 0.0f, 0.0f, 13);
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
            wceVar.F0(1892654533);
            for (n87 n87Var : o87Var.a.b) {
                if (n87Var != null) {
                    if (n87Var instanceof k87) {
                        wceVar.F0(1621042140);
                        c(n87Var, function0, null, wceVar, i3 & SyslogConstants.LOG_ALERT);
                        wceVar.w(false);
                    } else if (n87Var instanceof m87) {
                        wceVar.F0(1621047674);
                        c(n87Var, function1, null, wceVar, (i3 >> 3) & SyslogConstants.LOG_ALERT);
                        wceVar.w(false);
                    } else if (n87Var instanceof l87) {
                        wceVar.F0(1621053304);
                        c(n87Var, function2, null, wceVar, (i3 >> 6) & SyslogConstants.LOG_ALERT);
                        wceVar.w(false);
                    }
                }
                throw yjx.p(wceVar, 1621040639, false);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(o87Var, function0, function1, function2, o7lVar, i2, (byte) 6);
        }
    }

    public static final void e(Function0 function0, Function0 function1, Function0 function2, boolean z2, boolean z3, rk5 rk5Var, int i2) {
        Function0 function3;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1600125773);
        int i3 = (wceVar.j(function1) ? 32 : 16) | i2 | (wceVar.j(function2) ? 256 : 128) | (wceVar.i(z2) ? 2048 : 1024) | (wceVar.i(z3) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            pk5 pk5Var = qk5.a;
            if (z2 && !z3) {
                wceVar.F0(495380471);
                Object objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new aj(function0, (byte) 17);
                    wceVar.R0(objO0);
                }
                o((Function0) objO0, function1, uq50.d0(wceVar, R.string.send_to_garmin_menu_cta), null, wceVar, i3 & SyslogConstants.LOG_ALERT, 8);
                wceVar.w(false);
                function3 = function2;
            } else if (z2 || !z3) {
                function3 = function2;
                wceVar.F0(496001525);
                l(function0, function1, function3, wceVar, i3 & 1022);
                wceVar.w(false);
            } else {
                wceVar.F0(495708730);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new aj(function0, (byte) 20);
                    wceVar.R0(objO1);
                }
                function3 = function2;
                o((Function0) objO1, function3, uq50.d0(wceVar, R.string.send_to_coros_menu_cta), null, wceVar, (i3 >> 3) & SyslogConstants.LOG_ALERT, 8);
                wceVar.w(false);
            }
        } else {
            function3 = function2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga0(function0, function1, function3, z2, z3, i2);
        }
    }

    public static final void f(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(700670024);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            ka3 ka3Var = jy9.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float fM10getAccessibleSizeD9Ej5fM = a8g.SMALL.m10getAccessibleSizeD9Ej5fM();
            wceVar.F0(1050592032);
            float fT = ((j39) wceVar.n(lm5.h)).t(al6.k0(wceVar, riy.Size200.getSize()));
            wceVar.w(false);
            o7l o7lVarG = phw.g(o7lVarE, Math.max(fM10getAccessibleSizeD9Ej5fM, fT) + 80.0f + 32.0f);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG);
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
            hct hctVar = hct.k;
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, (byte) 5);
        }
    }

    public static final void g(xj2 xj2Var, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-513345177);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(xj2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b2 = 18;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ss4 ss4Var = ss4.i;
            cpy cpyVar = xj2Var.j;
            bpy bpyVar = new bpy(R.string.button_ok);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new q0(function1, (byte) 17);
                wceVar.R0(objO0);
            }
            tb60 tb60Var = new tb60(bpyVar, (Function0) objO0);
            boolean z3 = i4 == 32;
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new q0(function1, b2);
                wceVar.R0(objO1);
            }
            ss4Var.k(cpyVar, tb60Var, null, null, null, (Function0) objO1, null, null, wceVar, 0, 220);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(xj2Var, function1, i2, (byte) 6);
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
    public static final void h(k6a k6aVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1 = function0;
        jy9 jy9Var = jy9.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(304835271);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.h(k6aVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            n6a n6aVar = k6aVar.a;
            int i4 = i3;
            cpy cpyVar = k6aVar.d;
            if (n6aVar.equals(new n6a(mnx.INSTANCE))) {
                wceVar.F0(1787055459);
                jy9Var.t(cpyVar, null, function1, o7lVarE, xp3.SMALL, false, false, null, null, 0, 0, wceVar, ((i4 << 3) & 896) | 27696, 0, 4064);
                wceVar.w(false);
                function1 = function0;
            } else {
                wceVar.F0(1787314402);
                function1 = function0;
                jy9Var.E(cpyVar, null, function1, o7lVarE, xp3.SMALL, false, false, null, null, 0, 0, wceVar, ((i4 << 3) & 896) | 27696, 4064);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(k6aVar, function1, i2, (byte) 4);
        }
    }

    public static final void i(int i2, rk5 rk5Var, o7l o7lVar, bpy bpyVar, cpy cpyVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1978363543);
        int i3 = i2 | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 6);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            viy viyVar = viy.Size150;
            Boolean bool = Boolean.FALSE;
            tbi tbiVar = tbi.d;
            vlfVar.J(bpyVar, null, null, l29Var, viyVar, 0, 0, null, bool, tbi.a(tbiVar), wceVar, (i3 & 14) | 100687872, 230);
            wceVar.F0(1917920467);
            vlfVar.I(cpyVar, null, null, o29.d, uiy.Size100, 0, 0, null, bool, tbi.a(tbiVar), wceVar, 100687872, 0, 230);
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zj2(bpyVar, cpyVar, o7lVar, i2, (byte) 1);
        }
    }

    public static final void j(k6a k6aVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1842203135);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(k6aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            n6a n6aVar = k6aVar.a;
            wceVar.F0(830693027);
            h1r h1rVar = i1r.Companion;
            i1r i1rVarB = ((n6a) k6aVar.a()).b();
            h1rVar.getClass();
            h1r.a(i1rVarB).d(l1r.Medium, wceVar, 54);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(k6aVar, i2, (byte) 14);
        }
    }

    public static final void k(pph pphVar, Function0 function0, rk5 rk5Var, int i2) {
        pphVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1145812332);
        int i3 = i2 | (wceVar.h(pphVar) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            long jD = py8Var.d(wceVar);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.n);
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(l7lVar, jD, owtVarB);
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarN, f2, 0.0f, 2);
            float fA = gogVarJ.a() + f2;
            float f3 = y29.H;
            o7l o7lVarJ0 = ut3.J0(o7lVarH0, 0.0f, f3, 0.0f, fA, 5);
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
            o7l o7lVarN2 = phw.n(l7lVar, y29.K + y29.I);
            long jD2 = py8Var.d(wceVar);
            float f4 = y29.l;
            oo3.h(cn3.o0(R.drawable.landmark_lens_modal_image_full, wceVar, 0), d6e.h(R.string.accessibility_landmark_lens_modal_image_description, "Resource(res=", ")"), hzg.i(isg.X(uq50.m(o7lVarN2, 1.5f, jD2, pwt.b(f4)), 8.0f, pwt.b(f4), false, 28), pwt.b(f4)), null, ofj.g, 0.0f, null, wceVar, 24584, SyslogConstants.LOG_AUDIT);
            e78.d(wceVar, phw.g(l7lVar, f3));
            a5r a5rVar = pphVar.d;
            i1r i1rVar = pphVar.a;
            if (i1rVar == null) {
                wceVar.F0(-97464651);
                wceVar.w(false);
            } else {
                wceVar.F0(-97464650);
                i1r.Companion.getClass();
                h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
                jwo.t(l7lVar, y29.C, wceVar, false);
            }
            vlf vlfVar = vlf.u;
            bpy bpyVar = pphVar.b;
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            vlfVar.y(bpyVar, null, new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            vlfVar.I(pphVar.c, ut3.H0(l7lVar, y29.D, 0.0f, 2), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            a5rVar.getClass();
            bpy bpyVar2 = a5rVar.a;
            jy9Var.t(bpyVar2, bpyVar2, function0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3456, 0, 3824);
            wceVar = wceVar;
            jwo.t(l7lVar, f2, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new eph(pphVar, function0, i2, (byte) 0);
        }
    }

    public static final void l(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-990825670);
        int i3 = i2 | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            String strD0 = uq50.d0(wceVar, R.string.send_to_device);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ki7(uhlVar, (byte) 3);
                wceVar.R0(objO1);
            }
            k71.b((Function0) objO1, null, false, null, null, szr.K(-802904905, wceVar, new lb((Object) strD0, (Object) uhlVar, (Object) function0, (Object) function1, (Object) function2, (byte) 4)), wceVar, 196614, 30);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(function0, function1, function2, i2, (byte) 9);
        }
    }

    public static final void m(s320 s320Var, String str, rk5 rk5Var, int i2) {
        s320Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(166510212);
        int i3 = (wceVar.f(s320Var.ordinal()) ? 4 : 2) | i2 | (wceVar.h(str) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.b(true);
            int i4 = jii.a[s320Var.ordinal()];
            if (i4 == 1) {
                if (str != null) {
                    pcgVar.c = str;
                }
                pcgVar.c(R.drawable.ic_denali_list);
                pcgVar.r = Integer.valueOf(R.drawable.ic_denali_list);
            } else {
                if (i4 != 2) {
                    k530.a();
                    return;
                }
                pcgVar.c(R.drawable.ic_heart_with_background_gray);
            }
            p45.c(pcgVar.a(), null, hzg.i(phw.n(l7l.b, 48.0f), pwt.b(yg8.w(wceVar, R.dimen.radius_md))), null, ofj.g, wceVar, 1572912, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(s320Var, str, i2, (byte) 8);
        }
    }

    public static final void n(n6p n6pVar, o7l o7lVar, boolean z2, rk5 rk5Var, int i2, int i3) {
        int i4;
        boolean z3;
        int i5;
        o7l o7lVar2;
        int i6;
        o7l o7lVar3;
        Integer numR;
        zz4 zz4Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1482057075);
        int i7 = i2 | (wceVar.j(n6pVar) ? 4 : 2);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i7 | 48;
        } else {
            i4 = i7 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        int i9 = i4 | 384;
        int i10 = i3 & 4;
        if (i10 != 0) {
            i5 = i4 | 3456;
            z3 = z2;
        } else {
            z3 = z2;
            i5 = i9 | (wceVar.i(z3) ? 2048 : 1024);
        }
        if (wceVar.t0(i5 & 1, (i5 & 1171) != 1170)) {
            if (i8 != 0) {
                int i11 = i5;
                o7lVar3 = l7l.b;
                i6 = i11;
            } else {
                i6 = i5;
                o7lVar3 = o7lVar;
            }
            if (i10 != 0) {
                z3 = true;
            }
            if (n6pVar == null) {
                wceVar.F0(-301328941);
                wceVar.w(false);
                numR = null;
            } else {
                wceVar.F0(-1672288274);
                numR = R(n6pVar, (Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                wceVar.w(false);
            }
            if (numR == null) {
                wceVar.F0(-301252929);
                wceVar.w(false);
            } else {
                wceVar.F0(-301252928);
                b2p b2pVarO0 = cn3.o0(numR.intValue(), wceVar, 0);
                float f2 = !z3 ? 0.5f : 1.0f;
                if (z3) {
                    zz4Var = null;
                } else {
                    float[] fArrH = e250.H();
                    e250.P(fArrH);
                    Unit unit = Unit.a;
                    zz4Var = new zz4(fArrH);
                }
                oo3.h(b2pVarO0, null, o7lVar3, null, null, f2, zz4Var, wceVar, 56 | ((i6 << 3) & 896), 24);
                wceVar.w(false);
            }
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        boolean z4 = z3;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ce1(n6pVar, o7lVar2, z4, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0085  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void o(Function0 function0, Function0 function1, String str, Integer num, rk5 rk5Var, int i2, int i3) {
        int i4;
        Integer num2;
        boolean z2;
        Integer num3;
        f6s f6sVarE;
        Integer num4;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO0;
        boolean z6;
        Object objO1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(291328217);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(str) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                num2 = num;
                i4 |= wceVar.h(num2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i5 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if ((i4 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (z5 || objO0 == pk5Var) {
                    objO0 = new z87(function0, function1, (byte) 4);
                    wceVar.R0(objO0);
                }
                Function0 function2 = (Function0) objO0;
                z6 = (i4 & 896) == 256;
                objO1 = wceVar.o0();
                if (z6 || objO1 == pk5Var) {
                    objO1 = new uk(str, (byte) 20);
                    wceVar.R0(objO1);
                }
                k71.b(function2, yhv.c(l7l.b, false, (Function1) objO1), false, null, null, szr.K(870936278, wceVar, new vr(num4, str, (byte) 18)), wceVar, 196608, 28);
                num3 = num4;
            } else {
                wceVar.w0();
                num3 = num2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((byte) 2, i2, i3, (Object) function0, (Object) function1, (Object) str, (Object) num3);
            }
        }
        i4 |= 3072;
        num2 = num;
        if ((i4 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i5 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if ((i4 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z4 | z3;
            objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z5) {
                objO0 = new z87(function0, function1, (byte) 4);
                wceVar.R0(objO0);
            } else {
                objO0 = new z87(function0, function1, (byte) 4);
                wceVar.R0(objO0);
            }
            Function0 function3 = (Function0) objO0;
            if ((i4 & 896) == 256) {
            }
            objO1 = wceVar.o0();
            if (z6) {
                objO1 = new uk(str, (byte) 20);
                wceVar.R0(objO1);
            } else {
                objO1 = new uk(str, (byte) 20);
                wceVar.R0(objO1);
            }
            k71.b(function3, yhv.c(l7l.b, false, (Function1) objO1), false, null, null, szr.K(870936278, wceVar, new vr(num4, str, (byte) 18)), wceVar, 196608, 28);
            num3 = num4;
        } else {
            wceVar.w0();
            num3 = num2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((byte) 2, i2, i3, (Object) function0, (Object) function1, (Object) str, (Object) num3);
        }
    }

    public static final void p(View view, yw9 yw9Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Integer num = yw9Var.a;
        if (num != null) {
            marginLayoutParams.topMargin = (int) view.getContext().getResources().getDimension(num.intValue());
        }
        Integer num2 = yw9Var.b;
        if (num2 != null) {
            int dimension = (int) view.getContext().getResources().getDimension(num2.intValue());
            marginLayoutParams.setMarginStart(dimension);
            marginLayoutParams.setMarginEnd(dimension);
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static final ycd q(xqi xqiVar) {
        xqiVar.getClass();
        return p45.r(a930.p(new ibd(xqiVar, null, (byte) 1)), -1);
    }

    public static no6 r(ycd ycdVar, CoroutineContext coroutineContext, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = h.b;
        }
        ycdVar.getClass();
        coroutineContext.getClass();
        lfc lfcVar = new lfc((Object) ycdVar, (Continuation) null, (byte) 9);
        no6 no6Var = new no6();
        yrx yrxVar = new yrx((m7h) coroutineContext.get(hct.j));
        pi9 pi9Var = pi9.a;
        no6Var.m = new ftg(no6Var, lfcVar, al6.J(boj.a.e.plus(coroutineContext).plus(yrxVar)), new in3(no6Var, (byte) 28));
        if (ycdVar instanceof c6x) {
            if (mz1.G0().f.G0()) {
                no6Var.k(((c6x) ycdVar).getValue());
                return no6Var;
            }
            no6Var.i(((c6x) ycdVar).getValue());
        }
        return no6Var;
    }

    public static final void s(pw9 pw9Var, ax9 ax9Var, to6 to6Var, w7i w7iVar) {
        pw9Var.getClass();
        ConstraintLayout constraintLayout = pw9Var.a;
        constraintLayout.getClass();
        p(constraintLayout, ax9Var.d);
        ImageView imageView = pw9Var.b;
        xw9 xw9Var = ax9Var.a;
        imageView.setImageResource(xw9Var.a);
        p(imageView, xw9Var.b);
        TextView textView = pw9Var.h;
        zw9 zw9Var = ax9Var.b;
        textView.setText(zw9Var.a);
        p(textView, zw9Var.b);
        TextView textView2 = pw9Var.c;
        zw9 zw9Var2 = ax9Var.c;
        textView2.setText(zw9Var2.a);
        p(textView2, zw9Var2.b);
        t(pw9Var.d, pw9Var.e, ax9Var.e, to6Var, w7iVar);
        t(pw9Var.f, pw9Var.g, ax9Var.f, to6Var, w7iVar);
    }

    public static final void t(TextView textView, LottieAnimationView lottieAnimationView, ww9 ww9Var, to6 to6Var, w7i w7iVar) {
        if (ww9Var != null) {
            if (ww9Var instanceof rw9) {
                textView.setVisibility(8);
                lottieAnimationView.setVisibility(8);
                return;
            }
            if (ww9Var instanceof tw9) {
                tw9 tw9Var = (tw9) ww9Var;
                textView.setVisibility(0);
                lottieAnimationView.setVisibility(8);
                p(textView, tw9Var.c);
                textView.setText(textView.getContext().getString(tw9Var.b));
                textView.setOnClickListener(new go(tw9Var, (byte) 11));
                return;
            }
            if (ww9Var instanceof uw9) {
                uw9 uw9Var = (uw9) ww9Var;
                p(textView, uw9Var.b);
                String string = textView.getContext().getString(R.string.follow_member);
                string.getClass();
                textView.setMinEms(string.length());
                e6x e6xVarO = al6.O(Boolean.FALSE);
                byte b2 = 2;
                textView.setOnClickListener(new du(to6Var, e6xVarO, uw9Var, b2));
                uq50.O(new ced(e6xVarO, new t36((Object) lottieAnimationView, (Object) textView, (Object) string, (Continuation) null, (byte) 21), b2), w7iVar);
                return;
            }
        }
        k530.a();
    }

    public static final void u(MenuItem menuItem, Context context) {
        menuItem.getClass();
        context.getClass();
        SpannableString spannableString = new SpannableString(menuItem.getTitle());
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(R.color.cuttlefish_pro_red)), 0, spannableString.length(), 18);
        menuItem.setTitle(spannableString);
    }

    public static final b69 v(peh pehVar, List list, boolean z2, ceh cehVar) {
        do4 do4VarB0;
        Object r2xVar;
        pehVar.getClass();
        list.getClass();
        if (pehVar instanceof ieh) {
            do4VarB0 = ((ieh) pehVar).b0();
            if (cehVar != null) {
                do4VarB0.getClass();
                fvd fvdVarF = w69.f(do4VarB0);
                String str = v6h.a;
                evd evdVar = (evd) v6h.k.get(fvdVarF);
                if (evdVar == null) {
                    i1f.w("Given class ", do4VarB0, " is not a read-only collection");
                    return null;
                }
                do4VarB0 = y69.i(do4VarB0).d().j(evdVar);
                do4VarB0.getClass();
            }
        } else {
            if (!(pehVar instanceof jgh)) {
                if (pehVar instanceof g2i) {
                    return v((igh) ((g2i) pehVar).g.getValue(), list, z2, cehVar);
                }
                StringBuilder sb = new StringBuilder("Cannot create type for an unsupported classifier: ");
                sb.append(pehVar);
                Class<?> cls = pehVar.getClass();
                sb.append(" (");
                sb.append(cls);
                sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                throw new zo6(sb.toString());
            }
            jgh jghVar = (jgh) pehVar;
            t310 t310Var = jghVar.g;
            if (t310Var == null) {
                lr6.i(jghVar, "Descriptor-less type parameter: ");
                return null;
            }
            do4VarB0 = t310Var;
        }
        e78.l(do4VarB0.f().getParameters().size(), list.size());
        y210 y210VarF = do4VarB0.f();
        y210VarF.getClass();
        List parameters = y210VarF.getParameters();
        parameters.getClass();
        t210.c.getClass();
        t210 t210Var = t210.d;
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        int i2 = 0;
        for (Object obj : list2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            KTypeProjection kTypeProjection = (KTypeProjection) obj;
            b69 b69Var = (b69) kTypeProjection.b;
            vmh vmhVar = b69Var != null ? b69Var.c : null;
            rgh rghVar = kTypeProjection.a;
            int i4 = rghVar == null ? -1 : ydh.a[rghVar.ordinal()];
            if (i4 == -1) {
                Object obj2 = parameters.get(i2);
                obj2.getClass();
                r2xVar = new r2x((t310) obj2);
            } else if (i4 == 1) {
                sc20 sc20Var = sc20.INVARIANT;
                vmhVar.getClass();
                r2xVar = new d410(vmhVar, sc20Var);
            } else if (i4 == 2) {
                sc20 sc20Var2 = sc20.IN_VARIANCE;
                vmhVar.getClass();
                r2xVar = new d410(vmhVar, sc20Var2);
            } else {
                if (i4 != 3) {
                    k530.a();
                    return null;
                }
                sc20 sc20Var3 = sc20.OUT_VARIANCE;
                vmhVar.getClass();
                r2xVar = new d410(vmhVar, sc20Var3);
            }
            arrayList.add(r2xVar);
            i2 = i3;
        }
        return new b69(isg.Z(t210Var, y210VarF, arrayList, z2), null);
    }

    public static final String w(LocalDate localDate) {
        localDate.getClass();
        String str = localDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault()));
        str.getClass();
        return str;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.time.ZonedDateTime] */
    public static final String x(LocalTime localTime, LocalDate localDate, ZoneId zoneId, boolean z2) {
        localTime.getClass();
        localDate.getClass();
        zoneId.getClass();
        String str = localTime.format(DateTimeFormatter.ofPattern(z2 ? "HH:mm" : "h:mm a", Locale.getDefault()));
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        LocalDateTime localDateTimeAtTime = localDate.atTime(localTime);
        localDateTimeAtTime.getClass();
        String str2 = localDateTimeAtTime.atZone(zoneId).format(DateTimeFormatter.ofPattern("O", Locale.getDefault()));
        str2.getClass();
        return d6e.o(lowerCase, ServerSentEventKt.SPACE, str2);
    }

    public static void y(String str, uw uwVar, String str2, Function1 function1) {
        uwVar.getClass();
    }

    public static void z(uw uwVar) {
        uwVar.getClass();
    }
}
