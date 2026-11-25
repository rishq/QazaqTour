package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.util.Log;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.maps.ExtensionUtils;
import com.mapbox.maps.ImageContent;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.WeakHashMap;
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

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wgj {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Code duplicated, block: B:104:0x01d0  */
    public static final void A(uad uadVar, ofy ofyVar, su00 su00Var, aso asoVar, o7l o7lVar, Function1 function1, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        Object lo00Var;
        pk5 pk5Var;
        byte b2;
        tfg tfgVar;
        aso asoVar2;
        pk5 pk5Var2;
        Object objO0;
        uad uadVar2 = uadVar;
        uadVar2.getClass();
        ofyVar.getClass();
        su00Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1145627053);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(uadVar2) : wceVar2.j(uadVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(ofyVar) : wceVar2.j(ofyVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(su00Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(asoVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        boolean z = true;
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            uhl uhlVarU = hvo.u(uadVar2.c.a, wceVar2, 0);
            uhl uhlVarT = hvo.t(uadVar2.h.g, "", null, null, null, wceVar2, 48, 14);
            tfg tfgVar2 = su00Var.a;
            tfg tfgVar3 = su00Var.b;
            boolean z2 = ((mek) uhlVarU.getValue()).d.e;
            puq puqVar = su00Var.d;
            huh huhVar = (huh) wceVar2.n(lm5.n);
            Boolean boolValueOf = Boolean.valueOf(z2);
            int i3 = i2 & 14;
            int i4 = i2;
            boolean zF = wceVar2.f(huhVar.ordinal()) | wceVar2.i(z2) | wceVar2.h(tfgVar3) | ((i2 & 7168) == 2048) | (i3 == 4 || ((i4 & 8) != 0 && wceVar2.j(uadVar2)));
            Object objO1 = wceVar2.o0();
            pk5 pk5Var3 = qk5.a;
            if (zF || objO1 == pk5Var3) {
                pk5Var = pk5Var3;
                b2 = 2;
                lo00Var = new lo00(z2, tfgVar3, asoVar, uadVar2, huhVar, (Continuation) null);
                tfgVar = tfgVar3;
                asoVar2 = asoVar;
                uadVar2 = uadVar2;
                wceVar2.R0(lo00Var);
            } else {
                lo00Var = objO1;
                asoVar2 = asoVar;
                pk5Var = pk5Var3;
                tfgVar = tfgVar3;
                b2 = 2;
            }
            isg.l(boolValueOf, tfgVar, asoVar2, (Function2) lo00Var, wceVar2);
            mek mekVar = (mek) uhlVarU.getValue();
            String str = (String) uhlVarT.getValue();
            cik cikVar = uadVar2.p;
            luq luqVar = new luq(new j3h((Object) szr.K(1251407997, wceVar2, new xj00(puqVar, b2)), (byte) 11), (byte) 0);
            boolean zH = wceVar2.h(puqVar);
            Object objO2 = wceVar2.o0();
            if (zH) {
                pk5Var2 = pk5Var;
            } else {
                pk5Var2 = pk5Var;
                if (objO2 == pk5Var2) {
                }
                Function0 function2 = (Function0) objO2;
                if (i3 != 4 && ((i4 & 8) == 0 || !wceVar2.j(uadVar2))) {
                    z = false;
                }
                objO0 = wceVar2.o0();
                if (z || objO0 == pk5Var2) {
                    objO0 = new yx6(uadVar2, (byte) 9);
                    wceVar2.R0(objO0);
                }
                gh5 gh5Var = e250.d;
                gh5 gh5VarK = szr.K(-1884307284, wceVar2, new cmz(su00Var, tfgVar2, ofyVar, uhlVarU));
                int i5 = uad.t;
                int i6 = i4 << 12;
                aij.a(mekVar, function2, str, uadVar, (Function0) objO0, function0, function1, o7lVar, cikVar, luqVar, null, null, gh5Var, gh5VarK, wceVar2, (i6 & 234881024) | (57344 & i6) | 32768 | (i4 & 3670016) | ((i4 << 6) & 29360128));
                wceVar = wceVar2;
            }
            objO2 = new h0x(puqVar, (byte) 24);
            wceVar2.R0(objO2);
            Function0 function3 = (Function0) objO2;
            if (i3 != 4) {
                z = false;
            }
            objO0 = wceVar2.o0();
            if (z) {
                objO0 = new yx6(uadVar2, (byte) 9);
                wceVar2.R0(objO0);
            } else {
                objO0 = new yx6(uadVar2, (byte) 9);
                wceVar2.R0(objO0);
            }
            gh5 gh5Var2 = e250.d;
            gh5 gh5VarK2 = szr.K(-1884307284, wceVar2, new cmz(su00Var, tfgVar2, ofyVar, uhlVarU));
            int i7 = uad.t;
            int i8 = i4 << 12;
            aij.a(mekVar, function3, str, uadVar, (Function0) objO0, function0, function1, o7lVar, cikVar, luqVar, null, null, gh5Var2, gh5VarK2, wceVar2, (i8 & 234881024) | (57344 & i8) | 32768 | (i4 & 3670016) | ((i4 << 6) & 29360128));
            wceVar = wceVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3(uadVar, ofyVar, su00Var, asoVar, o7lVar, function1, function0, i);
        }
    }

    public static final void B(String str, String str2) {
        if (Log.isLoggable(str, 3)) {
            Log.d(str, str2);
        }
    }

    public static final l61 F(b2p b2pVar) {
        b2pVar.getClass();
        m74 m74Var = new m74();
        l61 l61VarF = eo1.f((int) bhw.e(b2pVar.g()), (int) bhw.c(b2pVar.g()), 0, 28);
        d31 d31VarA = e31.a(l61VarF);
        m39 m39VarE = eo1.e();
        huh huhVar = huh.Ltr;
        long jG = b2pVar.g();
        l74 l74Var = m74Var.b;
        j39 j39Var = l74Var.a;
        huh huhVar2 = l74Var.b;
        k74 k74Var = l74Var.c;
        long j = l74Var.d;
        l74Var.a = m39VarE;
        l74Var.b = huhVar;
        l74Var.c = d31VarA;
        l74Var.d = jG;
        d31VarA.q();
        b2p.f(b2pVar, m74Var, b2pVar.g(), null, 6);
        d31VarA.i();
        l74Var.a = j39Var;
        l74Var.b = huhVar2;
        l74Var.c = k74Var;
        l74Var.d = j;
        return l61VarF;
    }

    public static final void H(String str) {
        if (Log.isLoggable("ServiceConnection", 6)) {
            Log.e("ServiceConnection", str);
        }
    }

    public static final void I(String str, Exception exc) {
        if (Log.isLoggable("ServiceConnection", 6)) {
            Log.e("ServiceConnection", str, exc);
        }
    }

    public static final fw3 J(LinkedList linkedList) {
        Integer numB;
        linkedList.isEmpty();
        Iterator it = linkedList.iterator();
        fw3 fw3Var = null;
        while (it.hasNext()) {
            fw3 fw3Var2 = (fw3) it.next();
            if (fw3Var == null || ((numB = a79.b(fw3Var.getVisibility(), fw3Var2.getVisibility())) != null && numB.intValue() < 0)) {
                fw3Var = fw3Var2;
            }
        }
        fw3Var.getClass();
        return fw3Var;
    }

    public static final mo0 K(ikq ikqVar) {
        ikqVar.getClass();
        switch (tkq.a[ikqVar.ordinal()]) {
            case 1:
                return mo0.ThreeDMaps;
            case 2:
                return mo0.TrailFlyoverPreview;
            case 3:
                return mo0.DownloadOfflineMap;
            case 4:
                return mo0.WrongTurnAlerts;
            case 5:
                return mo0.BasicsExplore;
            case 6:
                return mo0.BasicsPlan;
            case 7:
                return mo0.BasicsNavigate;
            case 8:
                return mo0.BasicsCommunity;
            default:
                k530.a();
                return null;
        }
    }

    public static void L(m63 m63Var, m63 m63Var2, m63 m63Var3, m63 m63Var4) {
        pw3 pw3Var = new pw3(m63Var, m63Var2, m63Var3, m63Var4);
        xvv xvvVar = xvv.Debug;
        xvvVar.getClass();
        xgj xgjVar = new xgj(new v6x(xvvVar, w52.X(new sfj[]{pw3Var})), "");
        scj.b = xgjVar;
        String str = "KMP logger initialized with min severity: " + xvvVar;
        xvv xvvVar2 = xvv.Info;
        if (xvvVar.compareTo(xvvVar2) <= 0) {
            xgjVar.b(xvvVar2, "", str);
        }
    }

    public static axs M(vie vieVar, vie vieVar2) {
        vieVar.getClass();
        float[] fArr = new float[2];
        Location.distanceBetween(vieVar.b, vieVar.c, vieVar2.b, vieVar2.c, fArr);
        n3l n3lVar = vieVar2.d;
        double d = 0.0d;
        if (n3lVar != null) {
            double d2 = n3lVar.a;
            n3l n3lVar2 = vieVar.d;
            d = d2 - (n3lVar2 != null ? n3lVar2.a : 0.0d);
        }
        double d3 = d;
        double d4 = fArr[0];
        float f = fArr[1] % 360.0f;
        if (f != 0.0f && Math.signum(f) != Math.signum(360.0f)) {
            f += 360.0f;
        }
        return new axs(d4, f, d3);
    }

    public static final List P(ufu ufuVar) {
        int iE = rzi.E(ufuVar, "id");
        int iE2 = rzi.E(ufuVar, RtspHeaders.Values.SEQ);
        int iE3 = rzi.E(ufuVar, "from");
        int iE4 = rzi.E(ufuVar, "to");
        vei veiVarB = a.b();
        while (ufuVar.g1()) {
            veiVarB.add(new fud(ufuVar.Q0(iE3), (int) ufuVar.getLong(iE), (int) ufuVar.getLong(iE2), ufuVar.Q0(iE4)));
        }
        return CollectionsKt.A0(a.a(veiVarB));
    }

    public static final q5y Q(ofu ofuVar, String str, boolean z) {
        ufu ufuVarI1 = ofuVar.i1("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iE = rzi.E(ufuVarI1, "seqno");
            int iE2 = rzi.E(ufuVarI1, "cid");
            int iE3 = rzi.E(ufuVarI1, "name");
            int iE4 = rzi.E(ufuVarI1, "desc");
            if (iE != -1 && iE2 != -1 && iE3 != -1 && iE4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (ufuVarI1.g1()) {
                    if (((int) ufuVarI1.getLong(iE2)) >= 0) {
                        int i = (int) ufuVarI1.getLong(iE);
                        String strQ0 = ufuVarI1.Q0(iE3);
                        String str2 = ufuVarI1.getLong(iE4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), strQ0);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List listB0 = CollectionsKt.B0(linkedHashMap.entrySet(), new y0o((byte) 23));
                ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
                Iterator it = listB0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM0 = CollectionsKt.M0(arrayList);
                List listB1 = CollectionsKt.B0(linkedHashMap2.entrySet(), new y0o((byte) 24));
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listB1));
                Iterator it2 = listB1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                q5y q5yVar = new q5y(str, z, listM0, CollectionsKt.M0(arrayList2));
                sm30.p(ufuVarI1, null);
                return q5yVar;
            }
            sm30.p(ufuVarI1, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public static final uex R(String str, int i, Float f, List list, List list2, ImageContent imageContent, rk5 rk5Var, int i2, int i3) {
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.G0(-2134754002);
        if ((i3 & 4) != 0) {
            f = null;
        }
        if ((i3 & 16) != 0) {
            list = y9a.b;
        }
        if ((i3 & 32) != 0) {
            list2 = y9a.b;
        }
        ImageContent imageContent2 = (i3 & 64) == 0 ? imageContent : null;
        Integer numValueOf = Integer.valueOf(i);
        b2p b2pVarO0 = cn3.o0(i, wceVar, (i2 >> 3) & 14);
        b2pVarO0.getClass();
        wceVar.G0(315778482);
        List list3 = list;
        List list4 = list2;
        Float f2 = f;
        Object[] objArr = {numValueOf, str, b2pVarO0, f2, false, list3, list4, imageContent2};
        wceVar.G0(-568225417);
        boolean zH = false;
        for (int i4 = 0; i4 < 8; i4++) {
            zH |= wceVar.h(objArr[i4]);
        }
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            objO0 = new uex(str, ExtensionUtils.toMapboxImage(oo3.o(F(b2pVarO0))), f2, list3, list4, imageContent2);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        uex uexVar = (uex) objO0;
        wceVar.w(false);
        wceVar.w(false);
        return uexVar;
    }

    public static final uex S(String str, l61 l61Var, Float f, rk5 rk5Var, int i) {
        str.getClass();
        l61Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1521624403);
        if ((i & 4) != 0) {
            f = null;
        }
        Float f2 = f;
        y9a y9aVar = y9a.b;
        Object[] objArr = {str, l61Var, f2, false, y9aVar, y9aVar, null};
        wceVar.G0(-568225417);
        boolean zH = false;
        for (int i2 = 0; i2 < 7; i2++) {
            zH |= wceVar.h(objArr[i2]);
        }
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            uex uexVar = new uex(str, ExtensionUtils.toMapboxImage(oo3.o(l61Var)), f2, y9aVar, y9aVar, null);
            wceVar.R0(uexVar);
            objO0 = uexVar;
        }
        wceVar.w(false);
        uex uexVar2 = (uex) objO0;
        wceVar.w(false);
        return uexVar2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0212  */
    /* JADX WARN: Code duplicated, block: B:108:0x0214  */
    /* JADX WARN: Code duplicated, block: B:111:0x021c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0229  */
    /* JADX WARN: Code duplicated, block: B:115:0x022b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0232  */
    /* JADX WARN: Code duplicated, block: B:119:0x0234  */
    /* JADX WARN: Code duplicated, block: B:122:0x0242  */
    /* JADX WARN: Code duplicated, block: B:124:0x0247  */
    /* JADX WARN: Code duplicated, block: B:127:0x0253 A[LOOP:14: B:125:0x024a->B:127:0x0253, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0278 A[LOOP:15: B:129:0x0276->B:130:0x0278, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:137:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b7 A[LOOP:17: B:139:0x02ad->B:141:0x02b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:148:0x02da  */
    /* JADX WARN: Code duplicated, block: B:149:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e7 A[LOOP:19: B:151:0x02e1->B:153:0x02e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x0305  */
    /* JADX WARN: Code duplicated, block: B:160:0x030b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0311  */
    /* JADX WARN: Code duplicated, block: B:163:0x0314  */
    /* JADX WARN: Code duplicated, block: B:167:0x0322 A[LOOP:21: B:165:0x031c->B:167:0x0322, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:175:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:196:0x033b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x03f4 A[SYNTHETIC] */
    public static Bitmap T(byte[] bArr) {
        char c;
        int i;
        j3h j3hVar;
        int i2;
        float f;
        float f2;
        int iRound;
        int iRound2;
        int i3;
        byte[] bArr2;
        int i4;
        int iMax;
        int i5;
        int iMax2;
        float[] fArr;
        float[] fArr2;
        int i6;
        int i7;
        byte[] bArr3;
        int i8;
        int i9;
        int i10;
        float[] fArr3;
        int i11;
        int i12;
        int i13;
        float fA;
        int i14;
        int i15;
        float f3;
        float f4;
        int i16;
        int i17;
        float fA2;
        int i18;
        int i19;
        float f5;
        int i20;
        int i21;
        int i22;
        int i23;
        float f6;
        int i24;
        int i25;
        int i26;
        float f7;
        int i27;
        int i28;
        int i29;
        boolean z;
        int i30;
        float[] fArr4;
        bArr.getClass();
        int i31 = 0;
        int i32 = (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        int i33 = 3;
        int i34 = (bArr[3] & 255) | ((bArr[4] & 255) << 8);
        float f8 = (i32 & 63) / 63.0f;
        float f9 = (((i32 >> 6) & 63) / 31.5f) - 1.0f;
        float f10 = (((i32 >> 12) & 63) / 31.5f) - 1.0f;
        float f11 = ((i32 >> 18) & 31) / 31.0f;
        boolean z2 = (i32 >> 23) != 0;
        float f12 = ((i34 >> 3) & 63) / 63.0f;
        float f13 = ((i34 >> 9) & 63) / 63.0f;
        boolean z3 = (i34 >> 15) != 0;
        int i35 = 7;
        if (z3) {
            c = 2;
            i = z2 ? 5 : 7;
        } else {
            c = 2;
            i = i34 & 7;
        }
        int iMax3 = Math.max(3, i);
        int iMax4 = Math.max(3, z3 ? i34 & 7 : z2 ? 5 : 7);
        float f14 = z2 ? (bArr[5] & 15) / 15.0f : 1.0f;
        float f15 = ((bArr[5] >> 4) & 15) / 15.0f;
        int i36 = z2 ? 6 : 5;
        int i37 = 0;
        float f16 = 1.0f;
        int i38 = 0;
        while (i37 < iMax4) {
            for (int i39 = i37 > 0 ? i31 : 1; i39 * iMax4 < (iMax4 - i37) * iMax3; i39++) {
                i38++;
            }
            i37++;
            i31 = 0;
        }
        float[] fArr5 = new float[i38];
        int i40 = 0;
        int i41 = 0;
        while (i40 < i33) {
            int i42 = i40 > 0 ? 0 : 1;
            while (true) {
                i30 = i33;
                fArr4 = fArr5;
                if (i42 * 3 < (3 - i40) * 3) {
                    i41++;
                    i42++;
                    i33 = i30;
                    fArr5 = fArr4;
                }
            }
            i40++;
            i33 = i30;
            fArr5 = fArr4;
        }
        float[] fArr6 = fArr5;
        float[] fArr7 = new float[i41];
        int i43 = i33;
        int i44 = 0;
        int i45 = 0;
        while (i44 < i43) {
            int i46 = i44 > 0 ? 0 : 1;
            while (true) {
                z = z2;
                if (i46 * 3 < (3 - i44) * 3) {
                    i45++;
                    i46++;
                    z2 = z;
                    i43 = 3;
                }
            }
            i44++;
            z2 = z;
            i43 = 3;
        }
        boolean z4 = z2;
        float[] fArr8 = new float[i45];
        int i47 = 0;
        int i48 = 0;
        while (i47 < i38) {
            fArr6[i47] = ((((bArr[i36 + (i48 >> 1)] >> ((i48 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f11;
            i48++;
            i47++;
            fArr8 = fArr8;
        }
        float[] fArr9 = fArr8;
        float f17 = f12 * 1.25f;
        for (int i49 = 0; i49 < i41; i49++) {
            fArr7[i49] = ((((bArr[i36 + (i48 >> 1)] >> ((i48 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f17;
            i48++;
        }
        float f18 = f13 * 1.25f;
        for (int i50 = 0; i50 < i45; i50++) {
            fArr9[i50] = ((((bArr[i36 + (i48 >> 1)] >> ((i48 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f18;
            i48++;
        }
        float[] fArr10 = null;
        if (z4) {
            j3hVar = new j3h((byte) 19, false);
            int i51 = 0;
            int i52 = 0;
            while (true) {
                if (i52 >= 5) {
                    break;
                }
                int i53 = i52 > 0 ? 0 : 1;
                for (int i54 = 5; i53 * 5 < (5 - i52) * i54; i54 = 5) {
                    i51++;
                    i53++;
                }
                i52++;
            }
            float[] fArr11 = new float[i51];
            j3hVar.c = fArr11;
            int length = fArr11.length;
            for (int i55 = 0; i55 < length; i55++) {
                fArr11[i55] = ((((bArr[i36 + (i48 >> 1)] >> ((i48 & 1) << 2)) & 15) / 7.5f) - 1.0f) * f15;
                i48++;
            }
        } else {
            j3hVar = null;
        }
        if (z4) {
            j3hVar.getClass();
            fArr10 = (float[]) j3hVar.c;
        }
        byte b2 = bArr[3];
        boolean z5 = (bArr[c] & 128) != 0;
        boolean z6 = (bArr[4] & 128) != 0;
        int i56 = z6 ? z5 ? 5 : 7 : b2 & 7;
        if (!z6) {
            if (z5) {
                i2 = 5;
            }
            f = i56 / i2;
            if (f > 1.0f) {
                f2 = 32.0f;
            } else {
                f2 = f * 32.0f;
            }
            iRound = Math.round(f2);
            iRound2 = Math.round(f > 1.0f ? 32.0f / f : 32.0f);
            i3 = iRound * iRound2;
            bArr2 = new byte[i3 * 4];
            if (z4) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            iMax = Math.max(iMax3, i4);
            if (z4) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            iMax2 = Math.max(iMax4, i5);
            fArr = new float[iMax];
            fArr2 = new float[iMax2];
            i6 = 0;
            i7 = 0;
            while (i6 < iRound2) {
                fArr3 = fArr10;
                i11 = 0;
                while (i11 < iRound) {
                    byte[] bArr4 = bArr2;
                    i12 = 0;
                    while (i12 < iMax) {
                        fArr[i12] = (float) Math.cos((3.141592653589793d / ((double) iRound)) * ((double) (i11 + 0.5f)) * ((double) i12));
                        i12++;
                        f8 = f8;
                        f14 = f14;
                    }
                    float f19 = f14;
                    float f20 = f8;
                    i13 = 0;
                    while (i13 < iMax2) {
                        fArr2[i13] = (float) Math.cos(((double) i13) * ((double) (i6 + 0.5f)) * (3.141592653589793d / ((double) iRound2)));
                        i13++;
                        i11 = i11;
                    }
                    int i57 = i11;
                    fA = f20;
                    i14 = 0;
                    i15 = 0;
                    while (i14 < iMax4) {
                        f7 = 2.0f * fArr2[i14];
                        if (i14 > 0) {
                            i27 = 0;
                        } else {
                            i27 = 1;
                        }
                        i28 = i14;
                        while (true) {
                            i29 = i15;
                            if (i27 * iMax4 < (iMax4 - i28) * iMax3) {
                                fA = h18.a(fArr6[i29], fArr[i27], f7, fA);
                                i27++;
                                i15 = i29 + 1;
                            }
                        }
                        i14 = i28 + 1;
                        i15 = i29;
                    }
                    f3 = f9;
                    f4 = f10;
                    i16 = 0;
                    i17 = 0;
                    while (i16 < 3) {
                        f6 = fArr2[i16] * 2.0f;
                        if (i16 > 0) {
                            i24 = 0;
                        } else {
                            i24 = 1;
                        }
                        i25 = i24;
                        while (true) {
                            i26 = i16;
                            if (i25 < 3 - i26) {
                                float f21 = fArr[i25] * f6;
                                f3 = (fArr7[i17] * f21) + f3;
                                f4 = (fArr9[i17] * f21) + f4;
                                i25++;
                                i17++;
                                i16 = i26;
                            }
                        }
                        i16 = i26 + 1;
                    }
                    fA2 = f19;
                    if (z4) {
                        i18 = 0;
                        i19 = 0;
                        while (i18 < 5) {
                            f5 = fArr2[i18] * 2.0f;
                            if (i18 > 0) {
                                i20 = 0;
                            } else {
                                i20 = 1;
                            }
                            int i58 = i20;
                            i21 = i18;
                            i22 = i58;
                            while (true) {
                                i23 = iMax3;
                                if (i22 < 5 - i21) {
                                    fArr3.getClass();
                                    int i59 = i22;
                                    fA2 = h18.a(fArr3[i19], fArr[i59], f5, fA2);
                                    i22 = i59 + 1;
                                    i19++;
                                    iMax3 = i23;
                                }
                            }
                            i18 = i21 + 1;
                            iMax3 = i23;
                        }
                    }
                    float f22 = fA - (f3 * 0.6666667f);
                    float f23 = (((fA * 3.0f) - f22) + f4) / 2.0f;
                    bArr4[i7] = (byte) Math.max(0, Math.round(Math.min(f16, f23) * 255.0f));
                    bArr4[i7 + 1] = (byte) Math.max(0, Math.round(Math.min(1.0f, f23 - f4) * 255.0f));
                    bArr4[i7 + 2] = (byte) Math.max(0, Math.round(Math.min(1.0f, f22) * 255.0f));
                    bArr4[i7 + 3] = (byte) Math.max(0, Math.round(Math.min(1.0f, fA2) * 255.0f));
                    i11 = i57 + 1;
                    i7 += 4;
                    f16 = 1.0f;
                    bArr2 = bArr4;
                    f8 = f20;
                    f14 = f19;
                    iMax3 = iMax3;
                }
                i6++;
                fArr10 = fArr3;
                f14 = f14;
                iMax3 = iMax3;
            }
            bArr3 = bArr2;
            for (i8 = 0; i8 < i3; i8++) {
                i9 = i8 * 4;
                i10 = bArr3[i9 + 3] & 255;
                if (i10 < 255) {
                    int i60 = ((bArr3[i9] & 255) * i10) / 255;
                    int i61 = i9 + 1;
                    int i62 = ((bArr3[i61] & 255) * i10) / 255;
                    int i63 = i9 + 2;
                    int i64 = ((bArr3[i63] & 255) * i10) / 255;
                    bArr3[i9] = (byte) i60;
                    bArr3[i61] = (byte) i62;
                    bArr3[i63] = (byte) i64;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr3));
            return bitmapCreateBitmap;
        }
        i35 = b2 & 7;
        i2 = i35;
        f = i56 / i2;
        if (f > 1.0f) {
            f2 = 32.0f;
        } else {
            f2 = f * 32.0f;
        }
        iRound = Math.round(f2);
        iRound2 = Math.round(f > 1.0f ? 32.0f / f : 32.0f);
        i3 = iRound * iRound2;
        bArr2 = new byte[i3 * 4];
        if (z4) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        iMax = Math.max(iMax3, i4);
        if (z4) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        iMax2 = Math.max(iMax4, i5);
        fArr = new float[iMax];
        fArr2 = new float[iMax2];
        i6 = 0;
        i7 = 0;
        while (i6 < iRound2) {
            fArr3 = fArr10;
            i11 = 0;
            while (i11 < iRound) {
                byte[] bArr5 = bArr2;
                i12 = 0;
                while (i12 < iMax) {
                    fArr[i12] = (float) Math.cos((3.141592653589793d / ((double) iRound)) * ((double) (i11 + 0.5f)) * ((double) i12));
                    i12++;
                    f8 = f8;
                    f14 = f14;
                }
                float f110 = f14;
                float f24 = f8;
                i13 = 0;
                while (i13 < iMax2) {
                    fArr2[i13] = (float) Math.cos(((double) i13) * ((double) (i6 + 0.5f)) * (3.141592653589793d / ((double) iRound2)));
                    i13++;
                    i11 = i11;
                }
                int i510 = i11;
                fA = f24;
                i14 = 0;
                i15 = 0;
                while (i14 < iMax4) {
                    f7 = 2.0f * fArr2[i14];
                    if (i14 > 0) {
                        i27 = 0;
                    } else {
                        i27 = 1;
                    }
                    i28 = i14;
                    while (true) {
                        i29 = i15;
                        if (i27 * iMax4 < (iMax4 - i28) * iMax3) {
                            fA = h18.a(fArr6[i29], fArr[i27], f7, fA);
                            i27++;
                            i15 = i29 + 1;
                        }
                    }
                    i14 = i28 + 1;
                    i15 = i29;
                }
                f3 = f9;
                f4 = f10;
                i16 = 0;
                i17 = 0;
                while (i16 < 3) {
                    f6 = fArr2[i16] * 2.0f;
                    if (i16 > 0) {
                        i24 = 0;
                    } else {
                        i24 = 1;
                    }
                    i25 = i24;
                    while (true) {
                        i26 = i16;
                        if (i25 < 3 - i26) {
                            float f25 = fArr[i25] * f6;
                            f3 = (fArr7[i17] * f25) + f3;
                            f4 = (fArr9[i17] * f25) + f4;
                            i25++;
                            i17++;
                            i16 = i26;
                        }
                    }
                    i16 = i26 + 1;
                }
                fA2 = f110;
                if (z4) {
                    i18 = 0;
                    i19 = 0;
                    while (i18 < 5) {
                        f5 = fArr2[i18] * 2.0f;
                        if (i18 > 0) {
                            i20 = 0;
                        } else {
                            i20 = 1;
                        }
                        int i511 = i20;
                        i21 = i18;
                        i22 = i511;
                        while (true) {
                            i23 = iMax3;
                            if (i22 < 5 - i21) {
                                fArr3.getClass();
                                int i512 = i22;
                                fA2 = h18.a(fArr3[i19], fArr[i512], f5, fA2);
                                i22 = i512 + 1;
                                i19++;
                                iMax3 = i23;
                            }
                        }
                        i18 = i21 + 1;
                        iMax3 = i23;
                    }
                }
                float f26 = fA - (f3 * 0.6666667f);
                float f27 = (((fA * 3.0f) - f26) + f4) / 2.0f;
                bArr5[i7] = (byte) Math.max(0, Math.round(Math.min(f16, f27) * 255.0f));
                bArr5[i7 + 1] = (byte) Math.max(0, Math.round(Math.min(1.0f, f27 - f4) * 255.0f));
                bArr5[i7 + 2] = (byte) Math.max(0, Math.round(Math.min(1.0f, f26) * 255.0f));
                bArr5[i7 + 3] = (byte) Math.max(0, Math.round(Math.min(1.0f, fA2) * 255.0f));
                i11 = i510 + 1;
                i7 += 4;
                f16 = 1.0f;
                bArr2 = bArr5;
                f8 = f24;
                f14 = f110;
                iMax3 = iMax3;
            }
            i6++;
            fArr10 = fArr3;
            f14 = f14;
            iMax3 = iMax3;
        }
        bArr3 = bArr2;
        while (i8 < i3) {
            i9 = i8 * 4;
            i10 = bArr3[i9 + 3] & 255;
            if (i10 < 255) {
                int i65 = ((bArr3[i9] & 255) * i10) / 255;
                int i66 = i9 + 1;
                int i67 = ((bArr3[i66] & 255) * i10) / 255;
                int i68 = i9 + 2;
                int i69 = ((bArr3[i68] & 255) * i10) / 255;
                bArr3[i9] = (byte) i65;
                bArr3[i66] = (byte) i67;
                bArr3[i68] = (byte) i69;
            }
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iRound, iRound2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.getClass();
        bitmapCreateBitmap2.copyPixelsFromBuffer(ByteBuffer.wrap(bArr3));
        return bitmapCreateBitmap2;
    }

    public static final vie U(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            return (vie) list.get(0);
        }
        vie[] vieVarArr = (vie[]) list.toArray(new vie[0]);
        return ofj.E((vie[]) Arrays.copyOf(vieVarArr, vieVarArr.length));
    }

    public static final rie V(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it = arrayList.iterator();
        double dMax = Double.NEGATIVE_INFINITY;
        double dMax2 = Double.NEGATIVE_INFINITY;
        double dMin = Double.POSITIVE_INFINITY;
        double dMin2 = Double.POSITIVE_INFINITY;
        while (it.hasNext()) {
            vie vieVar = (vie) it.next();
            double d = vieVar.b;
            double d2 = vieVar.c;
            dMin2 = Math.min(dMin2, d);
            dMax = Math.max(dMax, vieVar.b);
            dMin = Math.min(dMin, d2);
            dMax2 = Math.max(dMax2, d2);
        }
        return new rie(new vie(dMax, dMin, (n3l) null), new vie(dMax, dMax2, (n3l) null), new vie(dMin2, dMin, (n3l) null), new vie(dMin2, dMax2, (n3l) null));
    }

    public static final af00 W(xd00 xd00Var) {
        xd00Var.getClass();
        af00 af00Var = new af00();
        af00Var.a = xd00Var.a;
        af00Var.b = xd00Var.b;
        af00Var.d = xd00Var.c;
        af00Var.e = xd00Var.d;
        af00Var.f = xd00Var.e;
        af00Var.g = xd00Var.f;
        Long l = xd00Var.g;
        af00Var.h = l != null ? l.longValue() : 0L;
        Long l2 = xd00Var.h;
        af00Var.i = l2 != null ? l2.longValue() : 0L;
        af00Var.j = xd00Var.i;
        Integer num = xd00Var.j;
        af00Var.k = num != null ? num.intValue() : 0;
        Integer num2 = xd00Var.k;
        af00Var.l = num2 != null ? num2.intValue() : 0;
        Boolean bool = xd00Var.l;
        af00Var.m = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = xd00Var.m;
        af00Var.n = bool2 != null ? bool2.booleanValue() : false;
        return af00Var;
    }

    public static final void X(String str, Exception exc) {
        if (Log.isLoggable("ServiceConnection", 5)) {
            Log.w("ServiceConnection", str, exc);
        }
    }

    public static void Y(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt("init_without_write", 0).putInt("crash_without_write", 0).commit();
    }

    public static int Z(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return 0;
        }
        try {
            return sharedPreferences.getInt(str, 0);
        } catch (ClassCastException unused) {
            return 0;
        }
    }

    public static final void a(String str, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1581090137);
        int i2 = (wceVar.h(str) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf.u.I(new apy(str), null, null, null, uiy.Size100, 2, 1, null, null, null, wceVar, 1794048, 0, 910);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i, (byte) 15);
        }
    }

    public static final void b(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-133176948);
        int i2 = i | 6;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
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
            gh5Var.invoke(wceVar, Integer.valueOf((i2 >> 6) & 14));
            int i3 = i2;
            vlf vlfVar = vlf.j;
            o7l o7lVarP = a930.P(ut3.J0(l7lVar, 24.0f, 56.0f, 0.0f, 0.0f, 12), 180.0f);
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.button_back_content_description);
            String strD1 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.x(bx8.k, strD0, strD1, o7lVarP, false, a8gVar, null, y7g.b, function0, wceVar, ((i3 << 21) & 234881024) | 12782592, 80);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mgp(o7lVar2, function0, gh5Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01af  */
    /* JADX WARN: Code duplicated, block: B:228:0x054d A[PHI: r7
  0x054d: PHI (r7v48 kotlin.jvm.functions.Function2) = (r7v42 kotlin.jvm.functions.Function2), (r7v49 kotlin.jvm.functions.Function2) binds: [B:227:0x054b, B:223:0x0544] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:232:0x0563  */
    /* JADX WARN: Code duplicated, block: B:235:0x056c  */
    /* JADX WARN: Code duplicated, block: B:238:0x0572 A[PHI: r10
  0x0572: PHI (r10v28 kotlin.jvm.functions.Function1) = (r10v24 kotlin.jvm.functions.Function1), (r10v29 kotlin.jvm.functions.Function1) binds: [B:237:0x0570, B:233:0x0569] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:239:0x0575  */
    /* JADX WARN: Code duplicated, block: B:242:0x057f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0588  */
    /* JADX WARN: Code duplicated, block: B:249:0x058f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0599 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x059b  */
    /* JADX WARN: Code duplicated, block: B:258:0x05d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:262:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:265:0x0634 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0636  */
    /* JADX WARN: Code duplicated, block: B:271:0x065b  */
    /* JADX WARN: Code duplicated, block: B:273:0x0661  */
    /* JADX WARN: Code duplicated, block: B:275:0x0667  */
    /* JADX WARN: Code duplicated, block: B:278:0x0682  */
    /* JADX WARN: Code duplicated, block: B:279:0x0685  */
    /* JADX WARN: Code duplicated, block: B:282:0x0692  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r10v27, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v47 */
    public static final void c(dvu dvuVar, gvl gvlVar, o7l o7lVar, zy zyVar, Function1 function1, Function1 function2, Function2 function3, rk5 rk5Var, int i) {
        ?? r10;
        float f;
        final int i2;
        Object next;
        boolean z;
        float f2;
        float fC;
        SnapshotStateList snapshotStateList;
        Object objPut;
        int i3;
        nuu nuuVar;
        pp00 pp00Var;
        Continuation continuation;
        boolean z2;
        final Function2 function4;
        boolean z3;
        Function1 function5;
        boolean z4;
        Function1 function6;
        boolean z5;
        Object objO0;
        Function1 function7;
        boolean zH;
        Object objO1;
        Object objO2;
        SnapshotStateList snapshotStateList2;
        ?? r11;
        pp00 pp00Var2;
        boolean zH2;
        Object objO3;
        ?? r7;
        int size;
        Object objO4;
        k7i k7iVar;
        Continuation continuation2;
        nuu nuuVar2;
        ArrayList arrayList = dvuVar.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-303833701);
        int i4 = (i & 6) == 0 ? (wceVar.h(dvuVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= wceVar.h(gvlVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar.h(zyVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= wceVar.j(null) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i4 |= wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i4 |= wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= wceVar.j(function3) ? 8388608 : 4194304;
        }
        boolean z6 = true;
        if (wceVar.t0(i4 & 1, (i4 & 4793491) != 4793490)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            nuu nuuVar3 = dvuVar.c;
            Object objO5 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO5 == pk5Var) {
                objO5 = new gbv(nuuVar3);
                wceVar.R0(objO5);
            }
            gbv gbvVar = (gbv) objO5;
            pp00 pp00VarP = hzg.P(gbvVar, "scene", wceVar, 56);
            df1 df1Var = pp00VarP.a;
            uhl uhlVar = pp00VarP.d;
            boolean zH3 = wceVar.h((nuu) df1Var.j0());
            Object objO6 = wceVar.o0();
            if (zH3 || objO6 == pk5Var) {
                objO6 = CollectionsKt.M0(arrayList);
                wceVar.R0(objO6);
            }
            List list = (List) objO6;
            nuu nuuVar4 = (nuu) CollectionsKt.f0(dvuVar.d);
            int i5 = i4;
            jvl jvlVar = (jvl) ((nqw) gvlVar.a).getValue();
            boolean z7 = jvlVar instanceof ivl;
            boolean z8 = z7 && nuuVar4 != null;
            boolean z9 = jvlVar instanceof hvl;
            if (z9) {
                f = 0.0f;
            } else {
                if (z7 == 0) {
                    k530.a();
                    return;
                }
                f = ((ivl) jvlVar).a.b;
            }
            if (z9) {
                i2 = 2;
            } else {
                if (!z7) {
                    k530.a();
                    return;
                }
                i2 = ((ivl) jvlVar).a.a;
            }
            List list2 = list;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((nnl) it.next()).b);
            }
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((nnl) it2.next()).b);
            }
            if (Intrinsics.f(CollectionsKt.U(arrayList2), CollectionsKt.U(arrayList3)) && arrayList3.size() <= arrayList2.size()) {
                Iterator it3 = iz4.h(arrayList3).iterator();
                while (true) {
                    if (!((oug) it3).d) {
                        next = null;
                        break;
                    }
                    next = ((hug) it3).next();
                    int iIntValue = ((Number) next).intValue();
                    Iterator it4 = it3;
                    if (!Intrinsics.f(arrayList3.get(iIntValue), arrayList2.get(iIntValue))) {
                        break;
                    } else {
                        it3 = it4;
                    }
                }
                if (((Integer) next) != null || arrayList3.size() == arrayList2.size()) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            Object objO7 = wceVar.o0();
            if (objO7 == pk5Var) {
                objO7 = new sqw();
                wceVar.R0(objO7);
            }
            sqw sqwVar = (sqw) objO7;
            Object objO8 = wceVar.o0();
            if (objO8 == pk5Var) {
                objO8 = hgn.a();
                wceVar.R0(objO8);
            }
            tgl tglVar = (tgl) objO8;
            bd1 bd1Var = new bd1((nuu) df1Var.j0());
            nqw nqwVar = (nqw) uhlVar;
            final boolean z10 = z;
            bd1 bd1Var2 = new bd1((nuu) nqwVar.getValue());
            int iB = tglVar.b(bd1Var);
            if (iB >= 0) {
                f2 = tglVar.c[iB];
            } else {
                f2 = 0.0f;
                tglVar.f(bd1Var, 0.0f);
            }
            float f3 = f2;
            if (!z8 && !Intrinsics.f(nqwVar.getValue(), nuuVar3) && tglVar.b(bd1Var2) >= 0) {
                fC = tglVar.c(bd1Var2);
            } else if (bd1Var.equals(bd1Var2)) {
                fC = f3;
            } else {
                fC = (z10 || z8) ? f3 - 1.0f : f3 + 1.0f;
            }
            sqwVar.put(bd1Var2, nqwVar.getValue());
            dqw dqwVar = sqwVar.c;
            tglVar.f(bd1Var2, fC);
            ArrayList arrayList4 = dvuVar.b;
            Object objO9 = wceVar.o0();
            if (objO9 == pk5Var) {
                objO9 = new SnapshotStateList();
                wceVar.R0(objO9);
            }
            SnapshotStateList snapshotStateList3 = (SnapshotStateList) objO9;
            boolean zJ = wceVar.j(arrayList4);
            float f4 = fC;
            Object objO10 = wceVar.o0();
            if (zJ || objO10 == pk5Var) {
                objO10 = new ewj(arrayList4, snapshotStateList3, null, (byte) 23);
                wceVar.R0(objO10);
            }
            isg.k(wceVar, arrayList4, (Function2) objO10);
            List listM0 = CollectionsKt.M0(dqwVar);
            snapshotStateList3.getClass();
            boolean zH4 = wceVar.h(listM0) | wceVar.h(cn3.W(snapshotStateList3).c()) | wceVar.h(tglVar.toString());
            Object objO11 = wceVar.o0();
            if (zH4 || objO11 == pk5Var) {
                bqj bqjVar = new bqj();
                ArrayList arrayList5 = new ArrayList();
                List listB0 = CollectionsKt.B0(dqwVar, new ne6((Object) tglVar, (byte) 17));
                ArrayList<nuu> arrayList6 = new ArrayList(jz4.q(10, listB0));
                Iterator it5 = listB0.iterator();
                while (it5.hasNext()) {
                    arrayList6.add((nuu) ((Map.Entry) it5.next()).getValue());
                }
                for (nuu nuuVar5 : arrayList6) {
                    if (!arrayList5.contains(nuuVar5)) {
                        arrayList5.add(nuuVar5);
                    }
                }
                ArrayList arrayListS0 = CollectionsKt.s0(snapshotStateList3, arrayList5);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean zF = Intrinsics.f(nqwVar.getValue(), CollectionsKt.U(arrayList5));
                int size2 = arrayListS0.size();
                int i6 = 0;
                while (i6 < size2) {
                    SnapshotStateList snapshotStateList4 = snapshotStateList3;
                    nuu nuuVar6 = (nuu) arrayListS0.get(i6);
                    boolean z11 = zF;
                    List listB = nuuVar6.b();
                    ArrayList arrayList7 = arrayListS0;
                    int i7 = size2;
                    int i8 = i6;
                    ArrayList arrayList8 = new ArrayList(jz4.q(10, listB));
                    Iterator it6 = listB.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(((nnl) it6.next()).b);
                    }
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj : arrayList8) {
                        if (!linkedHashSet.contains(obj)) {
                            arrayList9.add(obj);
                        }
                    }
                    Set setQ0 = CollectionsKt.Q0(arrayList9);
                    if (z11 || Intrinsics.f(nqwVar.getValue(), nuuVar6)) {
                        objPut = bqjVar.put(new bd1(nuuVar6), CollectionsKt.P0(linkedHashSet));
                    } else {
                        bd1 bd1Var3 = new bd1(nuuVar6);
                        List listB2 = ((nuu) nqwVar.getValue()).b();
                        ArrayList arrayList10 = new ArrayList(jz4.q(10, listB2));
                        Iterator it7 = listB2.iterator();
                        while (it7.hasNext()) {
                            arrayList10.add(((nnl) it7.next()).b);
                        }
                        objPut = bqjVar.put(bd1Var3, CollectionsKt.Q0(arrayList10));
                    }
                    linkedHashSet.addAll(setQ0);
                    i6 = i8 + 1;
                    arrayListS0 = arrayList7;
                    snapshotStateList3 = snapshotStateList4;
                    zF = z11;
                    size2 = i7;
                }
                snapshotStateList = snapshotStateList3;
                if (!zF) {
                    bqjVar.put(new bd1((nuu) nqwVar.getValue()), jaa.b);
                }
                objO11 = bqjVar.b();
                wceVar.R0(objO11);
            } else {
                snapshotStateList = snapshotStateList3;
            }
            Map map = (Map) objO11;
            nuu nuuVar7 = f3 >= f4 ? (nuu) df1Var.j0() : (nuu) nqwVar.getValue();
            if (z8) {
                wceVar.F0(-2006245323);
                if (Intrinsics.f(df1Var.j0(), nuuVar4)) {
                    i3 = 131072;
                    z2 = false;
                    continuation2 = null;
                    wceVar.F0(-2005987961);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-2006191693);
                    Float fValueOf = Float.valueOf(f);
                    boolean zJ2 = wceVar.j(gbvVar) | wceVar.e(f) | wceVar.h(nuuVar4);
                    Object objO12 = wceVar.o0();
                    if (zJ2 || objO12 == pk5Var) {
                        i3 = 131072;
                        continuation2 = null;
                        kbb kbbVar = new kbb((byte) 1, f, gbvVar, nuuVar4, continuation2);
                        nuuVar2 = nuuVar4;
                        wceVar.R0(kbbVar);
                        objO12 = kbbVar;
                    } else {
                        nuuVar2 = nuuVar4;
                        i3 = 131072;
                        continuation2 = null;
                    }
                    isg.m(nuuVar2, fValueOf, (Function2) objO12, wceVar);
                    z2 = false;
                    wceVar.w(false);
                }
                wceVar.w(z2);
                pp00Var = pp00VarP;
                continuation = continuation2;
            } else {
                i3 = 131072;
                Continuation continuation3 = null;
                wceVar.F0(-2005910120);
                boolean zJ3 = wceVar.j(gbvVar) | wceVar.h(nuuVar3) | wceVar.h(pp00VarP);
                Object objO13 = wceVar.o0();
                if (zJ3 || objO13 == pk5Var) {
                    yz0 yz0Var = new yz0(gbvVar, nuuVar3, pp00VarP, continuation3, HttpConstants.CR);
                    nuuVar = nuuVar3;
                    pp00Var = pp00VarP;
                    continuation = null;
                    wceVar.R0(yz0Var);
                    objO13 = yz0Var;
                } else {
                    pp00Var = pp00VarP;
                    nuuVar = nuuVar3;
                    continuation = null;
                }
                isg.k(wceVar, nuuVar, (Function2) objO13);
                z2 = false;
                wceVar.w(false);
            }
            boolean zI = wceVar.i(z8) | wceVar.h(nuuVar7) | wceVar.f(i2);
            if (((i5 & 29360128) ^ 12582912) > 8388608) {
                function4 = function3;
                if (wceVar.h(function4)) {
                    z3 = true;
                }
                boolean zI2 = zI | z3 | wceVar.i(z10);
                if (((i5 & 3670016) ^ 1572864) > 1048576) {
                    function5 = function2;
                    if (!wceVar.h(function5)) {
                        z4 = true;
                    }
                    boolean z12 = zI2 | z4;
                    if (((i5 & 458752) ^ 196608) > i3) {
                        function6 = function1;
                        if (!wceVar.h(function6)) {
                        }
                        z5 = z12 | z6;
                        objO0 = wceVar.o0();
                        if (z5 || objO0 == pk5Var) {
                            final nuu nuuVar8 = nuuVar7;
                            final Function1 function8 = function6;
                            final Function1 function9 = function5;
                            final boolean z13 = z8;
                            Function1 function10 = new Function1() { // from class: inl
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    ei6 ei6Var;
                                    ei6 ei6Var2;
                                    ei6 ei6Var3;
                                    qc1 qc1Var = (qc1) obj2;
                                    boolean z14 = z13;
                                    nuu nuuVar9 = nuuVar8;
                                    if (z14) {
                                        Object obj3 = nuuVar9.a().get(gjk.l.toString());
                                        if (obj3 == null) {
                                            obj3 = null;
                                        }
                                        Function2 function11 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                        int i9 = i2;
                                        return (function11 == null || (ei6Var3 = (ei6) function11.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                                    }
                                    if (z10) {
                                        Object obj4 = nuuVar9.a().get(fb20.k.toString());
                                        if (obj4 == null) {
                                            obj4 = null;
                                        }
                                        Function1 function12 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                        return (function12 == null || (ei6Var2 = (ei6) function12.invoke(qc1Var)) == null) ? (ei6) function9.invoke(qc1Var) : ei6Var2;
                                    }
                                    Object obj5 = nuuVar9.a().get(e3o.l.toString());
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    Function1 function13 = p310.f(1, obj5) ? (Function1) obj5 : null;
                                    return (function13 == null || (ei6Var = (ei6) function13.invoke(qc1Var)) == null) ? (ei6) function8.invoke(qc1Var) : ei6Var;
                                }
                            };
                            wceVar.R0(function10);
                            objO0 = function10;
                        }
                        function7 = (Function1) objO0;
                        els elsVar = new els();
                        zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
                        objO1 = wceVar.o0();
                        if (zH || objO1 == pk5Var) {
                            objO1 = new bbc((Object) function7, f4, (byte) 2);
                            wceVar.R0(objO1);
                        }
                        Function1 function11 = (Function1) objO1;
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = new t9l(HttpConstants.CR);
                            wceVar.R0(objO2);
                        }
                        snapshotStateList2 = snapshotStateList;
                        r11 = wceVar;
                        pp00Var2 = pp00Var;
                        oo3.a(pp00Var2, o7lVar, function11, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
                        zH2 = r11.h(pp00Var2) | r11.j(tglVar);
                        objO3 = r11.o0();
                        if (!zH2 || objO3 == pk5Var) {
                            Continuation continuation4 = continuation;
                            n0j n0jVar = new n0j(pp00Var2, sqwVar, tglVar, continuation4, (byte) 27);
                            r7 = continuation4;
                            r11.R0(n0jVar);
                            objO3 = n0jVar;
                        } else {
                            r7 = continuation;
                        }
                        isg.k(r11, pp00Var2, (Function2) objO3);
                        size = snapshotStateList2.size() - 1;
                        r10 = r11;
                        if (size >= 0) {
                            if (snapshotStateList2.get(size) == null) {
                                rbc.f();
                                return;
                            }
                            objO4 = r11.o0();
                            if (objO4 == pk5Var) {
                                objO4 = isg.y(h.b, r11);
                                r11.R0(objO4);
                            }
                            r11.A0(43488072, r7);
                            if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                                k7iVar = k7i.RESUMED;
                            } else {
                                k7iVar = k7i.STARTED;
                            }
                            shj.U(k7iVar, r11);
                            s5j.a.getClass();
                            bx9 bx9Var = cvu.a;
                            throw r7;
                        }
                    } else {
                        function6 = function1;
                    }
                    if ((i5 & 196608) != i3) {
                        z6 = z2;
                    }
                    z5 = z12 | z6;
                    objO0 = wceVar.o0();
                    if (z5) {
                        final nuu nuuVar9 = nuuVar7;
                        final Function1 function12 = function6;
                        final Function1 function13 = function5;
                        final boolean z14 = z8;
                        Function1 function14 = new Function1() { // from class: inl
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ei6 ei6Var;
                                ei6 ei6Var2;
                                ei6 ei6Var3;
                                qc1 qc1Var = (qc1) obj2;
                                boolean z15 = z14;
                                nuu nuuVar10 = nuuVar9;
                                if (z15) {
                                    Object obj3 = nuuVar10.a().get(gjk.l.toString());
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    Function2 function15 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                    int i9 = i2;
                                    return (function15 == null || (ei6Var3 = (ei6) function15.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                                }
                                if (z10) {
                                    Object obj4 = nuuVar10.a().get(fb20.k.toString());
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    Function1 function16 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                    return (function16 == null || (ei6Var2 = (ei6) function16.invoke(qc1Var)) == null) ? (ei6) function13.invoke(qc1Var) : ei6Var2;
                                }
                                Object obj5 = nuuVar10.a().get(e3o.l.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                Function1 function17 = p310.f(1, obj5) ? (Function1) obj5 : null;
                                return (function17 == null || (ei6Var = (ei6) function17.invoke(qc1Var)) == null) ? (ei6) function12.invoke(qc1Var) : ei6Var;
                            }
                        };
                        wceVar.R0(function14);
                        objO0 = function14;
                    } else {
                        final nuu nuuVar10 = nuuVar7;
                        final Function1 function15 = function6;
                        final Function1 function16 = function5;
                        final boolean z15 = z8;
                        Function1 function17 = new Function1() { // from class: inl
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ei6 ei6Var;
                                ei6 ei6Var2;
                                ei6 ei6Var3;
                                qc1 qc1Var = (qc1) obj2;
                                boolean z16 = z15;
                                nuu nuuVar11 = nuuVar10;
                                if (z16) {
                                    Object obj3 = nuuVar11.a().get(gjk.l.toString());
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    Function2 function18 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                    int i9 = i2;
                                    return (function18 == null || (ei6Var3 = (ei6) function18.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                                }
                                if (z10) {
                                    Object obj4 = nuuVar11.a().get(fb20.k.toString());
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    Function1 function19 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                    return (function19 == null || (ei6Var2 = (ei6) function19.invoke(qc1Var)) == null) ? (ei6) function16.invoke(qc1Var) : ei6Var2;
                                }
                                Object obj5 = nuuVar11.a().get(e3o.l.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                Function1 function110 = p310.f(1, obj5) ? (Function1) obj5 : null;
                                return (function110 == null || (ei6Var = (ei6) function110.invoke(qc1Var)) == null) ? (ei6) function15.invoke(qc1Var) : ei6Var;
                            }
                        };
                        wceVar.R0(function17);
                        objO0 = function17;
                    }
                    function7 = (Function1) objO0;
                    els elsVar2 = new els();
                    zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
                    objO1 = wceVar.o0();
                    if (zH) {
                        objO1 = new bbc((Object) function7, f4, (byte) 2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new bbc((Object) function7, f4, (byte) 2);
                        wceVar.R0(objO1);
                    }
                    Function1 function18 = (Function1) objO1;
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new t9l(HttpConstants.CR);
                        wceVar.R0(objO2);
                    }
                    snapshotStateList2 = snapshotStateList;
                    r11 = wceVar;
                    pp00Var2 = pp00Var;
                    oo3.a(pp00Var2, o7lVar, function18, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar2, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
                    zH2 = r11.h(pp00Var2) | r11.j(tglVar);
                    objO3 = r11.o0();
                    if (zH2) {
                        Continuation continuation5 = continuation;
                        n0j n0jVar2 = new n0j(pp00Var2, sqwVar, tglVar, continuation5, (byte) 27);
                        r7 = continuation5;
                        r11.R0(n0jVar2);
                        objO3 = n0jVar2;
                    } else {
                        Continuation continuation6 = continuation;
                        n0j n0jVar3 = new n0j(pp00Var2, sqwVar, tglVar, continuation6, (byte) 27);
                        r7 = continuation6;
                        r11.R0(n0jVar3);
                        objO3 = n0jVar3;
                    }
                    isg.k(r11, pp00Var2, (Function2) objO3);
                    size = snapshotStateList2.size() - 1;
                    r10 = r11;
                    if (size >= 0) {
                        if (snapshotStateList2.get(size) == null) {
                            rbc.f();
                            return;
                        }
                        objO4 = r11.o0();
                        if (objO4 == pk5Var) {
                            objO4 = isg.y(h.b, r11);
                            r11.R0(objO4);
                        }
                        r11.A0(43488072, r7);
                        if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                            k7iVar = k7i.RESUMED;
                        } else {
                            k7iVar = k7i.STARTED;
                        }
                        shj.U(k7iVar, r11);
                        s5j.a.getClass();
                        bx9 bx9Var2 = cvu.a;
                        throw r7;
                    }
                } else {
                    function5 = function2;
                }
                if ((i5 & 1572864) == 1048576) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                boolean z16 = zI2 | z4;
                if (((i5 & 458752) ^ 196608) > i3) {
                    function6 = function1;
                    if (!wceVar.h(function6)) {
                    }
                    z5 = z16 | z6;
                    objO0 = wceVar.o0();
                    if (z5) {
                        final nuu nuuVar11 = nuuVar7;
                        final Function1 function19 = function6;
                        final Function1 function110 = function5;
                        final boolean z17 = z8;
                        Function1 function111 = new Function1() { // from class: inl
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ei6 ei6Var;
                                ei6 ei6Var2;
                                ei6 ei6Var3;
                                qc1 qc1Var = (qc1) obj2;
                                boolean z18 = z17;
                                nuu nuuVar12 = nuuVar11;
                                if (z18) {
                                    Object obj3 = nuuVar12.a().get(gjk.l.toString());
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    Function2 function112 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                    int i9 = i2;
                                    return (function112 == null || (ei6Var3 = (ei6) function112.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                                }
                                if (z10) {
                                    Object obj4 = nuuVar12.a().get(fb20.k.toString());
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    Function1 function113 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                    return (function113 == null || (ei6Var2 = (ei6) function113.invoke(qc1Var)) == null) ? (ei6) function110.invoke(qc1Var) : ei6Var2;
                                }
                                Object obj5 = nuuVar12.a().get(e3o.l.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                Function1 function114 = p310.f(1, obj5) ? (Function1) obj5 : null;
                                return (function114 == null || (ei6Var = (ei6) function114.invoke(qc1Var)) == null) ? (ei6) function19.invoke(qc1Var) : ei6Var;
                            }
                        };
                        wceVar.R0(function111);
                        objO0 = function111;
                    } else {
                        final nuu nuuVar12 = nuuVar7;
                        final Function1 function112 = function6;
                        final Function1 function113 = function5;
                        final boolean z18 = z8;
                        Function1 function114 = new Function1() { // from class: inl
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ei6 ei6Var;
                                ei6 ei6Var2;
                                ei6 ei6Var3;
                                qc1 qc1Var = (qc1) obj2;
                                boolean z19 = z18;
                                nuu nuuVar13 = nuuVar12;
                                if (z19) {
                                    Object obj3 = nuuVar13.a().get(gjk.l.toString());
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    Function2 function115 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                    int i9 = i2;
                                    return (function115 == null || (ei6Var3 = (ei6) function115.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                                }
                                if (z10) {
                                    Object obj4 = nuuVar13.a().get(fb20.k.toString());
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    Function1 function116 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                    return (function116 == null || (ei6Var2 = (ei6) function116.invoke(qc1Var)) == null) ? (ei6) function113.invoke(qc1Var) : ei6Var2;
                                }
                                Object obj5 = nuuVar13.a().get(e3o.l.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                Function1 function117 = p310.f(1, obj5) ? (Function1) obj5 : null;
                                return (function117 == null || (ei6Var = (ei6) function117.invoke(qc1Var)) == null) ? (ei6) function112.invoke(qc1Var) : ei6Var;
                            }
                        };
                        wceVar.R0(function114);
                        objO0 = function114;
                    }
                    function7 = (Function1) objO0;
                    els elsVar3 = new els();
                    zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
                    objO1 = wceVar.o0();
                    if (zH) {
                        objO1 = new bbc((Object) function7, f4, (byte) 2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new bbc((Object) function7, f4, (byte) 2);
                        wceVar.R0(objO1);
                    }
                    Function1 function115 = (Function1) objO1;
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new t9l(HttpConstants.CR);
                        wceVar.R0(objO2);
                    }
                    snapshotStateList2 = snapshotStateList;
                    r11 = wceVar;
                    pp00Var2 = pp00Var;
                    oo3.a(pp00Var2, o7lVar, function115, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar3, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
                    zH2 = r11.h(pp00Var2) | r11.j(tglVar);
                    objO3 = r11.o0();
                    if (zH2) {
                        Continuation continuation7 = continuation;
                        n0j n0jVar4 = new n0j(pp00Var2, sqwVar, tglVar, continuation7, (byte) 27);
                        r7 = continuation7;
                        r11.R0(n0jVar4);
                        objO3 = n0jVar4;
                    } else {
                        Continuation continuation8 = continuation;
                        n0j n0jVar5 = new n0j(pp00Var2, sqwVar, tglVar, continuation8, (byte) 27);
                        r7 = continuation8;
                        r11.R0(n0jVar5);
                        objO3 = n0jVar5;
                    }
                    isg.k(r11, pp00Var2, (Function2) objO3);
                    size = snapshotStateList2.size() - 1;
                    r10 = r11;
                    if (size >= 0) {
                        if (snapshotStateList2.get(size) == null) {
                            rbc.f();
                            return;
                        }
                        objO4 = r11.o0();
                        if (objO4 == pk5Var) {
                            objO4 = isg.y(h.b, r11);
                            r11.R0(objO4);
                        }
                        r11.A0(43488072, r7);
                        if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                            k7iVar = k7i.RESUMED;
                        } else {
                            k7iVar = k7i.STARTED;
                        }
                        shj.U(k7iVar, r11);
                        s5j.a.getClass();
                        bx9 bx9Var3 = cvu.a;
                        throw r7;
                    }
                } else {
                    function6 = function1;
                }
                if ((i5 & 196608) != i3) {
                    z6 = z2;
                }
                z5 = z16 | z6;
                objO0 = wceVar.o0();
                if (z5) {
                    final nuu nuuVar13 = nuuVar7;
                    final Function1 function116 = function6;
                    final Function1 function117 = function5;
                    final boolean z19 = z8;
                    Function1 function118 = new Function1() { // from class: inl
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ei6 ei6Var;
                            ei6 ei6Var2;
                            ei6 ei6Var3;
                            qc1 qc1Var = (qc1) obj2;
                            boolean z110 = z19;
                            nuu nuuVar14 = nuuVar13;
                            if (z110) {
                                Object obj3 = nuuVar14.a().get(gjk.l.toString());
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                Function2 function119 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                int i9 = i2;
                                return (function119 == null || (ei6Var3 = (ei6) function119.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                            }
                            if (z10) {
                                Object obj4 = nuuVar14.a().get(fb20.k.toString());
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                Function1 function1110 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                return (function1110 == null || (ei6Var2 = (ei6) function1110.invoke(qc1Var)) == null) ? (ei6) function117.invoke(qc1Var) : ei6Var2;
                            }
                            Object obj5 = nuuVar14.a().get(e3o.l.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            Function1 function1111 = p310.f(1, obj5) ? (Function1) obj5 : null;
                            return (function1111 == null || (ei6Var = (ei6) function1111.invoke(qc1Var)) == null) ? (ei6) function116.invoke(qc1Var) : ei6Var;
                        }
                    };
                    wceVar.R0(function118);
                    objO0 = function118;
                } else {
                    final nuu nuuVar14 = nuuVar7;
                    final Function1 function119 = function6;
                    final Function1 function1110 = function5;
                    final boolean z110 = z8;
                    Function1 function1111 = new Function1() { // from class: inl
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ei6 ei6Var;
                            ei6 ei6Var2;
                            ei6 ei6Var3;
                            qc1 qc1Var = (qc1) obj2;
                            boolean z111 = z110;
                            nuu nuuVar15 = nuuVar14;
                            if (z111) {
                                Object obj3 = nuuVar15.a().get(gjk.l.toString());
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                Function2 function1112 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                int i9 = i2;
                                return (function1112 == null || (ei6Var3 = (ei6) function1112.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                            }
                            if (z10) {
                                Object obj4 = nuuVar15.a().get(fb20.k.toString());
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                Function1 function1113 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                return (function1113 == null || (ei6Var2 = (ei6) function1113.invoke(qc1Var)) == null) ? (ei6) function1110.invoke(qc1Var) : ei6Var2;
                            }
                            Object obj5 = nuuVar15.a().get(e3o.l.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            Function1 function1114 = p310.f(1, obj5) ? (Function1) obj5 : null;
                            return (function1114 == null || (ei6Var = (ei6) function1114.invoke(qc1Var)) == null) ? (ei6) function119.invoke(qc1Var) : ei6Var;
                        }
                    };
                    wceVar.R0(function1111);
                    objO0 = function1111;
                }
                function7 = (Function1) objO0;
                els elsVar4 = new els();
                zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
                objO1 = wceVar.o0();
                if (zH) {
                    objO1 = new bbc((Object) function7, f4, (byte) 2);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new bbc((Object) function7, f4, (byte) 2);
                    wceVar.R0(objO1);
                }
                Function1 function1112 = (Function1) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new t9l(HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                snapshotStateList2 = snapshotStateList;
                r11 = wceVar;
                pp00Var2 = pp00Var;
                oo3.a(pp00Var2, o7lVar, function1112, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar4, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
                zH2 = r11.h(pp00Var2) | r11.j(tglVar);
                objO3 = r11.o0();
                if (zH2) {
                    Continuation continuation9 = continuation;
                    n0j n0jVar6 = new n0j(pp00Var2, sqwVar, tglVar, continuation9, (byte) 27);
                    r7 = continuation9;
                    r11.R0(n0jVar6);
                    objO3 = n0jVar6;
                } else {
                    Continuation continuation10 = continuation;
                    n0j n0jVar7 = new n0j(pp00Var2, sqwVar, tglVar, continuation10, (byte) 27);
                    r7 = continuation10;
                    r11.R0(n0jVar7);
                    objO3 = n0jVar7;
                }
                isg.k(r11, pp00Var2, (Function2) objO3);
                size = snapshotStateList2.size() - 1;
                r10 = r11;
                if (size >= 0) {
                    if (snapshotStateList2.get(size) == null) {
                        rbc.f();
                        return;
                    }
                    objO4 = r11.o0();
                    if (objO4 == pk5Var) {
                        objO4 = isg.y(h.b, r11);
                        r11.R0(objO4);
                    }
                    r11.A0(43488072, r7);
                    if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                        k7iVar = k7i.RESUMED;
                    } else {
                        k7iVar = k7i.STARTED;
                    }
                    shj.U(k7iVar, r11);
                    s5j.a.getClass();
                    bx9 bx9Var4 = cvu.a;
                    throw r7;
                }
            } else {
                function4 = function3;
            }
            if ((i5 & 12582912) == 8388608) {
                z3 = true;
            } else {
                z3 = z2;
            }
            boolean zI3 = zI | z3 | wceVar.i(z10);
            if (((i5 & 3670016) ^ 1572864) > 1048576) {
                function5 = function2;
                if (!wceVar.h(function5)) {
                    z4 = true;
                }
                boolean z111 = zI3 | z4;
                if (((i5 & 458752) ^ 196608) > i3) {
                    function6 = function1;
                    if (!wceVar.h(function6)) {
                    }
                    z5 = z111 | z6;
                    objO0 = wceVar.o0();
                    if (z5) {
                        final nuu nuuVar15 = nuuVar7;
                        final Function1 function1113 = function6;
                        final Function1 function1114 = function5;
                        final boolean z112 = z8;
                        Function1 function1115 = new Function1() { // from class: inl
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ei6 ei6Var;
                                ei6 ei6Var2;
                                ei6 ei6Var3;
                                qc1 qc1Var = (qc1) obj2;
                                boolean z113 = z112;
                                nuu nuuVar16 = nuuVar15;
                                if (z113) {
                                    Object obj3 = nuuVar16.a().get(gjk.l.toString());
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    Function2 function1116 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                    int i9 = i2;
                                    return (function1116 == null || (ei6Var3 = (ei6) function1116.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                                }
                                if (z10) {
                                    Object obj4 = nuuVar16.a().get(fb20.k.toString());
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    Function1 function1117 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                    return (function1117 == null || (ei6Var2 = (ei6) function1117.invoke(qc1Var)) == null) ? (ei6) function1114.invoke(qc1Var) : ei6Var2;
                                }
                                Object obj5 = nuuVar16.a().get(e3o.l.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                Function1 function1118 = p310.f(1, obj5) ? (Function1) obj5 : null;
                                return (function1118 == null || (ei6Var = (ei6) function1118.invoke(qc1Var)) == null) ? (ei6) function1113.invoke(qc1Var) : ei6Var;
                            }
                        };
                        wceVar.R0(function1115);
                        objO0 = function1115;
                    } else {
                        final nuu nuuVar16 = nuuVar7;
                        final Function1 function1116 = function6;
                        final Function1 function1117 = function5;
                        final boolean z113 = z8;
                        Function1 function1118 = new Function1() { // from class: inl
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                ei6 ei6Var;
                                ei6 ei6Var2;
                                ei6 ei6Var3;
                                qc1 qc1Var = (qc1) obj2;
                                boolean z114 = z113;
                                nuu nuuVar17 = nuuVar16;
                                if (z114) {
                                    Object obj3 = nuuVar17.a().get(gjk.l.toString());
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    Function2 function1119 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                    int i9 = i2;
                                    return (function1119 == null || (ei6Var3 = (ei6) function1119.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                                }
                                if (z10) {
                                    Object obj4 = nuuVar17.a().get(fb20.k.toString());
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    Function1 function11110 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                    return (function11110 == null || (ei6Var2 = (ei6) function11110.invoke(qc1Var)) == null) ? (ei6) function1117.invoke(qc1Var) : ei6Var2;
                                }
                                Object obj5 = nuuVar17.a().get(e3o.l.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                Function1 function11111 = p310.f(1, obj5) ? (Function1) obj5 : null;
                                return (function11111 == null || (ei6Var = (ei6) function11111.invoke(qc1Var)) == null) ? (ei6) function1116.invoke(qc1Var) : ei6Var;
                            }
                        };
                        wceVar.R0(function1118);
                        objO0 = function1118;
                    }
                    function7 = (Function1) objO0;
                    els elsVar5 = new els();
                    zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
                    objO1 = wceVar.o0();
                    if (zH) {
                        objO1 = new bbc((Object) function7, f4, (byte) 2);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new bbc((Object) function7, f4, (byte) 2);
                        wceVar.R0(objO1);
                    }
                    Function1 function1119 = (Function1) objO1;
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new t9l(HttpConstants.CR);
                        wceVar.R0(objO2);
                    }
                    snapshotStateList2 = snapshotStateList;
                    r11 = wceVar;
                    pp00Var2 = pp00Var;
                    oo3.a(pp00Var2, o7lVar, function1119, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar5, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
                    zH2 = r11.h(pp00Var2) | r11.j(tglVar);
                    objO3 = r11.o0();
                    if (zH2) {
                        Continuation continuation11 = continuation;
                        n0j n0jVar8 = new n0j(pp00Var2, sqwVar, tglVar, continuation11, (byte) 27);
                        r7 = continuation11;
                        r11.R0(n0jVar8);
                        objO3 = n0jVar8;
                    } else {
                        Continuation continuation12 = continuation;
                        n0j n0jVar9 = new n0j(pp00Var2, sqwVar, tglVar, continuation12, (byte) 27);
                        r7 = continuation12;
                        r11.R0(n0jVar9);
                        objO3 = n0jVar9;
                    }
                    isg.k(r11, pp00Var2, (Function2) objO3);
                    size = snapshotStateList2.size() - 1;
                    r10 = r11;
                    if (size >= 0) {
                        if (snapshotStateList2.get(size) == null) {
                            rbc.f();
                            return;
                        }
                        objO4 = r11.o0();
                        if (objO4 == pk5Var) {
                            objO4 = isg.y(h.b, r11);
                            r11.R0(objO4);
                        }
                        r11.A0(43488072, r7);
                        if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                            k7iVar = k7i.RESUMED;
                        } else {
                            k7iVar = k7i.STARTED;
                        }
                        shj.U(k7iVar, r11);
                        s5j.a.getClass();
                        bx9 bx9Var5 = cvu.a;
                        throw r7;
                    }
                } else {
                    function6 = function1;
                }
                if ((i5 & 196608) != i3) {
                    z6 = z2;
                }
                z5 = z111 | z6;
                objO0 = wceVar.o0();
                if (z5) {
                    final nuu nuuVar17 = nuuVar7;
                    final Function1 function11110 = function6;
                    final Function1 function11111 = function5;
                    final boolean z114 = z8;
                    Function1 function11112 = new Function1() { // from class: inl
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ei6 ei6Var;
                            ei6 ei6Var2;
                            ei6 ei6Var3;
                            qc1 qc1Var = (qc1) obj2;
                            boolean z115 = z114;
                            nuu nuuVar18 = nuuVar17;
                            if (z115) {
                                Object obj3 = nuuVar18.a().get(gjk.l.toString());
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                Function2 function11113 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                int i9 = i2;
                                return (function11113 == null || (ei6Var3 = (ei6) function11113.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                            }
                            if (z10) {
                                Object obj4 = nuuVar18.a().get(fb20.k.toString());
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                Function1 function11114 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                return (function11114 == null || (ei6Var2 = (ei6) function11114.invoke(qc1Var)) == null) ? (ei6) function11111.invoke(qc1Var) : ei6Var2;
                            }
                            Object obj5 = nuuVar18.a().get(e3o.l.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            Function1 function11115 = p310.f(1, obj5) ? (Function1) obj5 : null;
                            return (function11115 == null || (ei6Var = (ei6) function11115.invoke(qc1Var)) == null) ? (ei6) function11110.invoke(qc1Var) : ei6Var;
                        }
                    };
                    wceVar.R0(function11112);
                    objO0 = function11112;
                } else {
                    final nuu nuuVar18 = nuuVar7;
                    final Function1 function11113 = function6;
                    final Function1 function11114 = function5;
                    final boolean z115 = z8;
                    Function1 function11115 = new Function1() { // from class: inl
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ei6 ei6Var;
                            ei6 ei6Var2;
                            ei6 ei6Var3;
                            qc1 qc1Var = (qc1) obj2;
                            boolean z116 = z115;
                            nuu nuuVar19 = nuuVar18;
                            if (z116) {
                                Object obj3 = nuuVar19.a().get(gjk.l.toString());
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                Function2 function11116 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                int i9 = i2;
                                return (function11116 == null || (ei6Var3 = (ei6) function11116.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                            }
                            if (z10) {
                                Object obj4 = nuuVar19.a().get(fb20.k.toString());
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                Function1 function11117 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                return (function11117 == null || (ei6Var2 = (ei6) function11117.invoke(qc1Var)) == null) ? (ei6) function11114.invoke(qc1Var) : ei6Var2;
                            }
                            Object obj5 = nuuVar19.a().get(e3o.l.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            Function1 function11118 = p310.f(1, obj5) ? (Function1) obj5 : null;
                            return (function11118 == null || (ei6Var = (ei6) function11118.invoke(qc1Var)) == null) ? (ei6) function11113.invoke(qc1Var) : ei6Var;
                        }
                    };
                    wceVar.R0(function11115);
                    objO0 = function11115;
                }
                function7 = (Function1) objO0;
                els elsVar6 = new els();
                zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
                objO1 = wceVar.o0();
                if (zH) {
                    objO1 = new bbc((Object) function7, f4, (byte) 2);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new bbc((Object) function7, f4, (byte) 2);
                    wceVar.R0(objO1);
                }
                Function1 function11116 = (Function1) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new t9l(HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                snapshotStateList2 = snapshotStateList;
                r11 = wceVar;
                pp00Var2 = pp00Var;
                oo3.a(pp00Var2, o7lVar, function11116, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar6, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
                zH2 = r11.h(pp00Var2) | r11.j(tglVar);
                objO3 = r11.o0();
                if (zH2) {
                    Continuation continuation13 = continuation;
                    n0j n0jVar10 = new n0j(pp00Var2, sqwVar, tglVar, continuation13, (byte) 27);
                    r7 = continuation13;
                    r11.R0(n0jVar10);
                    objO3 = n0jVar10;
                } else {
                    Continuation continuation14 = continuation;
                    n0j n0jVar11 = new n0j(pp00Var2, sqwVar, tglVar, continuation14, (byte) 27);
                    r7 = continuation14;
                    r11.R0(n0jVar11);
                    objO3 = n0jVar11;
                }
                isg.k(r11, pp00Var2, (Function2) objO3);
                size = snapshotStateList2.size() - 1;
                r10 = r11;
                if (size >= 0) {
                    if (snapshotStateList2.get(size) == null) {
                        rbc.f();
                        return;
                    }
                    objO4 = r11.o0();
                    if (objO4 == pk5Var) {
                        objO4 = isg.y(h.b, r11);
                        r11.R0(objO4);
                    }
                    r11.A0(43488072, r7);
                    if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                        k7iVar = k7i.RESUMED;
                    } else {
                        k7iVar = k7i.STARTED;
                    }
                    shj.U(k7iVar, r11);
                    s5j.a.getClass();
                    bx9 bx9Var6 = cvu.a;
                    throw r7;
                }
            } else {
                function5 = function2;
            }
            if ((i5 & 1572864) == 1048576) {
                z4 = true;
            } else {
                z4 = z2;
            }
            boolean z116 = zI3 | z4;
            if (((i5 & 458752) ^ 196608) > i3) {
                function6 = function1;
                if (!wceVar.h(function6)) {
                }
                z5 = z116 | z6;
                objO0 = wceVar.o0();
                if (z5) {
                    final nuu nuuVar19 = nuuVar7;
                    final Function1 function11117 = function6;
                    final Function1 function11118 = function5;
                    final boolean z117 = z8;
                    Function1 function11119 = new Function1() { // from class: inl
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ei6 ei6Var;
                            ei6 ei6Var2;
                            ei6 ei6Var3;
                            qc1 qc1Var = (qc1) obj2;
                            boolean z118 = z117;
                            nuu nuuVar110 = nuuVar19;
                            if (z118) {
                                Object obj3 = nuuVar110.a().get(gjk.l.toString());
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                Function2 function111110 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                int i9 = i2;
                                return (function111110 == null || (ei6Var3 = (ei6) function111110.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                            }
                            if (z10) {
                                Object obj4 = nuuVar110.a().get(fb20.k.toString());
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                Function1 function111111 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                return (function111111 == null || (ei6Var2 = (ei6) function111111.invoke(qc1Var)) == null) ? (ei6) function11118.invoke(qc1Var) : ei6Var2;
                            }
                            Object obj5 = nuuVar110.a().get(e3o.l.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            Function1 function111112 = p310.f(1, obj5) ? (Function1) obj5 : null;
                            return (function111112 == null || (ei6Var = (ei6) function111112.invoke(qc1Var)) == null) ? (ei6) function11117.invoke(qc1Var) : ei6Var;
                        }
                    };
                    wceVar.R0(function11119);
                    objO0 = function11119;
                } else {
                    final nuu nuuVar110 = nuuVar7;
                    final Function1 function111110 = function6;
                    final Function1 function111111 = function5;
                    final boolean z118 = z8;
                    Function1 function111112 = new Function1() { // from class: inl
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            ei6 ei6Var;
                            ei6 ei6Var2;
                            ei6 ei6Var3;
                            qc1 qc1Var = (qc1) obj2;
                            boolean z119 = z118;
                            nuu nuuVar111 = nuuVar110;
                            if (z119) {
                                Object obj3 = nuuVar111.a().get(gjk.l.toString());
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                Function2 function111113 = p310.f(2, obj3) ? (Function2) obj3 : null;
                                int i9 = i2;
                                return (function111113 == null || (ei6Var3 = (ei6) function111113.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                            }
                            if (z10) {
                                Object obj4 = nuuVar111.a().get(fb20.k.toString());
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                Function1 function111114 = p310.f(1, obj4) ? (Function1) obj4 : null;
                                return (function111114 == null || (ei6Var2 = (ei6) function111114.invoke(qc1Var)) == null) ? (ei6) function111111.invoke(qc1Var) : ei6Var2;
                            }
                            Object obj5 = nuuVar111.a().get(e3o.l.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            Function1 function111115 = p310.f(1, obj5) ? (Function1) obj5 : null;
                            return (function111115 == null || (ei6Var = (ei6) function111115.invoke(qc1Var)) == null) ? (ei6) function111110.invoke(qc1Var) : ei6Var;
                        }
                    };
                    wceVar.R0(function111112);
                    objO0 = function111112;
                }
                function7 = (Function1) objO0;
                els elsVar7 = new els();
                zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
                objO1 = wceVar.o0();
                if (zH) {
                    objO1 = new bbc((Object) function7, f4, (byte) 2);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new bbc((Object) function7, f4, (byte) 2);
                    wceVar.R0(objO1);
                }
                Function1 function111113 = (Function1) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new t9l(HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                snapshotStateList2 = snapshotStateList;
                r11 = wceVar;
                pp00Var2 = pp00Var;
                oo3.a(pp00Var2, o7lVar, function111113, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar7, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
                zH2 = r11.h(pp00Var2) | r11.j(tglVar);
                objO3 = r11.o0();
                if (zH2) {
                    Continuation continuation15 = continuation;
                    n0j n0jVar12 = new n0j(pp00Var2, sqwVar, tglVar, continuation15, (byte) 27);
                    r7 = continuation15;
                    r11.R0(n0jVar12);
                    objO3 = n0jVar12;
                } else {
                    Continuation continuation16 = continuation;
                    n0j n0jVar13 = new n0j(pp00Var2, sqwVar, tglVar, continuation16, (byte) 27);
                    r7 = continuation16;
                    r11.R0(n0jVar13);
                    objO3 = n0jVar13;
                }
                isg.k(r11, pp00Var2, (Function2) objO3);
                size = snapshotStateList2.size() - 1;
                r10 = r11;
                if (size >= 0) {
                    if (snapshotStateList2.get(size) == null) {
                        rbc.f();
                        return;
                    }
                    objO4 = r11.o0();
                    if (objO4 == pk5Var) {
                        objO4 = isg.y(h.b, r11);
                        r11.R0(objO4);
                    }
                    r11.A0(43488072, r7);
                    if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                        k7iVar = k7i.RESUMED;
                    } else {
                        k7iVar = k7i.STARTED;
                    }
                    shj.U(k7iVar, r11);
                    s5j.a.getClass();
                    bx9 bx9Var7 = cvu.a;
                    throw r7;
                }
            } else {
                function6 = function1;
            }
            if ((i5 & 196608) != i3) {
                z6 = z2;
            }
            z5 = z116 | z6;
            objO0 = wceVar.o0();
            if (z5) {
                final nuu nuuVar111 = nuuVar7;
                final Function1 function111114 = function6;
                final Function1 function111115 = function5;
                final boolean z119 = z8;
                Function1 function111116 = new Function1() { // from class: inl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        ei6 ei6Var;
                        ei6 ei6Var2;
                        ei6 ei6Var3;
                        qc1 qc1Var = (qc1) obj2;
                        boolean z1110 = z119;
                        nuu nuuVar112 = nuuVar111;
                        if (z1110) {
                            Object obj3 = nuuVar112.a().get(gjk.l.toString());
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            Function2 function111117 = p310.f(2, obj3) ? (Function2) obj3 : null;
                            int i9 = i2;
                            return (function111117 == null || (ei6Var3 = (ei6) function111117.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                        }
                        if (z10) {
                            Object obj4 = nuuVar112.a().get(fb20.k.toString());
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            Function1 function111118 = p310.f(1, obj4) ? (Function1) obj4 : null;
                            return (function111118 == null || (ei6Var2 = (ei6) function111118.invoke(qc1Var)) == null) ? (ei6) function111115.invoke(qc1Var) : ei6Var2;
                        }
                        Object obj5 = nuuVar112.a().get(e3o.l.toString());
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        Function1 function111119 = p310.f(1, obj5) ? (Function1) obj5 : null;
                        return (function111119 == null || (ei6Var = (ei6) function111119.invoke(qc1Var)) == null) ? (ei6) function111114.invoke(qc1Var) : ei6Var;
                    }
                };
                wceVar.R0(function111116);
                objO0 = function111116;
            } else {
                final nuu nuuVar112 = nuuVar7;
                final Function1 function111117 = function6;
                final Function1 function111118 = function5;
                final boolean z1110 = z8;
                Function1 function111119 = new Function1() { // from class: inl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        ei6 ei6Var;
                        ei6 ei6Var2;
                        ei6 ei6Var3;
                        qc1 qc1Var = (qc1) obj2;
                        boolean z1111 = z1110;
                        nuu nuuVar113 = nuuVar112;
                        if (z1111) {
                            Object obj3 = nuuVar113.a().get(gjk.l.toString());
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            Function2 function1111110 = p310.f(2, obj3) ? (Function2) obj3 : null;
                            int i9 = i2;
                            return (function1111110 == null || (ei6Var3 = (ei6) function1111110.invoke(qc1Var, Integer.valueOf(i9))) == null) ? (ei6) function4.invoke(qc1Var, Integer.valueOf(i9)) : ei6Var3;
                        }
                        if (z10) {
                            Object obj4 = nuuVar113.a().get(fb20.k.toString());
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            Function1 function1111111 = p310.f(1, obj4) ? (Function1) obj4 : null;
                            return (function1111111 == null || (ei6Var2 = (ei6) function1111111.invoke(qc1Var)) == null) ? (ei6) function111118.invoke(qc1Var) : ei6Var2;
                        }
                        Object obj5 = nuuVar113.a().get(e3o.l.toString());
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        Function1 function1111112 = p310.f(1, obj5) ? (Function1) obj5 : null;
                        return (function1111112 == null || (ei6Var = (ei6) function1111112.invoke(qc1Var)) == null) ? (ei6) function111117.invoke(qc1Var) : ei6Var;
                    }
                };
                wceVar.R0(function111119);
                objO0 = function111119;
            }
            function7 = (Function1) objO0;
            els elsVar8 = new els();
            zH = wceVar.h(function7) | wceVar.e(f4) | wceVar.j(continuation);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new bbc((Object) function7, f4, (byte) 2);
                wceVar.R0(objO1);
            } else {
                objO1 = new bbc((Object) function7, f4, (byte) 2);
                wceVar.R0(objO1);
            }
            Function1 function1111110 = (Function1) objO1;
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new t9l(HttpConstants.CR);
                wceVar.R0(objO2);
            }
            snapshotStateList2 = snapshotStateList;
            r11 = wceVar;
            pp00Var2 = pp00Var;
            oo3.a(pp00Var2, o7lVar, function1111110, zyVar, (Function1) objO2, szr.K(-1167420988, wceVar, new fv1((Object) pp00Var, (Object) snapshotStateList2, (Object) elsVar8, (Object) map, (byte) 11)), r11, (i5 & 7168) | ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 221184);
            zH2 = r11.h(pp00Var2) | r11.j(tglVar);
            objO3 = r11.o0();
            if (zH2) {
                Continuation continuation17 = continuation;
                n0j n0jVar14 = new n0j(pp00Var2, sqwVar, tglVar, continuation17, (byte) 27);
                r7 = continuation17;
                r11.R0(n0jVar14);
                objO3 = n0jVar14;
            } else {
                Continuation continuation18 = continuation;
                n0j n0jVar15 = new n0j(pp00Var2, sqwVar, tglVar, continuation18, (byte) 27);
                r7 = continuation18;
                r11.R0(n0jVar15);
                objO3 = n0jVar15;
            }
            isg.k(r11, pp00Var2, (Function2) objO3);
            size = snapshotStateList2.size() - 1;
            r10 = r11;
            if (size >= 0) {
                if (snapshotStateList2.get(size) == null) {
                    rbc.f();
                    return;
                }
                objO4 = r11.o0();
                if (objO4 == pk5Var) {
                    objO4 = isg.y(h.b, r11);
                    r11.R0(objO4);
                }
                r11.A0(43488072, r7);
                if (Intrinsics.f(CollectionsKt.firstOrNull(arrayList4), r7)) {
                    k7iVar = k7i.RESUMED;
                } else {
                    k7iVar = k7i.STARTED;
                }
                shj.U(k7iVar, r11);
                s5j.a.getClass();
                bx9 bx9Var8 = cvu.a;
                throw r7;
            }
        } else {
            wce wceVar2 = wceVar;
            wceVar2.w0();
            r10 = wceVar2;
        }
        f6s f6sVarE = r10.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) dvuVar, (Object) gvlVar, o7lVar, (Object) zyVar, (b4e) function1, (b4e) function2, (b4e) function3, i, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(final ArrayList arrayList, final o7l o7lVar, final zy zyVar, final List list, final List list2, final Function1 function1, final Function1 function2, final Function2 function3, final Function0 function0, rk5 rk5Var, final int i, final int i2) {
        int i3;
        int i4;
        List list3 = list;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1914095277);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(arrayList) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(zyVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(list3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(list2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= wceVar.h(null) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= wceVar.j(null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= wceVar.j(function1) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= wceVar.j(function2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= wceVar.j(function3) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (wceVar.j(function0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (wceVar.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            if (arrayList.isEmpty()) {
                k530.l("NavDisplay entries cannot be empty");
                return;
            }
            int i5 = i3 >> 6;
            int i6 = (i5 & 896) | (i3 & 14) | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 7168) | ((i4 << 12) & 57344);
            al6.N0(function0, wceVar);
            wceVar.F0(-984503628);
            wceVar.w(false);
            bx9 bx9Var = cvu.a;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                sqw sqwVar = new sqw();
                objO0 = new bvu(new kiu(sqwVar, (byte) 8), new gh5(true, -1714993007, new x4u(sqwVar, (byte) 3)));
                wceVar.R0(objO0);
            }
            byte b2 = 14;
            ArrayList arrayListE = cm60.E(arrayList, w52.v(new onl[]{null, (bvu) objO0, new onl(new t9l((byte) 16), szr.K(1077673004, wceVar, new ay2(al6.N0(arrayList, wceVar), (byte) 0)))}), wceVar, i6 & 14);
            boolean zH = wceVar.h(CollectionsKt.M0(list3)) | wceVar.h(arrayListE);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                ArrayList arrayListL = iz4.l(pgj.M(arrayListE, list3, list2));
                CollectionsKt.d0(arrayListL);
                List listR = CollectionsKt.R(1, arrayListL);
                ArrayList arrayList2 = new ArrayList(listR.size());
                int size = listR.size();
                int i7 = 0;
                while (i7 < size) {
                    nuu nuuVar = (nuu) listR.get(i7);
                    nuuVar.getClass();
                    arrayList2.add((vjo) nuuVar);
                    i7++;
                    arrayListL = arrayListL;
                }
                ArrayList arrayList3 = arrayListL;
                nuu nuuVar2 = (nuu) CollectionsKt.d0(arrayList3);
                ArrayList arrayListL2 = iz4.l(CollectionsKt.U(arrayList3));
                while (true) {
                    nuu nuuVar3 = (nuu) CollectionsKt.firstOrNull(arrayListL2);
                    List listC = nuuVar3 != null ? nuuVar3.c() : null;
                    List list4 = listC;
                    if (list4 != null && !list4.isEmpty()) {
                        arrayListL2.add(0, pgj.M(listC, list3, list2));
                    }
                    if (list4 == null || list4.isEmpty()) {
                        break;
                    } else {
                        list3 = list;
                    }
                }
                arrayListL2.remove(nuuVar2);
                dvu dvuVar = new dvu(arrayListE, arrayList2, nuuVar2, arrayListL2);
                wceVar.R0(dvuVar);
                objO1 = dvuVar;
            }
            dvu dvuVar2 = (dvu) objO1;
            nuu nuuVar4 = dvuVar2.c;
            ouu ouuVar = new ouu(nuuVar4);
            ArrayList arrayList4 = dvuVar2.d;
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList5.add(new ouu((nuu) it.next()));
            }
            y9a y9aVar = y9a.b;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new gvl(ouuVar, arrayList5, y9aVar);
                wceVar.R0(objO2);
            }
            gvl gvlVar = (gvl) objO2;
            boolean zJ = wceVar.j(ouuVar) | wceVar.j(arrayList5) | wceVar.j(y9aVar);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new sxs(gvlVar, ouuVar, arrayList5, y9aVar, (byte) 0);
                wceVar.R0(objO3);
            }
            wceVar.l0((Function0) objO3);
            boolean z = !nuuVar4.c().isEmpty();
            boolean zJ2 = wceVar.j(arrayList) | wceVar.h(nuuVar4) | ((i4 & 14) == 4);
            Object objO4 = wceVar.o0();
            if (zJ2 || objO4 == pk5Var) {
                objO4 = new ijd(arrayList, nuuVar4, function0, b2);
                wceVar.R0(objO4);
            }
            bti.h(gvlVar, z, null, (Function0) objO4, wceVar, 0);
            c(dvuVar2, gvlVar, o7lVar, zyVar, function1, function2, function3, wceVar, ((i3 << 3) & 8064) | (i5 & 57344) | (458752 & i5) | (3670016 & i5) | (i5 & 29360128));
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: hnl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wgj.d(arrayList, o7lVar, zyVar, list, list2, function1, function2, function3, function0, (rk5) obj, p45.i0(i | 1), p45.i0(i2));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0193  */
    /* JADX WARN: Code duplicated, block: B:104:0x01a6 A[LOOP:0: B:103:0x01a4->B:104:0x01a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cd A[LOOP:1: B:107:0x01c7->B:109:0x01cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0218  */
    /* JADX WARN: Code duplicated, block: B:115:0x021e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0235  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0117  */
    /* JADX WARN: Code duplicated, block: B:91:0x0139  */
    /* JADX WARN: Code duplicated, block: B:93:0x0155  */
    /* JADX WARN: Code duplicated, block: B:96:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v6, types: [t9l] */
    /* JADX WARN: Type inference failed for: r20v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r21v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v31, types: [t9l] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [kotlin.jvm.functions.Function1] */
    public static final void e(List list, o7l o7lVar, zy zyVar, Function0 function0, List list2, List list3, List list4, Function1 function1, Function1 function2, Function2 function3, oq9 oq9Var, rk5 rk5Var, int i, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        Function0 function4;
        List list5;
        int i5;
        int i6;
        Function2 function5;
        int i7;
        int i8;
        boolean z;
        wce wceVar;
        zy zyVar2;
        List list6;
        ?? r9;
        o7l o7lVar3;
        List list7;
        List list8;
        ?? r8;
        f6s f6sVarE;
        byte b2;
        o7l o7lVar4;
        List listC;
        List listC2;
        int i9;
        int i10;
        int i11;
        Function2 gsjVar;
        List list9;
        zy zyVar3;
        ?? r21;
        ?? r20;
        List list10;
        boolean zH;
        Object objO0;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int size;
        int i12;
        int i13;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1398581072);
        int i14 = (i & 6) == 0 ? (wceVar2.j(list) ? 4 : 2) | i : i;
        int i15 = i3 & 2;
        int i16 = 32;
        if (i15 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i14 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            i4 = i14 | 384;
            if ((i & 3072) == 0) {
                function4 = function0;
                if (wceVar2.j(function4)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i4 |= i13;
            } else {
                function4 = function0;
            }
            if ((i & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    list5 = list2;
                    int i17 = wceVar2.j(list5) ? 16384 : 8192;
                    i4 |= i17;
                } else {
                    list5 = list2;
                }
                i4 |= i17;
            } else {
                list5 = list2;
            }
            if ((196608 & i) == 0) {
                i4 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i5 = 114819072 | i4;
            if ((805306368 & i) == 0) {
                i5 = 383254528 | i4;
            }
            i6 = i2 | 2;
            if ((i2 & 48) == 0) {
                if ((i3 & 2048) == 0) {
                    function5 = function3;
                    if (!wceVar2.j(function5)) {
                    }
                    i6 |= i16;
                } else {
                    function5 = function3;
                }
                i16 = 16;
                i6 |= i16;
            } else {
                function5 = function3;
            }
            if (wceVar2.j(oq9Var)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i8 = i6 | i7;
            if ((306783379 & i5) == 306783378 || (i8 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i5 & 1, z)) {
                wceVar2.y0();
                b2 = 14;
                if ((i & 1) != 0 || wceVar2.R()) {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    ka3 ka3Var = jy9.c;
                    if ((i3 & 16) != 0) {
                        listC = a.c(b3j.G(wceVar2));
                        i5 &= -57345;
                    } else {
                        listC = list5;
                    }
                    listC2 = a.c(new lfw());
                    y9a y9aVar = y9a.b;
                    t9l t9lVar = new t9l((byte) 15);
                    i9 = i5 & (-1879506945);
                    t9l t9lVar2 = new t9l(b2);
                    i10 = i8 & (-15);
                    if ((i3 & 2048) != 0) {
                        gsjVar = new gsj((byte) 16);
                        i11 = i8 & (-127);
                    } else {
                        i11 = i10;
                        gsjVar = function5;
                    }
                    list9 = y9aVar;
                    zyVar3 = ka3Var;
                    r20 = t9lVar;
                    r21 = t9lVar2;
                } else {
                    wceVar2.w0();
                    if ((i3 & 16) != 0) {
                        i5 &= -57345;
                    }
                    i9 = i5 & (-1879506945);
                    i11 = i8 & (-15);
                    if ((i3 & 2048) != 0) {
                        i11 = i8 & (-127);
                    }
                    zyVar3 = zyVar;
                    listC2 = list3;
                    list9 = list4;
                    r20 = function1;
                    r21 = function2;
                    o7lVar4 = o7lVar2;
                    listC = list5;
                    gsjVar = function5;
                }
                wceVar2.x();
                if (!list.isEmpty()) {
                    k530.l("NavDisplay backstack cannot be empty");
                    return;
                }
                int i18 = i9 >> 9;
                int i19 = (i9 & 14) | (i18 & SyslogConstants.LOG_ALERT) | (i11 & 896);
                list10 = list;
                zH = wceVar2.h(CollectionsKt.M0(list10));
                objO0 = wceVar2.o0();
                if (zH || objO0 == qk5.a) {
                    if (list instanceof RandomAccess) {
                        arrayList2 = new ArrayList(list.size());
                        size = list.size();
                        for (i12 = 0; i12 < size; i12++) {
                            arrayList2.add((nnl) oq9Var.invoke(list.get(i12)));
                        }
                        objO0 = arrayList2;
                    } else {
                        arrayList = new ArrayList(jz4.q(10, list10));
                        it = list10.iterator();
                        while (it.hasNext()) {
                            arrayList.add((nnl) oq9Var.invoke(it.next()));
                        }
                        objO0 = arrayList;
                    }
                    wceVar2.R0(objO0);
                }
                ArrayList arrayListE = cm60.E((List) objO0, listC, wceVar2, i19 & SyslogConstants.LOG_ALERT);
                int i20 = i9 & 1008;
                int i21 = i9 >> 6;
                wceVar = wceVar2;
                d(arrayListE, o7lVar4, zyVar3, listC2, list9, r20, r21, gsjVar, function4, wceVar, (i21 & 3670016) | i20 | (57344 & i21) | (458752 & i21) | ((i11 << 24) & 1879048192), i18 & 14);
                list7 = listC;
                o7lVar3 = o7lVar4;
                zyVar2 = zyVar3;
                list8 = listC2;
                list6 = list9;
                r8 = r20;
                r9 = r21;
                function5 = gsjVar;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                zyVar2 = zyVar;
                list6 = list4;
                r9 = function2;
                o7lVar3 = o7lVar2;
                list7 = list5;
                list8 = list3;
                r8 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tc9(list, o7lVar3, zyVar2, function0, list7, list8, list6, (Function1) r8, (Function1) r9, function5, oq9Var, i, i2, i3);
            }
        }
        i14 |= 48;
        o7lVar2 = o7lVar;
        i4 = i14 | 384;
        if ((i & 3072) == 0) {
            function4 = function0;
            if (wceVar2.j(function4)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i4 |= i13;
        } else {
            function4 = function0;
        }
        if ((i & 24576) == 0) {
            if ((i3 & 16) == 0) {
                list5 = list2;
                if (wceVar2.j(list5)) {
                }
                i4 |= i17;
            } else {
                list5 = list2;
            }
            i4 |= i17;
        } else {
            list5 = list2;
        }
        if ((196608 & i) == 0) {
            i4 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        i5 = 114819072 | i4;
        if ((805306368 & i) == 0) {
            i5 = 383254528 | i4;
        }
        i6 = i2 | 2;
        if ((i2 & 48) == 0) {
            if ((i3 & 2048) == 0) {
                function5 = function3;
                if (!wceVar2.j(function5)) {
                }
                i6 |= i16;
            } else {
                function5 = function3;
            }
            i16 = 16;
            i6 |= i16;
        } else {
            function5 = function3;
        }
        if (wceVar2.j(oq9Var)) {
            i7 = 256;
        } else {
            i7 = 128;
        }
        i8 = i6 | i7;
        if ((306783379 & i5) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (wceVar2.t0(i5 & 1, z)) {
            wceVar2.y0();
            b2 = 14;
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                ka3 ka3Var2 = jy9.c;
                if ((i3 & 16) != 0) {
                    listC = a.c(b3j.G(wceVar2));
                    i5 &= -57345;
                } else {
                    listC = list5;
                }
                listC2 = a.c(new lfw());
                y9a y9aVar2 = y9a.b;
                t9l t9lVar3 = new t9l((byte) 15);
                i9 = i5 & (-1879506945);
                t9l t9lVar4 = new t9l(b2);
                i10 = i8 & (-15);
                if ((i3 & 2048) != 0) {
                    gsjVar = new gsj((byte) 16);
                    i11 = i8 & (-127);
                } else {
                    i11 = i10;
                    gsjVar = function5;
                }
                list9 = y9aVar2;
                zyVar3 = ka3Var2;
                r20 = t9lVar3;
                r21 = t9lVar4;
            } else {
                if (i15 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                ka3 ka3Var3 = jy9.c;
                if ((i3 & 16) != 0) {
                    listC = a.c(b3j.G(wceVar2));
                    i5 &= -57345;
                } else {
                    listC = list5;
                }
                listC2 = a.c(new lfw());
                y9a y9aVar3 = y9a.b;
                t9l t9lVar5 = new t9l((byte) 15);
                i9 = i5 & (-1879506945);
                t9l t9lVar6 = new t9l(b2);
                i10 = i8 & (-15);
                if ((i3 & 2048) != 0) {
                    gsjVar = new gsj((byte) 16);
                    i11 = i8 & (-127);
                } else {
                    i11 = i10;
                    gsjVar = function5;
                }
                list9 = y9aVar3;
                zyVar3 = ka3Var3;
                r20 = t9lVar5;
                r21 = t9lVar6;
            }
            wceVar2.x();
            if (!list.isEmpty()) {
                k530.l("NavDisplay backstack cannot be empty");
                return;
            }
            int i110 = i9 >> 9;
            int i111 = (i9 & 14) | (i110 & SyslogConstants.LOG_ALERT) | (i11 & 896);
            list10 = list;
            zH = wceVar2.h(CollectionsKt.M0(list10));
            objO0 = wceVar2.o0();
            if (zH) {
                if (list instanceof RandomAccess) {
                    arrayList2 = new ArrayList(list.size());
                    size = list.size();
                    while (i12 < size) {
                        arrayList2.add((nnl) oq9Var.invoke(list.get(i12)));
                    }
                    objO0 = arrayList2;
                } else {
                    arrayList = new ArrayList(jz4.q(10, list10));
                    it = list10.iterator();
                    while (it.hasNext()) {
                        arrayList.add((nnl) oq9Var.invoke(it.next()));
                    }
                    objO0 = arrayList;
                }
                wceVar2.R0(objO0);
            } else {
                if (list instanceof RandomAccess) {
                    arrayList2 = new ArrayList(list.size());
                    size = list.size();
                    while (i12 < size) {
                        arrayList2.add((nnl) oq9Var.invoke(list.get(i12)));
                    }
                    objO0 = arrayList2;
                } else {
                    arrayList = new ArrayList(jz4.q(10, list10));
                    it = list10.iterator();
                    while (it.hasNext()) {
                        arrayList.add((nnl) oq9Var.invoke(it.next()));
                    }
                    objO0 = arrayList;
                }
                wceVar2.R0(objO0);
            }
            ArrayList arrayListE2 = cm60.E((List) objO0, listC, wceVar2, i111 & SyslogConstants.LOG_ALERT);
            int i22 = i9 & 1008;
            int i23 = i9 >> 6;
            wceVar = wceVar2;
            d(arrayListE2, o7lVar4, zyVar3, listC2, list9, r20, r21, gsjVar, function4, wceVar, (i23 & 3670016) | i22 | (57344 & i23) | (458752 & i23) | ((i11 << 24) & 1879048192), i110 & 14);
            list7 = listC;
            o7lVar3 = o7lVar4;
            zyVar2 = zyVar3;
            list8 = listC2;
            list6 = list9;
            r8 = r20;
            r9 = r21;
            function5 = gsjVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            zyVar2 = zyVar;
            list6 = list4;
            r9 = function2;
            o7lVar3 = o7lVar2;
            list7 = list5;
            list8 = list3;
            r8 = function1;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tc9(list, o7lVar3, zyVar2, function0, list7, list8, list6, (Function1) r8, (Function1) r9, function5, oq9Var, i, i2, i3);
        }
    }

    public static final void f(final ytn ytnVar, final e1i e1iVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, Function2 function7, Function1 function8, Function1 function9, Function0 function10, Function0 function11, rk5 rk5Var, final int i, final int i2) {
        Function1 function12;
        int i3;
        int i4;
        Function1 function13;
        int i5;
        int i6;
        Function1 function14;
        int i7;
        int i8;
        Function1 function15;
        int i9;
        int i10;
        int i11;
        char c;
        int i12;
        int i13;
        int i14;
        wce wceVar;
        final Function0 function16;
        final Function1 function17;
        final Function2 function18;
        final Function1 function19;
        final Function0 function20;
        final Function1 function21;
        final Function1 function22;
        final Function1 function23;
        final Function1 function24;
        final Function0 function25;
        final Function1 function26;
        final Function1 function27;
        Function1 function28;
        Function0 function29;
        Function1 function30;
        Function1 function31;
        Function1 function32;
        Function1 function33;
        Function2 function34;
        Function1 function35;
        Function1 function36;
        Function1 function37;
        Function0 function38;
        Function1 function39;
        Function0 function40;
        byte b2;
        Object nsnVar;
        Function1 function41;
        Function1 function42;
        Function1 function43;
        Function0 function44;
        Function0 function45;
        Function1 function46;
        Function2 function47;
        ytnVar.getClass();
        e1iVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1630073619);
        int i15 = i | (wceVar2.j(ytnVar) ? 4 : 2) | (wceVar2.h(e1iVar) ? 32 : 16);
        int i16 = i2 & 4;
        if (i16 != 0) {
            i3 = i15 | 384;
            function12 = function1;
        } else {
            function12 = function1;
            i3 = i15 | (wceVar2.j(function12) ? 256 : 128);
        }
        int i17 = i2 & 8;
        if (i17 != 0) {
            i4 = i3 | 3072;
        } else {
            i4 = i3 | (wceVar2.j(function0) ? 2048 : 1024);
        }
        int i18 = i2 & 16;
        if (i18 != 0) {
            i5 = i4 | 24576;
            function13 = function2;
        } else {
            function13 = function2;
            i5 = i4 | (wceVar2.j(function13) ? 16384 : 8192);
        }
        int i19 = i2 & 32;
        if (i19 != 0) {
            i6 = i5 | 196608;
        } else {
            i6 = i5 | (wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        int i20 = i2 & 64;
        if (i20 != 0) {
            i7 = i6 | 1572864;
            function14 = function4;
        } else {
            function14 = function4;
            i7 = i6 | (wceVar2.j(function14) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        int i21 = i2 & 128;
        if (i21 != 0) {
            i8 = i7 | 12582912;
        } else {
            i8 = i7 | (wceVar2.j(function5) ? 8388608 : 4194304);
        }
        int i22 = i2 & 256;
        if (i22 != 0) {
            i9 = i8 | 100663296;
            function15 = function6;
        } else {
            function15 = function6;
            i9 = i8 | (wceVar2.j(function15) ? 67108864 : 33554432);
        }
        int i23 = i9;
        int i24 = i2 & 512;
        if (i24 != 0) {
            i10 = i23 | 805306368;
        } else {
            i10 = i23 | (wceVar2.j(function7) ? 536870912 : 268435456);
        }
        int i25 = i10;
        int i26 = i2 & 1024;
        if (i26 != 0) {
            c = 6;
            i11 = i26;
        } else {
            i11 = i26;
            c = wceVar2.j(function8) ? (char) 4 : (char) 2;
        }
        int i27 = i2 & 2048;
        if (i27 != 0) {
            i12 = c | '0';
        } else {
            i12 = c | (wceVar2.j(function9) ? ' ' : (char) 16);
        }
        int i28 = i12;
        int i29 = i2 & 4096;
        if (i29 != 0) {
            i13 = i28 | 384;
        } else {
            i13 = i28 | (wceVar2.j(function10) ? 256 : 128);
        }
        int i30 = i2 & 8192;
        if (i30 != 0) {
            i14 = i13 | 3072;
        } else {
            i14 = i13 | (wceVar2.j(function11) ? 2048 : 1024);
        }
        if (wceVar2.t0(i25 & 1, ((i25 & 306783379) == 306783378 && (i14 & 1171) == 1170) ? false : true)) {
            pk5 pk5Var = qk5.a;
            if (i16 != 0) {
                Object objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    objO0 = new s2n((byte) 12);
                    wceVar2.R0(objO0);
                }
                function28 = (Function1) objO0;
            } else {
                function28 = function12;
            }
            if (i17 != 0) {
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new c3n((byte) 10);
                    wceVar2.R0(objO1);
                }
                function29 = (Function0) objO1;
            } else {
                function29 = function0;
            }
            if (i18 != 0) {
                Object objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new s2n((byte) 17);
                    wceVar2.R0(objO2);
                }
                function30 = (Function1) objO2;
            } else {
                function30 = function13;
            }
            if (i19 != 0) {
                Object objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    objO3 = new s2n((byte) 18);
                    wceVar2.R0(objO3);
                }
                function31 = (Function1) objO3;
            } else {
                function31 = function3;
            }
            if (i20 != 0) {
                Object objO4 = wceVar2.o0();
                if (objO4 == pk5Var) {
                    objO4 = new s2n((byte) 19);
                    wceVar2.R0(objO4);
                }
                function32 = (Function1) objO4;
            } else {
                function32 = function14;
            }
            if (i21 != 0) {
                Object objO5 = wceVar2.o0();
                if (objO5 == pk5Var) {
                    objO5 = new s2n(HttpConstants.CR);
                    wceVar2.R0(objO5);
                }
                function33 = (Function1) objO5;
            } else {
                function33 = function5;
            }
            if (i22 != 0) {
                Object objO6 = wceVar2.o0();
                if (objO6 == pk5Var) {
                    objO6 = new s2n((byte) 14);
                    wceVar2.R0(objO6);
                }
                function15 = (Function1) objO6;
            }
            if (i24 != 0) {
                Object objO7 = wceVar2.o0();
                if (objO7 == pk5Var) {
                    objO7 = new gsn((byte) 1);
                    wceVar2.R0(objO7);
                }
                function34 = (Function2) objO7;
            } else {
                function34 = function7;
            }
            if (i11 != 0) {
                Object objO8 = wceVar2.o0();
                if (objO8 == pk5Var) {
                    objO8 = new s2n((byte) 15);
                    wceVar2.R0(objO8);
                }
                function35 = (Function1) objO8;
            } else {
                function35 = function8;
            }
            if (i27 != 0) {
                Object objO9 = wceVar2.o0();
                if (objO9 == pk5Var) {
                    objO9 = new s2n((byte) 16);
                    wceVar2.R0(objO9);
                }
                function36 = (Function1) objO9;
            } else {
                function36 = function9;
            }
            if (i29 != 0) {
                Object objO10 = wceVar2.o0();
                if (objO10 == pk5Var) {
                    objO10 = new c3n((byte) 8);
                    wceVar2.R0(objO10);
                }
                Function1 function48 = function33;
                function38 = (Function0) objO10;
                function37 = function48;
            } else {
                function34 = function34;
                function37 = function33;
                function38 = function10;
            }
            if (i30 != 0) {
                Object objO11 = wceVar2.o0();
                if (objO11 == pk5Var) {
                    objO11 = new c3n((byte) 9);
                    wceVar2.R0(objO11);
                }
                Function1 function49 = function15;
                function40 = (Function0) objO11;
                function39 = function49;
            } else {
                function37 = function37;
                function39 = function15;
                function40 = function11;
            }
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar2).g, wceVar2);
            Function1 function50 = function36;
            Object objO12 = wceVar2.o0();
            if (objO12 == pk5Var) {
                objO12 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO12);
            }
            to6 to6Var = (to6) objO12;
            Function1 function51 = function39;
            int i31 = i25 & 14;
            Function0 function52 = function38;
            boolean z = i31 == 4 || wceVar2.j(ytnVar);
            Object objO13 = wceVar2.o0();
            if (z || objO13 == pk5Var) {
                b2 = 4;
                objO13 = new egn(ytnVar, b2);
                wceVar2.R0(objO13);
            } else {
                b2 = 4;
            }
            Function1 function53 = function32;
            Function1 function54 = function28;
            o7l o7lVarC = yhv.c(l7l.b, false, (Function1) objO13);
            boolean zJ = (i31 == b2 || wceVar2.j(ytnVar)) | ((i25 & 896) == 256) | ((3670016 & i25) == 1048576) | ((i14 & SyslogConstants.LOG_ALERT) == 32) | ((i25 & 7168) == 2048) | ((57344 & i25) == 16384) | ((458752 & i25) == 131072) | ((i14 & 14) == 4) | wceVar2.j(to6Var);
            int i32 = i25 & SyslogConstants.LOG_ALERT;
            boolean zH = ((i25 & 234881024) == 67108864) | zJ | (i32 == 32) | ((29360128 & i25) == 8388608) | ((1879048192 & i25) == 536870912) | ((i14 & 896) == 256) | ((i14 & 7168) == 2048) | wceVar2.h(gogVarJ);
            Object objO14 = wceVar2.o0();
            if (zH || objO14 == pk5Var) {
                function41 = function37;
                function42 = function50;
                function43 = function51;
                function44 = function40;
                function45 = function52;
                function46 = function53;
                function47 = function34;
                nsnVar = new nsn(ytnVar, function46, function42, function41, function47, function43, function45, function44, gogVarJ, function54, function29, function30, function31, function35, to6Var, e1iVar);
                function54 = function54;
                wceVar = wceVar2;
                wceVar.R0(nsnVar);
            } else {
                function47 = function34;
                function42 = function50;
                function43 = function51;
                function44 = function40;
                wceVar = wceVar2;
                nsnVar = objO14;
                function41 = function37;
                function45 = function52;
                function46 = function53;
            }
            p45.d(o7lVarC, e1iVar, null, null, null, null, false, null, (Function1) nsnVar, wceVar, i32, 508);
            Function0 function55 = function44;
            function27 = function41;
            function16 = function29;
            function19 = function35;
            function25 = function55;
            function18 = function47;
            function26 = function43;
            function23 = function30;
            function17 = function31;
            function24 = function42;
            function20 = function45;
            function22 = function54;
            function21 = function46;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function16 = function0;
            function17 = function3;
            function18 = function7;
            function19 = function8;
            function20 = function10;
            function21 = function14;
            function22 = function12;
            function23 = function13;
            function24 = function9;
            function25 = function11;
            function26 = function15;
            function27 = function5;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(e1iVar, function22, function16, function23, function17, function21, function27, function26, function18, function19, function24, function20, function25, i, i2) { // from class: osn
                public final /* synthetic */ e1i c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ Function1 f;
                public final /* synthetic */ Function1 g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ Function1 i;
                public final /* synthetic */ Function1 j;
                public final /* synthetic */ Function2 k;
                public final /* synthetic */ Function1 l;
                public final /* synthetic */ Function1 m;
                public final /* synthetic */ Function0 n;
                public final /* synthetic */ Function0 o;
                public final /* synthetic */ short p;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.p = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(9);
                    wgj.f(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, (rk5) obj, iI0, this.p);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(xqo xqoVar, aoz aozVar, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        aoz aozVar2;
        wce wceVar;
        Object obj;
        int i3;
        int i4;
        String str;
        boolean z2;
        Function0 function0;
        xqoVar.getClass();
        aozVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-36435023);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(xqoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(aozVar) : wceVar2.j(aozVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        int i5 = i2 | 3072;
        if (wceVar2.t0(i5 & 1, (i5 & 1171) != 1170)) {
            boolean z3 = xqoVar instanceof wqo;
            l7l l7lVar = l7l.b;
            if (z3) {
                wceVar2.F0(1191220778);
                wqo wqoVar = (wqo) xqoVar;
                String strC = wqoVar.c.c(wceVar2, 0);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
                h7z.f(wceVar2, x05VarA, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF, ik5.d);
                vlf.u.y(dpy.f(wqoVar.a), e78.T(l7lVar, "trail_details_trail_name"), null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24624, 0, 1004);
                wceVar = wceVar2;
                e78.d(wceVar, phw.g(l7lVar, 8.0f));
                int i6 = i5 & SyslogConstants.LOG_ALERT;
                boolean z4 = i6 == 32 || ((i5 & 64) != 0 && wceVar.j(aozVar));
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (z4 || objO0 == pk5Var) {
                    i3 = 32;
                    i4 = i5;
                    str = strC;
                    hrm hrmVar = new hrm(0, aozVar, aoz.class, "trailRatingsClicked", "trailRatingsClicked()V", 0, (byte) 26);
                    aozVar2 = aozVar;
                    wceVar.R0(hrmVar);
                    objO0 = hrmVar;
                } else {
                    i4 = i5;
                    i3 = 32;
                    str = strC;
                    aozVar2 = aozVar;
                }
                Function0 function1 = (Function0) ((dfh) objO0);
                if (z) {
                    wceVar.F0(-1486459290);
                    boolean zH = (i6 == i3 || ((i4 & 64) != 0 && wceVar.j(aozVar2))) | wceVar.h(str);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new o0o(aozVar2, str, (byte) 7);
                        wceVar.R0(objO1);
                    }
                    function0 = (Function0) objO1;
                    z2 = false;
                    wceVar.w(false);
                } else {
                    z2 = false;
                    wceVar.F0(-1486334732);
                    wceVar.w(false);
                    function0 = null;
                }
                p(wqoVar, function1, function0, null, wceVar, i4 & 14);
                wceVar.w(true);
                wceVar.w(z2);
            } else {
                aozVar2 = aozVar;
                wceVar = wceVar2;
                l7lVar = l7lVar;
                wceVar.F0(1192027057);
                wceVar.w(false);
            }
            obj = l7lVar;
        } else {
            aozVar2 = aozVar;
            wceVar = wceVar2;
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) xqoVar, (Object) aozVar2, z, obj, i, (byte) 16);
        }
    }

    public static final void h(e4p e4pVar, nhp nhpVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        e4p e4pVar2;
        e4p e4pVar3;
        e4p e4pVar4;
        elv elvVar;
        Function0 function0;
        h9p h9pVar;
        int i3;
        pk5 pk5Var;
        pk5 pk5Var2;
        ka3 ka3Var = jy9.c;
        elv elvVar2 = elv.n;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-13830768);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(e4pVar) : wceVar2.j(e4pVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(nhpVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        int i4 = i2;
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            h9p h9pVar2 = nhpVar.h;
            if (h9pVar2 instanceof c9p) {
                wceVar2.F0(-406459212);
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                boolean z = h9pVar2 instanceof f9p;
                pk5 pk5Var3 = qk5.a;
                if (z) {
                    wceVar2.F0(284738703);
                    int i5 = i4 & 14;
                    boolean z2 = i5 == 4 || ((i4 & 8) != 0 && wceVar2.j(e4pVar));
                    Object objO0 = wceVar2.o0();
                    if (z2 || objO0 == pk5Var3) {
                        h9pVar = h9pVar2;
                        i3 = i5;
                        pk5Var = pk5Var3;
                        f5p f5pVar = new f5p(0, e4pVar, e4p.class, "onDialogConfirm", "onDialogConfirm()V", 0, (byte) 18);
                        wceVar2.R0(f5pVar);
                        objO0 = f5pVar;
                    } else {
                        i3 = i5;
                        h9pVar = h9pVar2;
                        pk5Var = pk5Var3;
                    }
                    Function0 function1 = (Function0) ((dfh) objO0);
                    boolean z3 = i3 == 4 || ((i4 & 8) != 0 && wceVar2.j(e4pVar));
                    Object objO1 = wceVar2.o0();
                    pk5 pk5Var4 = pk5Var;
                    if (z3 || objO1 == pk5Var4) {
                        pk5Var2 = pk5Var4;
                        objO1 = new f5p(0, e4pVar, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 25);
                        wceVar2.R0(objO1);
                    } else {
                        pk5Var2 = pk5Var4;
                    }
                    Function0 function2 = (Function0) ((dfh) objO1);
                    boolean z4 = i3 == 4 || ((i4 & 8) != 0 && wceVar2.j(e4pVar));
                    Object objO2 = wceVar2.o0();
                    if (z4 || objO2 == pk5Var2) {
                        f5p f5pVar2 = new f5p(0, e4pVar, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 26);
                        wceVar2.R0(f5pVar2);
                        objO2 = f5pVar2;
                    }
                    elvVar2.F(function1, function2, (Function0) ((dfh) objO2), ((f9p) h9pVar).a, wceVar2, 24576);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    if (Intrinsics.f(h9pVar2, a9p.a)) {
                        wceVar.F0(285262975);
                        int i6 = i4 & 14;
                        boolean z5 = i6 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO3 = wceVar.o0();
                        if (z5 || objO3 == pk5Var3) {
                            objO3 = new f5p(0, e4pVar, e4p.class, "onDialogConfirm", "onDialogConfirm()V", 0, (byte) 27);
                            wceVar.R0(objO3);
                        }
                        Function0 function3 = (Function0) ((dfh) objO3);
                        boolean z6 = i6 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO4 = wceVar.o0();
                        if (z6 || objO4 == pk5Var3) {
                            objO4 = new f5p(0, e4pVar, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 28);
                            wceVar.R0(objO4);
                        }
                        Function0 function4 = (Function0) ((dfh) objO4);
                        boolean z7 = i6 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO5 = wceVar.o0();
                        if (z7 || objO5 == pk5Var3) {
                            objO5 = new f5p(0, e4pVar, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 29);
                            wceVar.R0(objO5);
                        }
                        elvVar2.w(function3, function4, (Function0) ((dfh) objO5), wceVar, 3072);
                        wceVar.w(false);
                    } else if (Intrinsics.f(h9pVar2, d9p.a)) {
                        wceVar.F0(285579330);
                        int i7 = i4 & 14;
                        boolean z8 = i7 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO6 = wceVar.o0();
                        if (z8 || objO6 == pk5Var3) {
                            e4pVar4 = e4pVar;
                            elvVar = elvVar2;
                            objO6 = new pgp(0, e4pVar4, e4p.class, "onDialogConfirm", "onDialogConfirm()V", 0, (byte) 0);
                            wceVar.R0(objO6);
                        } else {
                            elvVar = elvVar2;
                            e4pVar4 = e4pVar;
                        }
                        Function0 function5 = (Function0) ((dfh) objO6);
                        boolean z9 = i7 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar4));
                        Object objO7 = wceVar.o0();
                        if (z9 || objO7 == pk5Var3) {
                            function0 = function5;
                            pgp pgpVar = new pgp(0, e4pVar4, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 1);
                            wceVar.R0(pgpVar);
                            objO7 = pgpVar;
                        } else {
                            function0 = function5;
                        }
                        elvVar.E(function0, (Function0) ((dfh) objO7), wceVar, 384);
                        wceVar.w(false);
                    } else if (Intrinsics.f(h9pVar2, g9p.a)) {
                        wceVar.F0(285838304);
                        int i8 = i4 & 14;
                        boolean z10 = i8 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO8 = wceVar.o0();
                        if (z10 || objO8 == pk5Var3) {
                            objO8 = new pgp(0, e4pVar, e4p.class, "onDialogConfirm", "onDialogConfirm()V", 0, (byte) 2);
                            wceVar.R0(objO8);
                        }
                        Function0 function6 = (Function0) ((dfh) objO8);
                        boolean z11 = i8 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO9 = wceVar.o0();
                        if (z11 || objO9 == pk5Var3) {
                            objO9 = new f5p(0, e4pVar, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 19);
                            wceVar.R0(objO9);
                        }
                        Function0 function7 = (Function0) ((dfh) objO9);
                        boolean z12 = i8 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO10 = wceVar.o0();
                        if (z12 || objO10 == pk5Var3) {
                            objO10 = new f5p(0, e4pVar, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 20);
                            wceVar.R0(objO10);
                        }
                        elvVar2.G(function6, function7, (Function0) ((dfh) objO10), wceVar, 3072);
                        wceVar.w(false);
                    } else if (h9pVar2 instanceof b9p) {
                        wceVar.F0(286162161);
                        o7l o7lVarD = phw.d(o7lVar, 1.0f);
                        mok mokVarC = rj3.c(ka3Var, false);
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
                        b9p b9pVar = (b9p) h9pVar2;
                        int i9 = i4 & 14;
                        boolean z13 = i9 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO11 = wceVar.o0();
                        if (z13 || objO11 == pk5Var3) {
                            e4pVar3 = e4pVar;
                            objO11 = new f5p(0, e4pVar3, e4p.class, "onDialogConfirm", "onDialogConfirm()V", 0, (byte) 21);
                            wceVar.R0(objO11);
                        } else {
                            e4pVar3 = e4pVar;
                        }
                        Function0 function8 = (Function0) ((dfh) objO11);
                        boolean z14 = i9 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar3));
                        Object objO12 = wceVar.o0();
                        if (z14 || objO12 == pk5Var3) {
                            objO12 = new f5p(0, e4pVar3, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 22);
                            wceVar.R0(objO12);
                        }
                        afp.c(b9pVar, function8, (Function0) ((dfh) objO12), null, wceVar, 0);
                        wceVar.w(true);
                        wceVar.w(false);
                    } else {
                        if (!(h9pVar2 instanceof e9p)) {
                            throw yjx.p(wceVar, -406459011, false);
                        }
                        wceVar.F0(286526132);
                        o7l o7lVarD2 = phw.d(o7lVar, 1.0f);
                        mok mokVarC2 = rj3.c(ka3Var, false);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar2);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC2, ik5.g);
                        h7z.f(wceVar, q2qVarP2, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF2, ik5.d);
                        int i10 = i4 & 14;
                        boolean z15 = i10 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar));
                        Object objO13 = wceVar.o0();
                        if (z15 || objO13 == pk5Var3) {
                            e4pVar2 = e4pVar;
                            objO13 = new f5p(0, e4pVar2, e4p.class, "onDialogConfirm", "onDialogConfirm()V", 0, (byte) 23);
                            wceVar.R0(objO13);
                        } else {
                            e4pVar2 = e4pVar;
                        }
                        Function0 function9 = (Function0) ((dfh) objO13);
                        boolean z16 = i10 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar2));
                        Object objO14 = wceVar.o0();
                        if (z16 || objO14 == pk5Var3) {
                            objO14 = new sxn(1, e4pVar2, e4p.class, "onParkPassSheetPassesFeesClick", "onParkPassSheetPassesFeesClick(Ljava/lang/String;)V", 0, (byte) 16);
                            wceVar.R0(objO14);
                        }
                        Function1 function10 = (Function1) ((dfh) objO14);
                        boolean z17 = i10 == 4 || ((i4 & 8) != 0 && wceVar.j(e4pVar2));
                        Object objO15 = wceVar.o0();
                        if (z17 || objO15 == pk5Var3) {
                            objO15 = new f5p(0, e4pVar2, e4p.class, "onDialogDismiss", "onDialogDismiss()V", 0, (byte) 24);
                            wceVar.R0(objO15);
                        }
                        chj.j(function9, function10, (Function0) ((dfh) objO15), null, wceVar, 0);
                        wceVar.w(true);
                        wceVar.w(false);
                    }
                }
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) e4pVar, (Object) nhpVar, (Object) o7lVar, i, (byte) 10);
        }
    }

    public static final void i(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1983879279);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b(((i2 << 3) & SyslogConstants.LOG_ALERT) | 384, szr.K(1061423553, wceVar, new fgp(function1, b2)), wceVar, null, function0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, (byte) 5);
        }
    }

    public static final void j(Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(701701612);
        byte b2 = 4;
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b(((i2 << 3) & SyslogConstants.LOG_ALERT) | 384, szr.K(-1929972708, wceVar, new zw(function1, (byte) 29)), wceVar, null, function0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hqc(function0, function1, i, b2);
        }
    }

    public static final void k(nhp nhpVar, e4p e4pVar, rk5 rk5Var, int i) {
        nhp nhpVar2;
        byte b2;
        final byte b3;
        final byte b4;
        wce wceVar;
        Object pgpVar;
        l7l l7lVar;
        final e4p e4pVar2 = e4pVar;
        vlf vlfVar = vlf.t;
        nhpVar.getClass();
        e4pVar2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(816613777);
        int i2 = i | (wceVar2.h(nhpVar) ? 4 : 2) | (wceVar2.h(e4pVar2) ? 32 : 16);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            Long lValueOf = Long.valueOf(nhpVar.b);
            int i3 = i2 & 14;
            boolean zJ = (i3 == 4) | wceVar2.j(context);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            Continuation continuation = null;
            if (zJ || objO0 == pk5Var) {
                objO0 = new rhm(context, nhpVar, continuation, (byte) 27);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, lValueOf, (Function2) objO0);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarO = o41.O(phw.d(l7lVar2, 1.0f));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarO);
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
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            final w5x w5xVarO = ghj.O(e1iVarA, wceVar2, 0);
            Object objO1 = wceVar2.o0();
            byte b5 = 14;
            if (objO1 == pk5Var) {
                objO1 = pqw.b(new sd1(e1iVarA, b5));
                wceVar2.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            final float fQ = u84.Q(96.0f, wceVar2);
            final float fQ2 = u84.Q(32.0f, wceVar2);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = b.b(0);
                wceVar2.R0(objO2);
            }
            final hqw hqwVar = (hqw) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = pqw.b(new Function0() { // from class: hgp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        hqw hqwVar2 = hqwVar;
                        float fG = (hqwVar2.g() - fQ2) / 2.0f;
                        return Float.valueOf(Math.min(Math.max(((Number) w5xVarO.getValue()).intValue() - fG, 0.0f) / ((hqwVar2.g() - fG) - fQ), 1.0f));
                    }
                });
                wceVar2.R0(objO3);
            }
            w5x w5xVar2 = (w5x) objO3;
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = pqw.b(new o0o(nhpVar, w5xVar2, (byte) 11));
                wceVar2.R0(objO4);
            }
            w5x w5xVar3 = (w5x) objO4;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO5);
            }
            final uhl uhlVar = (uhl) objO5;
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                objO6 = b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO6);
            }
            final uhl uhlVar2 = (uhl) objO6;
            Object objO7 = wceVar2.o0();
            if (objO7 == pk5Var) {
                objO7 = b.d(Boolean.TRUE, vlfVar);
                wceVar2.R0(objO7);
            }
            uhl uhlVar3 = (uhl) objO7;
            boolean zF = wceVar2.f(hqwVar.g());
            Object objO8 = wceVar2.o0();
            if (zF || objO8 == pk5Var) {
                objO8 = pqw.b(new jzc(w5xVarO, hqwVar));
                wceVar2.R0(objO8);
            }
            w5x w5xVar4 = (w5x) objO8;
            boolean zH = wceVar2.h(w5xVar4);
            int i4 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = zH | (i4 == 32);
            Object objO9 = wceVar2.o0();
            if (z || objO9 == pk5Var) {
                objO9 = new ijd(e4pVar2, w5xVar4, uhlVar3, (byte) 19);
                wceVar2.R0(objO9);
            }
            Function0 function0 = (Function0) objO9;
            j7i j7iVar = j7i.ON_PAUSE;
            boolean zH2 = wceVar2.h(function0);
            Object objO10 = wceVar2.o0();
            if (zH2 || objO10 == pk5Var) {
                objO10 = new k6k(function0, (byte) 28);
                wceVar2.R0(objO10);
            }
            d0f.h(j7iVar, null, (Function0) objO10, wceVar2, 6);
            Boolean bool = (Boolean) w5xVar4.getValue();
            bool.getClass();
            boolean zH3 = wceVar2.h(function0);
            Object objO11 = wceVar2.o0();
            if (zH3 || objO11 == pk5Var) {
                objO11 = new mc5(function0, null, HttpConstants.CR);
                wceVar2.R0(objO11);
            }
            isg.k(wceVar2, bool, (Function2) objO11);
            List list = (List) w5xVar.getValue();
            boolean z2 = i4 == 32;
            Object objO12 = wceVar2.o0();
            if (z2 || objO12 == pk5Var) {
                b2 = 28;
                objO12 = new rhm(e4pVar2, w5xVar, null, b2);
                wceVar2.R0(objO12);
            } else {
                b2 = 28;
            }
            isg.k(wceVar2, list, (Function2) objO12);
            Object objO13 = wceVar2.o0();
            if (objO13 == pk5Var) {
                objO13 = new g32(hqwVar, b2);
                wceVar2.R0(objO13);
            }
            Function1 function1 = (Function1) objO13;
            boolean z3 = i4 == 32;
            Object objO14 = wceVar2.o0();
            if (z3 || objO14 == pk5Var) {
                b3 = 0;
                objO14 = new Function0() { // from class: igp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b3;
                        uhl uhlVar4 = uhlVar;
                        e4p e4pVar3 = e4pVar2;
                        switch (b6) {
                            case 0:
                                if (!((Boolean) uhlVar4.getValue()).booleanValue()) {
                                    e4pVar3.k5();
                                    uhlVar4.setValue(Boolean.TRUE);
                                }
                                break;
                            default:
                                if (!((Boolean) uhlVar4.getValue()).booleanValue()) {
                                    e4pVar3.J2();
                                    uhlVar4.setValue(Boolean.TRUE);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO14);
            } else {
                b3 = 0;
            }
            Function0 function2 = (Function0) objO14;
            byte b6 = i4 != 32 ? b3 : (byte) 1;
            Object objO15 = wceVar2.o0();
            if (b6 != 0 || objO15 == pk5Var) {
                b4 = 1;
                objO15 = new Function0() { // from class: igp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b7 = b4;
                        uhl uhlVar4 = uhlVar2;
                        e4p e4pVar3 = e4pVar2;
                        switch (b7) {
                            case 0:
                                if (!((Boolean) uhlVar4.getValue()).booleanValue()) {
                                    e4pVar3.k5();
                                    uhlVar4.setValue(Boolean.TRUE);
                                }
                                break;
                            default:
                                if (!((Boolean) uhlVar4.getValue()).booleanValue()) {
                                    e4pVar3.J2();
                                    uhlVar4.setValue(Boolean.TRUE);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO15);
            } else {
                b4 = 1;
            }
            int i5 = i2 << 3;
            m(nhpVar, e1iVarA, e4pVar2, function1, function2, (Function0) objO15, null, wceVar2, i3 | 3072 | (i5 & 896));
            nhpVar2 = nhpVar;
            byte b7 = i4 != 32 ? (byte) 0 : b4;
            Object objO16 = wceVar2.o0();
            if (b7 != 0 || objO16 == pk5Var) {
                wceVar = wceVar2;
                pgp pgpVar2 = new pgp(0, e4pVar, e4p.class, "onBackClick", "onBackClick()V", 0, (byte) 4);
                wceVar.R0(pgpVar2);
                objO16 = pgpVar2;
            } else {
                wceVar = wceVar2;
            }
            dfh dfhVar = (dfh) objO16;
            boolean z4 = i4 == 32;
            Object objO17 = wceVar.o0();
            if (z4 || objO17 == pk5Var) {
                e4pVar2 = e4pVar;
                pgpVar = new pgp(0, e4pVar2, e4p.class, "onShareClick", "onShareClick()V", 0, (byte) 5);
                wceVar.R0(pgpVar);
            } else {
                pgpVar = objO17;
                e4pVar2 = e4pVar;
            }
            dfh dfhVar2 = (dfh) pgpVar;
            Object objO18 = wceVar.o0();
            if (objO18 == pk5Var) {
                objO18 = new u03(w5xVar2, (byte) 15);
                wceVar.R0(objO18);
            }
            o7l o7lVarT = e78.T(ln1.Z(l7lVar2, (Function1) objO18), "ParkPageScreen.HeaderToolbar");
            Function0 function3 = (Function0) dfhVar;
            Function0 function4 = (Function0) dfhVar2;
            Object objO19 = wceVar.o0();
            if (objO19 == pk5Var) {
                objO19 = new rd1(w5xVar3, (byte) 26);
                wceVar.R0(objO19);
            }
            wce wceVar3 = wceVar;
            nie.j(function3, function4, o7lVarT, (Function0) objO19, false, wceVar3, 3456, 16);
            vn9 vn9Var = nhpVar2.d.a.b;
            boolean z5 = nhpVar2.f;
            boolean z6 = nhpVar2.i.e;
            boolean z7 = i4 == 32;
            Object objO20 = wceVar3.o0();
            if (z7 || objO20 == pk5Var) {
                objO20 = new qyn(e4pVar2, (byte) 10);
                wceVar3.R0(objO20);
            }
            Function0 function5 = (Function0) objO20;
            boolean z8 = i4 == 32;
            Object objO21 = wceVar3.o0();
            if (z8 || objO21 == pk5Var) {
                l7lVar = l7lVar2;
                pgp pgpVar3 = new pgp(0, e4pVar2, e4p.class, "onMapButtonClick", "onMapButtonClick()V", 0, (byte) 3);
                wceVar3.R0(pgpVar3);
                objO21 = pgpVar3;
            } else {
                l7lVar = l7lVar2;
            }
            gfj.m(vn9Var, z5, z6, function5, (Function0) ((dfh) objO21), phw.e(fk3.a.a(l7lVar, jy9.j), 1.0f), wceVar3, 0, 0);
            wceVar2 = wceVar3;
            h(e4pVar2, nhpVar2, ga20.m(l7lVar, 2.0f), wceVar2, ((i2 >> 3) & 14) | 384 | (i5 & SyslogConstants.LOG_ALERT));
            wceVar2.w(true);
        } else {
            nhpVar2 = nhpVar;
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(nhpVar2, e4pVar2, i, (byte) 7);
        }
    }

    public static final void l(ohp ohpVar, e4p e4pVar, rk5 rk5Var, int i) {
        boolean z;
        Function0 function0;
        Function0 function1;
        e4p e4pVar2 = e4pVar;
        ohpVar.getClass();
        e4pVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(589133643);
        int i2 = (wceVar.h(ohpVar) ? 4 : 2) | i | (wceVar.h(e4pVar2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z2 = ohpVar instanceof lhp;
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar.F0(-778246589);
                z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z || objO0 == pk5Var) {
                    objO0 = new pgp(0, e4pVar2, e4p.class, "onBackClick", "onBackClick()V", 0, (byte) 6);
                    wceVar.R0(objO0);
                }
                egj.s(0, wceVar, null, (Function0) ((dfh) objO0));
                wceVar.w(false);
            } else if (ohpVar instanceof nhp) {
                wceVar.F0(-778242076);
                k((nhp) ohpVar, e4pVar2, wceVar, i2 & 126);
                wceVar.w(false);
            } else if (ohpVar instanceof khp) {
                wceVar.F0(-778236507);
                int i3 = i2 & SyslogConstants.LOG_ALERT;
                boolean z3 = i3 == 32;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    pgp pgpVar = new pgp(0, e4pVar2, e4p.class, "onBackClick", "onBackClick()V", 0, (byte) 7);
                    wceVar.R0(pgpVar);
                    objO1 = pgpVar;
                }
                Function0 function2 = (Function0) ((dfh) objO1);
                z = i3 == 32;
                Object objO2 = wceVar.o0();
                if (z || objO2 == pk5Var) {
                    function1 = function2;
                    objO2 = new pgp(0, e4pVar, e4p.class, "onRetryLoadPark", "onRetryLoadPark()V", 0, (byte) 8);
                    wceVar.R0(objO2);
                } else {
                    function1 = function2;
                }
                i(function1, (Function0) ((dfh) objO2), wceVar, 0);
                wceVar.w(false);
                e4pVar2 = e4pVar;
            } else {
                if (!(ohpVar instanceof mhp)) {
                    throw yjx.p(wceVar, -778248195, false);
                }
                wceVar.F0(-778229849);
                int i4 = i2 & SyslogConstants.LOG_ALERT;
                boolean z4 = i4 == 32;
                Object objO3 = wceVar.o0();
                if (z4 || objO3 == pk5Var) {
                    pgp pgpVar2 = new pgp(0, e4pVar, e4p.class, "onBackClick", "onBackClick()V", 0, (byte) 9);
                    wceVar.R0(pgpVar2);
                    objO3 = pgpVar2;
                }
                Function0 function3 = (Function0) ((dfh) objO3);
                z = i4 == 32;
                Object objO4 = wceVar.o0();
                if (z || objO4 == pk5Var) {
                    function0 = function3;
                    e4pVar2 = e4pVar;
                    objO4 = new pgp(0, e4pVar2, e4p.class, "onRetryLoadPark", "onRetryLoadPark()V", 0, (byte) 10);
                    wceVar.R0(objO4);
                } else {
                    e4pVar2 = e4pVar;
                    function0 = function3;
                }
                j(function0, (Function0) ((dfh) objO4), wceVar, 0);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wfp(ohpVar, e4pVar2, i);
        }
    }

    public static final void m(final nhp nhpVar, final e1i e1iVar, final e4p e4pVar, final Function1 function1, final Function0 function0, final Function0 function2, o7l o7lVar, rk5 rk5Var, final int i) {
        wce wceVar;
        final o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-240031941);
        int i2 = (wceVar2.h(nhpVar) ? 4 : 2) | i | (wceVar2.h(e1iVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar2.h(e4pVar) : wceVar2.j(e4pVar) ? 256 : 128;
        }
        int i3 = i2 | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            mx8 mx8Var = zfx.a;
            final long jD = py8.d.d(wceVar2);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            boolean z = ((i3 & 14) == 4) | ((i3 & 896) == 256 || ((i3 & 512) != 0 && wceVar2.j(e4pVar)));
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean zG = z | (i4 == 32) | wceVar2.g(jD) | ((57344 & i3) == 16384) | ((i3 & 458752) == 131072);
            Object objO0 = wceVar2.o0();
            if (zG || objO0 == qk5.a) {
                Function1 function3 = new Function1() { // from class: kgp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Object obj2;
                        m0i m0iVar = (m0i) obj;
                        m0iVar.getClass();
                        final nhp nhpVar2 = nhpVar;
                        int i5 = 0;
                        for (Object obj3 : nhpVar2.c.b) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                iz4.p();
                                throw null;
                            }
                            final qkp qkpVar = (qkp) obj3;
                            if (qkpVar != null) {
                                boolean z2 = qkpVar instanceof dkp;
                                final e4p e4pVar2 = e4pVar;
                                final long j = jD;
                                byte b2 = 1;
                                if (z2) {
                                    m0i.e(m0iVar, null, null, new gh5(true, -43177816, new jgp(qkpVar, e4pVar2, e1iVar, j, function1)), 3);
                                } else if (qkpVar instanceof mkp) {
                                    m0i.e(m0iVar, null, null, new gh5(true, 1879069471, new ngp(qkpVar, j)), 3);
                                } else if (qkpVar instanceof hkp) {
                                    m0i.e(m0iVar, null, null, new gh5(true, -63039584, new ngp(j, qkpVar, b2)), 3);
                                } else if (qkpVar instanceof kkp) {
                                    m0i.e(m0iVar, null, qjp.a, new gh5(true, -2005148639, new y3e() { // from class: ogp
                                        @Override // defpackage.y3e
                                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                            rk5 rk5Var2 = (rk5) obj5;
                                            int iIntValue = ((Integer) obj6).intValue();
                                            ((exh) obj4).getClass();
                                            wce wceVar3 = (wce) rk5Var2;
                                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                o7l o7lVarN = yg8.n(l7l.b, j, bb20.k);
                                                kkp kkpVar = (kkp) qkpVar;
                                                e4p e4pVar3 = e4pVar2;
                                                boolean zJ = wceVar3.j(e4pVar3);
                                                Object objO1 = wceVar3.o0();
                                                pk5 pk5Var = qk5.a;
                                                if (zJ || objO1 == pk5Var) {
                                                    sxn sxnVar = new sxn(1, e4pVar3, e4p.class, "onSaveToListClick", "onSaveToListClick-gfrnxcY(J)V", 0, (byte) 18);
                                                    wceVar3.R0(sxnVar);
                                                    objO1 = sxnVar;
                                                }
                                                dfh dfhVar = (dfh) objO1;
                                                boolean zJ2 = wceVar3.j(e4pVar3);
                                                Object objO2 = wceVar3.o0();
                                                if (zJ2 || objO2 == pk5Var) {
                                                    sxn sxnVar2 = new sxn(1, e4pVar3, e4p.class, "onTrailCardClick", "onTrailCardClick-gfrnxcY(J)V", 0, (byte) 19);
                                                    wceVar3.R0(sxnVar2);
                                                    objO2 = sxnVar2;
                                                }
                                                dfh dfhVar2 = (dfh) objO2;
                                                boolean zJ3 = wceVar3.j(e4pVar3);
                                                Object objO3 = wceVar3.o0();
                                                if (zJ3 || objO3 == pk5Var) {
                                                    pgp pgpVar = new pgp(0, e4pVar3, e4p.class, "onShowAllTrailsClick", "onShowAllTrailsClick()V", 0, (byte) 15);
                                                    wceVar3.R0(pgpVar);
                                                    objO3 = pgpVar;
                                                }
                                                dfh dfhVar3 = (dfh) objO3;
                                                boolean zJ4 = wceVar3.j(e4pVar3);
                                                Object objO4 = wceVar3.o0();
                                                if (zJ4 || objO4 == pk5Var) {
                                                    mth mthVar = new mth(2, e4pVar3, e4p.class, "onTrailDownloadClick", "onTrailDownloadClick-ropQjZ4(JJ)V", 0, (byte) 15);
                                                    wceVar3.R0(mthVar);
                                                    objO4 = mthVar;
                                                }
                                                qri.h(kkpVar, nhpVar2.e, (Function1) dfhVar, (Function1) dfhVar2, (Function0) dfhVar3, (Function2) ((dfh) objO4), o7lVarN, wceVar3, 0);
                                            } else {
                                                wceVar3.w0();
                                            }
                                            return Unit.a;
                                        }
                                    }), 1);
                                } else if (qkpVar instanceof nkp) {
                                    if (!((nkp) qkpVar).b.b.isEmpty()) {
                                        m0i.e(m0iVar, null, sjp.a, new gh5(true, -1578498009, new jgp(j, qkpVar, e4pVar2, nhpVar2, function0)), 1);
                                    }
                                } else if (qkpVar instanceof ikp) {
                                    m0i.e(m0iVar, null, null, new gh5(true, -1594399453, new ngp(j, qkpVar, (byte) 2)), 3);
                                } else if (qkpVar instanceof ckp) {
                                    final byte b3 = 1;
                                    m0i.e(m0iVar, null, null, new gh5(true, 758458788, new y3e() { // from class: ggp
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // defpackage.y3e
                                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                            byte b4 = b3;
                                            final e4p e4pVar3 = e4pVar2;
                                            pk5 pk5Var = qk5.a;
                                            l7l l7lVar2 = l7l.b;
                                            final qkp qkpVar2 = qkpVar;
                                            long j2 = j;
                                            final byte b5 = 1;
                                            Object[] objArr = 0;
                                            switch (b4) {
                                                case 0:
                                                    rk5 rk5Var2 = (rk5) obj5;
                                                    int iIntValue = ((Integer) obj6).intValue();
                                                    ((exh) obj4).getClass();
                                                    wce wceVar3 = (wce) rk5Var2;
                                                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                        o7l o7lVarN = yg8.n(l7lVar2, j2, bb20.k);
                                                        jkp jkpVar = (jkp) qkpVar2;
                                                        e4p e4pVar4 = e4pVar2;
                                                        boolean zJ = wceVar3.j(e4pVar4);
                                                        Object objO1 = wceVar3.o0();
                                                        if (zJ || objO1 == pk5Var) {
                                                            objO1 = new sxn(1, e4pVar4, e4p.class, "onPlanYourVisitLinkClick", "onPlanYourVisitLinkClick(Lcom/alltrails/parks/ui/planyourvisit/PlanYourVisitLinkListItemViewState;)V", 0, (byte) 17);
                                                            wceVar3.R0(objO1);
                                                        }
                                                        dfh dfhVar = (dfh) objO1;
                                                        boolean zJ2 = wceVar3.j(e4pVar4);
                                                        Object objO2 = wceVar3.o0();
                                                        if (zJ2 || objO2 == pk5Var) {
                                                            objO2 = new pgp(0, e4pVar4, e4p.class, "onPlanYourVisitPhotoClick", "onPlanYourVisitPhotoClick()V", 0, (byte) 14);
                                                            wceVar3.R0(objO2);
                                                        }
                                                        mri.g(jkpVar, (Function1) dfhVar, (Function0) ((dfh) objO2), o7lVarN, wceVar3, 0);
                                                    } else {
                                                        wceVar3.w0();
                                                    }
                                                    break;
                                                case 1:
                                                    rk5 rk5Var3 = (rk5) obj5;
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    ((exh) obj4).getClass();
                                                    wce wceVar4 = (wce) rk5Var3;
                                                    if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        o7l o7lVarN2 = yg8.n(l7lVar2, j2, bb20.k);
                                                        ckp ckpVar = (ckp) qkpVar2;
                                                        boolean zJ3 = wceVar4.j(e4pVar3) | wceVar4.h(qkpVar2);
                                                        Object objO3 = wceVar4.o0();
                                                        if (zJ3 || objO3 == pk5Var) {
                                                            final Object[] objArr2 = objArr == true ? 1 : 0;
                                                            objO3 = new Function0() { // from class: egp
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b6 = objArr2;
                                                                    qkp qkpVar3 = qkpVar2;
                                                                    e4p e4pVar5 = e4pVar3;
                                                                    switch (b6) {
                                                                        case 0:
                                                                            ckp ckpVar2 = (ckp) qkpVar3;
                                                                            e4pVar5.o2(ckpVar2.e, ckpVar2.a);
                                                                            break;
                                                                        default:
                                                                            e4pVar5.e5((gkp) qkpVar3);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar4.R0(objO3);
                                                        }
                                                        szi.h(ckpVar, (Function0) objO3, o7lVarN2, wceVar4, 0);
                                                    } else {
                                                        wceVar4.w0();
                                                    }
                                                    break;
                                                default:
                                                    rk5 rk5Var4 = (rk5) obj5;
                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                    ((exh) obj4).getClass();
                                                    wce wceVar5 = (wce) rk5Var4;
                                                    if (wceVar5.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        o7l o7lVarN3 = yg8.n(l7lVar2, j2, bb20.k);
                                                        gkp gkpVar = (gkp) qkpVar2;
                                                        boolean zJ4 = wceVar5.j(e4pVar3) | wceVar5.h(qkpVar2);
                                                        Object objO4 = wceVar5.o0();
                                                        if (zJ4 || objO4 == pk5Var) {
                                                            objO4 = new Function0() { // from class: egp
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b6 = b5;
                                                                    qkp qkpVar3 = qkpVar2;
                                                                    e4p e4pVar5 = e4pVar3;
                                                                    switch (b6) {
                                                                        case 0:
                                                                            ckp ckpVar2 = (ckp) qkpVar3;
                                                                            e4pVar5.o2(ckpVar2.e, ckpVar2.a);
                                                                            break;
                                                                        default:
                                                                            e4pVar5.e5((gkp) qkpVar3);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar5.R0(objO4);
                                                        }
                                                        s9j.e(gkpVar, (Function0) objO4, o7lVarN3, wceVar5, 0);
                                                    } else {
                                                        wceVar5.w0();
                                                    }
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    }), 3);
                                } else if (qkpVar instanceof gkp) {
                                    final byte b4 = 2;
                                    m0i.e(m0iVar, null, null, new gh5(true, -1183650267, new y3e() { // from class: ggp
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // defpackage.y3e
                                        public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                            byte b5 = b4;
                                            final e4p e4pVar3 = e4pVar2;
                                            pk5 pk5Var = qk5.a;
                                            l7l l7lVar2 = l7l.b;
                                            final qkp qkpVar2 = qkpVar;
                                            long j2 = j;
                                            final byte b6 = 1;
                                            Object[] objArr = 0;
                                            switch (b5) {
                                                case 0:
                                                    rk5 rk5Var2 = (rk5) obj5;
                                                    int iIntValue = ((Integer) obj6).intValue();
                                                    ((exh) obj4).getClass();
                                                    wce wceVar3 = (wce) rk5Var2;
                                                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                        o7l o7lVarN = yg8.n(l7lVar2, j2, bb20.k);
                                                        jkp jkpVar = (jkp) qkpVar2;
                                                        e4p e4pVar4 = e4pVar2;
                                                        boolean zJ = wceVar3.j(e4pVar4);
                                                        Object objO1 = wceVar3.o0();
                                                        if (zJ || objO1 == pk5Var) {
                                                            objO1 = new sxn(1, e4pVar4, e4p.class, "onPlanYourVisitLinkClick", "onPlanYourVisitLinkClick(Lcom/alltrails/parks/ui/planyourvisit/PlanYourVisitLinkListItemViewState;)V", 0, (byte) 17);
                                                            wceVar3.R0(objO1);
                                                        }
                                                        dfh dfhVar = (dfh) objO1;
                                                        boolean zJ2 = wceVar3.j(e4pVar4);
                                                        Object objO2 = wceVar3.o0();
                                                        if (zJ2 || objO2 == pk5Var) {
                                                            objO2 = new pgp(0, e4pVar4, e4p.class, "onPlanYourVisitPhotoClick", "onPlanYourVisitPhotoClick()V", 0, (byte) 14);
                                                            wceVar3.R0(objO2);
                                                        }
                                                        mri.g(jkpVar, (Function1) dfhVar, (Function0) ((dfh) objO2), o7lVarN, wceVar3, 0);
                                                    } else {
                                                        wceVar3.w0();
                                                    }
                                                    break;
                                                case 1:
                                                    rk5 rk5Var3 = (rk5) obj5;
                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                    ((exh) obj4).getClass();
                                                    wce wceVar4 = (wce) rk5Var3;
                                                    if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        o7l o7lVarN2 = yg8.n(l7lVar2, j2, bb20.k);
                                                        ckp ckpVar = (ckp) qkpVar2;
                                                        boolean zJ3 = wceVar4.j(e4pVar3) | wceVar4.h(qkpVar2);
                                                        Object objO3 = wceVar4.o0();
                                                        if (zJ3 || objO3 == pk5Var) {
                                                            final byte objArr2 = objArr == true ? 1 : 0;
                                                            objO3 = new Function0() { // from class: egp
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b7 = objArr2;
                                                                    qkp qkpVar3 = qkpVar2;
                                                                    e4p e4pVar5 = e4pVar3;
                                                                    switch (b7) {
                                                                        case 0:
                                                                            ckp ckpVar2 = (ckp) qkpVar3;
                                                                            e4pVar5.o2(ckpVar2.e, ckpVar2.a);
                                                                            break;
                                                                        default:
                                                                            e4pVar5.e5((gkp) qkpVar3);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar4.R0(objO3);
                                                        }
                                                        szi.h(ckpVar, (Function0) objO3, o7lVarN2, wceVar4, 0);
                                                    } else {
                                                        wceVar4.w0();
                                                    }
                                                    break;
                                                default:
                                                    rk5 rk5Var4 = (rk5) obj5;
                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                    ((exh) obj4).getClass();
                                                    wce wceVar5 = (wce) rk5Var4;
                                                    if (wceVar5.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        o7l o7lVarN3 = yg8.n(l7lVar2, j2, bb20.k);
                                                        gkp gkpVar = (gkp) qkpVar2;
                                                        boolean zJ4 = wceVar5.j(e4pVar3) | wceVar5.h(qkpVar2);
                                                        Object objO4 = wceVar5.o0();
                                                        if (zJ4 || objO4 == pk5Var) {
                                                            objO4 = new Function0() { // from class: egp
                                                                @Override // kotlin.jvm.functions.Function0
                                                                public final Object invoke() {
                                                                    byte b7 = b6;
                                                                    qkp qkpVar3 = qkpVar2;
                                                                    e4p e4pVar5 = e4pVar3;
                                                                    switch (b7) {
                                                                        case 0:
                                                                            ckp ckpVar2 = (ckp) qkpVar3;
                                                                            e4pVar5.o2(ckpVar2.e, ckpVar2.a);
                                                                            break;
                                                                        default:
                                                                            e4pVar5.e5((gkp) qkpVar3);
                                                                            break;
                                                                    }
                                                                    return Unit.a;
                                                                }
                                                            };
                                                            wceVar5.R0(objO4);
                                                        }
                                                        s9j.e(gkpVar, (Function0) objO4, o7lVarN3, wceVar5, 0);
                                                    } else {
                                                        wceVar5.w0();
                                                    }
                                                    break;
                                            }
                                            return Unit.a;
                                        }
                                    }), 3);
                                } else if (qkpVar instanceof okp) {
                                    m0i.e(m0iVar, null, tjp.a, new gh5(true, 1169207974, new wef(e4pVar2, j, (byte) 1)), 1);
                                } else if (qkpVar instanceof lkp) {
                                    m0i.e(m0iVar, null, rjp.a, new gh5(true, -772901081, new dgp(j, qkpVar, e4pVar2, i5, function2)), 1);
                                } else {
                                    obj2 = null;
                                    if (qkpVar instanceof jkp) {
                                        if (((jkp) qkpVar).d) {
                                            final byte b5 = 0;
                                            m0i.e(m0iVar, null, pjp.a, new gh5(true, -1632099910, new y3e() { // from class: ggp
                                                /* JADX WARN: Multi-variable type inference failed */
                                                @Override // defpackage.y3e
                                                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                                    byte b6 = b5;
                                                    final e4p e4pVar3 = e4pVar2;
                                                    pk5 pk5Var = qk5.a;
                                                    l7l l7lVar2 = l7l.b;
                                                    final qkp qkpVar2 = qkpVar;
                                                    long j2 = j;
                                                    final byte b7 = 1;
                                                    Object[] objArr = 0;
                                                    switch (b6) {
                                                        case 0:
                                                            rk5 rk5Var2 = (rk5) obj5;
                                                            int iIntValue = ((Integer) obj6).intValue();
                                                            ((exh) obj4).getClass();
                                                            wce wceVar3 = (wce) rk5Var2;
                                                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                                                o7l o7lVarN = yg8.n(l7lVar2, j2, bb20.k);
                                                                jkp jkpVar = (jkp) qkpVar2;
                                                                e4p e4pVar4 = e4pVar2;
                                                                boolean zJ = wceVar3.j(e4pVar4);
                                                                Object objO1 = wceVar3.o0();
                                                                if (zJ || objO1 == pk5Var) {
                                                                    objO1 = new sxn(1, e4pVar4, e4p.class, "onPlanYourVisitLinkClick", "onPlanYourVisitLinkClick(Lcom/alltrails/parks/ui/planyourvisit/PlanYourVisitLinkListItemViewState;)V", 0, (byte) 17);
                                                                    wceVar3.R0(objO1);
                                                                }
                                                                dfh dfhVar = (dfh) objO1;
                                                                boolean zJ2 = wceVar3.j(e4pVar4);
                                                                Object objO2 = wceVar3.o0();
                                                                if (zJ2 || objO2 == pk5Var) {
                                                                    objO2 = new pgp(0, e4pVar4, e4p.class, "onPlanYourVisitPhotoClick", "onPlanYourVisitPhotoClick()V", 0, (byte) 14);
                                                                    wceVar3.R0(objO2);
                                                                }
                                                                mri.g(jkpVar, (Function1) dfhVar, (Function0) ((dfh) objO2), o7lVarN, wceVar3, 0);
                                                            } else {
                                                                wceVar3.w0();
                                                            }
                                                            break;
                                                        case 1:
                                                            rk5 rk5Var3 = (rk5) obj5;
                                                            int iIntValue2 = ((Integer) obj6).intValue();
                                                            ((exh) obj4).getClass();
                                                            wce wceVar4 = (wce) rk5Var3;
                                                            if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                                o7l o7lVarN2 = yg8.n(l7lVar2, j2, bb20.k);
                                                                ckp ckpVar = (ckp) qkpVar2;
                                                                boolean zJ3 = wceVar4.j(e4pVar3) | wceVar4.h(qkpVar2);
                                                                Object objO3 = wceVar4.o0();
                                                                if (zJ3 || objO3 == pk5Var) {
                                                                    final byte objArr2 = objArr == true ? 1 : 0;
                                                                    objO3 = new Function0() { // from class: egp
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b8 = objArr2;
                                                                            qkp qkpVar3 = qkpVar2;
                                                                            e4p e4pVar5 = e4pVar3;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ckp ckpVar2 = (ckp) qkpVar3;
                                                                                    e4pVar5.o2(ckpVar2.e, ckpVar2.a);
                                                                                    break;
                                                                                default:
                                                                                    e4pVar5.e5((gkp) qkpVar3);
                                                                                    break;
                                                                            }
                                                                            return Unit.a;
                                                                        }
                                                                    };
                                                                    wceVar4.R0(objO3);
                                                                }
                                                                szi.h(ckpVar, (Function0) objO3, o7lVarN2, wceVar4, 0);
                                                            } else {
                                                                wceVar4.w0();
                                                            }
                                                            break;
                                                        default:
                                                            rk5 rk5Var4 = (rk5) obj5;
                                                            int iIntValue3 = ((Integer) obj6).intValue();
                                                            ((exh) obj4).getClass();
                                                            wce wceVar5 = (wce) rk5Var4;
                                                            if (wceVar5.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                                o7l o7lVarN3 = yg8.n(l7lVar2, j2, bb20.k);
                                                                gkp gkpVar = (gkp) qkpVar2;
                                                                boolean zJ4 = wceVar5.j(e4pVar3) | wceVar5.h(qkpVar2);
                                                                Object objO4 = wceVar5.o0();
                                                                if (zJ4 || objO4 == pk5Var) {
                                                                    objO4 = new Function0() { // from class: egp
                                                                        @Override // kotlin.jvm.functions.Function0
                                                                        public final Object invoke() {
                                                                            byte b8 = b7;
                                                                            qkp qkpVar3 = qkpVar2;
                                                                            e4p e4pVar5 = e4pVar3;
                                                                            switch (b8) {
                                                                                case 0:
                                                                                    ckp ckpVar2 = (ckp) qkpVar3;
                                                                                    e4pVar5.o2(ckpVar2.e, ckpVar2.a);
                                                                                    break;
                                                                                default:
                                                                                    e4pVar5.e5((gkp) qkpVar3);
                                                                                    break;
                                                                            }
                                                                            return Unit.a;
                                                                        }
                                                                    };
                                                                    wceVar5.R0(objO4);
                                                                }
                                                                s9j.e(gkpVar, (Function0) objO4, o7lVarN3, wceVar5, 0);
                                                            } else {
                                                                wceVar5.w0();
                                                            }
                                                            break;
                                                    }
                                                    return Unit.a;
                                                }
                                            }), 1);
                                        }
                                    } else if (qkpVar instanceof pkp) {
                                    }
                                }
                                i5 = i6;
                            } else {
                                obj2 = null;
                            }
                            k530.a();
                            return obj2;
                        }
                        m0i.e(m0iVar, null, null, uwm.e, 3);
                        return Unit.a;
                    }
                };
                wceVar2.R0(function3);
                objO0 = function3;
            }
            wceVar = wceVar2;
            p45.d(o7lVarD, e1iVar, null, null, null, null, false, null, (Function1) objO0, wceVar, i4, 508);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: lgp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    wgj.m(nhpVar, e1iVar, e4pVar, function1, function0, function2, o7lVar2, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void n(final long j, final Function0 function0, final Function0 function1, final o7l o7lVar, rk5 rk5Var, final int i) {
        boolean z;
        char c;
        dzp dzpVar;
        uhl uhlVar;
        byte b2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1574766353);
        byte b3 = 2;
        int i2 = i | (wceVar.g(j) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            String strValueOf = String.valueOf(j);
            boolean z2 = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new jc8(j, (byte) 27);
                wceVar.R0(objO0);
            }
            Function1 function2 = (Function1) objO0;
            wceVar.G0(-83599083);
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            juf jufVarA = z0v.A(ol20VarA, wceVar);
            fgl fglVarF = ol20VarA instanceof ijf ? cvt.F(((ijf) ol20VarA).getDefaultViewModelCreationExtras(), function2) : cvt.F(fw6.b, function2);
            wceVar.G0(1729797275);
            Class<dzp> cls = dzp.class;
            byte b4 = 1;
            bl20 bl20VarK0 = x9j.k0(dzp.class, ol20VarA, strValueOf, jufVarA, fglVarF, wceVar);
            wceVar.w(false);
            wceVar.w(false);
            dzp dzpVar2 = (dzp) bl20VarK0;
            uhl uhlVarU = hvo.u(dzpVar2.t, wceVar, 0);
            uhl uhlVarU2 = hvo.u(dzpVar2.u, wceVar, 0);
            uhl uhlVarU3 = hvo.u(dzpVar2.p, wceVar, 0);
            ea1 ea1Var = (ea1) wceVar.n(lm5.s);
            Object[] objArr = new Object[0];
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ryp(b4);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) al6.M0(objArr, (Function0) objO1, wceVar, 48);
            Object[] objArr2 = new Object[0];
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new ryp(b3);
                wceVar.R0(objO2);
            }
            uhl uhlVar3 = (uhl) al6.M0(objArr2, (Function0) objO2, wceVar, 48);
            c1q c1qVarR = ghj.R((izp) uhlVarU.getValue(), ((Boolean) uhlVarU2.getValue()).booleanValue());
            boolean zJ = wceVar.j(dzpVar2) | wceVar.j(ea1Var);
            Object objO3 = wceVar.o0();
            if (zJ || objO3 == pk5Var) {
                objO3 = new typ(dzpVar2, ea1Var, (byte) 1);
                wceVar.R0(objO3);
            }
            Function1 function3 = (Function1) objO3;
            boolean zH = wceVar.h(uhlVar3);
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z3 = (i3 == 32) | zH;
            Object objO4 = wceVar.o0();
            if (z3 || objO4 == pk5Var) {
                objO4 = new kw1(function0, uhlVar3, (byte) 10);
                wceVar.R0(objO4);
            }
            Function0 function4 = (Function0) objO4;
            boolean zH2 = (i3 == 32) | wceVar.h(uhlVarU2) | wceVar.j(dzpVar2) | wceVar.h(uhlVar2);
            Object objO5 = wceVar.o0();
            if (zH2 || objO5 == pk5Var) {
                z = false;
                c = 2;
                dzpVar = dzpVar2;
                uhlVar = uhlVar2;
                b2 = 1;
                f32 f32Var = new f32(dzpVar, function0, uhlVarU2, uhlVar, (byte) 23);
                wceVar.R0(f32Var);
                objO5 = f32Var;
            } else {
                dzpVar = dzpVar2;
                z = false;
                c = 2;
                uhlVar = uhlVar2;
                b2 = 1;
            }
            Function0 function5 = (Function0) objO5;
            boolean zJ2 = wceVar.j(dzpVar);
            Object objO6 = wceVar.o0();
            if (zJ2 || objO6 == pk5Var) {
                objO6 = new xyp(0, dzpVar, cls, "onSectionViewed", "onSectionViewed()V", 0, (byte) 1);
                wceVar.R0(objO6);
            }
            byte b5 = b2;
            chj.m(c1qVarR, function3, function4, function5, oy2.C(o7lVar, null, (Function0) ((dfh) objO6)), wceVar, 0, 0);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(65156528);
                izp izpVar = (izp) uhlVarU.getValue();
                gzp gzpVar = izpVar instanceof gzp ? (gzp) izpVar : null;
                k1q k1qVar = gzpVar != null ? gzpVar.e : null;
                boolean zH3 = wceVar.h(uhlVar);
                Object objO7 = wceVar.o0();
                if (zH3 || objO7 == r7) {
                    objO7 = new vyp(uhlVar, b5);
                    wceVar.R0(objO7);
                }
                Function0 function6 = (Function0) objO7;
                boolean zJ3 = wceVar.j(dzpVar);
                Object objO8 = wceVar.o0();
                if (zJ3 || objO8 == r7) {
                    objO8 = new wyp(1, dzpVar, cls, "onTripDateClick", "onTripDateClick(Ljava/time/LocalDate;)V", 0, (byte) 2);
                    wceVar.R0(objO8);
                }
                Function1 function7 = (Function1) ((dfh) objO8);
                boolean zJ4 = wceVar.j(dzpVar);
                Object objO9 = wceVar.o0();
                if (zJ4 || objO9 == r7) {
                    objO9 = new xyp(0, dzpVar, cls, "onClearTripDateClick", "onClearTripDateClick()V", 0, (byte) 2);
                    wceVar.R0(objO9);
                }
                Function0 function8 = (Function0) ((dfh) objO9);
                boolean zJ5 = wceVar.j(dzpVar);
                Object objO10 = wceVar.o0();
                if (zJ5 || objO10 == r7) {
                    objO10 = new xyp(0, dzpVar, cls, "onPreviousMonthClick", "onPreviousMonthClick()V", 0, (byte) 3);
                    wceVar.R0(objO10);
                }
                Function0 function9 = (Function0) ((dfh) objO10);
                boolean zJ6 = wceVar.j(dzpVar);
                Object objO11 = wceVar.o0();
                if (zJ6 || objO11 == r7) {
                    objO11 = new xyp(0, dzpVar, cls, "onNextMonthClick", "onNextMonthClick()V", 0, (byte) 4);
                    wceVar.R0(objO11);
                }
                Function0 function10 = (Function0) ((dfh) objO11);
                boolean zH4 = wceVar.h(uhlVar) | wceVar.h(uhlVar3) | wceVar.j(dzpVar);
                Object objO12 = wceVar.o0();
                if (zH4 || objO12 == r7) {
                    objO12 = new voi((Object) dzpVar, (Object) uhlVar, (Object) uhlVar3, (byte) 20);
                    wceVar.R0(objO12);
                }
                h1q.e(k1qVar, function6, function7, function8, function9, function10, (Function1) objO12, wceVar, 0);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(65835955);
                wceVar.w(z);
            }
            if (!((Boolean) uhlVar3.getValue()).booleanValue()) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b6 = 0;
                    f6sVarE.d = new Function2(j, function0, function1, o7lVar, i, b6) { // from class: y0q
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ long c;
                        public final /* synthetic */ Function0 d;
                        public final /* synthetic */ Function0 e;
                        public final /* synthetic */ o7l f;

                        {
                            this.b = b6;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.b) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iI0 = p45.i0(1);
                                    wgj.n(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iI1 = p45.i0(1);
                                    wgj.n(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            if (((Boolean) uhlVarU3.getValue()).booleanValue()) {
                wceVar.F0(-1521893242);
                boolean zH5 = wceVar.h(uhlVar3) | wceVar.j(dzpVar) | ((i2 & 896) == 256);
                Object objO13 = wceVar.o0();
                if (zH5 || objO13 == r7) {
                    objO13 = new ijd(dzpVar, function1, uhlVar3, (byte) 22);
                    wceVar.R0(objO13);
                }
                Function0 function11 = (Function0) objO13;
                boolean zH6 = wceVar.h(uhlVar3) | wceVar.j(dzpVar);
                Object objO14 = wceVar.o0();
                if (zH6 || objO14 == r7) {
                    objO14 = new uyp(dzpVar, uhlVar3, (byte) 1);
                    wceVar.R0(objO14);
                }
                gfj.p(function11, (Function0) objO14, wceVar, 0);
                wceVar.w(false);
            } else {
                izp izpVar2 = (izp) uhlVarU.getValue();
                gzp gzpVar2 = izpVar2 instanceof gzp ? (gzp) izpVar2 : null;
                if (gzpVar2 == null || !gzpVar2.g) {
                    wceVar.F0(66663283);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1521876710);
                    boolean zH7 = wceVar.h(uhlVar3) | wceVar.j(dzpVar);
                    Object objO15 = wceVar.o0();
                    if (zH7 || objO15 == r7) {
                        objO15 = new uyp(dzpVar, uhlVar3, (byte) 2);
                        wceVar.R0(objO15);
                    }
                    egj.t((Function0) objO15, wceVar, 0);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            final byte b7 = 1;
            f6sVarE2.d = new Function2(j, function0, function1, o7lVar, i, b7) { // from class: y0q
                public final /* synthetic */ byte b;
                public final /* synthetic */ long c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ o7l f;

                {
                    this.b = b7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1);
                            wgj.n(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(1);
                            wgj.n(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void o(tfg tfgVar, Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1223496651);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | (wceVar.f(R.drawable.ic_denali_profile_filled_subtle) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new LinkedHashSet();
                wceVar.R0(objO0);
            }
            Set set = (Set) objO0;
            boolean zJ = wceVar.j(set) | ((i2 & 14) == 4);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new voi((Object) set, (Object) tfgVar, (Object) function0, (byte) 24);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            for (String str : tfgVar.b) {
                Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                pcg pcgVar = new pcg(context);
                pcgVar.c = str;
                pcgVar.c(R.drawable.ic_denali_profile_filled_subtle);
                pcgVar.e = new dgn((Object) function1, (Object) function1, (byte) 5);
                ofj.D(context).a(pcgVar.a());
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(tfgVar, function0, i, (byte) 19);
        }
    }

    public static final void p(wqo wqoVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        int i3;
        l7l l7lVar;
        vlf vlfVar;
        cpy cpyVar = wqoVar.c;
        vlf vlfVar2 = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(322811313);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(wqoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        int i4 = i2 | 3072;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            idu iduVarA = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar2);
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
            double d = wqoVar.d;
            int i5 = wqoVar.e;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            q(d, null, function0, i5, new eyr(uiyVar, uiyVar, 12), wceVar, (i4 << 3) & 896, 2);
            f600 f600VarL = c8j.L(cpyVar.c(wceVar, 0), wceVar);
            ofj.p.o(f600VarL.e, cy3.h(R.string.trail_difficulty_icon_content_description, 0, wceVar), null, m8g.ExtraSmall, f600VarL.d, wceVar, 3072, 4);
            if (function1 != null) {
                wceVar.F0(-460960242);
                l7lVar = l7lVar2;
                i3 = 0;
                egc.p.k(cpyVar, uiyVar, null, null, null, null, null, null, false, function1, 0, 0, wceVar, ((i4 << 21) & 1879048192) | 48, 0, 3580);
                wceVar.w(false);
                vlfVar = vlfVar2;
            } else {
                i3 = 0;
                l7lVar = l7lVar2;
                wceVar.F0(-460734531);
                vlfVar = vlfVar2;
                vlfVar.I(cpyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                uiyVar = uiyVar;
                wceVar = wceVar;
                wceVar.w(false);
            }
            vlfVar.I(new bpy(R.string.list_item_separator_dot), null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            a(wqoVar.b, wceVar, i3);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) wqoVar, (Object) function0, (Object) function1, (Object) o7lVar2, i, (byte) 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0186  */
    /* JADX WARN: Code duplicated, block: B:104:0x0190  */
    /* JADX WARN: Code duplicated, block: B:105:0x0192  */
    /* JADX WARN: Code duplicated, block: B:108:0x0199  */
    /* JADX WARN: Code duplicated, block: B:110:0x019d  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:116:0x021e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0245  */
    /* JADX WARN: Code duplicated, block: B:119:0x0257  */
    /* JADX WARN: Code duplicated, block: B:121:0x0269  */
    /* JADX WARN: Code duplicated, block: B:123:0x029e  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0160  */
    /* JADX WARN: Code duplicated, block: B:99:0x0164  */
    public static final void q(final double d, o7l o7lVar, Function0 function0, int i, eyr eyrVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        Function0 function1;
        int i6;
        int i7;
        int i8;
        eyr eyrVar2;
        boolean z;
        final int i9;
        final o7l o7lVar3;
        final Function0 function2;
        final eyr eyrVar3;
        f6s f6sVarE;
        Function2 function3;
        Unit unit;
        o7l o7lVar4;
        int i10;
        final Function0 function4;
        int i11;
        final o7l o7lVar5;
        final int i12;
        final eyr eyrVar4;
        boolean z2;
        boolean z3;
        o7l o7lVar6;
        Function0 function5;
        int i13;
        eyr eyrVar5;
        vuh vuhVar;
        boolean z4;
        boolean z5;
        Object objO0;
        String str;
        boolean z6;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1159055734);
        int i14 = 4;
        if ((i2 & 6) == 0) {
            i4 = (wceVar.d(d) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i15 = i3 & 2;
        if (i15 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    function1 = function0;
                    if (wceVar.j(function1)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        if (wceVar.f(i)) {
                            i8 = 2048;
                        } else {
                            i8 = 1024;
                        }
                        i4 |= i8;
                    }
                    if ((i2 & 24576) == 0) {
                        if ((i3 & 16) == 0) {
                            eyrVar2 = eyrVar;
                            int i16 = wceVar.h(eyrVar2) ? 16384 : 8192;
                            i4 |= i16;
                        } else {
                            eyrVar2 = eyrVar;
                        }
                        i4 |= i16;
                    } else {
                        eyrVar2 = eyrVar;
                    }
                    if ((i4 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        wceVar.y0();
                        unit = null;
                        if ((i2 & 1) != 0 || wceVar.R()) {
                            if (i15 != 0) {
                                o7lVar4 = l7l.b;
                            } else {
                                o7lVar4 = o7lVar2;
                            }
                            if (i5 != 0) {
                                function1 = null;
                            }
                            if (i7 != 0) {
                                i10 = 0;
                            } else {
                                i10 = i;
                            }
                            if ((i3 & 16) != 0) {
                                uiy uiyVar = uiy.Size100;
                                mx8 mx8Var = zfx.a;
                                Function0 function6 = function1;
                                i14 = 4;
                                function4 = function6;
                                i11 = i4 & (-57345);
                                o7lVar5 = o7lVar4;
                                i12 = i10;
                                eyrVar4 = new eyr(uiyVar, uiyVar, m8g.ExtraSmall, o29.d, false);
                            } else {
                                function4 = function1;
                                i11 = i4;
                                o7lVar5 = o7lVar4;
                                i12 = i10;
                            }
                            wceVar.x();
                            if (d > 0.0d) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i12 > 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z2 || z3) {
                                o7lVar6 = o7lVar5;
                                function5 = function4;
                                i13 = i12;
                                eyrVar5 = eyrVar4;
                                ja3 ja3Var = jy9.m;
                                zfx.b.getClass();
                                idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var, wceVar, 48);
                                int iHashCode = Long.hashCode(wceVar.T);
                                q2q q2qVarP = wceVar.p();
                                o7l o7lVarF = e78.F(wceVar, o7lVar6);
                                jk5.j0.getClass();
                                vuhVar = ik5.b;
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
                                if (z2) {
                                    wceVar.F0(1923353581);
                                    if ((i11 & 14) == i14) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    objO0 = wceVar.o0();
                                    if (z5 || objO0 == qk5.a) {
                                        objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                        wceVar.R0(objO0);
                                    }
                                    str = (String) objO0;
                                    ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                                    if (function5 == null) {
                                        wceVar.F0(1923768360);
                                        wceVar.w(false);
                                        z6 = false;
                                    } else {
                                        wceVar.F0(1923768361);
                                        z6 = false;
                                        egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                                        function5 = function5;
                                        wceVar = wceVar;
                                        wceVar.w(false);
                                        unit = Unit.a;
                                    }
                                    if (unit == null) {
                                        wceVar.F0(1924020205);
                                        z4 = z6;
                                        vlfVar = vlfVar;
                                        vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                                        wceVar.w(z4);
                                    } else {
                                        z4 = z6;
                                        vlfVar = vlfVar;
                                        wceVar.F0(1308982756);
                                        wceVar.w(z4);
                                    }
                                    wceVar.w(z4);
                                } else {
                                    o7lVar6 = o7lVar6;
                                    function5 = function5;
                                    z4 = false;
                                    wceVar.F0(1924186768);
                                    wceVar.w(false);
                                }
                                if (z3) {
                                    wceVar.F0(1924227285);
                                    vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                                    wceVar.w(z4);
                                } else {
                                    wceVar.F0(1924530000);
                                    wceVar.w(z4);
                                }
                                if (eyrVar5.f) {
                                    vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                                    wceVar.w(z4);
                                } else {
                                    wceVar.F0(1924776016);
                                    wceVar.w(z4);
                                }
                                wceVar.w(true);
                                function2 = function5;
                                i9 = i13;
                                eyrVar3 = eyrVar5;
                                o7lVar3 = o7lVar6;
                            } else {
                                f6sVarE = wceVar.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                final byte b2 = 0;
                                function3 = new Function2() { // from class: dyr
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (b2) {
                                            case 0:
                                                ((Integer) obj2).getClass();
                                                wgj.q(d, o7lVar5, function4, i12, eyrVar4, (rk5) obj, p45.i0(i2 | 1), i3);
                                                break;
                                            default:
                                                ((Integer) obj2).getClass();
                                                wgj.q(d, o7lVar5, function4, i12, eyrVar4, (rk5) obj, p45.i0(i2 | 1), i3);
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                            }
                            f6sVarE.d = function3;
                        }
                        wceVar.w0();
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                        function4 = function1;
                        i12 = i;
                        i11 = i4;
                        o7lVar5 = o7lVar2;
                        eyrVar4 = eyrVar2;
                        wceVar.x();
                        if (d > 0.0d) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i12 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2) {
                        }
                        o7lVar6 = o7lVar5;
                        function5 = function4;
                        i13 = i12;
                        eyrVar5 = eyrVar4;
                        ja3 ja3Var2 = jy9.m;
                        zfx.b.getClass();
                        idu iduVarA2 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var2, wceVar, 48);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, o7lVar6);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA2, ik5.g);
                        h7z.f(wceVar, q2qVarP2, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF2, ik5.d);
                        if (z2) {
                            wceVar.F0(1923353581);
                            if ((i11 & 14) == i14) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objO0 = wceVar.o0();
                            if (z5) {
                                objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                wceVar.R0(objO0);
                            } else {
                                objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                wceVar.R0(objO0);
                            }
                            str = (String) objO0;
                            ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                            if (function5 == null) {
                                wceVar.F0(1923768360);
                                wceVar.w(false);
                                z6 = false;
                            } else {
                                wceVar.F0(1923768361);
                                z6 = false;
                                egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                                function5 = function5;
                                wceVar = wceVar;
                                wceVar.w(false);
                                unit = Unit.a;
                            }
                            if (unit == null) {
                                wceVar.F0(1924020205);
                                z4 = z6;
                                vlfVar = vlfVar;
                                vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                                wceVar.w(z4);
                            } else {
                                z4 = z6;
                                vlfVar = vlfVar;
                                wceVar.F0(1308982756);
                                wceVar.w(z4);
                            }
                            wceVar.w(z4);
                        } else {
                            o7lVar6 = o7lVar6;
                            function5 = function5;
                            z4 = false;
                            wceVar.F0(1924186768);
                            wceVar.w(false);
                        }
                        if (z3) {
                            wceVar.F0(1924227285);
                            vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                            wceVar.w(z4);
                        } else {
                            wceVar.F0(1924530000);
                            wceVar.w(z4);
                        }
                        if (eyrVar5.f) {
                            vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                            wceVar.w(z4);
                        } else {
                            wceVar.F0(1924776016);
                            wceVar.w(z4);
                        }
                        wceVar.w(true);
                        function2 = function5;
                        i9 = i13;
                        eyrVar3 = eyrVar5;
                        o7lVar3 = o7lVar6;
                    } else {
                        wceVar.w0();
                        i9 = i;
                        o7lVar3 = o7lVar2;
                        function2 = function1;
                        eyrVar3 = eyrVar2;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        final byte b3 = 1;
                        function3 = new Function2() { // from class: dyr
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                switch (b3) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        f6sVarE.d = function3;
                    }
                }
                i4 |= 3072;
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        eyrVar2 = eyrVar;
                        if (wceVar.h(eyrVar2)) {
                        }
                        i4 |= i16;
                    } else {
                        eyrVar2 = eyrVar;
                    }
                    i4 |= i16;
                } else {
                    eyrVar2 = eyrVar;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    wceVar.y0();
                    unit = null;
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function1 = null;
                        }
                        if (i7 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i;
                        }
                        if ((i3 & 16) != 0) {
                            uiy uiyVar2 = uiy.Size100;
                            mx8 mx8Var2 = zfx.a;
                            Function0 function7 = function1;
                            i14 = 4;
                            function4 = function7;
                            i11 = i4 & (-57345);
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = new eyr(uiyVar2, uiyVar2, m8g.ExtraSmall, o29.d, false);
                        } else {
                            function4 = function1;
                            i11 = i4;
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = eyrVar2;
                        }
                    } else {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function1 = null;
                        }
                        if (i7 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i;
                        }
                        if ((i3 & 16) != 0) {
                            uiy uiyVar3 = uiy.Size100;
                            mx8 mx8Var3 = zfx.a;
                            Function0 function8 = function1;
                            i14 = 4;
                            function4 = function8;
                            i11 = i4 & (-57345);
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = new eyr(uiyVar3, uiyVar3, m8g.ExtraSmall, o29.d, false);
                        } else {
                            function4 = function1;
                            i11 = i4;
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = eyrVar2;
                        }
                    }
                    wceVar.x();
                    if (d > 0.0d) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i12 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                    }
                    o7lVar6 = o7lVar5;
                    function5 = function4;
                    i13 = i12;
                    eyrVar5 = eyrVar4;
                    ja3 ja3Var3 = jy9.m;
                    zfx.b.getClass();
                    idu iduVarA3 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var3, wceVar, 48);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVar6);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA3, ik5.g);
                    h7z.f(wceVar, q2qVarP3, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF3, ik5.d);
                    if (z2) {
                        wceVar.F0(1923353581);
                        if ((i11 & 14) == i14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO0 = wceVar.o0();
                        if (z5) {
                            objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                            wceVar.R0(objO0);
                        } else {
                            objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                            wceVar.R0(objO0);
                        }
                        str = (String) objO0;
                        ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                        if (function5 == null) {
                            wceVar.F0(1923768360);
                            wceVar.w(false);
                            z6 = false;
                        } else {
                            wceVar.F0(1923768361);
                            z6 = false;
                            egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                            function5 = function5;
                            wceVar = wceVar;
                            wceVar.w(false);
                            unit = Unit.a;
                        }
                        if (unit == null) {
                            wceVar.F0(1924020205);
                            z4 = z6;
                            vlfVar = vlfVar;
                            vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                            wceVar.w(z4);
                        } else {
                            z4 = z6;
                            vlfVar = vlfVar;
                            wceVar.F0(1308982756);
                            wceVar.w(z4);
                        }
                        wceVar.w(z4);
                    } else {
                        o7lVar6 = o7lVar6;
                        function5 = function5;
                        z4 = false;
                        wceVar.F0(1924186768);
                        wceVar.w(false);
                    }
                    if (z3) {
                        wceVar.F0(1924227285);
                        vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                        wceVar.w(z4);
                    } else {
                        wceVar.F0(1924530000);
                        wceVar.w(z4);
                    }
                    if (eyrVar5.f) {
                        vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                        wceVar.w(z4);
                    } else {
                        wceVar.F0(1924776016);
                        wceVar.w(z4);
                    }
                    wceVar.w(true);
                    function2 = function5;
                    i9 = i13;
                    eyrVar3 = eyrVar5;
                    o7lVar3 = o7lVar6;
                } else {
                    wceVar.w0();
                    i9 = i;
                    o7lVar3 = o7lVar2;
                    function2 = function1;
                    eyrVar3 = eyrVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b4 = 1;
                    function3 = new Function2() { // from class: dyr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    f6sVarE.d = function3;
                }
            }
            i4 |= 384;
            function1 = function0;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    if (wceVar.f(i)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        eyrVar2 = eyrVar;
                        if (wceVar.h(eyrVar2)) {
                        }
                        i4 |= i16;
                    } else {
                        eyrVar2 = eyrVar;
                    }
                    i4 |= i16;
                } else {
                    eyrVar2 = eyrVar;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    wceVar.y0();
                    unit = null;
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function1 = null;
                        }
                        if (i7 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i;
                        }
                        if ((i3 & 16) != 0) {
                            uiy uiyVar4 = uiy.Size100;
                            mx8 mx8Var4 = zfx.a;
                            Function0 function9 = function1;
                            i14 = 4;
                            function4 = function9;
                            i11 = i4 & (-57345);
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = new eyr(uiyVar4, uiyVar4, m8g.ExtraSmall, o29.d, false);
                        } else {
                            function4 = function1;
                            i11 = i4;
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = eyrVar2;
                        }
                    } else {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function1 = null;
                        }
                        if (i7 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i;
                        }
                        if ((i3 & 16) != 0) {
                            uiy uiyVar5 = uiy.Size100;
                            mx8 mx8Var5 = zfx.a;
                            Function0 function10 = function1;
                            i14 = 4;
                            function4 = function10;
                            i11 = i4 & (-57345);
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = new eyr(uiyVar5, uiyVar5, m8g.ExtraSmall, o29.d, false);
                        } else {
                            function4 = function1;
                            i11 = i4;
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = eyrVar2;
                        }
                    }
                    wceVar.x();
                    if (d > 0.0d) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i12 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                    }
                    o7lVar6 = o7lVar5;
                    function5 = function4;
                    i13 = i12;
                    eyrVar5 = eyrVar4;
                    ja3 ja3Var4 = jy9.m;
                    zfx.b.getClass();
                    idu iduVarA4 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var4, wceVar, 48);
                    int iHashCode4 = Long.hashCode(wceVar.T);
                    q2q q2qVarP4 = wceVar.p();
                    o7l o7lVarF4 = e78.F(wceVar, o7lVar6);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA4, ik5.g);
                    h7z.f(wceVar, q2qVarP4, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF4, ik5.d);
                    if (z2) {
                        wceVar.F0(1923353581);
                        if ((i11 & 14) == i14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO0 = wceVar.o0();
                        if (z5) {
                            objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                            wceVar.R0(objO0);
                        } else {
                            objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                            wceVar.R0(objO0);
                        }
                        str = (String) objO0;
                        ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                        if (function5 == null) {
                            wceVar.F0(1923768360);
                            wceVar.w(false);
                            z6 = false;
                        } else {
                            wceVar.F0(1923768361);
                            z6 = false;
                            egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                            function5 = function5;
                            wceVar = wceVar;
                            wceVar.w(false);
                            unit = Unit.a;
                        }
                        if (unit == null) {
                            wceVar.F0(1924020205);
                            z4 = z6;
                            vlfVar = vlfVar;
                            vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                            wceVar.w(z4);
                        } else {
                            z4 = z6;
                            vlfVar = vlfVar;
                            wceVar.F0(1308982756);
                            wceVar.w(z4);
                        }
                        wceVar.w(z4);
                    } else {
                        o7lVar6 = o7lVar6;
                        function5 = function5;
                        z4 = false;
                        wceVar.F0(1924186768);
                        wceVar.w(false);
                    }
                    if (z3) {
                        wceVar.F0(1924227285);
                        vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                        wceVar.w(z4);
                    } else {
                        wceVar.F0(1924530000);
                        wceVar.w(z4);
                    }
                    if (eyrVar5.f) {
                        vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                        wceVar.w(z4);
                    } else {
                        wceVar.F0(1924776016);
                        wceVar.w(z4);
                    }
                    wceVar.w(true);
                    function2 = function5;
                    i9 = i13;
                    eyrVar3 = eyrVar5;
                    o7lVar3 = o7lVar6;
                } else {
                    wceVar.w0();
                    i9 = i;
                    o7lVar3 = o7lVar2;
                    function2 = function1;
                    eyrVar3 = eyrVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b5 = 1;
                    function3 = new Function2() { // from class: dyr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (b5) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    f6sVarE.d = function3;
                }
            }
            i4 |= 3072;
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    eyrVar2 = eyrVar;
                    if (wceVar.h(eyrVar2)) {
                    }
                    i4 |= i16;
                } else {
                    eyrVar2 = eyrVar;
                }
                i4 |= i16;
            } else {
                eyrVar2 = eyrVar;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                unit = null;
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function1 = null;
                    }
                    if (i7 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i;
                    }
                    if ((i3 & 16) != 0) {
                        uiy uiyVar6 = uiy.Size100;
                        mx8 mx8Var6 = zfx.a;
                        Function0 function11 = function1;
                        i14 = 4;
                        function4 = function11;
                        i11 = i4 & (-57345);
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = new eyr(uiyVar6, uiyVar6, m8g.ExtraSmall, o29.d, false);
                    } else {
                        function4 = function1;
                        i11 = i4;
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = eyrVar2;
                    }
                } else {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function1 = null;
                    }
                    if (i7 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i;
                    }
                    if ((i3 & 16) != 0) {
                        uiy uiyVar7 = uiy.Size100;
                        mx8 mx8Var7 = zfx.a;
                        Function0 function12 = function1;
                        i14 = 4;
                        function4 = function12;
                        i11 = i4 & (-57345);
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = new eyr(uiyVar7, uiyVar7, m8g.ExtraSmall, o29.d, false);
                    } else {
                        function4 = function1;
                        i11 = i4;
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = eyrVar2;
                    }
                }
                wceVar.x();
                if (d > 0.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i12 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                o7lVar6 = o7lVar5;
                function5 = function4;
                i13 = i12;
                eyrVar5 = eyrVar4;
                ja3 ja3Var5 = jy9.m;
                zfx.b.getClass();
                idu iduVarA5 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF5 = e78.F(wceVar, o7lVar6);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA5, ik5.g);
                h7z.f(wceVar, q2qVarP5, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode5), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF5, ik5.d);
                if (z2) {
                    wceVar.F0(1923353581);
                    if ((i11 & 14) == i14) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z5) {
                        objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        wceVar.R0(objO0);
                    } else {
                        objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        wceVar.R0(objO0);
                    }
                    str = (String) objO0;
                    ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                    if (function5 == null) {
                        wceVar.F0(1923768360);
                        wceVar.w(false);
                        z6 = false;
                    } else {
                        wceVar.F0(1923768361);
                        z6 = false;
                        egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                        function5 = function5;
                        wceVar = wceVar;
                        wceVar.w(false);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        wceVar.F0(1924020205);
                        z4 = z6;
                        vlfVar = vlfVar;
                        vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                        wceVar.w(z4);
                    } else {
                        z4 = z6;
                        vlfVar = vlfVar;
                        wceVar.F0(1308982756);
                        wceVar.w(z4);
                    }
                    wceVar.w(z4);
                } else {
                    o7lVar6 = o7lVar6;
                    function5 = function5;
                    z4 = false;
                    wceVar.F0(1924186768);
                    wceVar.w(false);
                }
                if (z3) {
                    wceVar.F0(1924227285);
                    vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                    wceVar.w(z4);
                } else {
                    wceVar.F0(1924530000);
                    wceVar.w(z4);
                }
                if (eyrVar5.f) {
                    vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                    wceVar.w(z4);
                } else {
                    wceVar.F0(1924776016);
                    wceVar.w(z4);
                }
                wceVar.w(true);
                function2 = function5;
                i9 = i13;
                eyrVar3 = eyrVar5;
                o7lVar3 = o7lVar6;
            } else {
                wceVar.w0();
                i9 = i;
                o7lVar3 = o7lVar2;
                function2 = function1;
                eyrVar3 = eyrVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b6 = 1;
                function3 = new Function2() { // from class: dyr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (b6) {
                            case 0:
                                ((Integer) obj2).getClass();
                                wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function3;
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                function1 = function0;
                if (wceVar.j(function1)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    if (wceVar.f(i)) {
                        i8 = 2048;
                    } else {
                        i8 = 1024;
                    }
                    i4 |= i8;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        eyrVar2 = eyrVar;
                        if (wceVar.h(eyrVar2)) {
                        }
                        i4 |= i16;
                    } else {
                        eyrVar2 = eyrVar;
                    }
                    i4 |= i16;
                } else {
                    eyrVar2 = eyrVar;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    wceVar.y0();
                    unit = null;
                    if ((i2 & 1) != 0) {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function1 = null;
                        }
                        if (i7 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i;
                        }
                        if ((i3 & 16) != 0) {
                            uiy uiyVar8 = uiy.Size100;
                            mx8 mx8Var8 = zfx.a;
                            Function0 function13 = function1;
                            i14 = 4;
                            function4 = function13;
                            i11 = i4 & (-57345);
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = new eyr(uiyVar8, uiyVar8, m8g.ExtraSmall, o29.d, false);
                        } else {
                            function4 = function1;
                            i11 = i4;
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = eyrVar2;
                        }
                    } else {
                        if (i15 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            function1 = null;
                        }
                        if (i7 != 0) {
                            i10 = 0;
                        } else {
                            i10 = i;
                        }
                        if ((i3 & 16) != 0) {
                            uiy uiyVar9 = uiy.Size100;
                            mx8 mx8Var9 = zfx.a;
                            Function0 function14 = function1;
                            i14 = 4;
                            function4 = function14;
                            i11 = i4 & (-57345);
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = new eyr(uiyVar9, uiyVar9, m8g.ExtraSmall, o29.d, false);
                        } else {
                            function4 = function1;
                            i11 = i4;
                            o7lVar5 = o7lVar4;
                            i12 = i10;
                            eyrVar4 = eyrVar2;
                        }
                    }
                    wceVar.x();
                    if (d > 0.0d) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i12 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                    }
                    o7lVar6 = o7lVar5;
                    function5 = function4;
                    i13 = i12;
                    eyrVar5 = eyrVar4;
                    ja3 ja3Var6 = jy9.m;
                    zfx.b.getClass();
                    idu iduVarA6 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var6, wceVar, 48);
                    int iHashCode6 = Long.hashCode(wceVar.T);
                    q2q q2qVarP6 = wceVar.p();
                    o7l o7lVarF6 = e78.F(wceVar, o7lVar6);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA6, ik5.g);
                    h7z.f(wceVar, q2qVarP6, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode6), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF6, ik5.d);
                    if (z2) {
                        wceVar.F0(1923353581);
                        if ((i11 & 14) == i14) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO0 = wceVar.o0();
                        if (z5) {
                            objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                            wceVar.R0(objO0);
                        } else {
                            objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                            wceVar.R0(objO0);
                        }
                        str = (String) objO0;
                        ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                        if (function5 == null) {
                            wceVar.F0(1923768360);
                            wceVar.w(false);
                            z6 = false;
                        } else {
                            wceVar.F0(1923768361);
                            z6 = false;
                            egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                            function5 = function5;
                            wceVar = wceVar;
                            wceVar.w(false);
                            unit = Unit.a;
                        }
                        if (unit == null) {
                            wceVar.F0(1924020205);
                            z4 = z6;
                            vlfVar = vlfVar;
                            vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                            wceVar.w(z4);
                        } else {
                            z4 = z6;
                            vlfVar = vlfVar;
                            wceVar.F0(1308982756);
                            wceVar.w(z4);
                        }
                        wceVar.w(z4);
                    } else {
                        o7lVar6 = o7lVar6;
                        function5 = function5;
                        z4 = false;
                        wceVar.F0(1924186768);
                        wceVar.w(false);
                    }
                    if (z3) {
                        wceVar.F0(1924227285);
                        vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                        wceVar.w(z4);
                    } else {
                        wceVar.F0(1924530000);
                        wceVar.w(z4);
                    }
                    if (eyrVar5.f) {
                        vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                        wceVar.w(z4);
                    } else {
                        wceVar.F0(1924776016);
                        wceVar.w(z4);
                    }
                    wceVar.w(true);
                    function2 = function5;
                    i9 = i13;
                    eyrVar3 = eyrVar5;
                    o7lVar3 = o7lVar6;
                } else {
                    wceVar.w0();
                    i9 = i;
                    o7lVar3 = o7lVar2;
                    function2 = function1;
                    eyrVar3 = eyrVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    final byte b7 = 1;
                    function3 = new Function2() { // from class: dyr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (b7) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    f6sVarE.d = function3;
                }
            }
            i4 |= 3072;
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    eyrVar2 = eyrVar;
                    if (wceVar.h(eyrVar2)) {
                    }
                    i4 |= i16;
                } else {
                    eyrVar2 = eyrVar;
                }
                i4 |= i16;
            } else {
                eyrVar2 = eyrVar;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                unit = null;
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function1 = null;
                    }
                    if (i7 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i;
                    }
                    if ((i3 & 16) != 0) {
                        uiy uiyVar10 = uiy.Size100;
                        mx8 mx8Var10 = zfx.a;
                        Function0 function15 = function1;
                        i14 = 4;
                        function4 = function15;
                        i11 = i4 & (-57345);
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = new eyr(uiyVar10, uiyVar10, m8g.ExtraSmall, o29.d, false);
                    } else {
                        function4 = function1;
                        i11 = i4;
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = eyrVar2;
                    }
                } else {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function1 = null;
                    }
                    if (i7 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i;
                    }
                    if ((i3 & 16) != 0) {
                        uiy uiyVar11 = uiy.Size100;
                        mx8 mx8Var11 = zfx.a;
                        Function0 function16 = function1;
                        i14 = 4;
                        function4 = function16;
                        i11 = i4 & (-57345);
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = new eyr(uiyVar11, uiyVar11, m8g.ExtraSmall, o29.d, false);
                    } else {
                        function4 = function1;
                        i11 = i4;
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = eyrVar2;
                    }
                }
                wceVar.x();
                if (d > 0.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i12 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                o7lVar6 = o7lVar5;
                function5 = function4;
                i13 = i12;
                eyrVar5 = eyrVar4;
                ja3 ja3Var7 = jy9.m;
                zfx.b.getClass();
                idu iduVarA7 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var7, wceVar, 48);
                int iHashCode7 = Long.hashCode(wceVar.T);
                q2q q2qVarP7 = wceVar.p();
                o7l o7lVarF7 = e78.F(wceVar, o7lVar6);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA7, ik5.g);
                h7z.f(wceVar, q2qVarP7, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode7), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF7, ik5.d);
                if (z2) {
                    wceVar.F0(1923353581);
                    if ((i11 & 14) == i14) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z5) {
                        objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        wceVar.R0(objO0);
                    } else {
                        objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        wceVar.R0(objO0);
                    }
                    str = (String) objO0;
                    ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                    if (function5 == null) {
                        wceVar.F0(1923768360);
                        wceVar.w(false);
                        z6 = false;
                    } else {
                        wceVar.F0(1923768361);
                        z6 = false;
                        egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                        function5 = function5;
                        wceVar = wceVar;
                        wceVar.w(false);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        wceVar.F0(1924020205);
                        z4 = z6;
                        vlfVar = vlfVar;
                        vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                        wceVar.w(z4);
                    } else {
                        z4 = z6;
                        vlfVar = vlfVar;
                        wceVar.F0(1308982756);
                        wceVar.w(z4);
                    }
                    wceVar.w(z4);
                } else {
                    o7lVar6 = o7lVar6;
                    function5 = function5;
                    z4 = false;
                    wceVar.F0(1924186768);
                    wceVar.w(false);
                }
                if (z3) {
                    wceVar.F0(1924227285);
                    vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                    wceVar.w(z4);
                } else {
                    wceVar.F0(1924530000);
                    wceVar.w(z4);
                }
                if (eyrVar5.f) {
                    vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                    wceVar.w(z4);
                } else {
                    wceVar.F0(1924776016);
                    wceVar.w(z4);
                }
                wceVar.w(true);
                function2 = function5;
                i9 = i13;
                eyrVar3 = eyrVar5;
                o7lVar3 = o7lVar6;
            } else {
                wceVar.w0();
                i9 = i;
                o7lVar3 = o7lVar2;
                function2 = function1;
                eyrVar3 = eyrVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b8 = 1;
                function3 = new Function2() { // from class: dyr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (b8) {
                            case 0:
                                ((Integer) obj2).getClass();
                                wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function3;
            }
        }
        i4 |= 384;
        function1 = function0;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                if (wceVar.f(i)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    eyrVar2 = eyrVar;
                    if (wceVar.h(eyrVar2)) {
                    }
                    i4 |= i16;
                } else {
                    eyrVar2 = eyrVar;
                }
                i4 |= i16;
            } else {
                eyrVar2 = eyrVar;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                unit = null;
                if ((i2 & 1) != 0) {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function1 = null;
                    }
                    if (i7 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i;
                    }
                    if ((i3 & 16) != 0) {
                        uiy uiyVar12 = uiy.Size100;
                        mx8 mx8Var12 = zfx.a;
                        Function0 function17 = function1;
                        i14 = 4;
                        function4 = function17;
                        i11 = i4 & (-57345);
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = new eyr(uiyVar12, uiyVar12, m8g.ExtraSmall, o29.d, false);
                    } else {
                        function4 = function1;
                        i11 = i4;
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = eyrVar2;
                    }
                } else {
                    if (i15 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        function1 = null;
                    }
                    if (i7 != 0) {
                        i10 = 0;
                    } else {
                        i10 = i;
                    }
                    if ((i3 & 16) != 0) {
                        uiy uiyVar13 = uiy.Size100;
                        mx8 mx8Var13 = zfx.a;
                        Function0 function18 = function1;
                        i14 = 4;
                        function4 = function18;
                        i11 = i4 & (-57345);
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = new eyr(uiyVar13, uiyVar13, m8g.ExtraSmall, o29.d, false);
                    } else {
                        function4 = function1;
                        i11 = i4;
                        o7lVar5 = o7lVar4;
                        i12 = i10;
                        eyrVar4 = eyrVar2;
                    }
                }
                wceVar.x();
                if (d > 0.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i12 > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                o7lVar6 = o7lVar5;
                function5 = function4;
                i13 = i12;
                eyrVar5 = eyrVar4;
                ja3 ja3Var8 = jy9.m;
                zfx.b.getClass();
                idu iduVarA8 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var8, wceVar, 48);
                int iHashCode8 = Long.hashCode(wceVar.T);
                q2q q2qVarP8 = wceVar.p();
                o7l o7lVarF8 = e78.F(wceVar, o7lVar6);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA8, ik5.g);
                h7z.f(wceVar, q2qVarP8, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode8), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF8, ik5.d);
                if (z2) {
                    wceVar.F0(1923353581);
                    if ((i11 & 14) == i14) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z5) {
                        objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        wceVar.R0(objO0);
                    } else {
                        objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        wceVar.R0(objO0);
                    }
                    str = (String) objO0;
                    ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                    if (function5 == null) {
                        wceVar.F0(1923768360);
                        wceVar.w(false);
                        z6 = false;
                    } else {
                        wceVar.F0(1923768361);
                        z6 = false;
                        egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                        function5 = function5;
                        wceVar = wceVar;
                        wceVar.w(false);
                        unit = Unit.a;
                    }
                    if (unit == null) {
                        wceVar.F0(1924020205);
                        z4 = z6;
                        vlfVar = vlfVar;
                        vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                        wceVar.w(z4);
                    } else {
                        z4 = z6;
                        vlfVar = vlfVar;
                        wceVar.F0(1308982756);
                        wceVar.w(z4);
                    }
                    wceVar.w(z4);
                } else {
                    o7lVar6 = o7lVar6;
                    function5 = function5;
                    z4 = false;
                    wceVar.F0(1924186768);
                    wceVar.w(false);
                }
                if (z3) {
                    wceVar.F0(1924227285);
                    vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                    wceVar.w(z4);
                } else {
                    wceVar.F0(1924530000);
                    wceVar.w(z4);
                }
                if (eyrVar5.f) {
                    vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                    wceVar.w(z4);
                } else {
                    wceVar.F0(1924776016);
                    wceVar.w(z4);
                }
                wceVar.w(true);
                function2 = function5;
                i9 = i13;
                eyrVar3 = eyrVar5;
                o7lVar3 = o7lVar6;
            } else {
                wceVar.w0();
                i9 = i;
                o7lVar3 = o7lVar2;
                function2 = function1;
                eyrVar3 = eyrVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b9 = 1;
                function3 = new Function2() { // from class: dyr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (b9) {
                            case 0:
                                ((Integer) obj2).getClass();
                                wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function3;
            }
        }
        i4 |= 3072;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                eyrVar2 = eyrVar;
                if (wceVar.h(eyrVar2)) {
                }
                i4 |= i16;
            } else {
                eyrVar2 = eyrVar;
            }
            i4 |= i16;
        } else {
            eyrVar2 = eyrVar;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            wceVar.y0();
            unit = null;
            if ((i2 & 1) != 0) {
                if (i15 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    function1 = null;
                }
                if (i7 != 0) {
                    i10 = 0;
                } else {
                    i10 = i;
                }
                if ((i3 & 16) != 0) {
                    uiy uiyVar14 = uiy.Size100;
                    mx8 mx8Var14 = zfx.a;
                    Function0 function19 = function1;
                    i14 = 4;
                    function4 = function19;
                    i11 = i4 & (-57345);
                    o7lVar5 = o7lVar4;
                    i12 = i10;
                    eyrVar4 = new eyr(uiyVar14, uiyVar14, m8g.ExtraSmall, o29.d, false);
                } else {
                    function4 = function1;
                    i11 = i4;
                    o7lVar5 = o7lVar4;
                    i12 = i10;
                    eyrVar4 = eyrVar2;
                }
            } else {
                if (i15 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    function1 = null;
                }
                if (i7 != 0) {
                    i10 = 0;
                } else {
                    i10 = i;
                }
                if ((i3 & 16) != 0) {
                    uiy uiyVar15 = uiy.Size100;
                    mx8 mx8Var15 = zfx.a;
                    Function0 function110 = function1;
                    i14 = 4;
                    function4 = function110;
                    i11 = i4 & (-57345);
                    o7lVar5 = o7lVar4;
                    i12 = i10;
                    eyrVar4 = new eyr(uiyVar15, uiyVar15, m8g.ExtraSmall, o29.d, false);
                } else {
                    function4 = function1;
                    i11 = i4;
                    o7lVar5 = o7lVar4;
                    i12 = i10;
                    eyrVar4 = eyrVar2;
                }
            }
            wceVar.x();
            if (d > 0.0d) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i12 > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
            }
            o7lVar6 = o7lVar5;
            function5 = function4;
            i13 = i12;
            eyrVar5 = eyrVar4;
            ja3 ja3Var9 = jy9.m;
            zfx.b.getClass();
            idu iduVarA9 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var9, wceVar, 48);
            int iHashCode9 = Long.hashCode(wceVar.T);
            q2q q2qVarP9 = wceVar.p();
            o7l o7lVarF9 = e78.F(wceVar, o7lVar6);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA9, ik5.g);
            h7z.f(wceVar, q2qVarP9, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode9), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF9, ik5.d);
            if (z2) {
                wceVar.F0(1923353581);
                if ((i11 & 14) == i14) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO0 = wceVar.o0();
                if (z5) {
                    objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    wceVar.R0(objO0);
                } else {
                    objO0 = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    wceVar.R0(objO0);
                }
                str = (String) objO0;
                ofj.p.h(ex8.w, uq50.d0(wceVar, R.string.star_icon_for_rating), null, eyrVar5.d, eyrVar5.e, wceVar, 6, 4);
                if (function5 == null) {
                    wceVar.F0(1923768360);
                    wceVar.w(false);
                    z6 = false;
                } else {
                    wceVar.F0(1923768361);
                    z6 = false;
                    egc.p.k(dpy.f(str), siy.Size100, null, null, null, null, null, null, false, function5, 0, 0, wceVar, 48, 0, 3580);
                    function5 = function5;
                    wceVar = wceVar;
                    wceVar.w(false);
                    unit = Unit.a;
                }
                if (unit == null) {
                    wceVar.F0(1924020205);
                    z4 = z6;
                    vlfVar = vlfVar;
                    vlfVar.I(dpy.f(str), null, null, r13.c, r13.a, 0, 0, null, null, null, wceVar, 0, 0, 998);
                    wceVar.w(z4);
                } else {
                    z4 = z6;
                    vlfVar = vlfVar;
                    wceVar.F0(1308982756);
                    wceVar.w(z4);
                }
                wceVar.w(z4);
            } else {
                o7lVar6 = o7lVar6;
                function5 = function5;
                z4 = false;
                wceVar.F0(1924186768);
                wceVar.w(false);
            }
            if (z3) {
                wceVar.F0(1924227285);
                vlfVar.I(dpy.f(uq50.c0(R.string.fragment_trail_detail_rating_count, new Object[]{Integer.valueOf(i13)}, wceVar)), null, null, eyrVar5.c, eyrVar5.b, 0, 0, null, null, null, wceVar, 0, 0, 998);
                wceVar.w(z4);
            } else {
                wceVar.F0(1924530000);
                wceVar.w(z4);
            }
            if (eyrVar5.f) {
                vlfVar.I(yjx.h(1924585738, R.string.list_item_separator_dot, wceVar), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                wceVar.w(z4);
            } else {
                wceVar.F0(1924776016);
                wceVar.w(z4);
            }
            wceVar.w(true);
            function2 = function5;
            i9 = i13;
            eyrVar3 = eyrVar5;
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            i9 = i;
            o7lVar3 = o7lVar2;
            function2 = function1;
            eyrVar3 = eyrVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b10 = 1;
            function3 = new Function2() { // from class: dyr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b10) {
                        case 0:
                            ((Integer) obj2).getClass();
                            wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            wgj.q(d, o7lVar3, function2, i9, eyrVar3, (rk5) obj, p45.i0(i2 | 1), i3);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function3;
        }
    }

    public static final void r(zkt zktVar, Function0 function0, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1656746061);
        byte b2 = 16;
        int i2 = i | (wceVar.h(zktVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = zktVar.b;
            mx8 mx8Var = zfx.a;
            k71.a(z, function0, yg8.n(l7l.b, py8.d.d(wceVar), bb20.k), 0L, null, null, szr.K(-490097984, wceVar, new ggm(zktVar, function1, function0, b2)), wceVar, (i2 & SyslogConstants.LOG_ALERT) | 1572864, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) zktVar, (Object) function0, (b4e) function1, i, (byte) 23);
        }
    }

    public static final void s(o5u o5uVar, lf7 lf7Var, o7l o7lVar, Function1 function1, rk5 rk5Var, int i) {
        o7l o7lVar2;
        o5uVar.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-696868449);
        int i2 = i | (wceVar.h(o5uVar) ? 4 : 2) | (wceVar.h(lf7Var) ? 32 : 16) | 384 | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            w2l.k.N0(szr.K(405562683, wceVar, new ggm(o5uVar, lf7Var, szr.L(wceVar))), null, function1, 0L, wceVar, ((i2 >> 3) & 896) | 24582);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) o5uVar, (Object) lf7Var, (Object) o7lVar2, (Object) function1, i, (byte) 12);
        }
    }

    public static final void t(int i, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        gh5 gh5Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1949207773);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            lfv lfvVar = (lfv) uhlVar.getValue();
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new hip(uhlVar, (byte) 28);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            l7l l7lVar = l7l.b;
            gh5Var2 = gh5Var;
            u(l7lVar, lfvVar, function1, gh5Var2, wceVar, 3462);
            o7lVar = l7lVar;
        } else {
            gh5Var2 = gh5Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new az0(o7lVar, gh5Var2, i, (byte) 5);
        }
    }

    public static final void u(o7l o7lVar, lfv lfvVar, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-917932944);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b3 = 16;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(lfvVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(gh5Var) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new mcu(b3);
                wceVar.R0(objO0);
            }
            ugv ugvVar = (ugv) al6.L0(objArr, ugv.l, (Function0) objO0, wceVar, 384);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new rgv(ugvVar);
                wceVar.R0(objO1);
            }
            rgv rgvVar = (rgv) objO1;
            tq4 tq4Var = (tq4) wceVar.n(lm5.f);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = isg.y(h.b, wceVar);
                wceVar.R0(objO2);
            }
            to6 to6Var = (to6) objO2;
            rgvVar.e = (kif) wceVar.n(lm5.l);
            boolean zH = wceVar.h(to6Var) | wceVar.h(tq4Var);
            Object objO3 = wceVar.o0();
            byte b4 = 12;
            if (zH || objO3 == pk5Var) {
                objO3 = new suu(to6Var, tq4Var, b4);
                wceVar.R0(objO3);
            }
            rgvVar.f = (Function1) objO3;
            rgvVar.d = new suu(rgvVar, function1, HttpConstants.CR);
            rgvVar.n(lfvVar);
            wceVar.F0(-82280708);
            rgvVar.w = qfq.b(jfv.StaticText, null, wceVar, 54);
            rgvVar.v = to6Var;
            wceVar.w(false);
            rgvVar.j();
            ofv ofvVar = new ofv(rgvVar, b2);
            Unit unit = Unit.a;
            byte b5 = 5;
            y03 y03Var = new y03(rgvVar, ofvVar, b5);
            o7l o7lVarP = l7l.b;
            o7l o7lVarG = e78.G(owx.a(o41.x(uq50.T(p45.H(eo1.F(owx.a(o7lVarP, unit, y03Var), new qfv(rgvVar, (byte) 4)), rgvVar.h), new qfv(rgvVar, b5)), null, 3), 8675309, new szh(new qfv(rgvVar, (byte) 6), (byte) 1)), new c1(rgvVar, (byte) 29));
            if (rgvVar.g() != null && rgvVar.i()) {
                lfv lfvVarH = rgvVar.h();
                if (!(lfvVarH == null ? true : Intrinsics.f(lfvVarH.a, lfvVarH.b))) {
                    liv livVar = aoj.a;
                    o7lVarP = e78.p(o7lVarP, new x4u(rgvVar, (byte) 7));
                }
            }
            a930.j(48, szr.K(-1799563674, wceVar, new pfv(rgvVar, ugvVar, gh5Var)), wceVar, o7lVar.d(k4q.v(o7lVarG.d(o7lVarP), new sau(rgvVar, b4))));
            boolean zJ = wceVar.j(rgvVar);
            Object objO4 = wceVar.o0();
            if (zJ || objO4 == pk5Var) {
                objO4 = new qfv(rgvVar, (byte) 0);
                wceVar.R0(objO4);
            }
            isg.f(rgvVar, (Function1) objO4, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s(o7lVar, lfvVar, function1, gh5Var, i);
        }
    }

    public static final void v(int i, int i2, rk5 rk5Var, o7l o7lVar, boolean z) {
        int i3;
        o7l o7lVar2;
        zz4 zz4Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(335711468);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            b2p b2pVarO0 = cn3.o0(i, wceVar, i3 & 14);
            float f = !z ? 0.5f : 1.0f;
            if (z) {
                zz4Var = null;
            } else {
                float[] fArrH = e250.H();
                e250.P(fArrH);
                zz4Var = new zz4(fArrH);
            }
            zz4 zz4Var2 = zz4Var;
            o7lVar2 = o7lVar;
            oo3.h(b2pVarO0, null, o7lVar2, null, null, f, zz4Var2, wceVar, 56 | (i3 & 896), 24);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ouj(i, i2, o7lVar2, z);
        }
    }

    public static final void w(k0x k0xVar, Function1 function1, rk5 rk5Var, int i) {
        k0xVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1451206475);
        int i2 = (wceVar.j(k0xVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Integer numR = p9q.R(k0xVar.c, (Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            if (numR == null) {
                wceVar.F0(-248493390);
                wceVar.w(false);
            } else {
                wceVar.F0(-248493389);
                int iIntValue = numR.intValue();
                boolean z = k0xVar.e;
                boolean zJ = wceVar.j(k0xVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new ycv((Object) function1, (Object) k0xVar, (byte) 14);
                    wceVar.R0(objO0);
                }
                v(iIntValue, 0, wceVar, androidx.compose.foundation.b.b(l7l.b, null, null, false, null, null, (Function0) objO0, 28), z);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(k0xVar, function1, i, (byte) 7);
        }
    }

    public static final void x(i8y i8yVar, Function1 function1, List list, boolean z, rk5 rk5Var, int i) {
        i8yVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-806427410);
        int i2 = i | (wceVar.h(i8yVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(list) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            List<h8y> list2 = i8yVar.b;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (h8y h8yVar : list2) {
                String str = h8yVar.a;
                boolean z2 = h8yVar.b;
                String str2 = h8yVar.d;
                str2.getClass();
                arrayList.add(new uw2(str, z2, new sw2(str2)));
            }
            ArrayList arrayListS0 = CollectionsKt.s0(arrayList, list);
            boolean z3 = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new kk4((byte) 6, function1, z);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            e3o.c.h(arrayListS0, function0, function0, null, qw2.Medium, i8yVar.c, wceVar, 1597440);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv((Object) i8yVar, (Object) function1, (Object) list, z, i, (byte) 3);
        }
    }

    public static final void y(s6w s6wVar, tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-57283708);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? wceVar.h(s6wVar) : wceVar.j(s6wVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(tfgVar) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                Iterator it = tfgVar.b.iterator();
                int size = 0;
                while (it.hasNext()) {
                    size += ((gy) it.next()).c.size();
                }
                objO0 = Boolean.valueOf(size == 1);
                wceVar.R0(objO0);
            }
            boolean zBooleanValue = ((Boolean) objO0).booleanValue();
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            boolean zI = (i4 == 32) | wceVar.i(zBooleanValue) | wceVar.j(context);
            Object objO1 = wceVar.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = new e5p(tfgVar, zBooleanValue, context, b2);
                wceVar.R0(objO1);
            }
            byte b3 = 16;
            p45.d(o7lVarD, e1iVarA, null, null, null, null, false, null, (Function1) objO1, wceVar, 0, 508);
            boolean z2 = (i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar.j(s6wVar));
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new fc4(s6wVar, b3);
                wceVar.R0(objO2);
            }
            yg8.b(0, 1, wceVar, (Function0) objO2, false);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 27, i, o7lVar2, (Object) s6wVar, (Object) tfgVar);
        }
    }

    public static final void z(vy vyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1290557337);
        byte b2 = 2;
        int i2 = i | (wceVar2.h(vyVar) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = sjk.e(new Pair(f7w.Expanded, new o6w(0.9f)), new Pair(f7w.MidExpanded, new o6w(0.7f)), new Pair(f7w.Hidden, m6w.b));
                wceVar2.R0(objO0);
            }
            Map map = (Map) objO0;
            tfg tfgVar = vyVar.b;
            egc egcVar = egc.w;
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            egcVar.j(o41.O(l7lVar), szr.K(35945547, wceVar2, new gf8(tfgVar, b2)), map, false, f7w.MidExpanded, null, null, null, null, null, function0, null, null, wceVar, 24624, (i3 >> 3) & 14, 7144);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((Object) vyVar, (b4e) function0, o7lVar2, i, (byte) 8);
        }
    }

    public f2l C(t2l t2lVar) {
        ByteBuffer byteBuffer = t2lVar.f;
        byteBuffer.getClass();
        ln1.w(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return D(t2lVar, byteBuffer);
    }

    public abstract f2l D(t2l t2lVar, ByteBuffer byteBuffer);

    public abstract String E(byte[] bArr, int i, int i2);

    public abstract int G(String str, byte[] bArr, int i, int i2);

    public boolean N(byte[] bArr, int i, int i2) {
        return O(bArr, i, i2) == 0;
    }

    public abstract int O(byte[] bArr, int i, int i2);
}
