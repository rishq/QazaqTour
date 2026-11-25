package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.qazaqtour.model.rpc.response.SyncStatusResponse;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.LineString;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f9j {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object A(int i, m1i m1iVar, e1i e1iVar, Function0 function0, yk6 yk6Var) {
        jav javVar;
        if (yk6Var instanceof jav) {
            javVar = (jav) yk6Var;
            int i2 = javVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                javVar.j = i2 - Level.ALL_INT;
            } else {
                javVar = new jav(yk6Var);
            }
        } else {
            javVar = new jav(yk6Var);
        }
        Object obj = javVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = javVar.j;
        if (i3 == 0) {
            hzg.W(obj);
            ArrayList arrayList = m1iVar.d().e;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (obj2 instanceof w9v) {
                    arrayList2.add(obj2);
                }
            }
            w9v w9vVar = (w9v) CollectionsKt.W(i, arrayList2);
            if (w9vVar == null) {
                return Unit.a;
            }
            int iIndexOf = m1iVar.d().e.indexOf(w9vVar);
            if (iIndexOf >= 0) {
                javVar.h = function0;
                javVar.j = 1;
                if (e1i.i(e1iVar, iIndexOf, javVar) == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function0 = javVar.h;
        hzg.W(obj);
        function0.invoke();
        return Unit.a;
    }

    public static final List B(guy guyVar) {
        if (guyVar == null) {
            return y9a.b;
        }
        if (guyVar instanceof fuy) {
            return a.c(ex0.Dates);
        }
        if (!(guyVar instanceof euy)) {
            k530.a();
            return null;
        }
        vei veiVarB = a.b();
        euy euyVar = (euy) guyVar;
        if (euyVar.a != null) {
            veiVarB.add(ex0.Month);
        }
        if (euyVar.b > 0) {
            veiVarB.add(ex0.Days);
        }
        return a.a(veiVarB);
    }

    public static final ArrayList C(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new ka2((String) entry.getKey(), (String) entry.getValue()));
        }
        return arrayList;
    }

    public static final lyc D(Set set) {
        if (set.size() == 0) {
            return null;
        }
        y4c y4cVar = new y4c("in");
        y4cVar.e(p9d.MapPinType.getKey());
        Set set2 = set;
        ArrayList arrayList = new ArrayList(jz4.q(10, set2));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(((c9k) it.next()).name());
        }
        y4cVar.i(arrayList);
        Unit unit = Unit.a;
        return new lyc((Value) y4cVar.c());
    }

    public static String E(a20 a20Var) {
        int i;
        String str;
        if (a20Var != null) {
            if (a20Var instanceof q10) {
                i = ((q10) a20Var).a;
                str = "D";
            } else if (a20Var instanceof t10) {
                i = ((t10) a20Var).a;
                str = "M";
            } else if (a20Var instanceof w10) {
                i = ((w10) a20Var).a;
                str = "W";
            } else if (a20Var instanceof z10) {
                i = ((z10) a20Var).a;
                str = "Y";
            }
            return "P".concat(fbu.f(i, str));
        }
        k530.a();
        return null;
    }

    public static final zcp F(k9p k9pVar) {
        if (k9pVar instanceof i9p) {
            return new zcp(new pm9(un9.a, yg8.e0(((i9p) k9pVar).b)));
        }
        if (k9pVar instanceof j9p) {
            tn9 tn9Var = tn9.a;
            return new zcp(new pm9(tn9Var, tn9Var));
        }
        k530.a();
        return null;
    }

    public static final ArrayList G(qu00 qu00Var) {
        ix0 ix0Var;
        ix0 ix0Var2;
        qu00Var.getClass();
        List list = qu00Var.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i = gt00.a[((yw00) it.next()).ordinal()];
            if (i == 1) {
                ix0Var2 = ix0.Easy;
            } else if (i == 2) {
                ix0Var2 = ix0.Moderate;
            } else {
                if (i != 3) {
                    k530.a();
                    return null;
                }
                ix0Var2 = ix0.Hard;
            }
            arrayList.add(ix0Var2);
        }
        List list2 = qu00Var.c;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            int i2 = gt00.b[((zw00) it2.next()).ordinal()];
            if (i2 == 1) {
                ix0Var = ix0.DogFriendly;
            } else if (i2 == 2) {
                ix0Var = ix0.KidFriendly;
            } else if (i2 == 3) {
                ix0Var = ix0.PopularTrails;
            } else if (i2 == 4) {
                ix0Var = ix0.HiddenGems;
            } else {
                if (i2 != 5) {
                    k530.a();
                    return null;
                }
                ix0Var = ix0.EpicViews;
            }
            arrayList2.add(ix0Var);
        }
        return CollectionsKt.s0(arrayList, arrayList2);
    }

    public static final r320 H(SyncStatusResponse syncStatusResponse) {
        List<Long> newIds = syncStatusResponse.getNewIds();
        if (newIds == null) {
            newIds = y9a.b;
        }
        List<Long> list = newIds;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new l220(((Number) it.next()).longValue()));
        }
        List<Long> updatedIds = syncStatusResponse.getUpdatedIds();
        if (updatedIds == null) {
            updatedIds = y9a.b;
        }
        List<Long> list2 = updatedIds;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new l220(((Number) it2.next()).longValue()));
        }
        List<Long> deletedIds = syncStatusResponse.getDeletedIds();
        if (deletedIds == null) {
            deletedIds = y9a.b;
        }
        List<Long> list3 = deletedIds;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(new l220(((Number) it3.next()).longValue()));
        }
        return new r320(arrayList, arrayList2, arrayList3);
    }

    public static final yho I(rho rhoVar, vok vokVar, qlo qloVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        vokVar.getClass();
        qloVar.getClass();
        if (!(rhoVar instanceof pho)) {
            if (!(rhoVar instanceof qho)) {
                k530.a();
                return null;
            }
            ArrayList<gc20> arrayList3 = ((qho) rhoVar).b;
            ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
            for (gc20 gc20Var : arrayList3) {
                arrayList4.add(new hc20(gc20Var.a, gc20Var.b));
            }
            return new xho(arrayList4, qloVar);
        }
        pho phoVar = (pho) rhoVar;
        ArrayList<d05> arrayList5 = phoVar.b;
        ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
        for (d05 d05Var : arrayList5) {
            arrayList6.add(new l3f(d05Var.a, d05Var.b));
        }
        c0f c0fVar = phoVar.c;
        if (c0fVar != null) {
            int i = 0;
            if (c0fVar instanceof n3f) {
                int i2 = zho.a[vokVar.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        k530.a();
                        return null;
                    }
                    wb10 wb10Var = ((n3f) c0fVar).j;
                    ArrayList<vb10> arrayList7 = wb10Var.b;
                    arrayList2 = new ArrayList(jz4.q(10, arrayList7));
                    for (vb10 vb10Var : arrayList7) {
                        arrayList2.add(new o3f(rr4.h(gmk.b(vb10Var.b), wb10Var.a), vb10Var.a));
                    }
                } else if (qloVar == qlo.SnowDepthOverlay) {
                    wb10 wb10Var2 = ((n3f) c0fVar).k;
                    ArrayList arrayList8 = wb10Var2.b;
                    arrayList = new ArrayList(jz4.q(10, arrayList8));
                    for (Object obj : arrayList8) {
                        int i3 = i + 1;
                        if (i < 0) {
                            iz4.p();
                            throw null;
                        }
                        vb10 vb10Var2 = (vb10) obj;
                        int iB = gmk.b(vb10Var2.b);
                        arrayList.add(new o3f(i == 0 ? iB + ServerSentEventKt.SPACE + wb10Var2.a : String.valueOf(iB), vb10Var2.a));
                        i = i3;
                    }
                } else {
                    wb10 wb10Var3 = ((n3f) c0fVar).k;
                    ArrayList<vb10> arrayList9 = wb10Var3.b;
                    arrayList2 = new ArrayList(jz4.q(10, arrayList9));
                    for (vb10 vb10Var3 : arrayList9) {
                        arrayList2.add(new o3f(rr4.h(gmk.b(vb10Var3.b), wb10Var3.a), vb10Var3.a));
                    }
                }
                return new vho(arrayList6, arrayList2, phoVar.d, qloVar);
            }
            if (c0fVar instanceof m3f) {
                List list = ((m3f) c0fVar).j;
                List list2 = list;
                arrayList = new ArrayList(jz4.q(10, list2));
                for (Object obj2 : list2) {
                    int i4 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    arrayList.add(new o3f((String) obj2, i / (list.size() - 1.0f)));
                    i = i4;
                }
            }
            arrayList2 = arrayList;
            return new vho(arrayList6, arrayList2, phoVar.d, qloVar);
        }
        k530.a();
        return null;
    }

    public static final b610 J(b610 b610Var) {
        b610Var.getClass();
        int i = c610.a[b610Var.ordinal()];
        if (i == 1) {
            return b610.DisplayTranslatedText;
        }
        if (i == 2) {
            return b610.DisplayOriginalText;
        }
        k530.a();
        return null;
    }

    public static final long K(pz00 pz00Var) {
        Iterator it = pz00Var.e.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((nz00) it.next()).d.size();
        }
        return size;
    }

    public static final String L(t7a t7aVar, StackTraceElement[] stackTraceElementArr) {
        List listR = w52.R(200, stackTraceElementArr);
        ArrayList arrayList = new ArrayList(jz4.q(10, listR));
        Iterator it = listR.iterator();
        while (it.hasNext()) {
            arrayList.add(((StackTraceElement) it.next()).toString());
        }
        List listM0 = CollectionsKt.M0(arrayList);
        return c7a.a.c(new a52(gdx.a, (byte) 0), listM0);
    }

    public static float M(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long N(String str) {
        int i = vi50.a;
        String[] strArrSplit = str.split("\\.", 2);
        long j = 0;
        for (String str2 : strArrSplit[0].split(ServerSentEventKt.COLON, -1)) {
            j = (j * 60) + Long.parseLong(str2);
        }
        long j2 = j * 1000;
        if (strArrSplit.length == 2) {
            String strTrim = strArrSplit[1].trim();
            if (strTrim.length() != 3) {
                k530.l("Expected 3 decimal places, got: ".concat(strTrim));
                return 0L;
            }
            j2 += Long.parseLong(strTrim);
        }
        return j2 * 1000;
    }

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, String str) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1903667237);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, o7lVar, null, o29.d, uiyVar, 2, 1, null, null, null, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 1794048, 0, 900);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(str, o7lVar, i, (byte) 7);
        }
    }

    public static final void b(u3w u3wVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1436816023);
        int i2 = (wceVar.h(u3wVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            x8g x8gVar = u3wVar.d;
            if (x8gVar == null) {
                wceVar.F0(1747919212);
                wceVar.w(false);
            } else {
                wceVar.F0(1747919213);
                ofj.p.o(x8gVar, null, null, m8g.ExtraSmall, u3wVar.e, wceVar, 3120, 4);
                wceVar.w(false);
            }
            List listJ = iz4.j(u3wVar.b, u3wVar.c);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listJ) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            a(0, wceVar, new uvh(1.0f, false), CollectionsKt.b0(arrayList, " · ", null, null, null, 62));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(u3wVar, i, (byte) 18);
        }
    }

    public static final void c(int i, rk5 rk5Var, o7l o7lVar, String str, Function0 function0, boolean z) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(811574851);
        int i2 = i | 6 | (wceVar.i(z) ? 32 : 16) | (wceVar.h(str) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            fb20 fb20Var = fb20.n;
            l7l l7lVar = l7l.b;
            fb20Var.w(z, function0, phw.e(l7lVar, 1.0f), false, al6.h, null, false, szr.K(2030697779, wceVar, new v94(str, (byte) 10)), wceVar, ((i2 >> 3) & 14) | 12607488 | ((i2 >> 6) & SyslogConstants.LOG_ALERT), SyslogConstants.LOG_AUDIT);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zr6(o7lVar2, z, str, function0, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:112:0x021e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0230  */
    /* JADX WARN: Code duplicated, block: B:118:0x029f  */
    /* JADX WARN: Code duplicated, block: B:121:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:130:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[LOOP:0: B:67:0x00cd->B:131:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:80:0x012e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:86:0x014f  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v31, types: [com.mapbox.geojson.Feature] */
    public static final void d(tfg tfgVar, String str, boolean z, fuq fuqVar, duh duhVar, rk5 rk5Var, int i, int i2) {
        String id;
        boolean z2;
        int i3;
        int iOrdinal;
        int i4;
        int i5;
        int i6;
        boolean z3;
        boolean z4;
        fuq fuqVar2;
        String str2;
        boolean z5;
        duh duhVar2;
        f6s f6sVarE;
        Throwable th;
        fuq fuqVar3;
        fuq fuqVar4;
        int i7;
        duh duhVar3;
        ArrayList arrayList;
        Iterator it;
        boolean zHasNext;
        Throwable th2;
        Iterator it2;
        String str3;
        int i8;
        boolean z6;
        Object objO0;
        pk5 pk5Var;
        String str4;
        boolean zH;
        Object objO1;
        xje xjeVar;
        Object objO2;
        Object objD;
        ybi ybiVar;
        gf30 gf30Var;
        String strV;
        double d;
        ArrayList arrayList2;
        Iterator it3;
        int i9;
        Object next;
        int i10;
        LineString lineStringR;
        String str5;
        ?? P;
        Iterator it4;
        tfgVar.getClass();
        List list = tfgVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2047571386);
        int i11 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                id = str;
                int i12 = wceVar.h(id) ? 32 : 16;
                i11 |= i12;
            } else {
                id = str;
            }
            i11 |= i12;
        } else {
            id = str;
        }
        int i13 = i2 & 4;
        if (i13 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i11 |= wceVar.i(z2) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                i5 = i11 | 3072;
            } else {
                if (fuqVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = fuqVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i5 = i11 | i4;
            }
            i6 = i5 | 24576;
            z3 = true;
            if ((i6 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i6 & 1, z4)) {
                wceVar.y0();
                th = null;
                if ((i & 1) != 0 || wceVar.R()) {
                    if ((i2 & 2) != 0) {
                        id = osh.Default.getId();
                        i6 &= -113;
                    }
                    if (i13 != 0) {
                        z2 = true;
                    }
                    if (i3 != 0) {
                        fuqVar3 = fuq.Default;
                    } else {
                        fuqVar3 = fuqVar;
                    }
                    fuqVar4 = fuqVar3;
                    i7 = i6;
                    duhVar3 = new duh(null, 3);
                } else {
                    wceVar.w0();
                    if ((i2 & 2) != 0) {
                        i6 &= -113;
                    }
                    fuqVar4 = fuqVar;
                    i7 = i6;
                    duhVar3 = duhVar;
                }
                wceVar.x();
                if (!list.isEmpty()) {
                    it4 = list.iterator();
                    while (it4.hasNext()) {
                        if (((y2u) it4.next()).d) {
                            z3 = false;
                            break;
                        }
                    }
                }
                arrayList = new ArrayList();
                it = list.iterator();
                while (true) {
                    zHasNext = it.hasNext();
                    th2 = th;
                    it2 = it;
                    str3 = "line_color";
                    if (zHasNext) {
                        i8 = i7;
                        z6 = z2;
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                        }
                        str4 = (String) objO0;
                        zH = wceVar.h(th2);
                        objO1 = wceVar.o0();
                        if (zH || objO1 == pk5Var) {
                            objO1 = new xje(str4);
                            Unit unit = Unit.a;
                            wceVar.R0(objO1);
                        }
                        xjeVar = (xje) objO1;
                        xjeVar.j(new lje(new hfj(arrayList)));
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            wceVar.R0(id);
                            objO2 = id;
                        }
                        String str6 = (String) objO2;
                        objD = d6e.d(986585308, -492369756, wceVar);
                        if (objD == pk5Var) {
                            objD = new ybi();
                            wceVar.R0(objD);
                        }
                        wceVar.w(false);
                        ybiVar = (ybi) objD;
                        ((nqw) ybiVar.r).setValue(new s05((Value) e78.y("line_color")));
                        ((nqw) ybiVar.X).setValue(new rl9((Value) e78.y("line_width")));
                        ((nqw) ybiVar.L).setValue(new rl9((Value) e78.y("line_opacity")));
                        ((nqw) ybiVar.m).setValue(new s05((Value) e78.y("border_color")));
                        ((nqw) ybiVar.p).setValue(new rl9((Value) e78.y("border_width")));
                        ybiVar.c(wbi.c);
                        ybiVar.b(t9i.c);
                        duhVar3.getClass();
                        gf30Var = duhVar3.a;
                        if (gf30Var != null) {
                            ((nqw) ybiVar.a0).setValue(new ujj((long) gf30Var.a));
                        }
                        Unit unit2 = Unit.a;
                        yqk.l(xjeVar, str6, ybiVar, wceVar, 56);
                        wceVar.w(false);
                        if (z6) {
                            wceVar.F0(2076376762);
                            o(xjeVar, fuqVar4, gsh.Default.getId(), wceVar, (i8 >> 6) & SyslogConstants.LOG_ALERT, 0);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(2076605480);
                            wceVar.w(false);
                        }
                        duhVar2 = duhVar3;
                        str2 = id;
                        fuqVar2 = fuqVar4;
                        z5 = z6;
                        break;
                    }
                    y2u y2uVar = (y2u) it2.next();
                    Resources resources = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
                    int i14 = i7;
                    ouq ouqVar = y2uVar.c;
                    boolean z7 = z2;
                    boolean z8 = y2uVar.d;
                    String strV2 = z7j.v(ouqVar, resources, ouqVar.getTopColor());
                    strV = z7j.v(ouqVar, resources, ouqVar.getBaseColor());
                    if (!z3 || z8) {
                        d = 1.0d;
                    } else {
                        d = 0.4d;
                    }
                    tfg tfgVar2 = y2uVar.b;
                    arrayList2 = new ArrayList();
                    it3 = tfgVar2.b.iterator();
                    i9 = 0;
                    while (it3.hasNext()) {
                        next = it3.next();
                        i10 = i9 + 1;
                        if (i9 >= 0) {
                            iz4.p();
                            throw th2;
                        }
                        lineStringR = u2j.R((cuq) next);
                        Iterator it5 = it3;
                        if (lineStringR != null || (P = s7j.P(lineStringR)) == 0) {
                            str5 = str3;
                            strV = strV;
                            P = th2;
                        } else {
                            P.addStringProperty(str3, strV2);
                            str5 = str3;
                            P.addNumberProperty("line_width", Double.valueOf(ouqVar.getBaseWidth()));
                            P.addNumberProperty("line_opacity", Double.valueOf(d));
                            P.addStringProperty("border_color", strV);
                            P.addNumberProperty("border_width", Double.valueOf((ouqVar.getBaseWidth() - ouqVar.getTopWidth()) / 2.0d));
                            if (z8) {
                                P.addNumberProperty("index", Integer.valueOf(i9));
                            }
                            if (z3) {
                                P.addNumberProperty("route_index", Integer.valueOf(y2uVar.a));
                            }
                        }
                        if (P != 0) {
                            arrayList2.add(P);
                        }
                        str3 = str5;
                        i9 = i10;
                        it3 = it5;
                        strV = strV;
                    }
                    oz4.w(arrayList, arrayList2);
                    it = it2;
                    i7 = i14;
                    z2 = z7;
                    th = th2;
                }
            } else {
                wceVar.w0();
                fuqVar2 = fuqVar;
                str2 = id;
                z5 = z2;
                duhVar2 = duhVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new abb(tfgVar, str2, z5, fuqVar2, duhVar2, i, i2);
            }
        }
        i11 |= 384;
        z2 = z;
        i3 = i2 & 8;
        if (i3 != 0) {
            i5 = i11 | 3072;
        } else {
            if (fuqVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = fuqVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i5 = i11 | i4;
        }
        i6 = i5 | 24576;
        z3 = true;
        if ((i6 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i6 & 1, z4)) {
            wceVar.y0();
            th = null;
            if ((i & 1) != 0) {
                if ((i2 & 2) != 0) {
                    id = osh.Default.getId();
                    i6 &= -113;
                }
                if (i13 != 0) {
                    z2 = true;
                }
                if (i3 != 0) {
                    fuqVar3 = fuq.Default;
                } else {
                    fuqVar3 = fuqVar;
                }
                fuqVar4 = fuqVar3;
                i7 = i6;
                duhVar3 = new duh(null, 3);
            } else {
                if ((i2 & 2) != 0) {
                    id = osh.Default.getId();
                    i6 &= -113;
                }
                if (i13 != 0) {
                    z2 = true;
                }
                if (i3 != 0) {
                    fuqVar3 = fuq.Default;
                } else {
                    fuqVar3 = fuqVar;
                }
                fuqVar4 = fuqVar3;
                i7 = i6;
                duhVar3 = new duh(null, 3);
            }
            wceVar.x();
            if (!list.isEmpty()) {
                it4 = list.iterator();
                while (it4.hasNext()) {
                    if (((y2u) it4.next()).d) {
                        z3 = false;
                        break;
                    }
                }
            }
            arrayList = new ArrayList();
            it = list.iterator();
            while (true) {
                zHasNext = it.hasNext();
                th2 = th;
                it2 = it;
                str3 = "line_color";
                if (zHasNext) {
                    i8 = i7;
                    z6 = z2;
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                    }
                    str4 = (String) objO0;
                    zH = wceVar.h(th2);
                    objO1 = wceVar.o0();
                    if (zH) {
                        objO1 = new xje(str4);
                        Unit unit3 = Unit.a;
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new xje(str4);
                        Unit unit4 = Unit.a;
                        wceVar.R0(objO1);
                    }
                    xjeVar = (xje) objO1;
                    xjeVar.j(new lje(new hfj(arrayList)));
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        wceVar.R0(id);
                        objO2 = id;
                    }
                    String str7 = (String) objO2;
                    objD = d6e.d(986585308, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new ybi();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    ybiVar = (ybi) objD;
                    ((nqw) ybiVar.r).setValue(new s05((Value) e78.y("line_color")));
                    ((nqw) ybiVar.X).setValue(new rl9((Value) e78.y("line_width")));
                    ((nqw) ybiVar.L).setValue(new rl9((Value) e78.y("line_opacity")));
                    ((nqw) ybiVar.m).setValue(new s05((Value) e78.y("border_color")));
                    ((nqw) ybiVar.p).setValue(new rl9((Value) e78.y("border_width")));
                    ybiVar.c(wbi.c);
                    ybiVar.b(t9i.c);
                    duhVar3.getClass();
                    gf30Var = duhVar3.a;
                    if (gf30Var != null) {
                        ((nqw) ybiVar.a0).setValue(new ujj((long) gf30Var.a));
                    }
                    Unit unit5 = Unit.a;
                    yqk.l(xjeVar, str7, ybiVar, wceVar, 56);
                    wceVar.w(false);
                    if (z6) {
                        wceVar.F0(2076376762);
                        o(xjeVar, fuqVar4, gsh.Default.getId(), wceVar, (i8 >> 6) & SyslogConstants.LOG_ALERT, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(2076605480);
                        wceVar.w(false);
                    }
                    duhVar2 = duhVar3;
                    str2 = id;
                    fuqVar2 = fuqVar4;
                    z5 = z6;
                    break;
                }
                y2u y2uVar2 = (y2u) it2.next();
                Resources resources2 = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
                int i15 = i7;
                ouq ouqVar2 = y2uVar2.c;
                boolean z9 = z2;
                boolean z10 = y2uVar2.d;
                String strV3 = z7j.v(ouqVar2, resources2, ouqVar2.getTopColor());
                strV = z7j.v(ouqVar2, resources2, ouqVar2.getBaseColor());
                if (z3) {
                    d = 1.0d;
                } else {
                    d = 1.0d;
                }
                tfg tfgVar3 = y2uVar2.b;
                arrayList2 = new ArrayList();
                it3 = tfgVar3.b.iterator();
                i9 = 0;
                while (it3.hasNext()) {
                    next = it3.next();
                    i10 = i9 + 1;
                    if (i9 >= 0) {
                        iz4.p();
                        throw th2;
                    }
                    lineStringR = u2j.R((cuq) next);
                    Iterator it6 = it3;
                    if (lineStringR != null) {
                        str5 = str3;
                        strV = strV;
                        P = th2;
                    } else {
                        str5 = str3;
                        strV = strV;
                        P = th2;
                    }
                    if (P != 0) {
                        arrayList2.add(P);
                    }
                    str3 = str5;
                    i9 = i10;
                    it3 = it6;
                    strV = strV;
                }
                oz4.w(arrayList, arrayList2);
                it = it2;
                i7 = i15;
                z2 = z9;
                th = th2;
            }
        } else {
            wceVar.w0();
            fuqVar2 = fuqVar;
            str2 = id;
            z5 = z2;
            duhVar2 = duhVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new abb(tfgVar, str2, z5, fuqVar2, duhVar2, i, i2);
        }
    }

    public static final void e(int i, rk5 rk5Var, Function0 function0, Function1 function1, boolean z) {
        gh5 gh5VarK;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2041947071);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i3 = z ? R.string.navigator_offline_remind_me_dialog_reminder_sent_cta : R.string.navigator_offline_remind_me_dialog_get_reminder_cta;
            ss4 ss4Var = ss4.i;
            bpy bpyVar = new bpy(R.string.navigator_offline_remind_me_dialog_title);
            bpy bpyVar2 = new bpy(R.string.navigator_offline_remind_me_dialog_body);
            gh5 gh5VarK2 = szr.K(-523031359, wceVar, new rjm(i3, z, function0));
            if (z) {
                wceVar.F0(2024337063);
                wceVar.w(false);
                gh5VarK = null;
            } else {
                wceVar.F0(2024380835);
                gh5VarK = szr.K(-1958026906, wceVar, new de(function1, (byte) 24));
                wceVar.w(false);
            }
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new qhm(function1, (byte) 3);
                wceVar.R0(objO0);
            }
            ss4Var.e(bpyVar, null, bpyVar2, null, gh5VarK2, gh5VarK, null, (Function0) objO0, null, null, wceVar, 24576, 0, 842);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy(z, (Object) function0, (b4e) function1, i, (byte) 22);
        }
    }

    public static final void f(xtn xtnVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-449039278);
        if ((i & 6) == 0) {
            i2 = (wceVar.f(xtnVar == null ? -1 : xtnVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = xtnVar != null;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new s2n((byte) 6);
                wceVar.R0(objO0);
            }
            ipa ipaVarA = bpa.p(1, (Function1) objO0).a(bpa.f(null, 3));
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new s2n((byte) 7);
                wceVar.R0(objO1);
            }
            j740.g(z, o7lVar, ipaVarA, bpa.t(1, (Function1) objO1).a(bpa.g(null, 3)), null, szr.K(2060481658, wceVar, new sbe(xtnVar, function0, (byte) 28)), wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 200064, 16);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) xtnVar, (Object) function0, (Object) o7lVar, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x01a7  */
    public static final void g(final long j, final Function0 function0, final Function1 function1, final Function0 function2, o7l o7lVar, dyz dyzVar, rk5 rk5Var, final int i, final int i2) {
        int i3;
        int i4;
        final o7l o7lVar2;
        final dyz dyzVar2;
        boolean z;
        dzp dzpVar;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1415558015);
        if ((i & 6) == 0) {
            i3 = (wceVar.g(j) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        int i5 = i3 | 24576;
        int i6 = i2 & 32;
        if (i6 != 0) {
            i4 = i3 | 221184;
        } else {
            i4 = (wceVar.f(dyzVar == null ? -1 : dyzVar.ordinal()) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | i5;
        }
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            dyz dyzVar3 = i6 != 0 ? dyz.Unknown : dyzVar;
            String strValueOf = String.valueOf(j);
            boolean z2 = (i4 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new jc8(j, (byte) 26);
                wceVar.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            wceVar.G0(-83599083);
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            juf jufVarA = z0v.A(ol20VarA, wceVar);
            fgl fglVarF = ol20VarA instanceof ijf ? cvt.F(((ijf) ol20VarA).getDefaultViewModelCreationExtras(), function3) : cvt.F(fw6.b, function3);
            wceVar.G0(1729797275);
            Class<dzp> cls = dzp.class;
            bl20 bl20VarK0 = x9j.k0(dzp.class, ol20VarA, strValueOf, jufVarA, fglVarF, wceVar);
            wceVar.w(false);
            wceVar.w(false);
            final dzp dzpVar2 = (dzp) bl20VarK0;
            boolean zJ = wceVar.j(dzpVar2);
            Object objO1 = wceVar.o0();
            byte b = 3;
            Continuation continuation = null;
            if (zJ || objO1 == pk5Var) {
                objO1 = new sno(dzpVar2, continuation, b);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, dzpVar2, (Function2) objO1);
            uhl uhlVarU = hvo.u(dzpVar2.s, wceVar, 0);
            uhl uhlVarU2 = hvo.u(dzpVar2.j, wceVar, 0);
            uhl uhlVarU3 = hvo.u(dzpVar2.v, wceVar, 0);
            ea1 ea1Var = (ea1) wceVar.n(lm5.s);
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            boolean zJ2 = wceVar.j(dzpVar2);
            int i7 = i4 & SyslogConstants.LOG_ALERT;
            boolean z3 = zJ2 | (i7 == 32);
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new agm((Object) dzpVar2, (Object) function0, (byte) 22);
                wceVar.R0(objO2);
            }
            foj fojVarV = q2j.V((Function1) objO2, wceVar, 0);
            boolean z4 = ((pxp) uhlVarU2.getValue()) instanceof nxp;
            Object[] objArr = new Object[0];
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new ryp((byte) 0);
                wceVar.R0(objO3);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO3, wceVar, 48);
            if (((izp) uhlVarU.getValue()) instanceof gzp) {
                izp izpVar = (izp) uhlVarU.getValue();
                izpVar.getClass();
                if ((izpVar instanceof hzp) || ((izpVar instanceof gzp) && ((gzp) izpVar).d.b.isEmpty())) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = wceVar.i(z) | wceVar.j(dzpVar2) | ((i4 & 458752) == 131072);
            Object objO4 = wceVar.o0();
            if (zI || objO4 == pk5Var) {
                objO4 = new xko(z, dzpVar2, dyzVar3, (Continuation) null);
                wceVar.R0(objO4);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO4);
            izp izpVar2 = (izp) uhlVarU.getValue();
            izpVar2.getClass();
            if ((izpVar2 instanceof hzp) || ((izpVar2 instanceof gzp) && ((gzp) izpVar2).d.b.isEmpty())) {
                final dyz dyzVar4 = dyzVar3;
                wceVar.F0(1396543181);
                mcj.i((i4 >> 3) & 14, wceVar, null, function0);
                wceVar.w(false);
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: syp
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            f9j.g(j, function0, function1, function2, l7l.b, dyzVar4, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            wceVar.F0(1396623905);
            wceVar.w(false);
            izp izpVar3 = (izp) uhlVarU.getValue();
            boolean zJ3 = wceVar.j(dzpVar2) | (i7 == 32);
            Object objO5 = wceVar.o0();
            if (zJ3 || objO5 == pk5Var) {
                final byte b2 = 1;
                objO5 = new Function0() { // from class: pyp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b3 = b2;
                        Function0 function4 = function0;
                        dzp dzpVar3 = dzpVar2;
                        switch (b3) {
                            case 0:
                                dzpVar3.C6();
                                function4.invoke();
                                break;
                            default:
                                e6x e6xVar = dzpVar3.l;
                                e6xVar.getClass();
                                e6xVar.m(null, ww00.a);
                                e6x e6xVar2 = dzpVar3.n;
                                l0q l0qVar = l0q.a;
                                e6xVar2.getClass();
                                e6xVar2.m(null, l0qVar);
                                e6x e6xVar3 = dzpVar3.o;
                                Boolean bool = Boolean.FALSE;
                                e6xVar3.getClass();
                                e6xVar3.m(null, bool);
                                function4.invoke();
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO5);
            }
            Function0 function4 = (Function0) objO5;
            boolean zJ4 = wceVar.j(dzpVar2) | wceVar.j(ea1Var);
            Object objO6 = wceVar.o0();
            if (zJ4 || objO6 == pk5Var) {
                objO6 = new typ(dzpVar2, ea1Var, (byte) 0);
                wceVar.R0(objO6);
            }
            Function1 function5 = (Function1) objO6;
            boolean zJ5 = wceVar.j(dzpVar2) | wceVar.h(uhlVar);
            Object objO7 = wceVar.o0();
            if (zJ5 || objO7 == pk5Var) {
                objO7 = new uyp(dzpVar2, uhlVar, (byte) 0);
                wceVar.R0(objO7);
            }
            Function0 function6 = (Function0) objO7;
            boolean zJ6 = wceVar.j(dzpVar2);
            Object objO8 = wceVar.o0();
            if (zJ6 || objO8 == pk5Var) {
                objO8 = new wyp(1, dzpVar2, cls, "onSetReminderClick", "onSetReminderClick(Ljava/time/LocalDate;)V", 0, (byte) 1);
                wceVar.R0(objO8);
            }
            Function1 function7 = (Function1) ((dfh) objO8);
            boolean zJ7 = wceVar.j(dzpVar2);
            Object objO9 = wceVar.o0();
            if (zJ7 || objO9 == pk5Var) {
                objO9 = new mth(2, dzpVar2, cls, "onCancelReminderClick", "onCancelReminderClick-X-XwN9c(JLjava/time/LocalDate;)V", 0, (byte) 18);
                wceVar.R0(objO9);
            }
            Function2 function8 = (Function2) ((dfh) objO9);
            boolean zJ8 = wceVar.j(dzpVar2);
            Object objO10 = wceVar.o0();
            if (zJ8 || objO10 == pk5Var) {
                dzpVar = dzpVar2;
                objO10 = new xyp(0, dzpVar, cls, "onReminderSetDialogDismiss", "onReminderSetDialogDismiss()V", 0, (byte) 0);
                wceVar.R0(objO10);
            } else {
                dzpVar = dzpVar2;
            }
            Function0 function9 = (Function0) ((dfh) objO10);
            dyz dyzVar5 = dyzVar3;
            final dzp dzpVar3 = dzpVar;
            r9j.m(izpVar3, z4, function4, function5, function6, function7, function8, function9, wceVar, 100663296);
            wceVar = wceVar;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(1397452132);
                izp izpVar4 = (izp) uhlVarU.getValue();
                gzp gzpVar = izpVar4 instanceof gzp ? (gzp) izpVar4 : null;
                k1q k1qVar = gzpVar != null ? gzpVar.e : null;
                boolean zH = wceVar.h(uhlVar);
                Object objO11 = wceVar.o0();
                if (zH || objO11 == pk5Var) {
                    objO11 = new vyp(uhlVar, (byte) 0);
                    wceVar.R0(objO11);
                }
                Function0 function10 = (Function0) objO11;
                boolean zJ9 = wceVar.j(dzpVar3);
                Object objO12 = wceVar.o0();
                if (zJ9 || objO12 == pk5Var) {
                    objO12 = new wyp(1, dzpVar3, cls, "onTripDateClick", "onTripDateClick(Ljava/time/LocalDate;)V", 0, (byte) 0);
                    wceVar.R0(objO12);
                }
                Function1 function11 = (Function1) ((dfh) objO12);
                boolean zJ10 = wceVar.j(dzpVar3);
                Object objO13 = wceVar.o0();
                if (zJ10 || objO13 == pk5Var) {
                    objO13 = new pgp(0, dzpVar3, cls, "onClearTripDateClick", "onClearTripDateClick()V", 0, (byte) 26);
                    wceVar.R0(objO13);
                }
                Function0 function12 = (Function0) ((dfh) objO13);
                boolean zJ11 = wceVar.j(dzpVar3);
                Object objO14 = wceVar.o0();
                if (zJ11 || objO14 == pk5Var) {
                    objO14 = new pgp(0, dzpVar3, cls, "onPreviousMonthClick", "onPreviousMonthClick()V", 0, (byte) 27);
                    wceVar.R0(objO14);
                }
                Function0 function13 = (Function0) ((dfh) objO14);
                boolean zJ12 = wceVar.j(dzpVar3);
                Object objO15 = wceVar.o0();
                if (zJ12 || objO15 == pk5Var) {
                    objO15 = new pgp(0, dzpVar3, cls, "onNextMonthClick", "onNextMonthClick()V", 0, (byte) 28);
                    wceVar.R0(objO15);
                }
                Function0 function14 = (Function0) ((dfh) objO15);
                boolean zH2 = wceVar.h(uhlVar) | wceVar.j(dzpVar3);
                k1q k1qVar2 = k1qVar;
                Object objO16 = wceVar.o0();
                if (zH2 || objO16 == pk5Var) {
                    objO16 = new voi((Object) dzpVar3, (Object) function1, (Object) uhlVar, (byte) 19);
                    wceVar.R0(objO16);
                }
                h1q.e(k1qVar2, function10, function11, function12, function13, function14, (Function1) objO16, wceVar, 0);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1398064289);
                wceVar.w(false);
            }
            Boolean bool = (Boolean) uhlVarU3.getValue();
            bool.getClass();
            boolean zH3 = wceVar.h(uhlVarU3) | wceVar.j(dzpVar3) | wceVar.j(fojVarV) | wceVar.j(context);
            Object objO17 = wceVar.o0();
            if (zH3 || objO17 == pk5Var) {
                objO17 = new zx5(dzpVar3, fojVarV, context, uhlVarU3, null, (byte) 17);
                wceVar.R0(objO17);
            }
            isg.k(wceVar, bool, (Function2) objO17);
            if (((Boolean) hvo.u(dzpVar3.p, wceVar, 0).getValue()).booleanValue()) {
                wceVar.F0(1398357797);
                boolean zJ13 = wceVar.j(dzpVar3) | ((i4 & 7168) == 2048);
                Object objO18 = wceVar.o0();
                if (zJ13 || objO18 == pk5Var) {
                    final byte b3 = 0;
                    objO18 = new Function0() { // from class: pyp
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b3;
                            Function0 function15 = function2;
                            dzp dzpVar4 = dzpVar3;
                            switch (b4) {
                                case 0:
                                    dzpVar4.C6();
                                    function15.invoke();
                                    break;
                                default:
                                    e6x e6xVar = dzpVar4.l;
                                    e6xVar.getClass();
                                    e6xVar.m(null, ww00.a);
                                    e6x e6xVar2 = dzpVar4.n;
                                    l0q l0qVar = l0q.a;
                                    e6xVar2.getClass();
                                    e6xVar2.m(null, l0qVar);
                                    e6x e6xVar3 = dzpVar4.o;
                                    Boolean bool2 = Boolean.FALSE;
                                    e6xVar3.getClass();
                                    e6xVar3.m(null, bool2);
                                    function15.invoke();
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO18);
                }
                Function0 function15 = (Function0) objO18;
                boolean zJ14 = wceVar.j(dzpVar3);
                Object objO19 = wceVar.o0();
                if (zJ14 || objO19 == pk5Var) {
                    objO19 = new pgp(0, dzpVar3, cls, "onNotificationsOffDialogDismiss", "onNotificationsOffDialogDismiss()V", 0, (byte) 29);
                    wceVar.R0(objO19);
                }
                gfj.p(function15, (Function0) ((dfh) objO19), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1398630721);
                wceVar.w(false);
            }
            dyzVar2 = dyzVar5;
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            dyzVar2 = dyzVar;
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new Function2() { // from class: qyp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f9j.g(j, function0, function1, function2, o7lVar2, dyzVar2, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        boolean z4;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-574711248);
        int i2 = i | (wceVar2.h(charSequence) ? 4 : 2) | (wceVar2.h(str) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.i(z2) ? 2048 : 1024) | (wceVar2.i(z3) ? 16384 : 8192) | (wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        byte b = 0;
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(3);
                wceVar2.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            if (z) {
                wceVar2.F0(-1482791678);
                if (!z2 || charSequence == null || StringsKt.T(charSequence)) {
                    wceVar = wceVar2;
                    z4 = false;
                    if (z3) {
                        wceVar.F0(-1482276768);
                        nh60.d(hqwVar.g(), wceVar, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1482228718);
                        wceVar.w(false);
                    }
                } else {
                    wceVar2.F0(-1482731848);
                    cpy woyVar = str != null ? new woy(str) : new apy(charSequence);
                    vlf vlfVar = vlf.u;
                    tiy tiyVar = tiy.Size200;
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new kht(hqwVar, b);
                        wceVar2.R0(objO1);
                    }
                    z4 = false;
                    vlfVar.C(woyVar, tiyVar, o7lVar, null, null, null, 0, 0, (Function1) objO1, wceVar2, ((i2 >> 9) & 896) | 100663344, 0, 760);
                    wceVar = wceVar2;
                    wceVar.w(false);
                }
                wceVar.w(z4);
            } else {
                wceVar = wceVar2;
                wceVar.F0(-1482222766);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new c54(charSequence, str, z, z2, z3, o7lVar, i);
        }
    }

    public static final void i(lj7 lj7Var, lf7 lf7Var, rk5 rk5Var, int i) {
        wce wceVar;
        wa1 wa1Var;
        pk5 pk5Var;
        wa1 wa1Var2;
        kdu kduVar;
        l7l l7lVar;
        qa0 qa0Var;
        boolean z;
        l7l l7lVar2;
        float f;
        lf7 lf7Var2 = lf7Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1834929756);
        int i2 = (wceVar2.h(lj7Var) ? 4 : 2) | i | (wceVar2.h(lf7Var2) ? 32 : 16);
        l7l l7lVar3 = l7l.b;
        int i3 = i2 | (wceVar2.h(l7lVar3) ? 256 : 128);
        byte b = 1;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d("", vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var2) {
                objO1 = pqw.b(new kmt(uhlVar, b));
                wceVar2.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            boolean zH = wceVar2.h((String) uhlVar.getValue());
            Object objO2 = wceVar2.o0();
            if (zH || objO2 == pk5Var2) {
                objO2 = new e64(lf7Var2, lj7Var, uhlVar);
                wceVar2.R0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            o7l o7lVarE = phw.e(l7lVar3, 1.0f);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, f2, 0.0f, 2), 0.0f, 0.0f, 0.0f, f2, 7);
            float f3 = y29.E;
            x05 x05VarA = v05.a(new j42(f3, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var5);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar2, qa0Var2);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var6);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar3);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var3);
            h7z.f(wceVar2, q2qVarP2, wa1Var4);
            u.A(iHashCode2, wceVar2, wa1Var5, wceVar2, qa0Var2);
            h7z.f(wceVar2, o7lVarF2, wa1Var6);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.custom_routes_route_assistant_feedback_modal_title);
            riy riyVar = riy.Size300;
            kdu kduVar2 = kdu.a;
            vlfVar.y(bpyVar, kduVar2.a(1.0f, l7lVar3, true), null, null, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar2, R.string.close_button_content_description);
            String strD1 = uq50.d0(wceVar2, R.string.close_button_content_description);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z2 = i4 == 32;
            Object objO3 = wceVar2.o0();
            if (z2 || objO3 == pk5Var2) {
                wa1Var = wa1Var5;
                pk5Var = pk5Var2;
                wa1Var2 = wa1Var3;
                kduVar = kduVar2;
                l7lVar = l7lVar3;
                qa0Var = qa0Var2;
                objO3 = new pbs(0, lf7Var, lf7.class, "onRouteAssistantFeedbackModalCancel", "onRouteAssistantFeedbackModalCancel()V", 0, (byte) 23);
                wceVar2.R0(objO3);
            } else {
                wa1Var2 = wa1Var3;
                kduVar = kduVar2;
                l7lVar = l7lVar3;
                qa0Var = qa0Var2;
                wa1Var = wa1Var5;
                pk5Var = pk5Var2;
            }
            vlfVar2.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) ((dfh) objO3), wceVar2, 196608, 216);
            wceVar2.w(true);
            vlf vlfVar3 = vlf.v;
            String str = (String) r26.getValue();
            tiy tiyVar = tiy.Size200;
            bpy bpyVar2 = new bpy(R.string.custom_routes_route_assistant_feedback_modal_placeholder);
            fih fihVar = new fih(0, 1, 1, 115);
            l7l l7lVar4 = l7lVar;
            o7l o7lVarE2 = phw.e(l7lVar4, 1.0f);
            Object objO4 = wceVar2.o0();
            pk5 pk5Var3 = pk5Var;
            if (objO4 == pk5Var3) {
                objO4 = new hip(uhlVar, (byte) 23);
                wceVar2.R0(objO4);
            }
            vlfVar3.L(o7lVarE2, null, str, bpyVar2, fihVar, null, 5, tiyVar, false, (Function1) objO4, null, null, wceVar2, 113246214, 6, 6730);
            e78.d(wceVar2, phw.g(l7lVar4, f2));
            idu iduVarA2 = hdu.a(new j42(f3, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, l7lVar4);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA2, wa1Var2);
            h7z.f(wceVar2, q2qVarP3, wa1Var4);
            u.A(iHashCode3, wceVar2, wa1Var, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var6);
            jy9 jy9Var = jy9.r;
            bpy bpyVar3 = new bpy(R.string.cancel);
            boolean z3 = i4 == 32;
            Object objO5 = wceVar2.o0();
            if (z3 || objO5 == pk5Var3) {
                lf7Var2 = lf7Var;
                z = true;
                l7lVar2 = l7lVar4;
                f = 1.0f;
                objO5 = new pbs(0, lf7Var2, lf7.class, "onRouteAssistantFeedbackModalCancel", "onRouteAssistantFeedbackModalCancel()V", 0, (byte) 24);
                wceVar2.R0(objO5);
            } else {
                lf7Var2 = lf7Var;
                z = true;
                l7lVar2 = l7lVar4;
                f = 1.0f;
            }
            l7l l7lVar5 = l7lVar2;
            kdu kduVar3 = kduVar;
            boolean z4 = z;
            jy9Var.y(bpyVar3, null, (Function0) ((dfh) objO5), kduVar3.a(f, l7lVar5, z), null, false, false, null, null, 0, 0, wceVar2, 48, 4080);
            jy9Var.E(new bpy(R.string.custom_routes_route_assistant_feedback_modal_submit), null, function0, kduVar3.a(f, l7lVar5, z4), null, ((Boolean) w5xVar.getValue()).booleanValue(), false, null, null, 0, 0, wceVar2, 48, 4048);
            wceVar = wceVar2;
            wceVar.w(z4);
            wceVar.w(z4);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(lj7Var, lf7Var2, i, (byte) 12);
        }
    }

    public static final void j(lj7 lj7Var, lf7 lf7Var, o7l o7lVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2079472828);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lj7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(lf7Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            w2l.k.N0(szr.K(-1452913184, wceVar, new xun(lj7Var, lf7Var)), null, function1, 0L, wceVar, ((i3 >> 3) & 896) | 24582);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) lj7Var, (Object) lf7Var, o7lVar2, (Object) function1, i, (byte) 2);
        }
    }

    public static final void k(jpu jpuVar, iou iouVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        Object sfsVar;
        pk5 pk5Var;
        wa1 wa1Var;
        String str;
        int i3;
        e1i e1iVar;
        trw trwVar;
        boolean z;
        jpuVar.getClass();
        String str2 = jpuVar.b;
        iouVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-999154111);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(jpuVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(iouVar) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d(Boolean.TRUE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            trw trwVar2 = (trw) wceVar.n(lm5.q);
            String strD0 = uq50.d0(wceVar, R.string.saved_search_hint);
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            boolean zH = wceVar.h(e1iVarA);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var2) {
                objO1 = new psn(e1iVarA, null, b);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, str2, (Function2) objO1);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarI = o41.I(o41.O(a930.o(yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k))));
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var2 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var2);
            wa1 wa1Var3 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var4 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var4);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var5 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var5);
            a3v a3vVar = new a3v(isg.H(new cpy[0]), dpy.f(strD0));
            String str3 = jpuVar.b;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z2 = i5 == 32;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var2) {
                pk5Var = pk5Var2;
                wa1Var = wa1Var3;
                str = strD0;
                i3 = i5;
                e1iVar = e1iVarA;
                trwVar = trwVar2;
                sfsVar = new sfs(1, iouVar, iou.class, "onQueryChanged", "onQueryChanged(Ljava/lang/String;)V", 0, (byte) 28);
                wceVar.R0(sfsVar);
            } else {
                trwVar = trwVar2;
                wa1Var = wa1Var3;
                i3 = i5;
                pk5Var = pk5Var2;
                str = strD0;
                sfsVar = objO2;
                e1iVar = e1iVarA;
            }
            dfh dfhVar = (dfh) sfsVar;
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarG0 = ut3.G0(l7lVar, f, f);
            boolean zH2 = wceVar.h(str);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = new nln(str, (byte) 18);
                wceVar.R0(objO3);
            }
            o7l o7lVarC = yhv.c(o7lVarG0, false, (Function1) objO3);
            Function1 function1 = (Function1) dfhVar;
            boolean z3 = i3 == 32;
            Object objO4 = wceVar.o0();
            if (z3 || objO4 == pk5Var) {
                objO4 = new lju(r4, (byte) 6);
                wceVar.R0(objO4);
            }
            Function0 function0 = (Function0) objO4;
            Object objO5 = wceVar.o0();
            if (objO5 == pk5Var) {
                objO5 = new mcu((byte) 4);
                wceVar.R0(objO5);
            }
            Function0 function2 = (Function0) objO5;
            boolean zH3 = wceVar.h(trwVar) | (i3 == 32);
            Object objO6 = wceVar.o0();
            if (zH3 || objO6 == pk5Var) {
                objO6 = new ngr(trwVar, iouVar, (byte) 23);
                wceVar.R0(objO6);
            }
            Function0 function3 = (Function0) objO6;
            boolean zH4 = wceVar.h(trwVar);
            Object objO7 = wceVar.o0();
            if (zH4 || objO7 == pk5Var) {
                objO7 = new lju(trwVar, (byte) 7);
                wceVar.R0(objO7);
            }
            Function0 function4 = (Function0) objO7;
            Object objO8 = wceVar.o0();
            if (objO8 == pk5Var) {
                objO8 = new hip(uhlVar, (byte) 25);
                wceVar.R0(objO8);
            }
            Function1 function5 = (Function1) objO8;
            Object objO9 = wceVar.o0();
            if (objO9 == pk5Var) {
                objO9 = new mcu((byte) 5);
                wceVar.R0(objO9);
            }
            int i6 = i3;
            pk5 pk5Var3 = pk5Var;
            trw trwVar3 = trwVar;
            isi.C(a3vVar, str3, zBooleanValue, function1, function0, function2, function3, function4, function5, (Function0) objO9, 1.0f, true, o7lVarC, true, wceVar, 806882304, 1600950, 0);
            wceVar = wceVar;
            o7l o7lVarE = phw.e(new uvh(1.0f, true), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var2);
            h7z.f(wceVar, q2qVarP2, wa1Var);
            u.A(iHashCode2, wceVar, wa1Var4, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var5);
            ipu ipuVar = jpuVar.c;
            if (Intrinsics.f(ipuVar, fpu.a)) {
                wceVar.F0(-761570861);
                boolean z4 = i6 == 32;
                Object objO10 = wceVar.o0();
                if (z4 || objO10 == pk5Var3) {
                    vau vauVar = new vau(0, iouVar, iou.class, "onRetryClick", "onRetryClick()V", 0, (byte) 24);
                    wceVar.R0(vauVar);
                    objO10 = vauVar;
                }
                dl5.m((Function0) ((dfh) objO10), null, null, null, null, null, 0L, null, wceVar, 0, 254);
                wceVar.w(false);
            } else {
                if (Intrinsics.f(ipuVar, gpu.a)) {
                    wceVar.F0(-761567177);
                    mgr.b(fk3.a.a(l7lVar, jy9.g), l29.d.d(wceVar), 0.0f, 0L, 0, wceVar, 0, 28);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    if (!(ipuVar instanceof hpu)) {
                        throw yjx.p(wceVar, -761571750, false);
                    }
                    wceVar.F0(-761557938);
                    if (!((hpu) ipuVar).a.b.isEmpty() || StringsKt.T(str2)) {
                        wceVar.F0(-2133152076);
                        boolean zJ = ((i4 & 14) == 4) | wceVar.j(ipuVar) | wceVar.h(trwVar3) | (i6 == 32);
                        Object objO11 = wceVar.o0();
                        if (zJ || objO11 == pk5Var3) {
                            z = true;
                            wbl wblVar = new wbl(jpuVar, ipuVar, trwVar3, iouVar, (byte) 16);
                            wceVar.R0(wblVar);
                            objO11 = wblVar;
                        } else {
                            z = true;
                        }
                        p45.d(null, e1iVar, null, null, null, null, false, null, (Function1) objO11, wceVar, 0, 509);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        bti.j(yjx.h(-2133445212, R.string.shared_search_no_results_title, wceVar), new bpy(R.string.shared_search_no_results_description), null, wceVar, 0, 4);
                        wceVar.w(false);
                        z = true;
                    }
                    wceVar.w(false);
                }
                wceVar.w(z);
                wceVar.w(z);
                o7lVar2 = l7lVar;
            }
            z = true;
            wceVar.w(z);
            wceVar.w(z);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 10, i, o7lVar2, (Object) jpuVar, (Object) iouVar);
        }
    }

    public static final void l(e1i e1iVar, m1i m1iVar, o7l o7lVar, aso asoVar, y3e y3eVar, y3e y3eVar2, l42 l42Var, Function1 function1, Integer num, boolean z, Function0 function0, rk5 rk5Var, int i, int i2) {
        int i3;
        Function1 function2;
        int i4;
        aso asoVar2;
        boolean z2;
        m1i m1iVar2 = m1iVar;
        Integer num2 = num;
        m1iVar2.getClass();
        y3eVar.getClass();
        y3eVar2.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1676013681);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(e1iVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? wceVar.h(m1iVar2) : wceVar.j(m1iVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if ((i & 24576) == 0) {
            i5 |= wceVar.j(y3eVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i5 |= wceVar.j(y3eVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i5 |= wceVar.h(l42Var) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            function2 = function1;
            i5 |= wceVar.j(function2) ? 8388608 : 4194304;
        } else {
            function2 = function1;
        }
        if ((i & 100663296) == 0) {
            i5 |= wceVar.h(num2) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i5 |= wceVar.i(z) ? 536870912 : 268435456;
        }
        int i6 = i5;
        if ((i2 & 6) == 0) {
            i4 = i2 | (wceVar.j(function0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (wceVar.t0(i6 & 1, ((i6 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            cso csoVarM = ut3.M(3, 0.0f, 0.0f);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kmt(uhlVar, (byte) 5);
                wceVar.R0(objO1);
            }
            int i7 = i6 & 14;
            zvz.o(e1iVar, (Function0) objO1, wceVar, i7 | 48);
            if (m1iVar2.c() > 1) {
                wceVar.F0(1129592386);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar.F0(1129560735);
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new sqw();
                        wceVar.R0(objO2);
                    }
                    sqw sqwVar = (sqw) objO2;
                    u7e u7eVar = (u7e) wceVar.n(q5j.a);
                    l8i l8iVar = (l8i) wceVar.n(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                    isg.f(l8iVar, new iae(u7eVar, l8iVar, sqwVar, function2, (byte) 4), wceVar);
                    nqf nqfVar = new nqf(e1iVar, sqwVar, null, m1iVar2, (byte) 1);
                    m1iVar2 = m1iVar2;
                    isg.k(wceVar, e1iVar, nqfVar);
                    z2 = false;
                    wceVar.w(false);
                } else {
                    z2 = false;
                    wceVar.F0(1129824049);
                    wceVar.w(false);
                }
                int i8 = i6 & SyslogConstants.LOG_ALERT;
                boolean z3 = ((i6 & 57344) == 16384) | ((i8 == 32 || ((i6 & 64) != 0 && wceVar.j(m1iVar2))) ? true : z2) | ((i6 & 458752) == 131072);
                Object objO3 = wceVar.o0();
                if (z3 || objO3 == pk5Var) {
                    wbl wblVar = new wbl(m1iVar2, uhlVar, y3eVar, y3eVar2, (byte) 18);
                    wceVar.R0(wblVar);
                    objO3 = wblVar;
                }
                int i9 = i6 >> 6;
                p45.d(o7lVar, e1iVar, csoVarM, l42Var, null, null, false, null, (Function1) objO3, wceVar, (i9 & 57344) | (i9 & 14) | ((i6 << 3) & SyslogConstants.LOG_ALERT) | ((i6 >> 3) & 896), 488);
                csoVarM = csoVarM;
                Boolean boolValueOf = Boolean.valueOf(z);
                boolean z4 = ((i6 & 1879048192) == 536870912) | ((i6 & 234881024) == 67108864) | (i8 == 32 || ((i6 & 64) != 0 && wceVar.j(m1iVar))) | (i7 == 4) | ((i4 & 14) == 4);
                Object objO4 = wceVar.o0();
                if (z4 || objO4 == pk5Var) {
                    iav iavVar = new iav(num, z, m1iVar, e1iVar, function0, null);
                    num2 = num;
                    wceVar.R0(iavVar);
                    objO4 = iavVar;
                } else {
                    num2 = num;
                }
                isg.m(num2, boolValueOf, (Function2) objO4, wceVar);
                wceVar.w(false);
            } else {
                wceVar.F0(1131544177);
                wceVar.w(false);
            }
            asoVar2 = csoVarM;
        } else {
            wceVar.w0();
            asoVar2 = asoVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hav(e1iVar, m1iVar, o7lVar, asoVar2, y3eVar, y3eVar2, l42Var, function1, num2, z, function0, i, i2);
        }
    }

    public static final void m(u3w u3wVar, boolean z, o7l o7lVar, rwv rwvVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        rwv rwvVarB;
        rwv rwvVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-675290327);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(u3wVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                rwvVarB = rwvVar;
                int i4 = wceVar.h(rwvVarB) ? 2048 : 1024;
                i3 |= i4;
            } else {
                rwvVarB = rwvVar;
            }
            i3 |= i4;
        } else {
            rwvVarB = rwvVar;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(gh5Var) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                zfx.b.getClass();
                rwvVarB = pwt.b(y29.m);
                i3 &= -7169;
            }
            rwv rwvVar3 = rwvVarB;
            wceVar.x();
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), z, null, szr.K(-1618359841, wceVar, new xjr((Object) o7lVar, (Object) rwvVar3, (Object) u3wVar, (Object) gh5Var, (byte) 22)), wceVar, 3072 | (i3 & SyslogConstants.LOG_ALERT), 4);
            rwvVar2 = rwvVar3;
        } else {
            wceVar.w0();
            rwvVar2 = rwvVarB;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v73(u3wVar, z, o7lVar, rwvVar2, gh5Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    public static final void n(ybx ybxVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        bbt bbtVar;
        bbt bbtVar2;
        o7l o7lVarM;
        ybxVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1781752459);
        int i2 = i | (wceVar.f(ybxVar.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            if (z) {
                mx8 mx8Var = zfx.a;
                bbtVar = yz8.d;
            } else if (ybxVar == ybx.Past) {
                mx8 mx8Var2 = zfx.a;
                bbtVar = wy8.d;
            } else {
                mx8 mx8Var3 = zfx.a;
                bbtVar = d19.d;
            }
            if (z) {
                bbtVar2 = null;
            } else if (ybxVar == ybx.Present) {
                bbtVar2 = cz8.d;
            } else if (ybxVar == ybx.Future) {
                bbtVar2 = gz8.d;
            } else {
                bbtVar2 = null;
            }
            ufx ufxVar = z ? uz8.d : r29.d;
            owt owtVarB = pwt.b(10.0f);
            float f = y29.t;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(hzg.i(phw.n(l7lVar, f), owtVarB), bbtVar.a(wceVar, 0).a, bb20.k);
            if (bbtVar2 == null) {
                wceVar.F0(-1312323486);
                wceVar.w(false);
                o7lVarM = null;
            } else {
                wceVar.F0(-1312323485);
                o7lVarM = uq50.m(l7lVar, 1.0f, bbtVar2.a(wceVar, 0).a, owtVarB);
                wceVar.w(false);
            }
            if (o7lVarM == null) {
                o7lVarM = l7lVar;
            }
            o7l o7lVarV = a930.v(o7lVarN.d(o7lVarM), null, function0, 3);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarV);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var4 = mx8.a;
            ofjVar.o(cx8.r, null, null, m8g.ExtraSmall, ufxVar, wceVar, 3120, 4);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv((Object) ybxVar, z, (Object) function0, (Object) o7lVar2, i, (byte) 2);
        }
    }

    public static final void o(xje xjeVar, fuq fuqVar, String str, rk5 rk5Var, int i, int i2) {
        int i3;
        String id;
        fuqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1997742895);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(xjeVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.f(fuqVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                id = str;
                int i4 = wceVar.h(id) ? 256 : 128;
                i3 |= i4;
            } else {
                id = str;
            }
            i3 |= i4;
        } else {
            id = str;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                int i5 = i2 & 4;
            } else if ((i2 & 4) != 0) {
                id = gsh.Default.getId();
            }
            wceVar.x();
            uex uexVarR = wgj.R("chevron", fuqVar.getIconImageResId(), null, null, null, null, wceVar, 6, 124);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                wceVar.R0(id);
                objO0 = id;
            }
            String str2 = (String) objO0;
            Object objD = d6e.d(830656548, -492369756, wceVar);
            if (objD == pk5Var) {
                objD = new cyx();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            cyx cyxVar = (cyx) objD;
            ((nqw) cyxVar.e).setValue(new peg(uexVarR));
            ((nqw) cyxVar.d).setValue(new lg3(true));
            ((nqw) cyxVar.b).setValue(new lg3(true));
            ((nqw) cyxVar.k).setValue(new rl9(fuqVar.getRotation()));
            eyx eyxVar = eyx.c;
            eyxVar.getClass();
            ((nqw) cyxVar.s).setValue(eyxVar);
            ((nqw) cyxVar.u).setValue(new rl9(50.0d));
            Unit unit = Unit.a;
            e9j.z(xjeVar, str2, cyxVar, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        String str3 = id;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 9, i, i2, (Object) xjeVar, (Object) fuqVar, (Object) str3);
        }
    }

    public static final void p(cyx cyxVar, fjk fjkVar) {
        ((nqw) cyxVar.z).setValue(fjkVar.a);
        ((nqw) cyxVar.P).setValue(fjkVar.d);
        ((nqw) cyxVar.x0).setValue(fjkVar.b);
        cyxVar.c(fjkVar.h);
        ((nqw) cyxVar.A).setValue(fjkVar.c);
        ((nqw) cyxVar.I).setValue(fjkVar.e);
        ((nqw) cyxVar.x).setValue(fjkVar.f);
        ((nqw) cyxVar.B).setValue(fjkVar.g);
    }

    public static final egh q(f5 f5Var, zk5 zk5Var, String str) {
        egh eghVarA = f5Var.a(zk5Var, str);
        if (eghVarA != null) {
            return eghVarA;
        }
        khg.F0(f5Var.c(), str);
        throw null;
    }

    public static final egh r(f5 f5Var, taa taaVar, Object obj) {
        obj.getClass();
        egh eghVarB = f5Var.b(taaVar, obj);
        if (eghVarB != null) {
            return eghVarB;
        }
        ceh cehVarB = tos.a.b(obj.getClass());
        ceh cehVarC = f5Var.c();
        cehVarC.getClass();
        String strA = cehVarB.A();
        if (strA == null) {
            strA = String.valueOf(cehVarB);
        }
        khg.F0(cehVarC, strA);
        throw null;
    }

    public static final fn20 s(zgj zgjVar, en20 en20Var, View view, List list, Pair pair) {
        list.getClass();
        en20Var.getClass();
        zgjVar.getClass();
        return (fn20) gn1.U(h.b, new wxo((Object) view, (Object) zgjVar, (Object) pair, (Object) en20Var, (Object) list, (Continuation) null, (byte) 20));
    }

    public static fn20 t(zgj zgjVar, en20 en20Var, View view, List list, Pair pair) {
        boolean z;
        x42 x42Var = new x42();
        x42Var.addLast(view);
        fn20 fn20Var = null;
        while (!x42Var.isEmpty()) {
            try {
                View view2 = (View) x42Var.removeFirst();
                if (view2 instanceof ViewGroup) {
                    oz4.v(x42Var, new kk20((ViewGroup) view2));
                }
                try {
                    List list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            fn20 fn20VarA = ((gn20) it.next()).a(view2, pair, en20Var);
                            if (fn20VarA == null) {
                                fn20VarA = fn20Var;
                                z = false;
                            } else {
                                if (en20Var != en20.Clickable) {
                                    return fn20VarA;
                                }
                                z = true;
                            }
                            if (z) {
                                fn20Var = fn20VarA;
                                break;
                            }
                            fn20Var = fn20VarA;
                        }
                    }
                } catch (ClassCastException e) {
                    zgjVar.error("Error while locating target in view hierarchy: " + e);
                }
            } catch (NoSuchElementException unused) {
                zgjVar.error("Unable to get view from queue");
            }
        }
        return fn20Var;
    }

    public static final int u(bq8 bq8Var, int i) {
        int iJ;
        int iJ2;
        if (bq8Var.d(bq8Var.j(i))) {
            bq8Var.b(i);
            iJ = i;
            while (iJ != -1 && (bq8Var.h(iJ) || !bq8Var.d(iJ))) {
                iJ = bq8Var.j(iJ);
            }
        } else {
            bq8Var.b(i);
            if (bq8Var.c(i)) {
                if (!bq8Var.e(i) || bq8Var.g(i)) {
                    iJ2 = bq8Var.j(i);
                    iJ = iJ2;
                } else {
                    iJ = i;
                }
            } else if (bq8Var.g(i)) {
                iJ2 = bq8Var.j(i);
                iJ = iJ2;
            } else {
                iJ = -1;
            }
        }
        return iJ == -1 ? i : iJ;
    }

    public static final int v(bq8 bq8Var, int i) {
        int iK;
        int iK2;
        if (bq8Var.h(bq8Var.k(i))) {
            bq8Var.b(i);
            iK = i;
            while (iK != -1 && (!bq8Var.h(iK) || bq8Var.d(iK))) {
                iK = bq8Var.k(iK);
            }
        } else {
            bq8Var.b(i);
            if (bq8Var.g(i)) {
                if (!bq8Var.e(i) || bq8Var.c(i)) {
                    iK2 = bq8Var.k(i);
                    iK = iK2;
                } else {
                    iK = i;
                }
            } else if (bq8Var.c(i)) {
                iK2 = bq8Var.k(i);
                iK = iK2;
            } else {
                iK = -1;
            }
        }
        return iK == -1 ? i : iK;
    }

    public static float w(float f) {
        float f2 = (f * (-1.0f)) % 360.0f;
        return (f2 == 0.0f || Math.signum(f2) == Math.signum(360.0f)) ? f2 : f2 + 360.0f;
    }

    public static MapLayerMenuSheetFragment x(MapOptionsArgs mapOptionsArgs) {
        MapLayerMenuSheetFragment mapLayerMenuSheetFragment = new MapLayerMenuSheetFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("ShowMapOptionsArgs", mapOptionsArgs);
        mapLayerMenuSheetFragment.setArguments(bundle);
        return mapLayerMenuSheetFragment;
    }

    public static o7l y(o7l o7lVar, ypr yprVar) {
        Class<ypr> cls = ypr.class;
        return p45.X(o7lVar, new wpr(new wyp(1, yprVar, cls, "onPull", "onPull$material(F)F", 0, (byte) 15), new y61(2, yprVar, cls, "onRelease", "onRelease$material(F)F", 4, (byte) 16)), null);
    }

    public static final lny z(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        fqd fqdVar = (fqd) wceVar.n(lm5.k);
        j39 j39Var = (j39) wceVar.n(lm5.h);
        huh huhVar = (huh) wceVar.n(lm5.n);
        boolean zH = wceVar.h(fqdVar) | wceVar.h(j39Var) | wceVar.f(huhVar.ordinal()) | wceVar.f(8);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new lny(fqdVar, j39Var, huhVar);
            wceVar.R0(objO0);
        }
        return (lny) objO0;
    }
}
