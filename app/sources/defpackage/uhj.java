package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.ParserException;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.stream.IntStream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class uhj {
    public static final /* synthetic */ int a = 0;
    public static volatile khv b;
    public static final /* synthetic */ int c = 0;
    public static final /* synthetic */ int d = 0;

    public static int A(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    public static final nok B(fdu fduVar, int i, int i2, int i3, int i4, int i5, ook ookVar, List list, jdq[] jdqVarArr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        int i10;
        float f;
        boolean z;
        int iMax;
        int i11;
        int i12;
        int i13;
        int i14;
        List list2 = list;
        long j = i5;
        int i15 = i7 - i6;
        int[] iArr2 = new int[i15];
        int i16 = i6;
        int iMax2 = 0;
        int i17 = 0;
        boolean z2 = false;
        int i18 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (i16 < i7) {
            znk znkVar = (znk) list2.get(i16);
            long j2 = j;
            gdu gduVarJ = uq50.J(znkVar);
            float fL = uq50.L(gduVarJ);
            if (z2) {
                z2 = true;
            } else {
                e78 e78Var = gduVarJ != null ? gduVarJ.c : null;
                if (e78Var != null ? e78Var instanceof bz6 : false) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (fL > 0.0f) {
                f2 += fL;
                i17++;
                i12 = i16;
            } else {
                int i19 = i3 - i18;
                jdq jdqVarS = jdqVarArr[i16];
                if (jdqVarS == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i12 = i16;
                        i13 = i17;
                        i14 = Integer.MAX_VALUE;
                    } else {
                        i12 = i16;
                        i13 = i17;
                        i14 = i19 < 0 ? 0 : i19;
                    }
                    jdqVarS = znkVar.S(fduVar.j(0, i14, i4, false));
                } else {
                    i12 = i16;
                    i13 = i17;
                }
                int i20 = fduVar.i(jdqVarS);
                int iH = fduVar.h(jdqVarS);
                iArr2[i12 - i6] = i20;
                int i21 = i19 - i20;
                if (i21 < 0) {
                    i21 = 0;
                }
                iMin = Math.min(i5, i21);
                i18 += i20 + iMin;
                iMax2 = Math.max(iMax2, iH);
                jdqVarArr[i12] = jdqVarS;
                i17 = i13;
            }
            i16 = i12 + 1;
            j = j2;
        }
        long j3 = j;
        int i22 = i17;
        boolean z3 = true;
        if (i22 == 0) {
            i18 -= iMin;
            i9 = 0;
        } else {
            long j4 = ((long) (i22 - 1)) * j3;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i18)) - j4;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            int i23 = i6;
            while (i23 < i7) {
                jRound -= (long) Math.round(uq50.L(uq50.J((znk) list2.get(i23))) * f3);
                i23++;
                j4 = j4;
            }
            long j5 = j4;
            int i24 = i6;
            int i25 = 0;
            while (i24 < i7) {
                if (jdqVarArr[i24] == null) {
                    znk znkVar2 = (znk) list2.get(i24);
                    gdu gduVarJ2 = uq50.J(znkVar2);
                    float fL2 = uq50.L(gduVarJ2);
                    if (fL2 <= 0.0f) {
                        emg.b("All weights <= 0 should have placeables");
                    }
                    i10 = i24;
                    int iSignum = Long.signum(jRound);
                    f = f3;
                    jRound -= (long) iSignum;
                    int iMax3 = Math.max(0, Math.round(f * fL2) + iSignum);
                    z = z3;
                    jdq jdqVarS2 = znkVar2.S(fduVar.j((!(gduVarJ2 != null ? gduVarJ2.b : z3) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3, iMax3, i4, z));
                    int i26 = fduVar.i(jdqVarS2);
                    int iH2 = fduVar.h(jdqVarS2);
                    iArr2[i10 - i6] = i26;
                    i25 += i26;
                    int iMax4 = Math.max(iMax2, iH2);
                    jdqVarArr[i10] = jdqVarS2;
                    iMax2 = iMax4;
                } else {
                    i10 = i24;
                    f = f3;
                    z = z3;
                }
                list2 = list;
                z3 = z;
                i24 = i10 + 1;
                f3 = f;
            }
            i9 = (int) (((long) i25) + j5);
            int i27 = i3 - i18;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i27) {
                i9 = i27;
            }
        }
        if (z2) {
            int iMax5 = 0;
            iMax = 0;
            for (int i28 = i6; i28 < i7; i28++) {
                jdq jdqVar = jdqVarArr[i28];
                jdqVar.getClass();
                Object objR = jdqVar.r();
                gdu gduVar = objR instanceof gdu ? (gdu) objR : null;
                e78 e78Var2 = gduVar != null ? gduVar.c : null;
                Integer numJ = e78Var2 != null ? e78Var2.j(jdqVar) : null;
                if (numJ != null) {
                    int iIntValue = numJ.intValue();
                    int iH3 = fduVar.h(jdqVar);
                    iMax5 = Math.max(iMax5, iIntValue != Integer.MIN_VALUE ? numJ.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iH3;
                    }
                    iMax = Math.max(iMax, iH3 - iIntValue);
                }
            }
            i11 = iMax5;
        } else {
            iMax = 0;
            i11 = 0;
        }
        int i29 = i18 + i9;
        int iMax6 = Math.max(i29 < 0 ? 0 : i29, i);
        int iMax7 = Math.max(iMax2, Math.max(i2, iMax + i11));
        int[] iArr3 = new int[i15];
        fduVar.f(iMax6, iArr2, iArr3, ookVar);
        return fduVar.g(jdqVarArr, ookVar, i11, iArr3, iMax6, iMax7, iArr, i8, i6, i7);
    }

    public static final nol C(Function1 function1) {
        ool oolVar = new ool();
        function1.invoke(oolVar);
        boolean z = oolVar.b;
        mol molVar = oolVar.a;
        molVar.a = z;
        molVar.b = oolVar.c;
        String str = oolVar.e;
        if (str != null) {
            boolean z2 = oolVar.f;
            boolean z3 = oolVar.g;
            molVar.d = str;
            molVar.c = -1;
            molVar.g = z2;
            molVar.h = z3;
        } else {
            ceh cehVar = oolVar.h;
            if (cehVar != null) {
                boolean z4 = oolVar.f;
                boolean z5 = oolVar.g;
                molVar.e = cehVar;
                molVar.c = -1;
                molVar.g = z4;
                molVar.h = z5;
            } else {
                Object obj = oolVar.i;
                if (obj != null) {
                    boolean z6 = oolVar.f;
                    boolean z7 = oolVar.g;
                    molVar.f = obj;
                    molVar.c = zfj.J(jq6.g0(tos.a.b(obj.getClass())));
                    molVar.d = null;
                    molVar.g = z6;
                    molVar.h = z7;
                } else {
                    int i = oolVar.d;
                    boolean z8 = oolVar.f;
                    boolean z9 = oolVar.g;
                    molVar.c = i;
                    molVar.d = null;
                    molVar.g = z8;
                    molVar.h = z9;
                }
            }
        }
        String str2 = molVar.d;
        if (str2 != null) {
            boolean z10 = molVar.a;
            boolean z11 = molVar.b;
            boolean z12 = molVar.g;
            boolean z13 = molVar.h;
            int i2 = molVar.i;
            int i3 = molVar.j;
            int i4 = molVar.k;
            int i5 = molVar.l;
            int i6 = enl.g;
            nol nolVar = new nol(z10, z11, "android-app://androidx.navigation/".concat(str2).hashCode(), z12, z13, i2, i3, i4, i5);
            nolVar.j = str2;
            return nolVar;
        }
        ceh cehVar2 = molVar.e;
        if (cehVar2 != null) {
            nol nolVar2 = new nol(molVar.a, molVar.b, zfj.J(jq6.g0(cehVar2)), molVar.g, molVar.h, molVar.i, molVar.j, molVar.k, molVar.l);
            nolVar2.k = cehVar2;
            return nolVar2;
        }
        Object obj2 = molVar.f;
        boolean z14 = molVar.a;
        boolean z15 = molVar.b;
        if (obj2 == null) {
            return new nol(z14, z15, molVar.c, molVar.g, molVar.h, molVar.i, molVar.j, molVar.k, molVar.l);
        }
        nol nolVar3 = new nol(z14, z15, zfj.J(jq6.g0(tos.a.b(obj2.getClass()))), molVar.g, molVar.h, molVar.i, molVar.j, molVar.k, molVar.l);
        nolVar3.l = obj2;
        return nolVar3;
    }

    public static Bundle D(String str) {
        Bundle bundle = new Bundle();
        bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
        bundle.putString("0_auth_logger_id", str);
        bundle.putString("3_method", "");
        bundle.putString("2_result", "");
        bundle.putString("5_error_message", "");
        bundle.putString("4_error_code", "");
        bundle.putString("6_extras", "");
        return bundle;
    }

    public static final cn8 E() {
        return new cn8(new ch8(new c6j(hzu.d)));
    }

    public static final zt9 F(int i, f04 f04Var) {
        nf20 nf20Var;
        b49 b49Var;
        f2w f2wVar;
        vkh vkhVar;
        ukh ukhVar;
        zt9 zt9Var = new zt9((byte) 11);
        dkl dklVar = (dkl) f04Var.c;
        of20 of20Var = (of20) f04Var.f;
        dklVar.getClass();
        of20Var.getClass();
        bnr bnrVar = (bnr) CollectionsKt.W(i, of20Var.a);
        nf20 nf20Var2 = nf20.d;
        if (bnrVar == null) {
            f2wVar = null;
        } else {
            Integer numValueOf = (bnrVar.c & 1) == 1 ? Integer.valueOf(bnrVar.d) : null;
            Integer numValueOf2 = (bnrVar.c & 2) == 2 ? Integer.valueOf(bnrVar.e) : null;
            if (numValueOf2 != null) {
                nf20Var = new nf20(numValueOf2.intValue() & 255, (numValueOf2.intValue() >> 8) & 255, (numValueOf2.intValue() >> 16) & 255);
            } else {
                nf20Var = numValueOf != null ? new nf20(numValueOf.intValue() & 7, (numValueOf.intValue() >> 3) & 15, (numValueOf.intValue() >> 7) & ModuleDescriptor.MODULE_VERSION) : nf20Var2;
            }
            zmr zmrVar = bnrVar.f;
            zmrVar.getClass();
            int i2 = mf20.a[zmrVar.ordinal()];
            if (i2 == 1) {
                b49Var = b49.WARNING;
            } else if (i2 == 2) {
                b49Var = b49.ERROR;
            } else {
                if (i2 != 3) {
                    k530.a();
                    return null;
                }
                b49Var = b49.HIDDEN;
            }
            b49 b49Var2 = b49Var;
            Integer numValueOf3 = (bnrVar.c & 8) == 8 ? Integer.valueOf(bnrVar.g) : null;
            String string = (bnrVar.c & 16) == 16 ? dklVar.getString(bnrVar.h) : null;
            anr anrVar = bnrVar.i;
            anrVar.getClass();
            f2wVar = new f2w(nf20Var, anrVar, b49Var2, numValueOf3, string);
        }
        if (f2wVar == null && !f04Var.b) {
            throw new InconsistentKotlinMetadataException("No VersionRequirement with the given id in the table", null);
        }
        anr anrVar2 = f2wVar != null ? (anr) f2wVar.d : null;
        int i3 = anrVar2 == null ? -1 : d1s.c[anrVar2.ordinal()];
        if (i3 == -1) {
            vkhVar = vkh.UNKNOWN;
        } else if (i3 == 1) {
            vkhVar = vkh.LANGUAGE_VERSION;
        } else if (i3 == 2) {
            vkhVar = vkh.COMPILER_VERSION;
        } else {
            if (i3 != 3) {
                k530.a();
                return null;
            }
            vkhVar = vkh.API_VERSION;
        }
        b49 b49Var3 = f2wVar != null ? (b49) f2wVar.e : null;
        int i4 = b49Var3 == null ? -1 : d1s.d[b49Var3.ordinal()];
        if (i4 == -1) {
            ukhVar = ukh.HIDDEN;
        } else if (i4 == 1) {
            ukhVar = ukh.WARNING;
        } else if (i4 != 2) {
            if (i4 != 3) {
                k530.a();
                return null;
            }
            ukhVar = ukh.HIDDEN;
        } else {
            ukhVar = ukh.ERROR;
        }
        vkhVar.getClass();
        zt9Var.c = vkhVar;
        ukhVar.getClass();
        zt9Var.d = ukhVar;
        zt9Var.e = f2wVar != null ? (Integer) f2wVar.f : null;
        zt9Var.f = f2wVar != null ? (String) f2wVar.g : null;
        if (f2wVar != null) {
            nf20Var2 = (nf20) f2wVar.c;
        }
        zt9Var.g = new tkh(nf20Var2.a, nf20Var2.b, nf20Var2.c);
        return zt9Var;
    }

    public static gfz G(lop lopVar, boolean z, boolean z2) throws ParserException {
        byte b2 = 3;
        if (z) {
            S(3, lopVar, false);
        }
        lopVar.x((int) lopVar.q(), StandardCharsets.UTF_8);
        long jQ = lopVar.q();
        String[] strArr = new String[(int) jQ];
        for (int i = 0; i < jQ; i++) {
            strArr[i] = lopVar.x((int) lopVar.q(), StandardCharsets.UTF_8);
        }
        if (z2 && (lopVar.z() & 1) == 0) {
            throw ParserException.a("framing bit expected to be set", null);
        }
        return new gfz(strArr, b2);
    }

    public static final cn8 H(rk5 rk5Var) {
        ch8 ch8VarA = hxw.a(rk5Var);
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(ch8VarA);
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new cn8(ch8VarA);
            wceVar.R0(objO0);
        }
        return (cn8) objO0;
    }

    public static final aq0 I(onx onxVar) {
        onxVar.getClass();
        if (Intrinsics.f(onxVar, mnx.INSTANCE)) {
            return aq0.Plus;
        }
        if (Intrinsics.f(onxVar, lnx.INSTANCE)) {
            return aq0.Peak;
        }
        if (Intrinsics.f(onxVar, jnx.INSTANCE)) {
            return aq0.Free;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x02a8  */
    public static xjh J(flr flrVar, dkl dklVar, boolean z, int i) {
        String string;
        boolean z2 = false;
        boolean z3 = (i & 2) != 0 ? false : z;
        y9a y9aVar = y9a.b;
        flrVar.getClass();
        dklVar.getClass();
        y9aVar.getClass();
        xjh xjhVar = new xjh();
        vmr vmrVar = flrVar.B;
        vmrVar.getClass();
        p410 p410Var = new p410(vmrVar);
        of20 of20Var = of20.b;
        cnr cnrVar = flrVar.D;
        cnrVar.getClass();
        f04 f04Var = new f04(dklVar, p410Var, bty.a(cnrVar), z3, y9aVar, 16);
        List list = flrVar.h;
        list.getClass();
        f04 f04VarL = f04Var.l(list);
        dkl dklVar2 = (dkl) f04VarL.c;
        List list2 = (List) f04VarL.i;
        p410 p410Var2 = (p410) f04VarL.d;
        xjhVar.a = flrVar.e;
        xjhVar.b = thj.H(dklVar2, flrVar.f);
        List<umr> list3 = flrVar.h;
        list3.getClass();
        for (umr umrVar : list3) {
            umrVar.getClass();
            xjhVar.c.add(P(umrVar, f04VarL));
        }
        Iterator it = c8j.k0(flrVar, p410Var2).iterator();
        while (it.hasNext()) {
            xjhVar.d.add(O((pmr) it.next(), f04VarL));
        }
        List list4 = flrVar.q;
        list4.getClass();
        Iterator it2 = list4.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            jlr jlrVar = (jlr) it2.next();
            jlrVar.getClass();
            bkh bkhVar = new bkh(jlrVar.e);
            List<xmr> list5 = jlrVar.f;
            list5.getClass();
            for (xmr xmrVar : list5) {
                xmrVar.getClass();
                bkhVar.b.add(Q(xmrVar, f04VarL));
            }
            List<Integer> list6 = jlrVar.g;
            list6.getClass();
            for (Integer num : list6) {
                num.getClass();
                bkhVar.c.add(F(num.intValue(), f04VarL));
            }
            List<hlr> list7 = jlrVar.h;
            list7.getClass();
            for (hlr hlrVar : list7) {
                bkhVar.d.put(dklVar2.getString(hlrVar.d), hlrVar.e.v());
            }
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                ((mch) ((q2l) it3.next())).getClass();
                gkh gkhVar = xbh.b;
                gkhVar.getClass();
                xbh xbhVar = (xbh) u8o.N(bkhVar.f, gkhVar);
                List<clr> list8 = jlrVar.i;
                list8.getClass();
                for (clr clrVar : list8) {
                    clrVar.getClass();
                    bkhVar.e.add(thj.N(clrVar, dklVar2));
                }
                z5c z5cVar = odh.a;
                kch kchVarA = odh.a(jlrVar, dklVar2, p410Var2);
                xbhVar.a = kchVarA != null ? new och(kchVarA.w, kchVarA.x) : null;
            }
            xjhVar.h.add(bkhVar);
        }
        List list9 = flrVar.r;
        list9.getClass();
        List list10 = flrVar.s;
        list10.getClass();
        List list11 = flrVar.t;
        list11.getClass();
        T(xjhVar, list9, list10, list11, f04VarL);
        if ((flrVar.d & 4) == 4) {
            dklVar2.getString(flrVar.g);
        }
        List<Integer> list12 = flrVar.l;
        list12.getClass();
        for (Integer num2 : list12) {
            num2.getClass();
            xjhVar.i.add(dklVar2.getString(num2.intValue()));
        }
        for (slr slrVar : flrVar.u) {
            if ((slrVar.d & 1) != 1) {
                throw new InconsistentKotlinMetadataException("No name for EnumEntry", null);
            }
            xjhVar.j.add(dklVar2.getString(slrVar.e));
            anc ancVar = new anc(dklVar2.getString(slrVar.e));
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                ((mch) ((q2l) it4.next())).getClass();
                for (clr clrVar2 : slrVar.f) {
                    ArrayList arrayList = (ArrayList) ancVar.d;
                    clrVar2.getClass();
                    arrayList.add(thj.N(clrVar2, dklVar2));
                }
            }
            xjhVar.k.add(ancVar);
        }
        List<Integer> list13 = flrVar.v;
        list13.getClass();
        for (Integer num3 : list13) {
            num3.getClass();
            xjhVar.l.add(thj.H(dklVar2, num3.intValue()));
        }
        if (flrVar.p()) {
            xjhVar.m = dklVar2.getString(flrVar.x);
        }
        int i2 = flrVar.d;
        pmr pmrVarB = (i2 & 16) == 16 ? flrVar.y : (i2 & 32) == 32 ? p410Var2.b(flrVar.z) : null;
        if (pmrVarB == null) {
            if (flrVar.p()) {
                List list14 = flrVar.s;
                list14.getClass();
                Iterator it5 = list14.iterator();
                Object obj = null;
                while (true) {
                    if (!it5.hasNext()) {
                        if (!z2) {
                            break;
                        }
                        break;
                    }
                    Object next = it5.next();
                    emr emrVar = (emr) next;
                    emrVar.getClass();
                    if (c8j.b0(emrVar, p410Var2) == null && Intrinsics.f(dklVar2.getString(emrVar.g), dklVar2.getString(flrVar.x))) {
                        if (!z2) {
                            z2 = true;
                            obj = next;
                        }
                    }
                    obj = null;
                    break;
                }
                emr emrVar2 = (emr) obj;
                if (emrVar2 != null) {
                    pmrVarB = c8j.e0(emrVar2, p410Var2);
                } else {
                    pmrVarB = null;
                }
            } else {
                pmrVarB = null;
            }
        }
        xjhVar.n = pmrVarB != null ? O(pmrVarB, f04VarL) : null;
        Iterator it6 = c8j.D(flrVar, p410Var2).iterator();
        while (it6.hasNext()) {
            xjhVar.p.add(O((pmr) it6.next(), f04VarL));
        }
        List<Integer> list15 = flrVar.C;
        list15.getClass();
        for (Integer num4 : list15) {
            num4.getClass();
            xjhVar.q.add(F(num4.intValue(), f04VarL));
        }
        List<hlr> list16 = flrVar.E;
        list16.getClass();
        for (hlr hlrVar2 : list16) {
            xjhVar.r.put(dklVar2.getString(hlrVar2.d), hlrVar2.e.v());
        }
        Iterator it7 = list2.iterator();
        while (it7.hasNext()) {
            ((mch) ((q2l) it7.next())).getClass();
            ubh ubhVarY = uwm.y(xjhVar);
            List<clr> list17 = flrVar.A;
            list17.getClass();
            for (clr clrVar3 : list17) {
                clrVar3.getClass();
                xjhVar.o.add(thj.N(clrVar3, dklVar2));
            }
            uhe uheVar = ndh.i;
            uheVar.getClass();
            Integer num5 = (Integer) z7j.K(flrVar, uheVar);
            if (num5 != null) {
                dklVar2.getString(num5.intValue());
            }
            for (emr emrVar3 : (List) flrVar.k(ndh.h)) {
                ArrayList arrayList2 = ubhVarY.a;
                emrVar3.getClass();
                arrayList2.add(N(emrVar3, f04VarL));
            }
            uhe uheVar2 = ndh.g;
            uheVar2.getClass();
            Integer num6 = (Integer) z7j.K(flrVar, uheVar2);
            if (num6 == null || (string = dklVar2.getString(num6.intValue())) == null) {
                string = "main";
            }
            ubhVarY.b = string;
            uhe uheVar3 = ndh.j;
            uheVar3.getClass();
        }
        return xjhVar;
    }

    public static final ijc K(vlr vlrVar, f04 f04Var) {
        ijc ijcVar = new ijc((byte) 18);
        int i = vlrVar.d;
        pmr pmrVarB = null;
        if ((vlrVar.c & 4) == 4) {
            ulr ulrVar = vlrVar.f;
            if (ulrVar == null) {
                k530.l("Required value was null.");
                return null;
            }
            int i2 = d1s.g[ulrVar.ordinal()];
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                k530.a();
                return null;
            }
        }
        p410 p410Var = (p410) f04Var.d;
        p410Var.getClass();
        int i3 = vlrVar.c;
        if ((i3 & 8) == 8) {
            pmrVarB = vlrVar.g;
        } else if ((i3 & 16) == 16) {
            pmrVarB = p410Var.b(vlrVar.h);
        }
        if (pmrVarB != null) {
            O(pmrVarB, f04Var);
        }
        List<vlr> list = vlrVar.i;
        list.getClass();
        ArrayList arrayList = (ArrayList) ijcVar.b;
        for (vlr vlrVar2 : list) {
            vlrVar2.getClass();
            arrayList.add(K(vlrVar2, f04Var));
        }
        List<vlr> list2 = vlrVar.j;
        list2.getClass();
        ArrayList arrayList2 = (ArrayList) ijcVar.c;
        for (vlr vlrVar3 : list2) {
            vlrVar3.getClass();
            arrayList2.add(K(vlrVar3, f04Var));
        }
        return ijcVar;
    }

    public static final ikh L(xlr xlrVar, f04 f04Var) {
        ArrayList arrayList;
        ekh ekhVar;
        ikh ikhVar = new ikh(xlrVar.e, ((dkl) f04Var.c).getString(xlrVar.g));
        List list = xlrVar.j;
        list.getClass();
        f04 f04VarL = f04Var.l(list);
        dkl dklVar = (dkl) f04VarL.c;
        p410 p410Var = (p410) f04VarL.d;
        List<umr> list2 = xlrVar.j;
        list2.getClass();
        for (umr umrVar : list2) {
            umrVar.getClass();
            ikhVar.c.add(P(umrVar, f04VarL));
        }
        pmr pmrVarA0 = c8j.a0(xlrVar, p410Var);
        ikhVar.d = pmrVarA0 != null ? O(pmrVarA0, f04VarL) : null;
        List list3 = xlrVar.p;
        list3.getClass();
        Iterator it = list3.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = ikhVar.g;
            if (!zHasNext) {
                break;
            }
            xmr xmrVar = (xmr) it.next();
            xmrVar.getClass();
            arrayList.add(Q(xmrVar, f04VarL));
        }
        if (xlrVar.p.isEmpty()) {
            List list4 = xlrVar.m;
            list4.getClass();
            if (!list4.isEmpty()) {
                Iterator it2 = c8j.E(xlrVar, p410Var).iterator();
                while (it2.hasNext()) {
                    nkh nkhVarO = O((pmr) it2.next(), f04VarL);
                    rkh rkhVar = new rkh(0, "_");
                    rkhVar.c = nkhVarO;
                    arrayList.add(rkhVar);
                }
            }
        }
        List<xmr> list5 = xlrVar.q;
        list5.getClass();
        for (xmr xmrVar2 : list5) {
            xmrVar2.getClass();
            ikhVar.f.add(Q(xmrVar2, f04VarL));
        }
        ikhVar.h = O(c8j.d0(xlrVar, p410Var), f04VarL);
        if ((xlrVar.d & 256) == 256) {
            llr llrVar = xlrVar.t;
            llrVar.getClass();
            ArrayList arrayList2 = new ArrayList(1);
            for (qlr qlrVar : llrVar.c) {
                if ((qlrVar.c & 1) == 1) {
                    olr olrVar = qlrVar.d;
                    if (olrVar == null) {
                        k530.l("Required value was null.");
                        return null;
                    }
                    int i = d1s.e[olrVar.ordinal()];
                    if (i == 1) {
                        ekhVar = ekh.RETURNS_CONSTANT;
                    } else if (i == 2) {
                        ekhVar = ekh.CALLS;
                    } else if (i == 3) {
                        ekhVar = ekh.RETURNS_NOT_NULL;
                    } else {
                        if (i != 4) {
                            k530.a();
                            return null;
                        }
                        ekhVar = ekh.RETURNS_RESULT_OF;
                    }
                    if ((qlrVar.c & 4) == 4) {
                        plr plrVar = qlrVar.g;
                        if (plrVar == null) {
                            k530.l("Required value was null.");
                            return null;
                        }
                        int i2 = d1s.f[plrVar.ordinal()];
                        if (i2 != 1 && i2 != 2 && i2 != 3) {
                            k530.a();
                            return null;
                        }
                        dkh dkhVar = dkh.AT_MOST_ONCE;
                    }
                    mpd mpdVar = new mpd(ekhVar);
                    List<vlr> list6 = qlrVar.e;
                    list6.getClass();
                    ArrayList arrayList3 = (ArrayList) mpdVar.c;
                    for (vlr vlrVar : list6) {
                        vlrVar.getClass();
                        arrayList3.add(K(vlrVar, f04VarL));
                    }
                    if ((qlrVar.c & 2) == 2) {
                        vlr vlrVar2 = qlrVar.f;
                        vlrVar2.getClass();
                        K(vlrVar2, f04VarL);
                    }
                    arrayList2.add(mpdVar);
                }
            }
        }
        List<Integer> list7 = xlrVar.s;
        list7.getClass();
        for (Integer num : list7) {
            num.getClass();
            ikhVar.i.add(F(num.intValue(), f04VarL));
        }
        List<hlr> list8 = xlrVar.u;
        list8.getClass();
        for (hlr hlrVar : list8) {
            ikhVar.j.put(dklVar.getString(hlrVar.d), hlrVar.e.v());
        }
        Iterator it3 = ((List) f04VarL.i).iterator();
        while (it3.hasNext()) {
            ((mch) ((q2l) it3.next())).getClass();
            gkh gkhVar = dch.b;
            gkhVar.getClass();
            dch dchVar = (dch) u8o.N(ikhVar.l, gkhVar);
            List<clr> list9 = xlrVar.v;
            list9.getClass();
            for (clr clrVar : list9) {
                clrVar.getClass();
                ikhVar.k.add(thj.N(clrVar, dklVar));
            }
            List<clr> list10 = xlrVar.w;
            list10.getClass();
            for (clr clrVar2 : list10) {
                clrVar2.getClass();
                ikhVar.e.add(thj.N(clrVar2, dklVar));
            }
            z5c z5cVar = odh.a;
            kch kchVarC = odh.c(xlrVar, dklVar, p410Var);
            dchVar.a = kchVarC != null ? new och(kchVarC.w, kchVarC.x) : null;
            uhe uheVar = ndh.c;
            uheVar.getClass();
            Integer num2 = (Integer) z7j.K(xlrVar, uheVar);
            if (num2 != null) {
                dklVar.getString(num2.intValue());
            }
        }
        return ikhVar;
    }

    public static kkh M(bmr bmrVar, dkl dklVar, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        boolean z2 = z;
        y9a y9aVar = y9a.b;
        bmrVar.getClass();
        dklVar.getClass();
        y9aVar.getClass();
        kkh kkhVar = new kkh();
        vmr vmrVar = bmrVar.h;
        vmrVar.getClass();
        p410 p410Var = new p410(vmrVar);
        of20 of20Var = of20.b;
        cnr cnrVar = bmrVar.i;
        cnrVar.getClass();
        f04 f04Var = new f04(dklVar, p410Var, bty.a(cnrVar), z2, y9aVar, 16);
        List list = bmrVar.e;
        list.getClass();
        List list2 = bmrVar.f;
        list2.getClass();
        List list3 = bmrVar.g;
        list3.getClass();
        T(kkhVar, list, list2, list3, f04Var);
        Iterator it = ((List) f04Var.i).iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            gkh gkhVar = sch.b;
            gkhVar.getClass();
            sch schVar = (sch) u8o.N(kkhVar.d, gkhVar);
            for (emr emrVar : (List) bmrVar.k(ndh.l)) {
                ArrayList arrayList = schVar.a;
                emrVar.getClass();
                arrayList.add(N(emrVar, f04Var));
            }
            uhe uheVar = ndh.k;
            uheVar.getClass();
            Integer num = (Integer) z7j.K(bmrVar, uheVar);
            if (num != null) {
                ((dkl) f04Var.c).getString(num.intValue());
            }
        }
        return kkhVar;
    }

    public static final lkh N(emr emrVar, f04 f04Var) {
        ArrayList arrayList;
        emrVar.getClass();
        lkh lkhVar = new lkh(emrVar.e, (emrVar.d & 256) == 256 ? emrVar.r : x(emrVar.e), (emrVar.d & 512) == 512 ? emrVar.s : x(emrVar.e), ((dkl) f04Var.c).getString(emrVar.g));
        List list = emrVar.j;
        list.getClass();
        f04 f04VarL = f04Var.l(list);
        p410 p410Var = (p410) f04VarL.d;
        dkl dklVar = (dkl) f04VarL.c;
        List<umr> list2 = emrVar.j;
        list2.getClass();
        for (umr umrVar : list2) {
            umrVar.getClass();
            lkhVar.e.add(P(umrVar, f04VarL));
        }
        pmr pmrVarB0 = c8j.b0(emrVar, p410Var);
        lkhVar.f = pmrVarB0 != null ? O(pmrVarB0, f04VarL) : null;
        List list3 = emrVar.p;
        list3.getClass();
        Iterator it = list3.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = lkhVar.h;
            if (!zHasNext) {
                break;
            }
            xmr xmrVar = (xmr) it.next();
            xmrVar.getClass();
            arrayList.add(Q(xmrVar, f04VarL));
        }
        if (emrVar.p.isEmpty()) {
            List list4 = emrVar.m;
            list4.getClass();
            if (!list4.isEmpty()) {
                Iterator it2 = c8j.F(emrVar, p410Var).iterator();
                while (it2.hasNext()) {
                    nkh nkhVarO = O((pmr) it2.next(), f04VarL);
                    rkh rkhVar = new rkh(0, "_");
                    rkhVar.c = nkhVarO;
                    arrayList.add(rkhVar);
                }
            }
        }
        if ((emrVar.d & 128) == 128) {
            xmr xmrVar2 = emrVar.q;
            xmrVar2.getClass();
            lkhVar.i = Q(xmrVar2, f04VarL);
        }
        lkhVar.j = O(c8j.e0(emrVar, p410Var), f04VarL);
        List<Integer> list5 = emrVar.t;
        list5.getClass();
        for (Integer num : list5) {
            num.getClass();
            lkhVar.k.add(F(num.intValue(), f04VarL));
        }
        List<hlr> list6 = emrVar.u;
        list6.getClass();
        for (hlr hlrVar : list6) {
            lkhVar.l.put(dklVar.getString(hlrVar.d), hlrVar.e.v());
        }
        Iterator it3 = ((List) f04VarL.i).iterator();
        while (it3.hasNext()) {
            ((mch) ((q2l) it3.next())).getClass();
            wch wchVarZ = uwm.z(lkhVar);
            List<clr> list7 = emrVar.v;
            list7.getClass();
            for (clr clrVar : list7) {
                clrVar.getClass();
                lkhVar.m.add(thj.N(clrVar, dklVar));
            }
            List<clr> list8 = emrVar.w;
            list8.getClass();
            ArrayList arrayList2 = lkhVar.c.b;
            for (clr clrVar2 : list8) {
                clrVar2.getClass();
                arrayList2.add(thj.N(clrVar2, dklVar));
            }
            mkh mkhVar = lkhVar.d;
            if (mkhVar != null) {
                List<clr> list9 = emrVar.x;
                list9.getClass();
                ArrayList arrayList3 = mkhVar.b;
                for (clr clrVar3 : list9) {
                    clrVar3.getClass();
                    arrayList3.add(thj.N(clrVar3, dklVar));
                }
            }
            List<clr> list10 = emrVar.y;
            list10.getClass();
            for (clr clrVar4 : list10) {
                clrVar4.getClass();
                lkhVar.g.add(thj.N(clrVar4, dklVar));
            }
            List<clr> list11 = emrVar.z;
            list11.getClass();
            for (clr clrVar5 : list11) {
                clrVar5.getClass();
                lkhVar.n.add(thj.N(clrVar5, dklVar));
            }
            List<clr> list12 = emrVar.A;
            list12.getClass();
            for (clr clrVar6 : list12) {
                clrVar6.getClass();
                lkhVar.o.add(thj.N(clrVar6, dklVar));
            }
            z5c z5cVar = odh.a;
            jch jchVarB = odh.b(emrVar, dklVar, p410Var, true);
            uhe uheVar = ndh.d;
            uheVar.getClass();
            hdh hdhVar = (hdh) z7j.K(emrVar, uheVar);
            fdh fdhVar = (hdhVar == null || !hdhVar.i()) ? null : hdhVar.f;
            fdh fdhVar2 = (hdhVar == null || (hdhVar.c & 8) != 8) ? null : hdhVar.g;
            Object objK = emrVar.k(ndh.e);
            objK.getClass();
            wchVarZ.a = ((Number) objK).intValue();
            wchVarZ.b = jchVarB != null ? new ach(jchVarB.w, jchVarB.x) : null;
            wchVarZ.c = fdhVar != null ? new och(dklVar.getString(fdhVar.d), dklVar.getString(fdhVar.e)) : null;
            wchVarZ.d = fdhVar2 != null ? new och(dklVar.getString(fdhVar2.d), dklVar.getString(fdhVar2.e)) : null;
            fdh fdhVar3 = (hdhVar == null || (hdhVar.c & 2) != 2) ? null : hdhVar.e;
            wchVarZ.e = fdhVar3 != null ? new och(dklVar.getString(fdhVar3.d), dklVar.getString(fdhVar3.e)) : null;
            fdh fdhVar4 = (hdhVar == null || (hdhVar.c & 16) != 16) ? null : hdhVar.h;
            wchVarZ.f = fdhVar4 != null ? new och(dklVar.getString(fdhVar4.d), dklVar.getString(fdhVar4.e)) : null;
        }
        return lkhVar;
    }

    public static final nkh O(pmr pmrVar, f04 f04Var) {
        zi3 akhVar;
        skh skhVar;
        p410 p410Var = (p410) f04Var.d;
        dkl dklVar = (dkl) f04Var.c;
        nkh nkhVar = new nkh((pmrVar.f ? 1 : 0) + (pmrVar.r << 1));
        hkh hkhVar = null;
        if (pmrVar.p()) {
            akhVar = new yjh(thj.H(dklVar, pmrVar.j));
        } else {
            int i = pmrVar.d;
            if ((i & 128) == 128) {
                akhVar = new zjh(thj.H(dklVar, pmrVar.m));
            } else if ((i & 32) == 32) {
                akhVar = new akh(pmrVar.k);
            } else {
                if ((i & 64) != 64) {
                    throw new InconsistentKotlinMetadataException("No classifier (class, type alias or type parameter) recorded for Type", null);
                }
                Integer numB = f04Var.b(pmrVar.l);
                if (numB == null) {
                    throw new InconsistentKotlinMetadataException("No type parameter id for " + dklVar.getString(pmrVar.l), null);
                }
                akhVar = new akh(numB.intValue());
            }
        }
        nkhVar.b = akhVar;
        for (nmr nmrVar : pmrVar.e) {
            mmr mmrVar = nmrVar.d;
            if (mmrVar == null) {
                k530.l("Required value was null.");
                return null;
            }
            int i2 = d1s.b[mmrVar.ordinal()];
            if (i2 == 1) {
                skhVar = skh.IN;
            } else if (i2 == 2) {
                skhVar = skh.OUT;
            } else if (i2 == 3) {
                skhVar = skh.INVARIANT;
            } else {
                if (i2 != 4) {
                    k530.a();
                    return null;
                }
                skhVar = null;
            }
            ArrayList arrayList = nkhVar.c;
            if (skhVar != null) {
                pmr pmrVarM0 = c8j.m0(nmrVar, p410Var);
                if (pmrVarM0 == null) {
                    throw new InconsistentKotlinMetadataException("No type argument for non-STAR projection in Type", null);
                }
                arrayList.add(new qkh(skhVar, O(pmrVarM0, f04Var)));
            } else {
                arrayList.add(qkh.c);
            }
        }
        pmr pmrVarZ = c8j.z(pmrVar, p410Var);
        nkhVar.d = pmrVarZ != null ? O(pmrVarZ, f04Var) : null;
        pmr pmrVarX = c8j.X(pmrVar, p410Var);
        nkhVar.e = pmrVarX != null ? O(pmrVarX, f04Var) : null;
        pmr pmrVarJ = c8j.J(pmrVar, p410Var);
        if (pmrVarJ != null) {
            nkh nkhVarO = O(pmrVarJ, f04Var);
            String string = (pmrVar.d & 2) == 2 ? dklVar.getString(pmrVar.g) : null;
            hkh hkhVar2 = new hkh();
            hkhVar2.a = nkhVarO;
            hkhVar2.b = string;
            hkhVar = hkhVar2;
        }
        nkhVar.f = hkhVar;
        Iterator it = ((List) f04Var.i).iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            vdh vdhVarA = uwm.A(nkhVar);
            Object objK = pmrVar.k(ndh.f);
            objK.getClass();
            vdhVarA.a = ((Boolean) objK).booleanValue();
            for (clr clrVar : pmrVar.s) {
                ArrayList arrayList2 = vdhVarA.b;
                clrVar.getClass();
                arrayList2.add(thj.N(clrVar, dklVar));
            }
        }
        return nkhVar;
    }

    public static final pkh P(umr umrVar, f04 f04Var) {
        skh skhVar;
        dkl dklVar = (dkl) f04Var.c;
        tmr tmrVar = umrVar.h;
        if (tmrVar == null) {
            k530.l("Required value was null.");
            return null;
        }
        int i = d1s.a[tmrVar.ordinal()];
        if (i == 1) {
            skhVar = skh.IN;
        } else if (i == 2) {
            skhVar = skh.OUT;
        } else {
            if (i != 3) {
                k530.a();
                return null;
            }
            skhVar = skh.INVARIANT;
        }
        boolean z = umrVar.g;
        pkh pkhVar = new pkh(z ? 1 : 0, dklVar.getString(umrVar.f), umrVar.e, skhVar);
        Iterator it = c8j.p0(umrVar, (p410) f04Var.d).iterator();
        while (it.hasNext()) {
            pkhVar.e.add(O((pmr) it.next(), f04Var));
        }
        Iterator it2 = ((List) f04Var.i).iterator();
        while (it2.hasNext()) {
            ((mch) ((q2l) it2.next())).getClass();
            gkh gkhVar = xdh.b;
            gkhVar.getClass();
            xdh xdhVar = (xdh) u8o.N(pkhVar.f, gkhVar);
            for (clr clrVar : umrVar.l) {
                ArrayList arrayList = xdhVar.a;
                clrVar.getClass();
                arrayList.add(thj.N(clrVar, dklVar));
            }
        }
        return pkhVar;
    }

    public static final rkh Q(xmr xmrVar, f04 f04Var) {
        int i = xmrVar.e;
        int i2 = xmrVar.f;
        dkl dklVar = (dkl) f04Var.c;
        rkh rkhVar = new rkh(i, dklVar.getString(i2));
        p410 p410Var = (p410) f04Var.d;
        rkhVar.c = O(c8j.n0(xmrVar, p410Var), f04Var);
        pmr pmrVarQ0 = c8j.q0(xmrVar, p410Var);
        rkhVar.d = pmrVarQ0 != null ? O(pmrVarQ0, f04Var) : null;
        if ((xmrVar.d & 64) == 64) {
            zkr zkrVar = xmrVar.l;
            zkrVar.getClass();
            thj.O(zkrVar, dklVar);
        }
        Iterator it = ((List) f04Var.i).iterator();
        while (it.hasNext()) {
            ((mch) ((q2l) it.next())).getClass();
            List<clr> list = xmrVar.k;
            list.getClass();
            for (clr clrVar : list) {
                clrVar.getClass();
                rkhVar.e.add(thj.N(clrVar, dklVar));
            }
        }
        return rkhVar;
    }

    public static final ilq R(g8h g8hVar, ArrayList arrayList) {
        g8hVar.getClass();
        dra draVar = g8hVar.a;
        long j = draVar.b;
        String str = draVar.c;
        str.getClass();
        nmq nmqVar = draVar.d;
        mmq mmqVar = nmqVar != null ? new mmq(nmqVar.a, nmqVar.b) : null;
        kqq kqqVar = lqq.Companion;
        String str2 = draVar.e;
        kqqVar.getClass();
        lqq lqqVarA = kqq.a(str2);
        String str3 = draVar.f;
        if (str3 == null) {
            str3 = null;
        }
        smq smqVar = draVar.g;
        double d2 = smqVar.a;
        double d3 = smqVar.b;
        Double d4 = smqVar.c;
        vie vieVar = new vie(d2, d3, d4 != null ? new n3l(d4.doubleValue()) : null);
        Double d5 = draVar.h;
        lpq lpqVar = d5 != null ? new lpq(d5.doubleValue()) : null;
        boolean z = draVar.i;
        xlq xlqVar = ylq.Companion;
        String str4 = draVar.j;
        xlqVar.getClass();
        ylq ylqVarA = xlq.a(str4);
        List<era> list = g8hVar.b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
        for (era eraVar : list) {
            eraVar.getClass();
            arrayList2.add(new iqq(eraVar.b, eraVar.c, eraVar.d, eraVar.e, eraVar.f, eraVar.g));
            lqqVarA = lqqVarA;
            j = j;
        }
        return new ilq(j, str, mmqVar, lqqVarA, str3, draVar.k, vieVar, lpqVar, z, null, ylqVarA, arrayList2, arrayList);
    }

    public static boolean S(int i, lop lopVar, boolean z) throws ParserException {
        if (lopVar.a() < 7) {
            if (z) {
                return false;
            }
            throw ParserException.a("too short header: " + lopVar.a(), null);
        }
        if (lopVar.z() != i) {
            if (z) {
                return false;
            }
            throw ParserException.a("expected header type " + Integer.toHexString(i), null);
        }
        if (lopVar.z() == 118 && lopVar.z() == 111 && lopVar.z() == 114 && lopVar.z() == 98 && lopVar.z() == 105 && lopVar.z() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw ParserException.a("expected characters 'vorbis'", null);
    }

    public static final void T(ckh ckhVar, List list, List list2, List list3, f04 f04Var) {
        ArrayList arrayListC = ckhVar.c();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListC.add(L((xlr) it.next(), f04Var));
        }
        ArrayList arrayListA = ckhVar.a();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayListA.add(N((emr) it2.next(), f04Var));
        }
        ArrayList arrayListB = ckhVar.b();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            rmr rmrVar = (rmr) it3.next();
            okh okhVar = new okh(rmrVar.e, ((dkl) f04Var.c).getString(rmrVar.f));
            List list4 = rmrVar.g;
            list4.getClass();
            f04 f04VarL = f04Var.l(list4);
            dkl dklVar = (dkl) f04VarL.c;
            p410 p410Var = (p410) f04VarL.d;
            List<umr> list5 = rmrVar.g;
            list5.getClass();
            for (umr umrVar : list5) {
                umrVar.getClass();
                okhVar.b.add(P(umrVar, f04VarL));
            }
            O(c8j.o0(rmrVar, p410Var), f04VarL);
            O(c8j.I(rmrVar, p410Var), f04VarL);
            List<clr> list6 = rmrVar.l;
            list6.getClass();
            for (clr clrVar : list6) {
                clrVar.getClass();
                okhVar.c.add(thj.N(clrVar, dklVar));
            }
            List<Integer> list7 = rmrVar.m;
            list7.getClass();
            for (Integer num : list7) {
                num.getClass();
                okhVar.d.add(F(num.intValue(), f04VarL));
            }
            List<hlr> list8 = rmrVar.n;
            list8.getClass();
            for (hlr hlrVar : list8) {
                okhVar.e.put(dklVar.getString(hlrVar.d), hlrVar.e.v());
            }
            Iterator it4 = ((List) f04VarL.i).iterator();
            while (it4.hasNext()) {
                ((q2l) it4.next()).getClass();
            }
            arrayListB.add(okhVar);
        }
    }

    public static final void U(zgw zgwVar, ByteBuffer byteBuffer) {
        zgwVar.getClass();
        byteBuffer.getClass();
        long j = zgwVar.getBuffer().d;
        wv7.U(zgwVar.getBuffer(), byteBuffer);
        long j2 = zgwVar.getBuffer().d;
        zgwVar.U();
    }

    public static void V(int i, int i2) {
        String strG;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strG = cny.g("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    k530.l(fbu.f(i2, "negative size: "));
                    return;
                }
                strG = cny.g("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strG);
        }
    }

    public static void W(int i, int i2) {
        if (i < 0 || i > i2) {
            wg3.m(a0(i, i2, "index"));
        }
    }

    public static void X(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static void Y(int i, int i2, int i3) {
        String strA0;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strA0 = a0(i, i3, "start index");
            } else {
                strA0 = (i2 < 0 || i2 > i3) ? a0(i2, i3, "end index") : cny.g("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strA0);
        }
    }

    public static void Z(String str, boolean z) {
        if (z) {
            return;
        }
        k530.f(str);
    }

    public static final void a(int i, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1469521428);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2;
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            locale.getClass();
            e250.c(null, null, false, szr.K(1899457730, wceVar, new h0g(Intrinsics.f(locale.getCountry(), "US") ? R.plurals.parks_passport_stamp_share_parks_visited_stack_layout_us_locale : R.plurals.parks_passport_stamp_share_parks_visited_stack_layout_non_us_locale, i, b2)), wceVar, 3072, 7);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, i2, HttpConstants.CR);
        }
    }

    public static String a0(int i, int i2, String str) {
        if (i < 0) {
            return cny.g("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return cny.g("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        k530.l(fbu.f(i2, "negative size: "));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void b(uhl uhlVar, Function0 function0, String str, jhk jhkVar, Function0 function1, Function1 function2, Function1 function3, Function2 function4, o7l o7lVar, h5k h5kVar, Function1 function5, q9d q9dVar, Function1 function6, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        q9d q9dVar2;
        Function1 function7;
        byte b2;
        o7l o7lVar3;
        Function1 function8;
        q9d q9dVar3;
        int i2;
        gh5 gh5Var2 = oy2.c;
        function0.getClass();
        str.getClass();
        jhkVar.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(712632354);
        int i3 = i | (wceVar2.h(uhlVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.h(str) ? 2048 : 1024) | (wceVar2.j(jhkVar) ? 16384 : 8192) | (wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function3) ? 8388608 : 4194304) | (wceVar2.j(function4) ? 67108864 : 33554432) | 805306368;
        int i4 = 221184 | (wceVar2.h(h5kVar) ? 4 : 2) | (wceVar2.j(function5) ? 32 : 16) | 3200;
        if (wceVar2.t0(i3 & 1, ((i3 & 306783377) == 306783376 && (74899 & i4) == 74898) ? false : true)) {
            wceVar2.y0();
            int i5 = i & 1;
            pk5 pk5Var = qk5.a;
            if (i5 == 0 || wceVar2.R()) {
                q9d q9dVar4 = q9d.b;
                int i6 = i4 & (-897);
                b2 = 0;
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new bek((byte) 5);
                    wceVar2.R0(objO0);
                }
                Function1 function9 = (Function1) objO0;
                o7lVar3 = l7l.b;
                function8 = function9;
                q9dVar3 = q9dVar4;
                i2 = i6;
            } else {
                wceVar2.w0();
                i2 = i4 & (-897);
                o7lVar3 = o7lVar;
                q9dVar3 = q9dVar;
                function8 = function6;
                b2 = 0;
            }
            wceVar2.x();
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.b(b2);
                wceVar2.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            String strD0 = uq50.d0(wceVar2, R.string.localization_key_5char);
            List list = igk.a;
            mek mekVar = (mek) uhlVar.getValue();
            o7l o7lVar4 = o7lVar3;
            ArrayList arrayList = new ArrayList();
            int i7 = i2;
            wra entries = msh.getEntries();
            ArrayList arrayList2 = new ArrayList(jz4.q(10, entries));
            Iterator<E> it = entries.iterator();
            while (it.hasNext()) {
                arrayList2.add(((msh) it.next()).getId());
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add((String) it2.next());
            }
            wra entries2 = ssh.getEntries();
            ArrayList arrayList3 = new ArrayList(jz4.q(10, entries2));
            Iterator<E> it3 = entries2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((ssh) it3.next()).getId());
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList.add((String) it4.next());
            }
            wra entries3 = tsh.getEntries();
            ArrayList arrayList4 = new ArrayList(jz4.q(10, entries3));
            Iterator<E> it5 = entries3.iterator();
            while (it5.hasNext()) {
                arrayList4.add(((tsh) it5.next()).getId());
            }
            Iterator it6 = arrayList4.iterator();
            while (it6.hasNext()) {
                arrayList.add((String) it6.next());
            }
            wra entries4 = esh.getEntries();
            ArrayList arrayList5 = new ArrayList(jz4.q(10, entries4));
            Iterator<E> it7 = entries4.iterator();
            while (it7.hasNext()) {
                arrayList5.add(((esh) it7.next()).getId());
            }
            Iterator it8 = arrayList5.iterator();
            while (it8.hasNext()) {
                arrayList.add((String) it8.next());
            }
            wra entries5 = lsh.getEntries();
            ArrayList arrayList6 = new ArrayList(jz4.q(10, entries5));
            Iterator<E> it9 = entries5.iterator();
            while (it9.hasNext()) {
                arrayList6.add(((lsh) it9.next()).getId());
            }
            Iterator it10 = arrayList6.iterator();
            while (it10.hasNext()) {
                arrayList.add((String) it10.next());
            }
            wra entries6 = hsh.getEntries();
            ArrayList arrayList7 = new ArrayList(jz4.q(10, entries6));
            Iterator<E> it11 = entries6.iterator();
            while (it11.hasNext()) {
                arrayList7.add(((hsh) it11.next()).getId());
            }
            Iterator it12 = arrayList7.iterator();
            while (it12.hasNext()) {
                arrayList.add((String) it12.next());
            }
            tfg tfgVarC0 = isg.c0(arrayList);
            y3e y3eVarK = szr.K(1879228038, wceVar2, new jgk(function0, hqwVar, (byte) 2));
            y3e y3eVarK2 = szr.K(202745261, wceVar2, new jgk(function0, hqwVar, (byte) 3));
            byte b3 = (i3 & 29360128) == 8388608 ? (byte) 1 : b2;
            Object objO2 = wceVar2.o0();
            if (b3 != 0 || objO2 == pk5Var) {
                objO2 = new de(function3, (byte) 19);
                wceVar2.R0(objO2);
            }
            Function2 function10 = (Function2) objO2;
            boolean z = ((i7 & SyslogConstants.LOG_ALERT) != 32 ? b2 : (byte) 1) | (wceVar2.h(strD0) ? 1 : 0);
            Object objO3 = wceVar2.o0();
            if (z != 0 || objO3 == pk5Var) {
                objO3 = new sgk(b2, strD0, function5);
                wceVar2.R0(objO3);
            }
            wceVar = wceVar2;
            ftj.a.a(o7lVar4, mekVar, jhkVar, str, function1, h5kVar, tfgVarC0, function2, null, null, gh5Var2, gh5Var, y3eVarK, y3eVarK2, null, function10, null, null, null, (Function2) objO3, function4, q9dVar3, function8, wceVar, ((i3 >> 6) & 896) | 518 | (i3 & 7168) | ((i3 >> 3) & 57344) | ((i7 << 15) & 458752) | (29360128 & (i3 << 3)), 3510, ((i3 >> 24) & 14) | 384, 475904);
            o7lVar2 = o7lVar4;
            q9dVar2 = q9dVar3;
            function7 = function8;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            q9dVar2 = q9dVar;
            function7 = function6;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dj7(uhlVar, function0, str, jhkVar, function1, function2, function3, function4, o7lVar2, h5kVar, function5, q9dVar2, function7, gh5Var, i);
        }
    }

    public static final void c(yp8 yp8Var, int i, o7l o7lVar, Function1 function1, long j, long j2, float f, float f2, float f3, rwv rwvVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        Function1 function2;
        int i4;
        float f4;
        float f5;
        float f6;
        rwv rwvVar2;
        wce wceVar;
        Function1 function3;
        float f7;
        float f8;
        float f9;
        rwv rwvVar3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(870455235);
        if ((i2 & 14) == 0) {
            i3 = (wceVar2.h(yp8Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & SyslogConstants.LOG_ALERT) == 0) {
            i3 |= wceVar2.f(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        int i5 = i3 | 3072;
        if ((57344 & i2) == 0) {
            i5 |= wceVar2.g(j) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i5 |= wceVar2.g(j2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i6 = 1572864 | i5;
        if ((29360128 & i2) == 0) {
            i6 = 5767168 | i5;
        }
        if ((234881024 & i2) == 0) {
            i6 |= 33554432;
        }
        if ((1879048192 & i2) == 0) {
            i6 |= 268435456;
        }
        if ((1533916891 & i6) == 306783378 && wceVar2.W()) {
            wceVar2.w0();
            function3 = function1;
            f7 = f;
            f8 = f2;
            f9 = f3;
            rwvVar3 = rwvVar;
            wceVar = wceVar2;
        } else {
            wceVar2.y0();
            if ((i2 & 1) == 0 || wceVar2.R()) {
                function2 = zoa.H;
                i4 = i6 & (-2143289345);
                f4 = 8.0f;
                f5 = 8.0f;
                f6 = 8.0f;
                rwvVar2 = pwt.a;
            } else {
                wceVar2.w0();
                i4 = i6 & (-2143289345);
                function2 = function1;
                f4 = f;
                f5 = f2;
                f6 = f3;
                rwvVar2 = rwvVar;
            }
            wceVar2.x();
            wceVar2.G0(1157296644);
            boolean zH = wceVar2.h(yp8Var);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new lzo(yp8Var);
                wceVar2.R0(objO0);
            }
            wceVar2.w(false);
            wceVar = wceVar2;
            d((lzo) objO0, i, o7lVar2, function2, j, j2, f4, f5, f6, rwvVar2, wceVar, i4 & 2147483632);
            function3 = function2;
            f7 = f4;
            f8 = f5;
            f9 = f6;
            rwvVar3 = rwvVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new jzo(yp8Var, i, o7lVar, function3, j, j2, f7, f8, f9, rwvVar3, i2, (byte) 0);
    }

    public static final void d(lzo lzoVar, int i, o7l o7lVar, Function1 function1, long j, long j2, float f, float f2, float f3, rwv rwvVar, rk5 rk5Var, int i2) {
        long j3;
        wce wceVar;
        long j4;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1605247238);
        int i3 = (i2 & 14) == 0 ? (wceVar2.h(lzoVar) ? 4 : 2) | i2 : i2;
        if ((i2 & SyslogConstants.LOG_ALERT) == 0) {
            i3 |= wceVar2.f(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i3 |= wceVar2.g(j) ? 16384 : 8192;
        }
        if ((i2 & 458752) == 0) {
            i3 |= wceVar2.g(j2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 3670016) == 0) {
            i3 |= wceVar2.e(f) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i2 & 29360128) == 0) {
            i3 |= wceVar2.e(f2) ? 8388608 : 4194304;
        }
        if ((i2 & 234881024) == 0) {
            i3 |= wceVar2.e(f3) ? 67108864 : 33554432;
        }
        if ((i2 & 1879048192) == 0) {
            i3 |= wceVar2.h(rwvVar) ? 536870912 : 268435456;
        }
        if ((i3 & 1533916891) == 306783378 && wceVar2.W()) {
            wceVar2.w0();
            wceVar = wceVar2;
            j4 = j;
            j3 = j2;
        } else {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            bx9 bx9Var = lm5.h;
            int iN = ((j39) wceVar2.n(bx9Var)).N(f);
            int iN2 = ((j39) wceVar2.n(bx9Var)).N(f3);
            ka3 ka3Var = jy9.f;
            wceVar2.G0(733328855);
            uj3 uj3VarE = rj3.e(ka3Var, false, wceVar2, 6);
            wceVar2.G0(-1323940314);
            int iQ0 = al6.q0(wceVar2);
            q2q q2qVarP = wceVar2.p();
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            gh5 gh5Var = new gh5(true, -511438721, new ac1(o7lVar, (byte) 1));
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, uj3VarE, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            wa1 wa1Var3 = ik5.j;
            if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar2, iQ0, wa1Var3);
            }
            gh5Var.invoke(new fiw(wceVar2), wceVar2, 0);
            wceVar2.G0(2058660585);
            j42 j42Var = new j42(f3, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            wceVar2.G0(693286680);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 48);
            wceVar2.G0(-1323940314);
            int iQ1 = al6.q0(wceVar2);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarN = l7l.b;
            gh5 gh5Var2 = new gh5(true, -511438721, new ac1(o7lVarN, (byte) 1));
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ1))) {
                u.z(iQ1, wceVar2, iQ1, wa1Var3);
            }
            gh5Var2.invoke(new fiw(wceVar2), wceVar2, 0);
            wceVar2.G0(2058660585);
            j3 = j2;
            o7l o7lVarN2 = yg8.n(phw.o(o7lVarN, f, f2), j3, rwvVar);
            wceVar2.G0(-29720110);
            for (int i4 = 0; i4 < i; i4++) {
                rj3.a(o7lVarN2, wceVar2, 0);
            }
            wceVar2.w(false);
            wceVar2.w(false);
            wceVar2.w(true);
            wceVar2.w(false);
            wceVar2.w(false);
            wceVar = wceVar2;
            o7l o7lVarO = phw.o(ln1.o0(o7lVarN, new kzo(function1, lzoVar, i, iN2, iN)), f, f2);
            if (i > 0) {
                j4 = j;
                o7lVarN = yg8.n(o7lVarN, j4, rwvVar);
            } else {
                j4 = j;
            }
            rj3.a(o7lVarO.d(o7lVarN), wceVar, 0);
            wceVar.w(false);
            jwo.r(wceVar, true, false, false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new jzo(lzoVar, i, o7lVar, function1, j4, j3, f, f2, f3, rwvVar, i2, (byte) 1);
    }

    public static final void e(apn apnVar, rk5 rk5Var, int i) {
        m1r m1rVarA;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1364462502);
        int i2 = i | (wceVar.h(apnVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            float f2 = y29.D;
            o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, f, 0.0f, f2, 5);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new s2n((byte) 22);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarJ0, true, (Function1) objO0);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            i1r i1rVar = apnVar.a;
            if (i1rVar != null) {
                i1r.Companion.getClass();
                m1rVarA = h1r.a(i1rVar);
            } else {
                m1rVarA = null;
            }
            if (m1rVarA == null) {
                wceVar.F0(-1596423393);
                wceVar.w(false);
            } else {
                wceVar.F0(-1298423518);
                m1rVarA.e(k1r.Medium, wceVar, 6);
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            cpy cpyVar = apnVar.b;
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            vlfVar.y(cpyVar, null, new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            vlfVar.I(apnVar.c, ut3.H0(l7lVar, f2, 0.0f, 2), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w5l(apnVar, i, (byte) 16);
        }
    }

    public static final void f(bpn bpnVar, rk5 rk5Var, int i) {
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-18274074);
        int i2 = i | (wceVar.h(bpnVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            jy9 jy9Var = al6.f;
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, 0.0f, y29.D, 1);
            idu iduVarA = hdu.a(jy9Var, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            ia3 ia3Var = jy9.p;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new s2n((byte) 23);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(l7lVar, true, (Function1) objO0);
            x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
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
            vlf vlfVar = vlf.u;
            Integer num = bpnVar.a;
            Integer num2 = bpnVar.b;
            apy apyVar = new apy(String.valueOf(num));
            riy riyVar = riy.Size600;
            l29 l29Var = l29.d;
            b2 = 1;
            vlfVar.y(apyVar, null, null, l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            apy apyVarF = dpy.f(uq50.V(R.plurals.observation_sighting, num != null ? num.intValue() : 0, new Object[]{Integer.valueOf(num != null ? num.intValue() : 0)}, wceVar));
            uiy uiyVar = uiy.Size100;
            o29 o29Var = o29.d;
            vlfVar.I(apyVarF, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            jy9.t.H(ut3.H0(phw.c(phw.h(l7lVar, 77.0f, 100.0f), 1.0f), y29.H, 0.0f, 2), null, 0.0f, wceVar, 0, 6);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new s2n((byte) 24);
                wceVar.R0(objO1);
            }
            o7l o7lVarC2 = yhv.c(l7lVar, true, (Function1) objO1);
            x05 x05VarA2 = v05.a(jy9Var, ia3Var, wceVar, 54);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarC2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlfVar.y(new apy(String.valueOf(num2)), null, null, l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
            vlfVar.I(dpy.f(uq50.V(R.plurals.observation_species, num2 != null ? num2.intValue() : 0, new Object[]{Integer.valueOf(num2 != null ? num2.intValue() : 0)}, wceVar)), null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bgj(bpnVar, i, b2);
        }
    }

    public static final void g(o7l o7lVar, cpy cpyVar, boolean z, axk axkVar, Function0 function0, final Function0 function1, rk5 rk5Var, final int i, final int i2) {
        o7l o7lVar2;
        int i3;
        cpy cpyVar2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        Function0 function2;
        int i7;
        final axk axkVar2;
        final o7l o7lVar3;
        final cpy cpyVar3;
        final boolean z3;
        final Function0 function3;
        Function0 function4;
        Function0 function5;
        boolean z4;
        cpy cpyVar4;
        boolean z5;
        int i8;
        int i9;
        x8g x8gVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1874079575);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i | (wceVar.h(o7lVar2) ? 4 : 2);
        }
        int i11 = i2 & 2;
        if (i11 != 0) {
            i4 = i3 | 48;
            cpyVar2 = cpyVar;
        } else {
            cpyVar2 = cpyVar;
            i4 = i3 | (wceVar.h(cpyVar2) ? 32 : 16);
        }
        int i12 = i2 & 4;
        if (i12 != 0) {
            i5 = i4 | 384;
            z2 = z;
        } else {
            z2 = z;
            i5 = i4 | (wceVar.i(z2) ? 256 : 128);
        }
        int i13 = i2 & 8;
        if (i13 != 0) {
            i6 = i5 | 3072;
        } else {
            i6 = i5 | (wceVar.f(axkVar == null ? -1 : axkVar.ordinal()) ? 2048 : 1024);
        }
        int i14 = i2 & 16;
        if (i14 != 0) {
            i7 = i6 | 24576;
            function2 = function0;
        } else {
            function2 = function0;
            i7 = i6 | (wceVar.j(function2) ? 16384 : 8192);
        }
        int i15 = (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | i7;
        if (wceVar.t0(i15 & 1, (74899 & i15) != 74898)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i10 != 0 ? l7lVar : o7lVar2;
            cpy cpyVar5 = i11 != 0 ? null : cpyVar2;
            boolean z6 = i12 != 0 ? false : z2;
            axk axkVar3 = i13 != 0 ? axk.Carousel : axkVar;
            if (i14 != 0) {
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new guk((byte) 3);
                    wceVar.R0(objO0);
                }
                function4 = (Function0) objO0;
            } else {
                function4 = function2;
            }
            o7l o7lVarE = phw.e(o7lVar4, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            vlfVar.r(bx8Var, null, null, null, false, a8gVar, null, null, function1, wceVar, ((i15 << 9) & 234881024) | 197040, 216);
            e78.d(wceVar, new uvh(1.0f, true));
            if (z6) {
                wceVar.F0(-1856613264);
                int[] iArr = mxk.a;
                int i16 = iArr[axkVar3.ordinal()];
                if (i16 != 1) {
                    i8 = 2;
                    if (i16 != 2) {
                        k530.a();
                        return;
                    }
                    i9 = R.string.share_memory_show_carousel;
                } else {
                    i8 = 2;
                    i9 = R.string.share_memory_show_grid;
                }
                String strD0 = uq50.d0(wceVar, i9);
                int i17 = iArr[axkVar3.ordinal()];
                if (i17 == 1) {
                    x8gVar = ex8.h;
                } else {
                    if (i17 != i8) {
                        k530.a();
                        return;
                    }
                    x8gVar = bx8.q;
                }
                Function0 function6 = function4;
                vlfVar.r(x8gVar, strD0, strD0, null, false, a8gVar, null, null, function6, wceVar, ((i15 << 12) & 234881024) | 196608, 216);
                function5 = function6;
                z4 = false;
                wceVar.w(false);
            } else {
                function5 = function4;
                z4 = false;
                wceVar.F0(-1855874255);
                wceVar.w(false);
            }
            wceVar.w(true);
            if (cpyVar5 == null) {
                wceVar.F0(164377938);
                wceVar.w(z4);
                z5 = true;
                cpyVar4 = cpyVar5;
            } else {
                wceVar.F0(164377939);
                boolean z7 = z4;
                cpyVar4 = cpyVar5;
                vlf.u.I(cpyVar4, null, null, null, uiy.Size300, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                wceVar = wceVar;
                Unit unit = Unit.a;
                wceVar.w(z7);
                z5 = true;
            }
            wceVar.w(z5);
            z3 = z6;
            axkVar2 = axkVar3;
            o7lVar3 = o7lVar4;
            function3 = function5;
            cpyVar3 = cpyVar4;
        } else {
            wceVar.w0();
            axkVar2 = axkVar;
            o7lVar3 = o7lVar2;
            cpyVar3 = cpyVar2;
            z3 = z2;
            function3 = function2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(cpyVar3, z3, axkVar2, function3, function1, i, i2) { // from class: lxk
                public final /* synthetic */ cpy c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ axk e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ Function0 g;
                public final /* synthetic */ byte h;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.h = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    uhj.g(this.b, this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0, this.h);
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(jpo jpoVar, Function1 function1, rk5 rk5Var, int i) {
        jpoVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-484880939);
        int i2 = (wceVar.j(jpoVar) ? 4 : 2) | i | (wceVar.j(function1) ? 256 : 128);
        byte b2 = 14;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ako akoVar = jpoVar.a;
            if (akoVar instanceof zjo) {
                wceVar.F0(-1112723703);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = b.d(new z1o(9205357640488583168L), vlf.t);
                    wceVar.R0(objO0);
                }
                uhl uhlVar = (uhl) objO0;
                rvp rvpVar = ((zjo) akoVar).b;
                int i3 = i2 & 896;
                boolean z = i3 == 256;
                Object objO1 = wceVar.o0();
                if (z || objO1 == pk5Var) {
                    objO1 = new lp5(function1, (byte) 5);
                    wceVar.R0(objO1);
                }
                Function1 function2 = (Function1) objO1;
                boolean z2 = i3 == 256;
                Object objO2 = wceVar.o0();
                if (z2 || objO2 == pk5Var) {
                    objO2 = new qhm(function1, (byte) 18);
                    wceVar.R0(objO2);
                }
                long j = ((z1o) uhlVar.getValue()).a;
                gh5 gh5VarK = szr.K(382775356, wceVar, new psi((Object) akoVar, (Object) function1, (Object) uhlVar, (byte) 22));
                rvp rvpVar2 = rvp.d;
                x2j.m(rvpVar, function2, (Function0) objO2, j, gh5VarK, wceVar, 24576);
                wceVar.w(false);
            } else if (akoVar.equals(xjo.a)) {
                wceVar.F0(-1111595985);
                r9j.i(null, wceVar, 0);
                wceVar.w(false);
            } else {
                if (!akoVar.equals(wjo.a)) {
                    throw yjx.p(wceVar, -2114107458, false);
                }
                wceVar.F0(-1111490957);
                r9j.j((i2 >> 6) & 14, wceVar, null, function1);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(jpoVar, function1, i, b2);
        }
    }

    public static final void i(m1i m1iVar, cpn cpnVar, boolean z, y3e y3eVar, rk5 rk5Var, int i) {
        m1iVar.getClass();
        y3eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-922802459);
        int i2 = i | (wceVar.j(m1iVar) ? 4 : 2) | (wceVar.h(cpnVar) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(y3eVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Unit unit = Unit.a;
            int i3 = i2 & 14;
            boolean z2 = i3 == 4 || wceVar.j(m1iVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new q1d(m1iVar, null, (byte) 28);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            b5f b5fVar = new b5f(2);
            zfx.b.getClass();
            cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, y29.J, 7);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            float f = y29.G;
            byte b2 = 25;
            j42 j42Var = new j42(f, true, new b31(b2));
            j42 j42Var2 = new j42(f, true, new b31(b2));
            boolean z3 = (i3 == 4 || wceVar.j(m1iVar)) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objO1 = wceVar.o0();
            if (z3 || objO1 == pk5Var) {
                u81 u81Var = new u81((Object) m1iVar, (Object) cpnVar, z, (Object) y3eVar, (byte) 6);
                wceVar.R0(u81Var);
                objO1 = u81Var;
            }
            cm60.o(b5fVar, o7lVarD2, null, csoVarN, j42Var, j42Var2, null, false, null, (Function1) objO1, wceVar, 48, 0, 916);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) m1iVar, (Object) cpnVar, z, (Object) y3eVar, i, (byte) 23);
        }
    }

    public static final void j(ek3 ek3Var, u9v u9vVar, xfx xfxVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        int i3;
        c9e c9eVar = u9vVar.c;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1847506528);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ek3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(u9vVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(xfxVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            ka3 ka3Var = jy9.i;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(ut3.F0(ek3Var.a(l7lVar, ka3Var), 24.0f), 1.0f);
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            String str = c9eVar.d;
            if (str == null) {
                wceVar.F0(659045064);
                wceVar.w(false);
                i3 = 0;
            } else {
                i3 = 0;
                wceVar.F0(659045065);
                c8j.g(str, wceVar, 0);
                wceVar.w(false);
            }
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, i3);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            int i4 = i2;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            vlf.u.y(dpy.f(c9eVar.e), null, null, xfxVar, riy.Size200, null, null, 0, 0, null, wceVar, ((i4 << 3) & 7168) | 24576, 0, 998);
            String str2 = u9vVar.d;
            if ((str2 == null || StringsKt.T(str2) || !u9vVar.h) && StringsKt.T(u9vVar.e)) {
                wceVar.F0(390018268);
                wceVar.w(false);
            } else {
                wceVar.F0(389818380);
                l(u9vVar, xfxVar, function0, null, wceVar, (i4 >> 3) & 1022);
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg(ek3Var, u9vVar, xfxVar, function0, i);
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
    public static final void k(p3q p3qVar, Function1 function1, Function0 function0, Function0 function2, rk5 rk5Var, int i) {
        ss4 ss4Var = ss4.i;
        p3qVar.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2101668836);
        byte b2 = 16;
        int i2 = i | (wceVar.h(p3qVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (p3qVar.equals(n3q.a)) {
            wceVar.F0(1069129352);
            wceVar.w(false);
        } else if (p3qVar instanceof o3q) {
            wceVar.F0(-1216641685);
            uoy uoyVarE = dpy.e(R.string.tagalong_pet_remove_confirm_title, dpy.f(((o3q) p3qVar).b));
            boolean z = true;
            bpy bpyVar = new bpy(R.string.tagalong_pet_remove_confirm_message);
            bpy bpyVar2 = new bpy(R.string.tagalong_drawer_cta_remove);
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            if ((i2 & 14) != 4) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new o0o(function1, p3qVar, b2);
                wceVar.R0(objO0);
            }
            ss4Var.a(uoyVarE, new tb60(bpyVar2, (Function0) objO0), new tb60(new bpy(R.string.cancel), function2), null, null, bpyVar, null, function2, null, null, wceVar, (i2 << 12) & 29360128, 0, 856);
            wceVar.w(false);
        } else {
            if (!p3qVar.equals(m3q.a)) {
                throw yjx.p(wceVar, 1069129008, false);
            }
            ss4Var.a(yjx.h(-1215960894, R.string.tagalong_pet_delete_confirm_title, wceVar), new tb60(new bpy(R.string.tagalong_pet_form_delete), function0), new tb60(new bpy(R.string.cancel), function2), null, null, new bpy(R.string.tagalong_pet_delete_confirm_message), null, function2, null, null, wceVar, (i2 << 12) & 29360128, 0, 856);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) p3qVar, (Object) function1, function0, (Object) function2, i, (byte) 18);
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
    public static final void l(u9v u9vVar, xfx xfxVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        wce wceVar;
        o7l o7lVar2;
        String str;
        String str2;
        boolean z;
        boolean z2;
        wce wceVar2;
        l7l l7lVar;
        wce wceVar3;
        vlf vlfVar = vlf.u;
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(1301643977);
        if ((i & 6) == 0) {
            i2 = (wceVar4.h(u9vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar4.h(xfxVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function1 = function0;
            i2 |= wceVar4.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int i3 = i2 | 3072;
        if (wceVar4.t0(i3 & 1, (i3 & 1171) != 1170)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar4, 0);
            int iHashCode = Long.hashCode(wceVar4.T);
            q2q q2qVarP = wceVar4.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar4, l7lVar2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(vuhVar);
            } else {
                wceVar4.U0();
            }
            h7z.f(wceVar4, iduVarA, ik5.g);
            h7z.f(wceVar4, q2qVarP, ik5.f);
            h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar4, ik5.k);
            h7z.f(wceVar4, o7lVarF, ik5.d);
            String str3 = u9vVar.d;
            String str4 = u9vVar.e;
            boolean z3 = u9vVar.h;
            if (str3 == null || !z3) {
                str = str3;
                str2 = str4;
                z = z3;
                z2 = false;
                wceVar2 = wceVar4;
                l7lVar = l7lVar2;
                wceVar2.F0(86139733);
                wceVar2.w(false);
            } else {
                wceVar4.F0(85744452);
                str2 = str4;
                z = z3;
                str = str3;
                z2 = false;
                l7lVar = l7lVar2;
                vlfVar.t(dpy.f(str3), uiy.Size100, ut3.V0(l7lVar2, czg.Max), false, Boolean.FALSE, null, null, xfxVar, null, null, 2, 1, null, 0, wceVar4, ((i3 << 21) & 234881024) | 1597872, 432, 26280);
                wceVar2 = wceVar4;
                wceVar2.w(false);
            }
            if (str == null || StringsKt.T(str) || !z || StringsKt.T(str2)) {
                wceVar2.F0(86650613);
                wceVar2.w(z2);
                wceVar3 = wceVar2;
            } else {
                apy apyVarD = jg3.d(wceVar2, 86240917, "•");
                wceVar3 = wceVar2;
                uiy uiyVar = uiy.Size100;
                zfx.b.getClass();
                vlfVar.t(apyVarD, uiyVar, ut3.H0(l7lVar, y29.A, 0.0f, 2), false, Boolean.FALSE, null, new uhy(3), xfxVar, null, null, 1, 1, null, 0, wceVar3, ((i3 << 21) & 234881024) | 24624, 432, 26280);
                wceVar3.w(z2);
            }
            l7l l7lVar3 = l7lVar;
            wce wceVar5 = wceVar3;
            egc.p.k(new apy(str2), uiy.Size100, l7lVar3, null, xfxVar, null, null, Boolean.FALSE, false, function1, 1, 2, wceVar5, ((i3 << 21) & 1879048192) | ((i3 << 9) & 57344) | 12583344, 54, 360);
            wceVar = wceVar5;
            wceVar.w(true);
            o7lVar2 = l7lVar3;
        } else {
            wceVar = wceVar4;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) u9vVar, (Object) xfxVar, function0, o7lVar2, i, (byte) 22);
        }
    }

    public static final void m(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-56091911);
        if (wceVar.t0(i & 1, i != 0)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, j62.f, wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lus(i, (byte) 5);
        }
    }

    public static final void n(p1x p1xVar, v1x v1xVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        l7l l7lVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-919875841);
        int i2 = i | (wceVar.j(p1xVar) ? 4 : 2) | (wceVar.h(v1xVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ArrayList arrayList = p1xVar.a;
            int size = arrayList.size();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            zfx.b.getClass();
            o7l o7lVarQ = yg8.Q(ut3.J0(o7lVarD, 0.0f, y29.I, 0.0f, 0.0f, 13), v1xVar == null, new o1r((byte) 21), wceVar, 0);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            l7l l7lVar3 = l7lVar2;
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
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            float f = 0.0f;
            o7l o7lVarH0 = ut3.H0(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), y29.G, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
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
            boolean z = false;
            iaj.E(0, 2, wceVar, phw.g(l7lVar3, y29.E), false);
            a(size, wceVar, 0);
            wceVar.F0(1305033292);
            Iterator it = CollectionsKt.F0(5, arrayList).iterator();
            while (it.hasNext()) {
                d1x d1xVar = (d1x) it.next();
                o7l o7lVarE = phw.e(l7lVar3, 1.0f);
                zfx.b.getClass();
                o7l o7lVarH1 = ut3.H0(o7lVarE, f, y29.A, 1);
                if (1.0f <= 0.0d) {
                    emg.a("invalid weight; must be greater than zero");
                }
                o7l o7lVarD2 = o7lVarH1.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarD2);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF3, ik5.d);
                p9q.n(d1xVar.c, null, false, wceVar, 0, 7);
                vlf.u.J(dpy.f(d1xVar.b), ut3.H0(new uvh(1.0f, true), y29.C, f, 2), null, null, viy.Size150, 0, 2, null, null, null, wceVar, 1597440, 940);
                wceVar.w(true);
                it = it;
                l7lVar3 = l7lVar3;
                z = z;
                f = f;
            }
            boolean z2 = z;
            l7l l7lVar4 = l7lVar3;
            wceVar.w(z2);
            wceVar.w(true);
            mok mokVarC = rj3.c(jy9.c, z2);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar4);
            jk5.j0.getClass();
            vuh vuhVar3 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar3);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            if (v1xVar != null) {
                wceVar.F0(-1502213205);
                zfx.b.getClass();
                l7lVar = l7lVar4;
                fti.z(v1xVar, false, fk3.a.a(ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13), jy9.j), wceVar, ((i2 >> 3) & 14) | 48, 0);
                wceVar.w(z2);
            } else {
                l7lVar = l7lVar4;
                wceVar.F0(-1501917217);
                wceVar.w(z2);
            }
            wceVar.w(true);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) p1xVar, (Object) v1xVar, (Object) o7lVar2, i, (byte) 15);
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
    public static final void o(tby tbyVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        tbyVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1916348341);
        int i2 = i | (wceVar.h(tbyVar) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            owt owtVarB = pwt.b(y29.m);
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            float f = rby.b;
            l7l l7lVar = l7l.b;
            o7l o7lVarX = isg.X(phw.r(l7lVar, f), 8.0f, owtVarB, false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarX, py8.d.d(wceVar), owtVarB);
            float f2 = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVarN, f2, f2, f2, y29.C);
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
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
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            thj.t(tbyVar, function1, wceVar, i3 & 126);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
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
            wceVar.F0(1365012081);
            for (sby sbyVar : tbyVar.e.b) {
                boolean zH = (i4 == 32) | wceVar.h(sbyVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new ycv((Object) function1, (Object) sbyVar, (byte) 25);
                    wceVar.R0(objO0);
                }
                p(sbyVar, (Function0) objO0, wceVar, 0);
            }
            jwo.r(wceVar, false, true, true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((Object) tbyVar, (b4e) function1, o7lVar2, i, (byte) 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v15 */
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
    public static final void p(sby sbyVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        ?? r2;
        boolean z;
        wce wceVar2;
        sby sbyVar2 = sbyVar;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-528317584);
        int i2 = i | (wceVar3.h(sbyVar2) ? 4 : 2) | (wceVar3.j(function0) ? 32 : 16);
        if (wceVar3.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarE);
            jk5.j0.getClass();
            Function0 function1 = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function1);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar3, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar3, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var4);
            jy9.t.D(null, null, 0.0f, wceVar3, 0, 7);
            float f = y29.D;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            o7l o7lVarH0 = ut3.H0(androidx.compose.foundation.b.c(phw.e(l7lVar, 1.0f), false, null, null, function0, 15), 0.0f, f, 1);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar3, 48);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarH0);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function1);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, iduVarA, wa1Var);
            h7z.f(wceVar3, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF2, wa1Var4);
            sbyVar2 = sbyVar;
            x8g x8gVar = sbyVar2.c;
            m1r m1rVar = sbyVar2.d;
            if (x8gVar == null) {
                wceVar3.F0(1094992737);
                r2 = 0;
                wceVar3.w(false);
                z = true;
                wceVar2 = wceVar3;
            } else {
                r2 = 0;
                wceVar3.F0(1094992738);
                z = true;
                ofj.p.o(x8gVar, null, null, m8g.Small, null, wceVar3, 3120, 20);
                wce wceVar4 = wceVar3;
                wceVar4.w(false);
                wceVar2 = wceVar4;
            }
            wce wceVar5 = wceVar2;
            vlf.u.J(sbyVar2.b, new uvh(1.0f, z), null, null, viy.Size150, 0, 0, null, null, null, wceVar5, 24576, 1004);
            wce wceVar6 = wceVar5;
            if (m1rVar == null) {
                wceVar6.F0(1095452157);
                wceVar6.w(r2);
            } else {
                wceVar6.F0(1095452158);
                q(m1rVar, wceVar6, r2);
                wceVar6.w(r2);
            }
            wceVar6.w(z);
            wceVar6.w(z);
            wceVar = wceVar6;
        } else {
            wceVar3.w0();
            wceVar = wceVar3;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(sbyVar2, function0, i, (byte) 26);
        }
    }

    public static final void q(m1r m1rVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1983095832);
        int i2 = (wceVar.h(m1rVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            m1rVar.a(phw.n(l7l.b, ((j39) wceVar.n(lm5.h)).t(rby.a)), wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cgj(m1rVar, i, (byte) 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0228  */
    /* JADX WARN: Code duplicated, block: B:38:0x0230  */
    /* JADX WARN: Code duplicated, block: B:41:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x02ba  */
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
    public static final void r(int i, rk5 rk5Var, o7l o7lVar, Function0 function0, Function1 function1) {
        wce wceVar;
        pk5 pk5Var;
        byte b2;
        boolean z;
        boolean zH;
        Object objO0;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1855198127);
        int i2 = i | (wceVar2.j(function1) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Object[] objArr = new Object[0];
            Object objO1 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO1 == pk5Var2) {
                objO1 = new wi00((byte) 27);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO1, wceVar2, 48);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, f, 0.0f, 2), 0.0f, 0.0f, 0.0f, f, 7);
            float f2 = y29.E;
            byte b3 = 25;
            x05 x05VarA = v05.a(new j42(f2, true, new b31(b3)), jy9.o, wceVar2, 0);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31(b3)), jy9.m, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.trip_assistant_result_feedback_modal_title);
            riy riyVar = riy.Size300;
            kdu kduVar = kdu.a;
            vlfVar.y(bpyVar, kduVar.a(1.0f, l7lVar, true), null, null, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            vlf vlfVar2 = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar2.r(bx8.D, uq50.d0(wceVar2, R.string.close_button_content_description), uq50.d0(wceVar2, R.string.close_button_content_description), null, false, a8g.SMALL, null, null, function0, wceVar2, ((i2 << 21) & 234881024) | 196608, 216);
            wceVar2.w(true);
            vlf vlfVar3 = vlf.v;
            String str = (String) uhlVar.getValue();
            tiy tiyVar = tiy.Size200;
            bpy bpyVar2 = new bpy(R.string.trip_assistant_result_feedback_modal_placeholder);
            fih fihVar = new fih(0, 1, 1, 115);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            boolean zH2 = wceVar2.h(uhlVar);
            Object objO2 = wceVar2.o0();
            if (zH2) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO2 == pk5Var) {
                }
                pk5 pk5Var3 = pk5Var;
                vlfVar3.L(o7lVarE2, null, str, bpyVar2, fihVar, null, 5, tiyVar, false, (Function1) objO2, null, null, wceVar2, 113246214, 0, 6730);
                idu iduVarA2 = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
                int iHashCode3 = Long.hashCode(wceVar2.T);
                q2q q2qVarP3 = wceVar2.p();
                o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA2, wa1Var);
                h7z.f(wceVar2, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF3, wa1Var4);
                jy9 jy9Var = jy9.r;
                jy9Var.y(new bpy(R.string.cancel), null, function0, kduVar.a(1.0f, l7lVar, true), null, false, false, null, null, 0, 0, wceVar2, ((i2 << 3) & 896) | 48, 4080);
                bpy bpyVar3 = new bpy(R.string.trip_assistant_result_feedback_modal_submit);
                boolean z2 = !StringsKt.T((String) uhlVar.getValue());
                o7l o7lVarA = kduVar.a(1.0f, l7lVar, true);
                b2 = 14;
                if ((i2 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                zH = wceVar2.h(uhlVar) | z;
                objO0 = wceVar2.o0();
                if (zH || objO0 == pk5Var3) {
                    objO0 = new bq5(function1, uhlVar, b2);
                    wceVar2.R0(objO0);
                }
                jy9Var.E(bpyVar3, null, (Function0) objO0, o7lVarA, null, z2, false, null, null, 0, 0, wceVar2, 48, 4048);
                wceVar = wceVar2;
                wceVar.w(true);
                wceVar.w(true);
            }
            objO2 = new kbx(uhlVar, HttpConstants.CR);
            wceVar2.R0(objO2);
            pk5 pk5Var4 = pk5Var;
            vlfVar3.L(o7lVarE2, null, str, bpyVar2, fihVar, null, 5, tiyVar, false, (Function1) objO2, null, null, wceVar2, 113246214, 0, 6730);
            idu iduVarA3 = hdu.a(new j42(f2, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
            int iHashCode4 = Long.hashCode(wceVar2.T);
            q2q q2qVarP4 = wceVar2.p();
            o7l o7lVarF4 = e78.F(wceVar2, l7lVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA3, wa1Var);
            h7z.f(wceVar2, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF4, wa1Var4);
            jy9 jy9Var2 = jy9.r;
            jy9Var2.y(new bpy(R.string.cancel), null, function0, kduVar.a(1.0f, l7lVar, true), null, false, false, null, null, 0, 0, wceVar2, ((i2 << 3) & 896) | 48, 4080);
            bpy bpyVar4 = new bpy(R.string.trip_assistant_result_feedback_modal_submit);
            boolean z3 = !StringsKt.T((String) uhlVar.getValue());
            o7l o7lVarA2 = kduVar.a(1.0f, l7lVar, true);
            b2 = 14;
            if ((i2 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            zH = wceVar2.h(uhlVar) | z;
            objO0 = wceVar2.o0();
            if (zH) {
                objO0 = new bq5(function1, uhlVar, b2);
                wceVar2.R0(objO0);
            } else {
                objO0 = new bq5(function1, uhlVar, b2);
                wceVar2.R0(objO0);
            }
            jy9Var2.E(bpyVar4, null, (Function0) objO0, o7lVarA2, null, z3, false, null, null, 0, 0, wceVar2, 48, 4048);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kxt(function1, function0, o7lVar, i, (byte) 2);
        }
    }

    public static final void s(int i, rk5 rk5Var, Function0 function0, Function1 function1) {
        fp9 fp9Var;
        function1.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1227373714);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            int iG = hqwVar.g();
            j39 j39Var = (j39) wceVar.n(lm5.h);
            WeakHashMap weakHashMap = p530.x;
            int i3 = wsy.a(wceVar).s.e().d;
            int iB = (int) (((i2i) ((e430) wceVar.n(lm5.u))).b() & 4294967295L);
            if (i3 <= 0 || iG <= 0) {
                fp9Var = null;
            } else {
                int i4 = iG + i3;
                if (i4 <= iB) {
                    iB = i4;
                }
                fp9Var = new fp9(j39Var.p0(iB));
            }
            Object l6wVar = fp9Var != null ? new l6w(fp9Var.b) : n6w.b;
            boolean zH = wceVar.h(l6wVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = sjk.e(new Pair(f7w.MidExpanded, l6wVar), new Pair(f7w.Hidden, m6w.b));
                wceVar.R0(objO1);
            }
            egc.w.j(null, szr.K(1054365706, wceVar, new htz(function1, function0, hqwVar)), (Map) objO1, false, f7w.MidExpanded, null, null, null, null, null, function0, null, null, wceVar, 24624, (i2 >> 3) & 14, 7145);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new apl(function1, function0, i);
        }
    }

    public static IntStream t(CharSequence charSequence) {
        return charSequence.chars();
    }

    public static IntStream u(CharSequence charSequence) {
        return charSequence.codePoints();
    }

    public static final ArrayList v(ArrayList arrayList, Collection collection, q4e q4eVar) {
        vmh vmhVarF;
        collection.getClass();
        arrayList.size();
        collection.size();
        ArrayList<Pair> arrayListU0 = CollectionsKt.U0(arrayList, collection);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayListU0));
        for (Pair pair : arrayListU0) {
            vmh vmhVar = (vmh) pair.b;
            lc20 lc20Var = (lc20) pair.c;
            int i = lc20Var.h;
            zg1 annotations = lc20Var.getAnnotations();
            ckl name = lc20Var.getName();
            name.getClass();
            boolean zT0 = lc20Var.t0();
            boolean z = lc20Var.j;
            boolean z2 = lc20Var.k;
            if (lc20Var.l != null) {
                int i2 = y69.a;
                z9l z9lVarC = w69.c(q4eVar);
                z9lVarC.getClass();
                vmhVarF = z9lVarC.d().f(vmhVar);
            } else {
                vmhVarF = null;
            }
            vmh vmhVar2 = vmhVarF;
            ysw yswVarC = lc20Var.c();
            yswVarC.getClass();
            arrayList2.add(new lc20(q4eVar, null, i, annotations, name, vmhVar, zT0, z, z2, vmhVar2, yswVarC));
        }
        return arrayList2;
    }

    public static final boolean w(long j, long j2) {
        return j == j2;
    }

    public static final int x(int i) {
        return m6d.b(m6d.c.d(i).booleanValue(), (dnr) m6d.d.d(i), (zlr) m6d.e.d(i));
    }

    public static final dyh y(x9l x9lVar) {
        x9l x9lVar2;
        x9lVar.getClass();
        int i = y69.a;
        Iterator it = x9lVar.H().c0().c().iterator();
        while (true) {
            if (!it.hasNext()) {
                x9lVar2 = null;
                break;
            }
            vmh vmhVar = (vmh) it.next();
            if (!zkh.y(vmhVar)) {
                do4 do4VarC = vmhVar.c0().C();
                int i2 = w69.a;
                if (w69.m(do4VarC, ln4.CLASS) || w69.m(do4VarC, ln4.ENUM_CLASS)) {
                    do4VarC.getClass();
                    x9lVar2 = (x9l) do4VarC;
                    break;
                }
            }
        }
        if (x9lVar2 == null) {
            return null;
        }
        kuk kukVarD0 = x9lVar2.d0();
        dyh dyhVar = kukVarD0 instanceof dyh ? (dyh) kukVarD0 : null;
        return dyhVar == null ? y(x9lVar2) : dyhVar;
    }

    public static long z(String str) {
        Object fctVar;
        long jH0;
        try {
            ect ectVar = gct.c;
            if (str != null) {
                vu9 vu9Var = wu9.c;
                jH0 = bb20.H0(((Instant) DateTimeFormatter.ISO_DATE_TIME.parse(str, new vty((byte) 1))).toEpochMilli(), cv9.MILLISECONDS);
                int i = xty.b;
            } else {
                wu9.c.getClass();
                int i2 = xty.b;
                jH0 = 0;
            }
            fctVar = new xty(jH0);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) == null) {
            return ((xty) fctVar).a;
        }
        wu9.c.getClass();
        int i3 = xty.b;
        return 0L;
    }
}
