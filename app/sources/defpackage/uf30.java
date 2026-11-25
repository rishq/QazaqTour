package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.text.ListFormatter;
import android.util.DisplayMetrics;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uf30 {
    public static final gh5 a = new gh5(false, 1858510902, new rh5(1));
    public static final gh5 b = new gh5(false, 104899301, new zh5(0));
    public static final gh5 c = new gh5(false, 693758370, new gi5(15));
    public static final gh5 d = new gh5(false, -788485344, new li5(25));
    public static final gh5 e = new gh5(false, -95529851, new li5(26));
    public static final gh5 f = new gh5(false, 1756506620, new li5(27));
    public static final gh5 g = new gh5(false, 1294480681, new li5(28));
    public static final p h = new p((byte) 20);
    public static final ypu i = new ypu((byte) 3);
    public static final i650 j = new i650(23);

    /* JADX WARN: Code duplicated, block: B:102:0x025e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0274  */
    /* JADX WARN: Code duplicated, block: B:107:0x0284  */
    /* JADX WARN: Code duplicated, block: B:111:0x029c  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x0180  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x0215  */
    /* JADX WARN: Code duplicated, block: B:93:0x022a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0248  */
    /* JADX WARN: Code duplicated, block: B:97:0x024a  */
    public static wg A(b40 b40Var, lvp lvpVar, Context context, boolean z, tb20 tb20Var, boolean z2, boolean z3, lxm lxmVar) {
        String str;
        String name;
        List listJ;
        String string;
        String string2;
        String string3;
        String string4;
        Long l;
        String string5;
        String string6;
        wq10 user;
        Long lValueOf;
        Resources resources;
        int i2;
        vei veiVarB;
        vei veiVarA;
        ListFormatter listFormatter;
        String firstName;
        String lastName;
        String name2;
        context.getClass();
        lxmVar.getClass();
        yrj yrjVar = new yrj(b40Var.getRemoteId(), b40Var.getLocalId());
        if (tb20Var instanceof ug) {
            try {
                String createdAt = b40Var.getMetadata().getCreatedAt();
                if (createdAt == null) {
                    createdAt = "";
                }
                str = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).format(ZonedDateTime.parse(mri.L(createdAt, b40Var.getMetadata().getTimezone()).toString()));
            } catch (Throwable th) {
                y.c("ActivityCardUiModelConverter", "could not parse date format - " + th.getMessage(), true);
                str = "";
            }
            str.getClass();
            eox eoxVar = new eox(str);
            ggz activity = b40Var.getActivity();
            if (activity == null || (name = activity.getName()) == null) {
                name = "";
            }
            listJ = iz4.j(eoxVar, new eox(name));
        } else if (tb20Var instanceof vg) {
            wq10 user2 = b40Var.getUser();
            if (user2 == null || (firstName = user2.getFirstName()) == null) {
                firstName = "";
            }
            wq10 user3 = b40Var.getUser();
            if (user3 == null || (lastName = user3.getLastName()) == null) {
                lastName = "";
            }
            String string7 = context.getString(R.string.user_name_first_last, firstName, lastName);
            string7.getClass();
            eox eoxVar2 = new eox(StringsKt.r0(string7).toString());
            ggz activity2 = b40Var.getActivity();
            if (activity2 == null || (name2 = activity2.getName()) == null) {
                name2 = "";
            }
            listJ = iz4.j(eoxVar2, new eox(name2));
        } else if (tb20Var instanceof sg) {
            listJ = lwi.N(((sg) tb20Var).i, context);
        } else {
            if (!(tb20Var instanceof tg)) {
                k530.a();
                return null;
            }
            listJ = a.c(new eox(x2j.R(b40Var, context)));
        }
        pbk pbkVarC = cv5.c(b40Var, null);
        cc10 cc10Var = ggg.a;
        q3l q3lVar = q3l.a;
        if (pbkVarC == null) {
            string = context.getString(R.string.label_nodata);
            string.getClass();
        } else {
            cc10 cc10Var2 = z ? q3lVar : cc10Var;
            Resources resources2 = context.getResources();
            resources2.getClass();
            string = cc10Var2.j(resources2, pbkVarC.a);
            if (string == null) {
                string = context.getString(R.string.label_nodata);
                string.getClass();
            }
        }
        if (pbkVarC != null) {
            n3l n3lVar = new n3l(pbkVarC.a);
            Resources resources3 = context.getResources();
            resources3.getClass();
            double dE = z ? n3lVar.e() : n3lVar.b();
            string2 = resources3.getQuantityString(z ? R.plurals.accessibility_distance_kilometers_unit_only : R.plurals.accessibility_distance_miles_unit_only, gmk.a(dE), ec10.a(dE));
            string2.getClass();
        } else {
            string2 = context.getString(R.string.label_nodata);
            string2.getClass();
        }
        if (pbkVarC == null) {
            string3 = context.getString(R.string.label_nodata);
            string3.getClass();
        } else {
            if (z) {
                cc10Var = q3lVar;
            }
            Resources resources4 = context.getResources();
            resources4.getClass();
            string3 = cc10Var.c(resources4, pbkVarC.b);
            if (string3 == null) {
                string3 = context.getString(R.string.label_nodata);
                string3.getClass();
            }
        }
        String str2 = string3;
        if (pbkVarC != null) {
            double dC = pbkVarC.b;
            n3l n3lVar2 = new n3l(dC);
            Resources resources5 = context.getResources();
            resources5.getClass();
            if (!z) {
                dC = n3lVar2.c();
            }
            string4 = resources5.getQuantityString(z ? R.plurals.accessibility_elevation_meters_unit_only : R.plurals.accessibility_elevation_feet_unit_only, gmk.a(dC), ec10.c(dC));
            string4.getClass();
        } else {
            string4 = context.getString(R.string.label_nodata);
            string4.getClass();
        }
        if (pbkVarC != null) {
            long j2 = pbkVarC.d;
            l = null;
            Resources resources6 = context.getResources();
            resources6.getClass();
            string5 = a930.E(j2, resources6);
            if (string5 != null) {
                if (string5.length() == 0) {
                    string5 = context.getString(R.string.content_card_estimate_minutes, "0");
                    string5.getClass();
                }
            }
            if (pbkVarC != null) {
                long j3 = pbkVarC.d;
                resources = context.getResources();
                resources.getClass();
                i2 = (int) (j3 / 3600);
                int i3 = (int) ((j3 % 3600) / 60);
                veiVarB = a.b();
                if (i2 > 0) {
                    veiVarB.add(resources.getQuantityString(R.plurals.accessibility_time_hours_unit_only, i2, Integer.valueOf(i2)));
                }
                veiVarB.add(resources.getQuantityString(R.plurals.accessibility_time_minutes_unit_only, i3, Integer.valueOf(i3)));
                veiVarA = a.a(veiVarB);
                if (veiVarA.isEmpty()) {
                    string6 = "";
                } else {
                    Locale locale = Locale.getDefault();
                    locale.getClass();
                    listFormatter = ListFormatter.getInstance(locale);
                    if (listFormatter != null || (string6 = listFormatter.format(veiVarA)) == null) {
                        string6 = CollectionsKt.b0(veiVarA, null, null, null, null, 63);
                    }
                }
                if (string6.length() == 0) {
                    string6 = context.getString(R.string.content_card_estimate_minutes, "0");
                    string6.getClass();
                }
            } else {
                listJ = listJ;
                string6 = context.getString(R.string.label_nodata);
                string6.getClass();
            }
            String str3 = string6;
            long jHashCode = yrjVar.hashCode();
            String name3 = b40Var.getName();
            String str4 = name3 != null ? name3 : "";
            sf sfVarJ = eg4.J(b40Var, context);
            user = b40Var.getUser();
            if (user != null) {
                lValueOf = Long.valueOf(user.getRemoteId());
            } else {
                lValueOf = l;
            }
            return new wg(jHashCode, new og(yrjVar, str4, listJ, sfVarJ, string, string2, str2, string4, string5, str3, lValueOf, z2, z3, lxmVar, b40Var.getAttribution()), new qg(lvpVar), new pg(false));
        }
        l = null;
        string5 = context.getString(R.string.label_nodata);
        string5.getClass();
        if (pbkVarC != null) {
            long j4 = pbkVarC.d;
            resources = context.getResources();
            resources.getClass();
            i2 = (int) (j4 / 3600);
            int i4 = (int) ((j4 % 3600) / 60);
            veiVarB = a.b();
            if (i2 > 0) {
                veiVarB.add(resources.getQuantityString(R.plurals.accessibility_time_hours_unit_only, i2, Integer.valueOf(i2)));
            }
            veiVarB.add(resources.getQuantityString(R.plurals.accessibility_time_minutes_unit_only, i4, Integer.valueOf(i4)));
            veiVarA = a.a(veiVarB);
            if (veiVarA.isEmpty()) {
                string6 = "";
            } else {
                Locale locale2 = Locale.getDefault();
                locale2.getClass();
                listFormatter = ListFormatter.getInstance(locale2);
                if (listFormatter != null) {
                    string6 = CollectionsKt.b0(veiVarA, null, null, null, null, 63);
                } else {
                    string6 = CollectionsKt.b0(veiVarA, null, null, null, null, 63);
                }
            }
            if (string6.length() == 0) {
                string6 = context.getString(R.string.content_card_estimate_minutes, "0");
                string6.getClass();
            }
        } else {
            listJ = listJ;
            string6 = context.getString(R.string.label_nodata);
            string6.getClass();
        }
        String str5 = string6;
        long jHashCode2 = yrjVar.hashCode();
        String name4 = b40Var.getName();
        if (name4 != null) {
        }
        sf sfVarJ2 = eg4.J(b40Var, context);
        user = b40Var.getUser();
        if (user != null) {
            lValueOf = Long.valueOf(user.getRemoteId());
        } else {
            lValueOf = l;
        }
        return new wg(jHashCode2, new og(yrjVar, str4, listJ, sfVarJ2, string, string2, str2, string4, string5, str5, lValueOf, z2, z3, lxmVar, b40Var.getAttribution()), new qg(lvpVar), new pg(false));
    }

    public static String B(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public static final mi3 C(List list, p45 p45Var) {
        Object next;
        list.getClass();
        p45Var.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((mi3) next).a.equals(p45Var)) {
                return (mi3) next;
            }
        }
        next = null;
        return (mi3) next;
    }

    public static ArrayList D(tb20 tb20Var, jh00 jh00Var) {
        cpg cpgVar = new cpg((byte) 10);
        tb20Var.getClass();
        ArrayList arrayList = new ArrayList();
        E(jh00Var, cpgVar, arrayList, tb20Var);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((xeh) ((Pair) it.next()).b);
        }
        return arrayList2;
    }

    public static final void E(jh00 jh00Var, Function1 function1, ArrayList arrayList, tb20 tb20Var) {
        id20 id20Var = jh00Var.a;
        if (tb20Var instanceof seh) {
            return;
        }
        if (!(tb20Var instanceof ueh)) {
            k530.a();
            return;
        }
        ueh uehVar = (ueh) tb20Var;
        tb20 tb20Var2 = uehVar.l;
        tb20 tb20Var3 = uehVar.i;
        int i2 = uehVar.k;
        xeh xehVar = uehVar.j;
        xehVar.getClass();
        double[] dArrA = xehVar.a();
        double[] dArr = id20Var.c;
        int iMin = Math.min(dArrA.length, dArr.length);
        ArrayList arrayList2 = new ArrayList(iMin);
        for (int i3 = 0; i3 < iMin; i3++) {
            double d2 = dArrA[i3] - dArr[i3];
            arrayList2.add(Double.valueOf(d2 * d2));
        }
        double dC0 = CollectionsKt.C0(arrayList2);
        if (((Boolean) function1.invoke(xehVar)).booleanValue()) {
            if (arrayList.size() < 2) {
                arrayList.add(new Pair(xehVar, Double.valueOf(dC0)));
                if (arrayList.size() > 1) {
                    nz4.u(new lff((byte) 8), arrayList);
                }
            } else if (dC0 < ((Number) ((Pair) CollectionsKt.d0(arrayList)).c).doubleValue()) {
                arrayList.set(arrayList.size() - 1, new Pair(xehVar, Double.valueOf(dC0)));
                if (arrayList.size() > 1) {
                    nz4.u(new lff((byte) 9), arrayList);
                }
            }
        }
        double dL = id20Var.l(i2) - xehVar.b(i2);
        tb20 tb20Var4 = dL < 0.0d ? tb20Var3 : tb20Var2;
        if (dL >= 0.0d) {
            tb20Var2 = tb20Var3;
        }
        E(jh00Var, function1, arrayList, tb20Var4);
        if (arrayList.size() < 2 || dL * dL < ((Number) ((Pair) CollectionsKt.d0(arrayList)).c).doubleValue()) {
            E(jh00Var, function1, arrayList, tb20Var2);
        }
    }

    public static Intent F(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, 0);
    }

    public static final double G(double d2, wie wieVar) {
        wieVar.getClass();
        return new BigDecimal(String.valueOf(d2)).setScale(wieVar.getDecimalPlaces(), RoundingMode.HALF_EVEN).doubleValue();
    }

    public static void H(Context context, Intent intent) {
        context.startForegroundService(intent);
    }

    public static String I(String str) {
        return d6e.B("ChallengeUid(id=", str, ")");
    }

    public static String J(String str) {
        return d6e.B("Href(value=", str, ")");
    }

    public static final List K(int i2, int i3, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return y9a.b;
        }
        ArrayList arrayListO0 = CollectionsKt.O0(list);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            nzh nzhVar = (nzh) arrayList.get(i4);
            int index = nzhVar.getIndex();
            if (i2 <= index && index <= i3) {
                arrayListO0.add(nzhVar);
            }
        }
        nz4.u(h, arrayListO0);
        return arrayListO0;
    }

    public static final cgu L(ycd ycdVar, ycd ycdVar2, y3e y3eVar) {
        ycdVar2.getClass();
        return new cgu(new wxo(ycdVar, ycdVar2, y3eVar, null, (byte) 21));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0091 A[PHI: r14
  0x0091: PHI (r14v25 int) = (r14v0 int), (r14v6 int), (r14v7 int) binds: [B:53:0x008f, B:63:0x00a9, B:62:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0103  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x0138  */
    /* JADX WARN: Code duplicated, block: B:86:0x013b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0146  */
    /* JADX WARN: Code duplicated, block: B:90:0x0149  */
    /* JADX WARN: Code duplicated, block: B:91:0x0169  */
    /* JADX WARN: Code duplicated, block: B:93:0x0171  */
    /* JADX WARN: Code duplicated, block: B:95:0x0190  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ba  */
    public static final void a(final ysy ysyVar, String str, double d2, final jxr jxrVar, final zko zkoVar, String str2, Map map, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        String str3;
        int i5;
        int i6;
        boolean zJ;
        byte b2;
        boolean z;
        wce wceVar;
        final Map map2;
        final String str4;
        f6s f6sVarE;
        wu9 wu9Var;
        double dF;
        wxr wxrVar;
        int i7;
        boolean z2;
        int i8;
        Object objO0;
        final String str5 = str;
        final double d3 = d2;
        Map map3 = map;
        String str6 = ysyVar.a;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2011495240);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.j(ysyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(str5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.d(d3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.f(jxrVar == null ? -1 : jxrVar.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.h(zkoVar) ? 16384 : 8192;
        }
        int i9 = i3 & 32;
        if (i9 == 0) {
            if ((196608 & i2) == 0) {
                str3 = str2;
                i4 |= wceVar2.h(str3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i5 = i3 & 64;
            i6 = 1572864;
            if (i5 == 0) {
                i4 |= i6;
            } else if ((1572864 & i2) == 0) {
                if ((2097152 & i2) == 0) {
                    zJ = wceVar2.h(map3);
                } else {
                    zJ = wceVar2.j(map3);
                }
                if (zJ) {
                    i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            b2 = 0;
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                if (i9 != 0) {
                    str3 = null;
                } else {
                    str3 = str3;
                }
                if (i5 != 0) {
                    map3 = aaa.b;
                    map3.getClass();
                }
                String strR = thj.R(ysyVar, zkoVar.a, str3, map3, 8);
                wu9Var = ysyVar.j;
                if (wu9Var != null) {
                    dF = wu9.f(wu9Var.b);
                } else {
                    dF = 500.0d;
                }
                wxrVar = (wxr) al6.L0(new Object[]{strR}, wxr.B, new ya20(str6, new nb4(strR, ysyVar, b2), dF), wceVar2, 0);
                if (ysyVar.k == m3j.RasterTiles) {
                    wceVar2.F0(1072040227);
                    i7 = 8;
                    pgj.j(str6, ysyVar.c, ysyVar.d, zkoVar.j, false, null, wceVar2, 0, 48);
                    wceVar = wceVar2;
                    z2 = false;
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    i7 = 8;
                    z2 = false;
                    wceVar.F0(1072277594);
                    wceVar.w(false);
                }
                if (jxrVar == null) {
                    i8 = -1;
                } else {
                    i8 = pb4.a[jxrVar.ordinal()];
                }
                if (i8 != -1) {
                    str5 = str;
                    wceVar.F0(311694297);
                    wceVar.G0(-1064542226);
                    wceVar.G0(-492369756);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new mxr();
                        wceVar.R0(objO0);
                    }
                    wceVar.w(z2);
                    mxr mxrVar = (mxr) objO0;
                    ((nqw) mxrVar.v).setValue(new rl9(d3));
                    Unit unit = Unit.a;
                    egj.y(wxrVar, str5, mxrVar, wceVar, (i4 & SyslogConstants.LOG_ALERT) | i7);
                    wceVar.w(z2);
                    wceVar.w(z2);
                } else {
                    if (i8 == 1) {
                        throw yjx.p(wceVar, 311684879, z2);
                    }
                    wceVar.F0(311686664);
                    wce wceVar3 = wceVar;
                    khg.j(wxrVar, str, d3, zkoVar.c, zkoVar.d, wceVar3, i4 & 1008);
                    str5 = str;
                    d3 = d3;
                    wceVar = wceVar3;
                    wceVar.w(z2);
                }
                map2 = map3;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                map2 = map3;
            }
            str4 = str3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ob4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        uf30.a(ysyVar, str5, d3, jxrVar, zkoVar, str4, map2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 196608;
        str3 = str2;
        i5 = i3 & 64;
        i6 = 1572864;
        if (i5 == 0) {
            i4 |= i6;
        } else if ((1572864 & i2) == 0) {
            if ((2097152 & i2) == 0) {
                zJ = wceVar2.h(map3);
            } else {
                zJ = wceVar2.j(map3);
            }
            if (zJ) {
                i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i6 = 524288;
            }
            i4 |= i6;
        }
        b2 = 0;
        if ((599187 & i4) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            if (i9 != 0) {
                str3 = null;
            } else {
                str3 = str3;
            }
            if (i5 != 0) {
                map3 = aaa.b;
                map3.getClass();
            }
            String strR2 = thj.R(ysyVar, zkoVar.a, str3, map3, 8);
            wu9Var = ysyVar.j;
            if (wu9Var != null) {
                dF = wu9.f(wu9Var.b);
            } else {
                dF = 500.0d;
            }
            wxrVar = (wxr) al6.L0(new Object[]{strR2}, wxr.B, new ya20(str6, new nb4(strR2, ysyVar, b2), dF), wceVar2, 0);
            if (ysyVar.k == m3j.RasterTiles) {
                wceVar2.F0(1072040227);
                i7 = 8;
                pgj.j(str6, ysyVar.c, ysyVar.d, zkoVar.j, false, null, wceVar2, 0, 48);
                wceVar = wceVar2;
                z2 = false;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                i7 = 8;
                z2 = false;
                wceVar.F0(1072277594);
                wceVar.w(false);
            }
            if (jxrVar == null) {
                i8 = -1;
            } else {
                i8 = pb4.a[jxrVar.ordinal()];
            }
            if (i8 != -1) {
                str5 = str;
                wceVar.F0(311694297);
                wceVar.G0(-1064542226);
                wceVar.G0(-492369756);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new mxr();
                    wceVar.R0(objO0);
                }
                wceVar.w(z2);
                mxr mxrVar2 = (mxr) objO0;
                ((nqw) mxrVar2.v).setValue(new rl9(d3));
                Unit unit2 = Unit.a;
                egj.y(wxrVar, str5, mxrVar2, wceVar, (i4 & SyslogConstants.LOG_ALERT) | i7);
                wceVar.w(z2);
                wceVar.w(z2);
            } else {
                if (i8 == 1) {
                    throw yjx.p(wceVar, 311684879, z2);
                }
                wceVar.F0(311686664);
                wce wceVar4 = wceVar;
                khg.j(wxrVar, str, d3, zkoVar.c, zkoVar.d, wceVar4, i4 & 1008);
                str5 = str;
                d3 = d3;
                wceVar = wceVar4;
                wceVar.w(z2);
            }
            map2 = map3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            map2 = map3;
        }
        str4 = str3;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ob4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uf30.a(ysyVar, str5, d3, jxrVar, zkoVar, str4, map2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void b(int i2, rk5 rk5Var, yfg yfgVar, e1i e1iVar, o7l o7lVar, Function0 function0, Function1 function1) {
        o7l o7lVar2;
        wce wceVar;
        int i3;
        h7c parentOption;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-34518902);
        int i4 = (i2 & 6) == 0 ? (wceVar2.h(yfgVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(e1iVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            o7lVar2 = o7lVar;
            i4 |= wceVar2.h(o7lVar2) ? 16384 : 8192;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            Map map = yfgVar.b;
            Map map2 = yfgVar.b;
            if (map.isEmpty()) {
                i3 = 0;
            } else {
                i3 = 0;
                for (Map.Entry entry : map2.entrySet()) {
                    r2k r2kVar = (r2k) entry.getKey();
                    ith ithVar = (ith) entry.getValue();
                    h7c h7cVar = r2kVar instanceof h7c ? (h7c) r2kVar : null;
                    if ((h7cVar != null ? h7cVar.getParentOption() : null) == null) {
                        ithVar.getClass();
                        if (ithVar instanceof fth) {
                            i3++;
                        }
                    }
                }
            }
            boolean z = i3 >= 3;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                ith ithVar2 = (ith) entry2.getValue();
                ithVar2.getClass();
                if (ithVar2 instanceof fth) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            Set setKeySet = linkedHashMap.keySet();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry3 : map2.entrySet()) {
                r2k r2kVar2 = (r2k) entry3.getKey();
                h7c h7cVar2 = r2kVar2 instanceof h7c ? (h7c) r2kVar2 : null;
                if ((h7cVar2 == null || (parentOption = h7cVar2.getParentOption()) == null) ? true : setKeySet.contains(parentOption)) {
                    linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                }
            }
            List listO = ujk.o(linkedHashMap2);
            zfx.b.getClass();
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.G, 7);
            swf swfVar = new swf(wceVar2);
            boolean zJ = ((i4 & 7168) == 2048) | wceVar2.j(listO) | wceVar2.i(z) | ((i4 & 896) == 256);
            Object objO0 = wceVar2.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new u81(listO, z, function0, function1);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            p45.d(o7lVar2, e1iVar, csoVarN, j42Var, null, swfVar, false, null, (Function1) objO0, wceVar, ((i4 >> 12) & 14) | (i4 & SyslogConstants.LOG_ALERT), 424);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zsh(yfgVar, e1iVar, function1, function0, o7lVar, i2);
        }
    }

    public static final void c(boolean z, gh5 gh5Var, rk5 rk5Var, int i2) {
        boolean z2;
        gh5 gh5Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(742385457);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            z2 = z;
            gh5Var2 = gh5Var;
            j740.g(z2, null, bpa.f(uq50.o0(200, 0, null, 6), 2), bpa.g(uq50.o0(200, 0, null, 6), 2), null, gh5Var2, wceVar, (i3 & 14) | 200064, 18);
        } else {
            z2 = z;
            gh5Var2 = gh5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ne7(z2, gh5Var2, i2);
        }
    }

    public static final void d(re7 re7Var, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, Function1 function3, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        Object f32Var;
        float f2;
        boolean z;
        re7 re7Var2 = re7Var;
        re7Var2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1785878661);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(re7Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            uhlVar.setValue(Boolean.valueOf(re7Var2.a == me7.EXPANDED));
            w5x w5xVarA = ub1.a(((Boolean) uhlVar.getValue()).booleanValue() ? 24.0f : 12.0f, uq50.o0(350, 0, wx9.b, 2), "DpAnimation", wceVar, 384, 8);
            Unit unit = Unit.a;
            boolean z2 = (458752 & i4) == 131072;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new pe7(b2, uhlVar, null, function3);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            l7l l7lVar = l7l.b;
            o7l o7lVarX = phw.x(l7lVar, 3);
            ia3 ia3Var = jy9.q;
            x05 x05VarA = v05.a(al6.e, ia3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarX);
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
            j42 j42Var = new j42(12.0f, true, new e42(ia3Var, (byte) 0));
            ja3 ja3Var = jy9.m;
            owt owtVar = pwt.a;
            o7l o7lVarG = phw.g(isg.X(l7lVar, 8.0f, owtVar, false, 28), 48.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarG, py8.d.d(wceVar), owtVar);
            boolean z3 = ((i4 & 14) == 4) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | ((i4 & 57344) == 16384);
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                re7Var2 = re7Var;
                f2 = 12.0f;
                z = true;
                f32Var = new f32(re7Var2, function0, function1, function2, (byte) 6);
                wceVar.R0(f32Var);
            } else {
                z = true;
                f32Var = objO2;
                f2 = 12.0f;
                re7Var2 = re7Var;
            }
            o7l o7lVarI0 = ut3.I0(androidx.compose.foundation.b.c(o7lVarN, false, null, null, (Function0) f32Var, 15), ((fp9) w5xVarA.getValue()).b, f2, ((fp9) w5xVarA.getValue()).b, f2);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            boolean z4 = z;
            ofjVar.o(dx8.t, null, null, null, l29.d, wceVar, 24624, 12);
            wceVar = wceVar;
            c(((Boolean) uhlVar.getValue()).booleanValue(), szr.K(1084757508, wceVar, new uu1(re7Var2, HttpConstants.CR)), wceVar, 48);
            wceVar.w(z4);
            wceVar.w(z4);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) re7Var2, (Object) o7lVar2, (Object) function0, (Object) function1, (Object) function2, (Object) function3, i2, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0400  */
    /* JADX WARN: Code duplicated, block: B:122:0x0446  */
    /* JADX WARN: Code duplicated, block: B:128:0x046d  */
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
    public static final void e(boolean z, Function1 function1, long j2, Function1 function2, List list, Function1 function3, Function0 function0, rk5 rk5Var, int i2) {
        long j3;
        boolean z2;
        pk5 pk5Var;
        boolean zH;
        Object objO0;
        boolean zH2;
        Object objO1;
        boolean zH3;
        Object objO2;
        Function1 function4 = function2;
        vlf vlfVar = vlf.t;
        jy9 jy9Var = jy9.t;
        ia3 ia3Var = jy9.q;
        ia3 ia3Var2 = jy9.o;
        vlf vlfVar2 = vlf.j;
        function1.getClass();
        function4.getClass();
        list.getClass();
        function3.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1667469269);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.g(j2) ? 256 : 128) | (wceVar.j(function4) ? 2048 : 1024) | (wceVar.h(list) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i3 & 1, (i3 & 599187) != 599186)) {
            boolean z3 = (57344 & i3) == 16384;
            Object objO3 = wceVar.o0();
            boolean z4 = z3;
            pk5 pk5Var2 = qk5.a;
            if (z4 || objO3 == pk5Var2) {
                vei veiVarB = a.b();
                veiVarB.addAll(list);
                objO3 = b.d(a.a(veiVarB), vlfVar);
                wceVar.R0(objO3);
            }
            uhl uhlVar = (uhl) objO3;
            int i4 = i3 & 896;
            boolean z5 = i4 == 256;
            Object objO4 = wceVar.o0();
            if (z5 || objO4 == pk5Var2) {
                objO4 = b.d("", vlfVar);
                wceVar.R0(objO4);
            }
            uhl uhlVar2 = (uhl) objO4;
            List list2 = (List) uhlVar.getValue();
            boolean zH4 = ((i3 & 458752) == 131072) | wceVar.h(uhlVar);
            Object objO5 = wceVar.o0();
            Continuation continuation = null;
            if (zH4 || objO5 == pk5Var2) {
                objO5 = new tf8((byte) 0, uhlVar, continuation, function3);
                wceVar.R0(objO5);
            }
            isg.k(wceVar, list2, (Function2) objO5);
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(phw.i(phw.e(l7lVar, 1.0f), 0.0f, ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp * 0.75f, 1), 24.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarF1 = ut3.F0(yg8.n(o7lVarF0, py8.d.d(wceVar), pwt.b(24.0f)), 8.0f);
            x05 x05VarA = v05.a(al6.d, ia3Var2, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF1);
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
            mx8 mx8Var2 = mx8.a;
            vlfVar2.x(bx8.D, "Close", null, new e0g(ia3Var), false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 6) & 234881024) | 197040, 208);
            m(wceVar, 0);
            t(z, function1, ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 0.0f, 13), wceVar, (i3 & 14) | 384 | (i3 & SyslogConstants.LOG_ALERT));
            String str = (String) uhlVar2.getValue();
            String strValueOf = String.valueOf(j2);
            List list3 = (List) uhlVar.getValue();
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    } else if (((wf8) it.next()).e) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            boolean zH5 = wceVar.h(uhlVar2) | ((i3 & 7168) == 2048) | wceVar.h(uhlVar);
            Object objO6 = wceVar.o0();
            if (zH5 || objO6 == pk5Var2) {
                function4 = function2;
                objO6 = new o83(uhlVar2, function4, uhlVar);
                wceVar.R0(objO6);
            } else {
                function4 = function2;
            }
            r(str, strValueOf, z2, (Function1) objO6, ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 0.0f, 13), wceVar, 24576);
            o7l o7lVarE = phw.e(ut3.H0(l7lVar, 0.0f, 8.0f, 1), 1.0f);
            boolean z6 = true;
            uhl uhlVar3 = uhlVar;
            pk5 pk5Var3 = pk5Var2;
            wceVar = wceVar;
            jy9Var.C(o7lVarE, null, 0.0f, wceVar, 6, 6);
            byte b2 = 25;
            j42 j42Var = new j42(8.0f, true, new b31(b2));
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            o7l o7lVarV = szr.V(new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), szr.L(wceVar), 14);
            x05 x05VarA2 = v05.a(j42Var, ia3Var2, wceVar, 6);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarV);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            wceVar.F0(-706468947);
            Iterator it2 = ((List) uhlVar3.getValue()).iterator();
            final int i5 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    iz4.p();
                    throw null;
                }
                wf8 wf8Var = (wf8) next;
                ja3 ja3Var = jy9.m;
                Iterator it3 = it2;
                j42 j42Var2 = new j42(4.0f, true, new b31(b2));
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(j42Var2, ja3Var, wceVar, 54);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE2);
                jk5.j0.getClass();
                vuh vuhVar3 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar3);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                mx8 mx8Var3 = mx8.a;
                x8g x8gVar = bx8.C;
                final uhl uhlVar4 = uhlVar3;
                boolean zH6 = wceVar.h(uhlVar4) | wceVar.f(i5);
                Object objO7 = wceVar.o0();
                if (zH6) {
                    pk5Var = pk5Var3;
                } else {
                    pk5Var = pk5Var3;
                    if (objO7 == pk5Var) {
                    }
                    vlfVar2.x(x8gVar, "Remove response", null, null, false, null, null, null, (Function0) objO7, wceVar, 432, 248);
                    vlf vlfVar3 = vlf.v;
                    String str2 = wf8Var.a;
                    apy apyVar = new apy("URL");
                    uvh uvhVar = new uvh(1.0f, true);
                    zH = wceVar.h(uhlVar4) | wceVar.f(i5);
                    objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new cs((Object) uhlVar4, i5, (byte) 4);
                        wceVar.R0(objO0);
                    }
                    vlfVar3.M(uvhVar, str2, null, null, apyVar, null, false, null, null, null, null, (Function1) objO0, null, null, wceVar, 0, 0, 14316);
                    bx8 bx8Var = bx8.I;
                    boolean z7 = wf8Var.d;
                    zH2 = wceVar.h(uhlVar4) | wceVar.f(i5);
                    objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        final byte b3 = 1;
                        objO1 = new Function0() { // from class: rf8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b4 = b3;
                                int i7 = i5;
                                uhl uhlVar5 = uhlVar4;
                                switch (b4) {
                                    case 0:
                                        List list4 = (List) uhlVar5.getValue();
                                        ArrayList arrayList = new ArrayList();
                                        int i8 = 0;
                                        for (Object obj : list4) {
                                            int i9 = i8 + 1;
                                            if (i8 < 0) {
                                                iz4.p();
                                                throw null;
                                            }
                                            if (i8 != i7) {
                                                arrayList.add(obj);
                                            }
                                            i8 = i9;
                                        }
                                        uhlVar5.setValue(arrayList);
                                        return Unit.a;
                                    case 1:
                                        ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar5.getValue());
                                        arrayListO0.set(i7, wf8.a((wf8) arrayListO0.get(i7), null, 0L, !((wf8) arrayListO0.get(i7)).d, false, 23));
                                        uhlVar5.setValue(CollectionsKt.M0(arrayListO0));
                                        return Unit.a;
                                    default:
                                        ArrayList arrayListO1 = CollectionsKt.O0((List) uhlVar5.getValue());
                                        arrayListO1.set(i7, wf8.a((wf8) arrayListO1.get(i7), null, 0L, false, !((wf8) arrayListO1.get(i7)).e, 15));
                                        uhlVar5.setValue(CollectionsKt.M0(arrayListO1));
                                        return Unit.a;
                                }
                            }
                        };
                        wceVar.R0(objO1);
                    }
                    w(bx8Var, z7, (Function0) objO1, wceVar, 0);
                    ex8 ex8Var = ex8.r;
                    boolean z8 = wf8Var.e;
                    zH3 = wceVar.h(uhlVar4) | wceVar.f(i5);
                    objO2 = wceVar.o0();
                    if (zH3 || objO2 == pk5Var) {
                        final byte b4 = 2;
                        objO2 = new Function0() { // from class: rf8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                byte b5 = b4;
                                int i7 = i5;
                                uhl uhlVar5 = uhlVar4;
                                switch (b5) {
                                    case 0:
                                        List list4 = (List) uhlVar5.getValue();
                                        ArrayList arrayList = new ArrayList();
                                        int i8 = 0;
                                        for (Object obj : list4) {
                                            int i9 = i8 + 1;
                                            if (i8 < 0) {
                                                iz4.p();
                                                throw null;
                                            }
                                            if (i8 != i7) {
                                                arrayList.add(obj);
                                            }
                                            i8 = i9;
                                        }
                                        uhlVar5.setValue(arrayList);
                                        return Unit.a;
                                    case 1:
                                        ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar5.getValue());
                                        arrayListO0.set(i7, wf8.a((wf8) arrayListO0.get(i7), null, 0L, !((wf8) arrayListO0.get(i7)).d, false, 23));
                                        uhlVar5.setValue(CollectionsKt.M0(arrayListO0));
                                        return Unit.a;
                                    default:
                                        ArrayList arrayListO1 = CollectionsKt.O0((List) uhlVar5.getValue());
                                        arrayListO1.set(i7, wf8.a((wf8) arrayListO1.get(i7), null, 0L, false, !((wf8) arrayListO1.get(i7)).e, 15));
                                        uhlVar5.setValue(CollectionsKt.M0(arrayListO1));
                                        return Unit.a;
                                }
                            }
                        };
                        wceVar.R0(objO2);
                    }
                    w(ex8Var, z8, (Function0) objO2, wceVar, 0);
                    wceVar.w(true);
                    uhlVar3 = uhlVar4;
                    pk5Var3 = pk5Var;
                    i5 = i6;
                    z6 = true;
                    it2 = it3;
                    b2 = 25;
                }
                final byte b5 = 0;
                objO7 = new Function0() { // from class: rf8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b5;
                        int i7 = i5;
                        uhl uhlVar5 = uhlVar4;
                        switch (b6) {
                            case 0:
                                List list4 = (List) uhlVar5.getValue();
                                ArrayList arrayList = new ArrayList();
                                int i8 = 0;
                                for (Object obj : list4) {
                                    int i9 = i8 + 1;
                                    if (i8 < 0) {
                                        iz4.p();
                                        throw null;
                                    }
                                    if (i8 != i7) {
                                        arrayList.add(obj);
                                    }
                                    i8 = i9;
                                }
                                uhlVar5.setValue(arrayList);
                                return Unit.a;
                            case 1:
                                ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar5.getValue());
                                arrayListO0.set(i7, wf8.a((wf8) arrayListO0.get(i7), null, 0L, !((wf8) arrayListO0.get(i7)).d, false, 23));
                                uhlVar5.setValue(CollectionsKt.M0(arrayListO0));
                                return Unit.a;
                            default:
                                ArrayList arrayListO1 = CollectionsKt.O0((List) uhlVar5.getValue());
                                arrayListO1.set(i7, wf8.a((wf8) arrayListO1.get(i7), null, 0L, false, !((wf8) arrayListO1.get(i7)).e, 15));
                                uhlVar5.setValue(CollectionsKt.M0(arrayListO1));
                                return Unit.a;
                        }
                    }
                };
                wceVar.R0(objO7);
                vlfVar2.x(x8gVar, "Remove response", null, null, false, null, null, null, (Function0) objO7, wceVar, 432, 248);
                vlf vlfVar4 = vlf.v;
                String str3 = wf8Var.a;
                apy apyVar2 = new apy("URL");
                uvh uvhVar2 = new uvh(1.0f, true);
                zH = wceVar.h(uhlVar4) | wceVar.f(i5);
                objO0 = wceVar.o0();
                if (zH) {
                    objO0 = new cs((Object) uhlVar4, i5, (byte) 4);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new cs((Object) uhlVar4, i5, (byte) 4);
                    wceVar.R0(objO0);
                }
                vlfVar4.M(uvhVar2, str3, null, null, apyVar2, null, false, null, null, null, null, (Function1) objO0, null, null, wceVar, 0, 0, 14316);
                bx8 bx8Var2 = bx8.I;
                boolean z9 = wf8Var.d;
                zH2 = wceVar.h(uhlVar4) | wceVar.f(i5);
                objO1 = wceVar.o0();
                if (zH2) {
                    final byte b6 = 1;
                    objO1 = new Function0() { // from class: rf8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b7 = b6;
                            int i7 = i5;
                            uhl uhlVar5 = uhlVar4;
                            switch (b7) {
                                case 0:
                                    List list4 = (List) uhlVar5.getValue();
                                    ArrayList arrayList = new ArrayList();
                                    int i8 = 0;
                                    for (Object obj : list4) {
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        if (i8 != i7) {
                                            arrayList.add(obj);
                                        }
                                        i8 = i9;
                                    }
                                    uhlVar5.setValue(arrayList);
                                    return Unit.a;
                                case 1:
                                    ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO0.set(i7, wf8.a((wf8) arrayListO0.get(i7), null, 0L, !((wf8) arrayListO0.get(i7)).d, false, 23));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO0));
                                    return Unit.a;
                                default:
                                    ArrayList arrayListO1 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO1.set(i7, wf8.a((wf8) arrayListO1.get(i7), null, 0L, false, !((wf8) arrayListO1.get(i7)).e, 15));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO1));
                                    return Unit.a;
                            }
                        }
                    };
                    wceVar.R0(objO1);
                } else {
                    final byte b7 = 1;
                    objO1 = new Function0() { // from class: rf8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b8 = b7;
                            int i7 = i5;
                            uhl uhlVar5 = uhlVar4;
                            switch (b8) {
                                case 0:
                                    List list4 = (List) uhlVar5.getValue();
                                    ArrayList arrayList = new ArrayList();
                                    int i8 = 0;
                                    for (Object obj : list4) {
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        if (i8 != i7) {
                                            arrayList.add(obj);
                                        }
                                        i8 = i9;
                                    }
                                    uhlVar5.setValue(arrayList);
                                    return Unit.a;
                                case 1:
                                    ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO0.set(i7, wf8.a((wf8) arrayListO0.get(i7), null, 0L, !((wf8) arrayListO0.get(i7)).d, false, 23));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO0));
                                    return Unit.a;
                                default:
                                    ArrayList arrayListO1 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO1.set(i7, wf8.a((wf8) arrayListO1.get(i7), null, 0L, false, !((wf8) arrayListO1.get(i7)).e, 15));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO1));
                                    return Unit.a;
                            }
                        }
                    };
                    wceVar.R0(objO1);
                }
                w(bx8Var2, z9, (Function0) objO1, wceVar, 0);
                ex8 ex8Var2 = ex8.r;
                boolean z10 = wf8Var.e;
                zH3 = wceVar.h(uhlVar4) | wceVar.f(i5);
                objO2 = wceVar.o0();
                if (zH3) {
                    final byte b8 = 2;
                    objO2 = new Function0() { // from class: rf8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b9 = b8;
                            int i7 = i5;
                            uhl uhlVar5 = uhlVar4;
                            switch (b9) {
                                case 0:
                                    List list4 = (List) uhlVar5.getValue();
                                    ArrayList arrayList = new ArrayList();
                                    int i8 = 0;
                                    for (Object obj : list4) {
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        if (i8 != i7) {
                                            arrayList.add(obj);
                                        }
                                        i8 = i9;
                                    }
                                    uhlVar5.setValue(arrayList);
                                    return Unit.a;
                                case 1:
                                    ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO0.set(i7, wf8.a((wf8) arrayListO0.get(i7), null, 0L, !((wf8) arrayListO0.get(i7)).d, false, 23));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO0));
                                    return Unit.a;
                                default:
                                    ArrayList arrayListO1 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO1.set(i7, wf8.a((wf8) arrayListO1.get(i7), null, 0L, false, !((wf8) arrayListO1.get(i7)).e, 15));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO1));
                                    return Unit.a;
                            }
                        }
                    };
                    wceVar.R0(objO2);
                } else {
                    final byte b9 = 2;
                    objO2 = new Function0() { // from class: rf8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b10 = b9;
                            int i7 = i5;
                            uhl uhlVar5 = uhlVar4;
                            switch (b10) {
                                case 0:
                                    List list4 = (List) uhlVar5.getValue();
                                    ArrayList arrayList = new ArrayList();
                                    int i8 = 0;
                                    for (Object obj : list4) {
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            iz4.p();
                                            throw null;
                                        }
                                        if (i8 != i7) {
                                            arrayList.add(obj);
                                        }
                                        i8 = i9;
                                    }
                                    uhlVar5.setValue(arrayList);
                                    return Unit.a;
                                case 1:
                                    ArrayList arrayListO0 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO0.set(i7, wf8.a((wf8) arrayListO0.get(i7), null, 0L, !((wf8) arrayListO0.get(i7)).d, false, 23));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO0));
                                    return Unit.a;
                                default:
                                    ArrayList arrayListO1 = CollectionsKt.O0((List) uhlVar5.getValue());
                                    arrayListO1.set(i7, wf8.a((wf8) arrayListO1.get(i7), null, 0L, false, !((wf8) arrayListO1.get(i7)).e, 15));
                                    uhlVar5.setValue(CollectionsKt.M0(arrayListO1));
                                    return Unit.a;
                            }
                        }
                    };
                    wceVar.R0(objO2);
                }
                w(ex8Var2, z10, (Function0) objO2, wceVar, 0);
                wceVar.w(true);
                uhlVar3 = uhlVar4;
                pk5Var3 = pk5Var;
                i5 = i6;
                z6 = true;
                it2 = it3;
                b2 = 25;
            }
            boolean z11 = z6;
            pk5 pk5Var4 = pk5Var3;
            uhl uhlVar5 = uhlVar3;
            wceVar.w(false);
            wceVar.w(z11);
            jy9Var.C(phw.e(ut3.H0(l7lVar, 0.0f, 8.0f, z11 ? 1 : 0), 1.0f), null, 0.0f, wceVar, 6, 6);
            mx8 mx8Var4 = mx8.a;
            x8g x8gVar2 = bx8.g;
            o7l e0gVar = new e0g(ia3Var);
            boolean zH7 = wceVar.h(uhlVar5) | wceVar.h(uhlVar2) | (i4 == 256);
            Object objO8 = wceVar.o0();
            if (zH7 || objO8 == pk5Var4) {
                j3 = j2;
                objO8 = new tb2(j3, uhlVar5, uhlVar2);
                wceVar.R0(objO8);
            } else {
                j3 = j2;
            }
            vlfVar2.x(x8gVar2, "Add response", "Add response", e0gVar, false, null, null, null, (Function0) objO8, wceVar, 432, 240);
            wceVar.w(true);
        } else {
            j3 = j2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sf8(z, function1, j3, function4, list, function3, function0, i2);
        }
    }

    public static final void f(List list, rk5 rk5Var, int i2) {
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1092098190);
        int i3 = (wceVar.h(list) ? 4 : 2) | i2;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.e(l7lVar, 1.0f), pwt.b(y29.D));
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarI, m09.d.d(wceVar), bb20.k), y29.E);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-1549324788);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                e250.h(pair, wceVar, 0);
                if (pair.equals(CollectionsKt.d0(list))) {
                    wceVar.F0(-392254175);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-392328172);
                    jwo.t(l7lVar, y29.E, wceVar, false);
                }
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d01(list, i2, b2);
        }
    }

    public static final void g(tfg tfgVar, zb30 zb30Var, tfg tfgVar2, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        wa1 wa1Var;
        tfg tfgVar3 = tfgVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1482886440);
        int i3 = i2 | (wceVar2.h(tfgVar) ? 4 : 2) | (wceVar2.h(zb30Var) ? 32 : 16) | (wceVar2.h(tfgVar3) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            long jD = xz8.d.d(wceVar2);
            long jD2 = e19.d.d(wceVar2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var4);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var5);
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 66.0f);
            boolean zG = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | wceVar2.g(jD) | wceVar2.g(jD2);
            Object objO0 = wceVar2.o0();
            if (zG || objO0 == qk5.a) {
                wa1Var = wa1Var2;
                pg3 pg3Var = new pg3(tfgVar, zb30Var, jD, jD2, (byte) 2);
                wceVar2.R0(pg3Var);
                objO0 = pg3Var;
            } else {
                wa1Var = wa1Var2;
            }
            e78.d(wceVar2, yg8.y(o7lVarG, (Function1) objO0));
            zfx.b.getClass();
            boolean z = false;
            rj3.a(yg8.n(phw.g(phw.e(ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13), 1.0f), 1.0f), hz8.d.d(wceVar2), bb20.k), wceVar2, 0);
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(ofjVar, jy9.l, wceVar2, 6);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar2, wa1Var4, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var5);
            wceVar2.F0(1185774094);
            tfgVar3 = tfgVar2;
            for (qf1 qf1Var : tfgVar3.b) {
                vlf vlfVar = vlf.u;
                boolean z2 = z;
                uiy uiyVar = uiy.Size50;
                toy toyVarT = p9q.T(qf1Var, uiyVar, wceVar2, 48);
                mx8 mx8Var2 = zfx.a;
                wce wceVar3 = wceVar2;
                vlfVar.t(toyVarT, uiyVar, null, false, null, null, null, l29.d, null, null, 0, 0, null, 0, wceVar3, 48, 0, 32508);
                z = z2;
                wceVar2 = wceVar3;
            }
            wceVar = wceVar2;
            jwo.r(wceVar, z, true, true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) tfgVar, (Object) zb30Var, (Object) tfgVar3, (Object) o7lVar, i2, (byte) 6);
        }
    }

    public static final void h(int i2, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        int i3;
        o7l o7lVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(79398152);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            byte b2 = 14;
            int i5 = i4 & 14;
            boolean z = i5 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new kp5(function1, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            yg8.b(0, 1, wceVar, (Function0) objO0, false);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarO = o41.O(o41.Y(ut3.J0(o7lVarN, f2, 0.0f, f2, 0.0f, 10)));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            o7l o7lVarN2 = yg8.n(l7lVar, wy8.d.d(wceVar), pwt.a);
            mx8 mx8Var2 = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.subscription_retention_close_content_desc);
            String strD1 = uq50.d0(wceVar, R.string.subscription_retention_close_on_click_label);
            boolean z2 = i5 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new kp5(function1, b2);
                wceVar.R0(objO1);
            }
            o7lVar2 = l7lVar;
            vlfVar.r(bx8Var, strD0, strD1, o7lVarN2, false, a8gVar, null, null, (Function0) objO1, wceVar, 196608, 208);
            e78.d(wceVar, phw.g(o7lVar2, 28.0f));
            bx9 bx9Var = biw.a;
            vlf.c.s(false, nw4.b, wceVar, 48, 1);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) function1, (Object) o7lVar2, i2, (byte) 6);
        }
    }

    public static final void i(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-754045843);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            zfx.b.getClass();
            byte b2 = 25;
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31(b2)), jy9.l, wceVar, 0);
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
            x(phw.n(l7lVar, 56.0f), wceVar, 6);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31(b2)), jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            x(phw.g(phw.e(l7lVar, 0.5f), 16.0f), wceVar, 6);
            x(phw.g(phw.e(l7lVar, 1.0f), 32.0f), wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, (byte) 18);
        }
    }

    public static final void j(e1d e1dVar, vhi vhiVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1033285864);
        int i3 = i2 | (wceVar.j(e1dVar) ? 4 : 2) | (wceVar.h(vhiVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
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
            vlf.u.J(new apy("Filter by"), ut3.H0(l7lVar, 0.0f, 8.0f, 1), null, null, null, 0, 0, null, null, null, wceVar, 48, 1020);
            c5q.g(null, null, null, null, 0, 0, szr.K(507377501, wceVar, new vr(e1dVar, vhiVar, (byte) 21)), wceVar, 1572864, 63);
            jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(e1dVar, vhiVar, i2, (byte) 20);
        }
    }

    public static final void k(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1036650648);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7lVar2 = o7lVar;
            function1 = function0;
            dl5.t(function1, o7lVar2, null, null, null, null, 0L, null, wceVar, i3 & 126, 252);
        } else {
            o7lVar2 = o7lVar;
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function1, o7lVar2, i2, (byte) 8);
        }
    }

    public static final void l(o7l o7lVar, o05 o05Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2122105979);
        int i3 = i2 | 6 | (wceVar.h(o05Var) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            long jC = o05Var.c(wceVar);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(yg8.n(l7lVar, jC, ejsVar), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            s(wceVar, 6);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(o7lVar, o05Var, i2, (byte) 15);
        }
    }

    public static final void m(rk5 rk5Var, int i2) {
        vuh vuhVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1005786624);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            byte b2 = 25;
            j42 j42Var = new j42(8.0f, true, new b31(b2));
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 6);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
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
            vlf vlfVar = vlf.u;
            vlfVar.J(new apy("Network response overrides"), null, null, null, viy.Size300, 0, 0, null, null, null, wceVar, 24576, 1006);
            ja3 ja3Var = jy9.m;
            j42 j42Var2 = new j42(8.0f, true, new b31(b2));
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(j42Var2, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                vuhVar = vuhVar2;
                wceVar.o(vuhVar);
            } else {
                vuhVar = vuhVar2;
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.I;
            m8g m8gVar = m8g.Small;
            vuh vuhVar3 = vuhVar;
            ofjVar.o(bx8Var, "Error icon", null, m8gVar, null, wceVar, 3120, 20);
            vlfVar.I(new apy("Returns an error response"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar.w(true);
            j42 j42Var3 = new j42(8.0f, true, new b31((byte) 25));
            o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
            idu iduVarA2 = hdu.a(j42Var3, ja3Var, wceVar, 54);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarE3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar3);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            ofjVar.o(ex8.r, "Long loading icon", null, m8gVar, null, wceVar, 3120, 20);
            vlfVar.I(new apy("Delays the network response"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l07(i2, (byte) 5);
        }
    }

    public static final void n(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        Function0 function1 = function0;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-321718161);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            DisplayMetrics displayMetrics = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics();
            float f2 = ((displayMetrics.heightPixels / displayMetrics.density) / 2.0f) + 32.0f;
            o7lVar2 = l7l.b;
            o7l o7lVarO = o41.O(phw.d(o7lVar2, 1.0f));
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVar2);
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
            o7l o7lVarG = phw.g(phw.e(o7lVar2, 1.0f), f2);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarG);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            bx9 bx9Var = biw.a;
            jy9.G.G(6, wceVar, phw.d(o7lVar2, 1.0f), false);
            o7l o7lVarG2 = phw.g(phw.e(o7lVar2, 1.0f), 32.0f);
            float f3 = y29.n;
            o7l o7lVarI = hzg.i(o7lVarG2, pwt.d(f3, f3, 0.0f, 0.0f, 12));
            mx8 mx8Var = zfx.a;
            rj3.a(fk3.a.a(yg8.n(o7lVarI, py8.d.d(wceVar), bb20.k), jy9.j), wceVar, 0);
            wceVar.w(true);
            o(null, wceVar, 0);
            wceVar.w(true);
            function1 = function0;
            tb20.j(function1, null, null, o41.Y(o7lVar2), wceVar, (i4 & 14) | 432);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function1, o7lVar2, i2, (byte) 11);
        }
    }

    public static final void o(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        jy9 jy9Var = jy9.G;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-472538499);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(phw.e(l7lVar, 1.0f), y29.G, y29.I);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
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
            wceVar.F0(-1214681584);
            for (int i4 = 0; i4 < 3; i4++) {
                bx9 bx9Var = biw.a;
                jy9Var.F(phw.g(phw.e(l7lVar, 1.0f), 24.0f), 0.0f, false, wceVar, 6, 6);
                if (i4 < 2) {
                    wceVar.F0(-600714670);
                    zfx.b.getClass();
                    jwo.t(l7lVar, y29.D, wceVar, false);
                } else {
                    wceVar.F0(-600629141);
                    wceVar.w(false);
                }
            }
            wceVar.w(false);
            e78.d(wceVar, phw.g(l7lVar, y29.I));
            wceVar.F0(-1214668675);
            for (int i5 = 0; i5 < 10; i5++) {
                bx9 bx9Var2 = biw.a;
                jy9Var.F(phw.g(phw.e(l7lVar, 1.0f), 12.0f), 0.0f, false, wceVar, 6, 6);
                zfx.b.getClass();
                e78.d(wceVar, phw.g(l7lVar, y29.C));
            }
            wceVar.w(false);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar2, i2, HttpConstants.CR);
        }
    }

    public static final void p(int i2, rk5 rk5Var, yfg yfgVar, e1i e1iVar, o7l o7lVar, Function0 function0, Function1 function1) {
        int i3;
        e1i e1iVar2;
        Function0 function2;
        yfg yfgVar2;
        Function1 function3;
        yfgVar.getClass();
        Map map = yfgVar.b;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1114298247);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(yfgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(e1iVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            if (!map.isEmpty()) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (!(((ith) ((Map.Entry) it.next()).getValue()).c() instanceof fba)) {
                        k530.l("LayerMenuCheckboxGroup only supports EndContentViewState.Interactive.Checkbox");
                        return;
                    }
                }
            }
            int i4 = (i3 & 14) | ((i3 >> 9) & SyslogConstants.LOG_ALERT);
            int i5 = i3 << 3;
            b(i4 | (i5 & 896) | (i5 & 7168) | (i5 & 57344), wceVar, yfgVar, e1iVar, o7lVar, function0, function1);
            yfgVar2 = yfgVar;
            e1iVar2 = e1iVar;
            function2 = function0;
            function3 = function1;
        } else {
            e1iVar2 = e1iVar;
            function2 = function0;
            yfgVar2 = yfgVar;
            function3 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zsh(yfgVar2, function3, function2, o7lVar, e1iVar2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019e  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:72:0x013f  */
    /* JADX WARN: Code duplicated, block: B:78:0x014b  */
    /* JADX WARN: Code duplicated, block: B:85:0x016c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0173  */
    /* JADX WARN: Code duplicated, block: B:89:0x0175  */
    /* JADX WARN: Code duplicated, block: B:93:0x017f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r9v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r9v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r9v4, types: [wce] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static final void q(imi imiVar, Function0 function0, o7l o7lVar, Function0 function1, ywh ywhVar, rk5 rk5Var, int i2) {
        ?? r9;
        int i3;
        ?? r10;
        pk5 pk5Var;
        pk5 pk5Var2;
        pk5 pk5Var3;
        foj fojVar;
        mmi mmiVar;
        boolean z;
        Object objO0;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO1;
        boolean z5;
        boolean zJ;
        Object objO2;
        imiVar.getClass();
        function0.getClass();
        ?? r11 = (wce) rk5Var;
        r11.H0(-738257840);
        int i4 = i2 | (r11.j(imiVar) ? 4 : 2) | (r11.j(function0) ? 32 : 16) | (r11.h(o7lVar) ? 256 : 128) | (r11.j(function1) ? 2048 : 1024) | (r11.h(ywhVar) ? 16384 : 8192);
        if (r11.t0(i4 & 1, (i4 & 9363) != 9362)) {
            r11.y0();
            if ((i2 & 1) != 0 && !r11.R()) {
                r11.w0();
            }
            r11.x();
            int i5 = i4 & 14;
            boolean z6 = i5 == 4 || r11.j(imiVar);
            Object objO3 = r11.o0();
            pk5 pk5Var4 = qk5.a;
            if (z6 || objO3 == pk5Var4) {
                i3 = i5;
                r10 = 0;
                pk5Var = pk5Var4;
                xef xefVar = new xef(1, imiVar, imi.class, "onCustomRouteUpsellResult", "onCustomRouteUpsellResult(Lcom/qazaqtour/shared/premium/upsell/ui/UpsellResult;)V", 0, (byte) 26);
                r11.R0(xefVar);
                objO3 = xefVar;
            } else {
                i3 = i5;
                r10 = 0;
                pk5Var = pk5Var4;
            }
            foj fojVarV = q2j.V((Function1) ((dfh) objO3), r11, r10);
            nmi nmiVar = (nmi) ut3.d0(imiVar.n, r11, r10).getValue();
            if (nmiVar != null) {
                if (nmiVar instanceof mmi) {
                    r11.F0(1088706851);
                    mmi mmiVar2 = (mmi) nmiVar;
                    tfg tfgVar = mmiVar2.a;
                    boolean z7 = mmiVar2.c;
                    ?? r5 = (i3 == 4 || r11.j(imiVar)) ? 1 : r10;
                    Object objO4 = r11.o0();
                    if (r5 == 0) {
                        pk5Var2 = pk5Var;
                        if (objO4 != pk5Var2) {
                            fojVar = fojVarV;
                            mmiVar = mmiVar2;
                            pk5Var3 = pk5Var2;
                        }
                        dfh dfhVar = (dfh) objO4;
                        vli vliVar = mmiVar.b;
                        if (i3 != 4 || r11.j(imiVar)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objO0 = r11.o0();
                        if (z || objO0 == pk5Var3) {
                            objO0 = new sog(0, imiVar, imi.class, "onShowMoreButtonClicked", "onShowMoreButtonClicked()V", 0, (byte) 25);
                            r11.R0(objO0);
                        }
                        dfh dfhVar2 = (dfh) objO0;
                        if (i3 != 4 || r11.j(imiVar)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i4 & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objO1 = r11.o0();
                        if (z4 || objO1 == pk5Var3) {
                            objO1 = new nwh((Object) r2, (Object) function1, (byte) 8);
                            r11.R0(objO1);
                        }
                        Function1 function2 = (Function1) objO1;
                        Function0 function3 = (Function0) dfhVar2;
                        Function0 function4 = (Function0) dfhVar;
                        if (i3 != 4 || r11.j(r2)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        zJ = z5 | r11.j(fojVar);
                        objO2 = r11.o0();
                        if (zJ || objO2 == pk5Var3) {
                            objO2 = new xfi((Object) r2, (Object) fojVar, (byte) 1);
                            r11.R0(objO2);
                        }
                        tb20.q(tfgVar, vliVar, function0, function2, function3, z7, function4, (Function0) objO2, o7lVar, ywhVar, r11, ((i4 << 3) & 896) | ((i4 << 18) & 234881024) | ((i4 << 15) & 1879048192));
                        ?? r12 = r11;
                        r12.w(false);
                        r9 = r12;
                    } else {
                        pk5Var2 = pk5Var;
                    }
                    fojVar = fojVarV;
                    mmiVar = mmiVar2;
                    pk5Var3 = pk5Var2;
                    sog sogVar = new sog(0, imiVar, imi.class, "onNewCustomListCtaClick", "onNewCustomListCtaClick()V", 0, (byte) 24);
                    r11.R0(sogVar);
                    objO4 = sogVar;
                    dfh dfhVar3 = (dfh) objO4;
                    vli vliVar2 = mmiVar.b;
                    if (i3 != 4) {
                        z = true;
                    } else {
                        z = true;
                    }
                    objO0 = r11.o0();
                    if (z) {
                        objO0 = new sog(0, imiVar, imi.class, "onShowMoreButtonClicked", "onShowMoreButtonClicked()V", 0, (byte) 25);
                        r11.R0(objO0);
                    } else {
                        objO0 = new sog(0, imiVar, imi.class, "onShowMoreButtonClicked", "onShowMoreButtonClicked()V", 0, (byte) 25);
                        r11.R0(objO0);
                    }
                    dfh dfhVar4 = (dfh) objO0;
                    if (i3 != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    if ((i4 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objO1 = r11.o0();
                    if (z4) {
                        objO1 = new nwh((Object) r2, (Object) function1, (byte) 8);
                        r11.R0(objO1);
                    } else {
                        objO1 = new nwh((Object) r2, (Object) function1, (byte) 8);
                        r11.R0(objO1);
                    }
                    Function1 function5 = (Function1) objO1;
                    Function0 function6 = (Function0) dfhVar4;
                    Function0 function7 = (Function0) dfhVar3;
                    if (i3 != 4) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    zJ = z5 | r11.j(fojVar);
                    objO2 = r11.o0();
                    if (zJ) {
                        objO2 = new xfi((Object) r2, (Object) fojVar, (byte) 1);
                        r11.R0(objO2);
                    } else {
                        objO2 = new xfi((Object) r2, (Object) fojVar, (byte) 1);
                        r11.R0(objO2);
                    }
                    tb20.q(tfgVar, vliVar2, function0, function5, function6, z7, function7, (Function0) objO2, o7lVar, ywhVar, r11, ((i4 << 3) & 896) | ((i4 << 18) & 234881024) | ((i4 << 15) & 1879048192));
                    ?? r13 = r11;
                    r13.w(false);
                    r9 = r13;
                } else {
                    pk5 pk5Var5 = pk5Var;
                    if (nmiVar instanceof lmi) {
                        r11.F0(1089607246);
                        p510.y(o7lVar, r11, (i4 >> 6) & 14);
                        r11.w(r10);
                        r9 = r11;
                    } else if (nmiVar instanceof kmi) {
                        r11.F0(1089718908);
                        ?? r3 = (i3 == 4 || r11.j(imiVar)) ? 1 : r10;
                        Object objO5 = r11.o0();
                        if (r3 != 0 || objO5 == pk5Var5) {
                            objO5 = new sog(0, imiVar, imi.class, "onRetryLoadLists", "onRetryLoadLists()V", 0, (byte) 26);
                            r11.R0(objO5);
                        }
                        dl5.m((Function0) ((dfh) objO5), o7lVar, null, null, null, null, 0L, null, r11, (i4 >> 3) & SyslogConstants.LOG_ALERT, 252);
                        r11.w(r10);
                        r9 = r11;
                    }
                }
            }
            throw yjx.p(r11, -796167910, r10);
        }
        r11.w0();
        r9 = r11;
        f6s f6sVarE = r9.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(imiVar, function0, o7lVar, function1, ywhVar, i2, (byte) 1);
        }
    }

    public static final void r(String str, String str2, boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1728142226);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.c, jy9.m, wceVar, 54);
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
            vlf vlfVar = vlf.u;
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            vlfVar.I(new apy("Response delay (ms)"), new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            vlf vlfVar2 = vlf.v;
            apy apyVarF = dpy.f(str2);
            fih fihVar = new fih(0, 3, 0, 123);
            if (0.5f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            float f2 = 0.5f;
            if (0.5f > Float.MAX_VALUE) {
                f2 = Float.MAX_VALUE;
            }
            vlfVar2.M(new uvh(f2, true), str, null, null, apyVarF, null, z, null, fihVar, null, null, function1, null, null, wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 100663296 | ((i3 << 12) & 3670016), (i3 >> 6) & SyslogConstants.LOG_ALERT, 13996);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) str, (Object) str2, z, (b4e) function1, (Object) o7lVar, i2, (byte) 5);
        }
    }

    public static final void s(rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(831177445);
        byte b2 = 0;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            elj eljVarV = shj.V(R.raw.loading_dots, wceVar2, 0);
            rkj rkjVarM = a930.m(eljVarV, false, null, Integer.MAX_VALUE, wceVar2, 958);
            o7l o7lVarO = phw.o(fk3.a.a(l7l.b, jy9.g), 64.0f, 16.0f);
            yh6 yh6Var = ofj.i;
            boolean zH = wceVar2.h(rkjVarM);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new haf(rkjVarM, b2);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            e78.c(eljVarV, (Function0) objO0, o7lVarO, false, false, false, false, null, false, null, null, yh6Var, false, false, null, null, false, wceVar, 0, 48, 129016);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i2, (byte) 18);
        }
    }

    public static final void t(boolean z, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1719904516);
        int i3 = i2 | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.c, jy9.m, wceVar, 54);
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
            vlf.u.I(new apy("Persist overrides"), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
            evg.t.j(z, function1, null, wceVar, i3 & 126, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new og2(z, function1, o7lVar, i2, (byte) 1);
        }
    }

    public static final void u(b7b b7bVar, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1543856753);
        int i3 = (wceVar.j(b7bVar) ? 4 : 2) | i2 | (wceVar.j(function1) ? 32 : 16);
        byte b2 = 0;
        boolean z = true;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Unit unit = Unit.a;
            if ((i3 & 14) != 4 && !wceVar.j(b7bVar)) {
                z = false;
            }
            boolean zJ = wceVar.j(context) | z;
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new v6b(b7bVar, context, (Continuation) null, b2);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            c7b c7bVar = (c7b) ut3.d0(b7bVar.c, wceVar, 0).getValue();
            vhi vhiVar = b7bVar.d;
            c7b c7bVar2 = c7b.e;
            v(c7bVar, function1, vhiVar, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 512);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(b7bVar, function1, i2, (byte) 21);
        }
    }

    public static final void v(c7b c7bVar, Function1 function1, vhi vhiVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(269898237);
        int i3 = i2 | (wceVar.h(c7bVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(vhiVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d("", vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = pqw.b(new ki7(uhlVar, (byte) 6));
                wceVar.R0(objO1);
            }
            chg.y.C(new apy("Experiments Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-1977244192, wceVar, new lb((Object) c7bVar, (Object) vhiVar, function1, objO1, (Object) uhlVar, (byte) 6)), wceVar, 907542528, 190);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(c7bVar, function1, vhiVar, i2, (byte) 17);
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
    public static final void w(x8g x8gVar, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        vlf vlfVar = vlf.j;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(270563528);
        int i3 = i2 | (wceVar.h(x8gVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (z) {
            wceVar.F0(-1295395919);
            vlfVar.G(x8gVar, "Selected action button", null, null, false, a8g.SMALL, null, null, function0, wceVar, 197040 | (i3 & 14) | ((i3 << 18) & 234881024), 216);
            wceVar.w(false);
        } else {
            wceVar.F0(-1295116206);
            vlfVar.x(x8gVar, "Unselected action button", null, null, false, a8g.SMALL, null, null, function0, wceVar, 197040 | (i3 & 14) | ((i3 << 18) & 234881024), 216);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) x8gVar, z, (Object) function0, i2, (byte) 9);
        }
    }

    public static final void x(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1061796169);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            o7lVar2 = o7lVar;
            jy9.G.F(o7lVar2, y29.l, false, wceVar, 6, 4);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar2, i2, (byte) 26);
        }
    }

    public static final void y(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        throw new IndexOutOfBoundsException("Illegal index " + i2 + ", " + str + " expects only non-negative indices");
    }

    public static yi1 z(mcn mcnVar) {
        cj1 cj1Var;
        String apiValue;
        mcnVar.getClass();
        bj1 bj1Var = cj1.Companion;
        ocn ocnVar = mcnVar.a;
        bj1Var.getClass();
        ocnVar.getClass();
        switch (aj1.a[ocnVar.ordinal()]) {
            case 1:
                cj1Var = cj1.SOCIAL_GRAPH;
                break;
            case 2:
                cj1Var = cj1.LIKES;
                break;
            case 3:
                cj1Var = cj1.COMMENTS;
                break;
            case 4:
                cj1Var = cj1.OFF_ROUTE;
                break;
            case 5:
                cj1Var = cj1.LIFELINE;
                break;
            case 6:
                cj1Var = cj1.FEATURES_AND_PROMOTIONS;
                break;
            case 7:
                cj1Var = cj1.TIPS_AND_UPDATES;
                break;
            default:
                cj1Var = null;
                break;
        }
        if (cj1Var == null || (apiValue = cj1Var.getApiValue()) == null) {
            apiValue = "";
        }
        return new yi1(apiValue, mcnVar.b ? "enabled" : "disabled");
    }
}
