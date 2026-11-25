package defpackage;

import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.util.network.NetworkDisconnectedException;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.c;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class fb20 implements px5, k39, xra, nfy, o130, a9n, tl6, xi3, g, l42, ga60, xc3, vr3 {
    public static final fb20 c = new fb20(0);
    public static final fb20 d = new fb20(2);
    public static final fb20 e = new fb20(3);
    public static final fb20 f = new fb20(4);
    public static final fb20 g = new fb20(5);
    public static final fb20 h = new fb20(6);
    public static final String[] i = new String[0];
    public static final fb20 j = new fb20(8);
    public static final fb20 k = new fb20(10);
    public static final fb20 l = new fb20(11);
    public static final fb20 m = new fb20(12);
    public static final fb20 n = new fb20(HttpConstants.CR);
    public static final fb20 o = new fb20(14);
    public static final fb20 p = new fb20(15);
    public static final dmw q = new dmw();
    public static final fb20 r = new fb20(17);
    public static final gww s = new gww((byte) 14);
    public static final gww t = new gww((byte) 15);
    public static final fb20 u = new fb20(19);
    public static final fb20 v = new fb20(20);
    public static final fb20 w = new fb20(21);
    public final /* synthetic */ byte b;

    public fb20() {
        this.b = (byte) 28;
        myh.b(new te4((byte) 17));
    }

    public static ktg B(nb4 nb4Var) {
        return new ktg(nb4Var);
    }

    public static qnf C(fjp fjpVar, sr1 sr1Var) {
        fjpVar.getClass();
        if (!(fjpVar instanceof ejp)) {
            if (fjpVar instanceof djp) {
                return nnf.a;
            }
            k530.a();
            return null;
        }
        List list = ((ejp) fjpVar).a.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            rdp rdpVar = (rdp) obj;
            arrayList.add(new lnf(i2, sr1Var.d(rdpVar.a), rdpVar.c));
            i2 = i3;
        }
        return arrayList.isEmpty() ? mnf.a : new pnf(arrayList);
    }

    public static jhp D(Object obj) {
        Throwable thB = gct.b(obj);
        if (thB == null) {
            return new ihp((xfp) obj);
        }
        return thB instanceof NetworkDisconnectedException ? ghp.a : fhp.a;
    }

    public static fjp E(Object obj) {
        Throwable thB = gct.b(obj);
        if (thB == null) {
            return new ejp((qip) obj);
        }
        return thB instanceof NetworkDisconnectedException ? cjp.a : bjp.a;
    }

    public static u6z F(fjp fjpVar, sr1 sr1Var) {
        fjpVar.getClass();
        if (!(fjpVar instanceof ejp)) {
            if (fjpVar instanceof djp) {
                return r6z.a;
            }
            k530.a();
            return null;
        }
        List list = ((ejp) fjpVar).a.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            rdp rdpVar = (rdp) obj;
            qdp qdpVar = rdpVar.b;
            arrayList.add(new n6z(i2, qdpVar.a, qdpVar.b, sr1Var.d(rdpVar.a), rdpVar.c));
            i2 = i3;
        }
        return new t6z(arrayList);
    }

    public static e12 G(String str) {
        str.getClass();
        if (str.equals("Requested")) {
            return c12.a;
        }
        if (str.equals("Started")) {
            return d12.a;
        }
        if (str.equals("Complete")) {
            return z02.a;
        }
        if (str.equals("Error")) {
            return a12.a;
        }
        if (c.t(str, "InProgress", false)) {
            return new b12(Integer.parseInt((String) StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null).get(1)));
        }
        lr6.h("Invalid download status: ".concat(str));
        return null;
    }

    public static final File y() {
        if (qp6.a.contains(fb20.class)) {
            return null;
        }
        try {
            File file = new File(y8c.a().getFilesDir(), "facebook_ml/");
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            qp6.a(fb20.class, th);
            return null;
        }
    }

    public String A(String str) {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            str.getClass();
            int length = str.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.g(str.charAt(!z ? i2 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            Object[] array = new Regex("\\s+").h(0, str.subSequence(i2, length + 1).toString()).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String strJoin = TextUtils.join(ServerSentEventKt.SPACE, (String[]) array);
            strJoin.getClass();
            return strJoin;
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    public int[] H(String str) {
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            str.getClass();
            int[] iArr = new int[128];
            String strA = A(str);
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            if (strA == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = strA.getBytes(charsetForName);
            bytes.getClass();
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 < bytes.length) {
                    iArr[i2] = bytes[i2] & 255;
                } else {
                    iArr[i2] = 0;
                }
                if (i3 >= 128) {
                    return iArr;
                }
                i2 = i3;
            }
        } catch (Throwable th) {
            qp6.a(this, th);
            return null;
        }
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        return Byte.valueOf(((pbt) obj).string());
    }

    @Override // defpackage.vr3
    public byte[] a(byte[] bArr, int i2, int i3) {
        return Arrays.copyOfRange(bArr, i2, i3 + i2);
    }

    @Override // defpackage.o130
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.ga60
    public kg60 d(Class cls) {
        if (!ot50.class.isAssignableFrom(cls)) {
            k530.l("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (kg60) ot50.j(cls.asSubclass(ot50.class)).e(3);
        } catch (Exception e2) {
            rbc.i("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // defpackage.ga60
    public boolean e(Class cls) {
        return ot50.class.isAssignableFrom(cls);
    }

    @Override // defpackage.xc3
    public Bitmap f(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    @Override // defpackage.xc3
    public void g(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.nfy
    public String getName() {
        switch (this.b) {
            case 6:
                return "FirebaseDelayedAuthPerformanceLogger";
            default:
                return "AnalyticsUtil";
        }
    }

    @Override // defpackage.o130
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.o130
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.k39
    public float h(ContextWrapper contextWrapper) {
        return contextWrapper.getResources().getDisplayMetrics().density;
    }

    @Override // defpackage.o130
    public String[] j() {
        return i;
    }

    @Override // defpackage.xc3
    public Bitmap k(int i2, int i3, Bitmap.Config config) {
        return Bitmap.createBitmap(i2, i3, config);
    }

    public void l(Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-350676619);
        char c2 = 4;
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVarC = b.c(hzg.i(phw.n(l7l.b, auh.a), pwt.a), false, uq50.d0(wceVar, R.string.accessibility_map_overlay_stack_add), null, function0, 13);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(gx8.l, uq50.d0(wceVar, R.string.accessibility_map_overlay_stack_add), null, null, l29.d, wceVar, 0, 12);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(this, function0, i2, c2);
        }
    }

    @Override // defpackage.l42
    public void m(j39 j39Var, int i2, int[] iArr, int[] iArr2) {
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        if (iArr.length == 1) {
            iArr2[0] = 0;
            return;
        }
        int length = iArr.length - 1;
        if (length < 0) {
            length = 0;
        }
        List listQ = w52.Q(length, iArr);
        float fD0 = (i2 - CollectionsKt.D0(listQ)) / Math.max(iArr.length - 1, 1);
        float f2 = 0.0f;
        for (Object obj : listQ) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                iz4.p();
                throw null;
            }
            int iIntValue = ((Number) obj).intValue();
            iArr2[i3] = gmk.b(f2);
            f2 += iIntValue + fD0;
            i3 = i4;
        }
        int length2 = iArr.length - 1;
        if (iArr.length != 0) {
            iArr2[length2] = i2 - iArr[iArr.length - 1];
        } else {
            wg3.r("Array is empty.");
        }
    }

    @Override // defpackage.xra
    public Boolean n() {
        return null;
    }

    public void o(final String str, final ufx ufxVar, final x8g x8gVar, final a8g a8gVar, final e9g e9gVar, final zy4 zy4Var, final String str2, final boolean z, final Function0 function0, final o7l o7lVar, final viy viyVar, final boolean z2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        String str3;
        int i5;
        boolean z3;
        l29 l29Var = l29.d;
        str.getClass();
        ufxVar.getClass();
        a8gVar.getClass();
        e9gVar.getClass();
        zy4Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-929833330);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(l29Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(ufxVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(x8gVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar.f(a8gVar.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= (262144 & i2) == 0 ? wceVar.h(e9gVar) : wceVar.j(e9gVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i4 |= wceVar.f(zy4Var.ordinal()) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            str3 = str2;
            i4 |= wceVar.h(str3) ? 8388608 : 4194304;
        } else {
            str3 = str2;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar.i(z) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar.j(function0) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar.h(o7lVar) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar.f(viyVar == null ? -1 : viyVar.ordinal()) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            z3 = z2;
            i5 |= wceVar.i(z3) ? 256 : 128;
        } else {
            z3 = z2;
        }
        int i6 = i5;
        if (wceVar.t0(i4 & 1, ((306783379 & i4) == 306783378 && (i6 & 147) == 146) ? false : true)) {
            owt owtVar = pwt.a;
            o7l o7lVarW = e78.w(yg8.n(b.c(hzg.i(o7lVar, owtVar), z3, null, null, function0, 14), ufxVar.a(wceVar, (i4 >> 6) & 14).a, owtVar));
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarW);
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
            int i7 = i4 >> 3;
            d.s(str, x8gVar, a8gVar, e9gVar, zy4Var, str3, z, viyVar, wceVar, (i4 & 14) | 805306368 | (i4 & SyslogConstants.LOG_ALERT) | (i7 & 896) | (i7 & 7168) | (57344 & i7) | (458752 & i7) | (3670016 & i7) | (i7 & 29360128) | ((i6 << 21) & 234881024));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(this) { // from class: op3
                public final /* synthetic */ fb20 b;

                {
                    l29 l29Var2 = l29.d;
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    l29 l29Var2 = l29.d;
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    int iI1 = p45.i0(i3);
                    this.b.o(str, ufxVar, x8gVar, a8gVar, e9gVar, zy4Var, str2, z, function0, o7lVar, viyVar, z2, (rk5) obj, iI0, iI1);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0133  */
    /* JADX WARN: Code duplicated, block: B:111:0x013a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0141  */
    /* JADX WARN: Code duplicated, block: B:114:0x0145  */
    /* JADX WARN: Code duplicated, block: B:115:0x0149  */
    /* JADX WARN: Code duplicated, block: B:118:0x0158  */
    /* JADX WARN: Code duplicated, block: B:121:0x0187  */
    /* JADX WARN: Code duplicated, block: B:124:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:132:0x020a  */
    /* JADX WARN: Code duplicated, block: B:133:0x020f  */
    /* JADX WARN: Code duplicated, block: B:136:0x024a  */
    /* JADX WARN: Code duplicated, block: B:138:0x025a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0270  */
    /* JADX WARN: Code duplicated, block: B:143:0x0280  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0106  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v21 */
    public void p(final boolean z, final Function0 function0, o7l o7lVar, boolean z2, final boolean z3, i42 i42Var, twr twrVar, boolean z4, final gh5 gh5Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        boolean z5;
        int i6;
        int i7;
        i42 i42Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z6;
        final twr twrVar2;
        final o7l o7lVar3;
        final boolean z7;
        final i42 i42Var3;
        final boolean z8;
        f6s f6sVarE;
        int i12;
        l7l l7lVar;
        twr twrVarK;
        twr twrVar3;
        i42 i42Var4;
        int i13;
        Object objO0;
        pk5 pk5Var;
        Object objO1;
        vuh vuhVar;
        ?? r3;
        o7l o7lVar4;
        int i14;
        int i15;
        int i16;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(227251062);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.i(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        int i17 = i3 & 4;
        if (i17 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    z5 = z2;
                    if (wceVar.i(z5)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    if (wceVar.i(z3)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i4 |= i16;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        i42Var2 = i42Var;
                        if (wceVar.h(i42Var2)) {
                            i8 = 131072;
                        } else {
                            i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i4 |= i8;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 64) == 0 || !wceVar.h(twrVar)) {
                            i15 = 524288;
                        } else {
                            i15 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        }
                        i4 |= i15;
                    }
                    i9 = i3 & 128;
                    if (i9 != 0) {
                        if ((i2 & 12582912) == 0) {
                            int i18 = i4;
                            if (wceVar.i(z4)) {
                                i10 = 8388608;
                            } else {
                                i10 = 4194304;
                            }
                            i11 = i18 | i10;
                        }
                        if ((i2 & 100663296) == 0) {
                            if (wceVar.j(gh5Var)) {
                                i14 = 67108864;
                            } else {
                                i14 = 33554432;
                            }
                            i11 |= i14;
                        }
                        if ((i11 & 38347923) != 38347922) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (wceVar.t0(i11 & 1, z6)) {
                            wceVar.y0();
                            i12 = i2 & 1;
                            l7lVar = l7l.b;
                            if (i12 != 0 || wceVar.R()) {
                                if (i17 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                if (i5 != 0) {
                                    z5 = true;
                                }
                                if (i7 != 0) {
                                    i42Var2 = al6.b;
                                }
                                if ((i3 & 64) != 0) {
                                    twrVarK = qej.K(wceVar);
                                    i11 &= -3670017;
                                } else {
                                    twrVarK = twrVar;
                                }
                                if (i9 != 0) {
                                    twrVar3 = twrVarK;
                                    i42Var4 = i42Var2;
                                    z4 = true;
                                } else {
                                    twrVar3 = twrVarK;
                                }
                                boolean z9 = z5;
                                i13 = i11;
                                wceVar.x();
                                objO0 = wceVar.o0();
                                pk5Var = qk5.a;
                                if (objO0 == pk5Var) {
                                    objO0 = u.d(wceVar);
                                }
                                lgl lglVar = (lgl) objO0;
                                ja3 ja3Var = jy9.m;
                                o7l o7lVar5 = o7lVar2;
                                o7l o7lVarW = e78.w(oie.F(o7lVar5, z, lglVar, null, z9, new put(3), function0));
                                objO1 = wceVar.o0();
                                if (objO1 == pk5Var) {
                                    objO1 = new jtr((byte) 2);
                                    wceVar.R0(objO1);
                                }
                                o7l o7lVarC = yhv.c(o7lVarW, false, (Function1) objO1);
                                idu iduVarA = hdu.a(i42Var4, ja3Var, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                                int iHashCode = Long.hashCode(wceVar.T);
                                q2q q2qVarP = wceVar.p();
                                o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
                                if (z3) {
                                    wceVar.F0(-321910777);
                                    r3 = 0;
                                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                                } else {
                                    r3 = 0;
                                    wceVar.F0(-321871376);
                                    wceVar.w(false);
                                }
                                hpk hpkVar = new hpk(twrVar3, (byte) 8);
                                if (z4) {
                                    bx9 bx9Var = lvg.a;
                                    o7lVar4 = q4l.c;
                                } else {
                                    o7lVar4 = l7lVar;
                                }
                                vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z9, lglVar, hpkVar, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                                if (z3) {
                                    wceVar.F0(-320408176);
                                    wceVar.w(false);
                                } else {
                                    wceVar.F0(-320447577);
                                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                                }
                                wceVar.w(true);
                                i42Var3 = i42Var4;
                                z8 = z4;
                                o7lVar3 = o7lVar5;
                                twrVar2 = twrVar3;
                                z7 = z9;
                            } else {
                                wceVar.w0();
                                if ((i3 & 64) != 0) {
                                    i11 &= -3670017;
                                }
                                twrVar3 = twrVar;
                            }
                            i42Var4 = i42Var2;
                            boolean z10 = z5;
                            i13 = i11;
                            wceVar.x();
                            objO0 = wceVar.o0();
                            pk5Var = qk5.a;
                            if (objO0 == pk5Var) {
                                objO0 = u.d(wceVar);
                            }
                            lgl lglVar2 = (lgl) objO0;
                            ja3 ja3Var2 = jy9.m;
                            o7l o7lVar6 = o7lVar2;
                            o7l o7lVarW2 = e78.w(oie.F(o7lVar6, z, lglVar2, null, z10, new put(3), function0));
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new jtr((byte) 2);
                                wceVar.R0(objO1);
                            }
                            o7l o7lVarC2 = yhv.c(o7lVarW2, false, (Function1) objO1);
                            idu iduVarA2 = hdu.a(i42Var4, ja3Var2, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                            int iHashCode2 = Long.hashCode(wceVar.T);
                            q2q q2qVarP2 = wceVar.p();
                            o7l o7lVarF2 = e78.F(wceVar, o7lVarC2);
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
                            if (z3) {
                                wceVar.F0(-321910777);
                                r3 = 0;
                                hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                            } else {
                                r3 = 0;
                                wceVar.F0(-321871376);
                                wceVar.w(false);
                            }
                            hpk hpkVar2 = new hpk(twrVar3, (byte) 8);
                            if (z4) {
                                bx9 bx9Var2 = lvg.a;
                                o7lVar4 = q4l.c;
                            } else {
                                o7lVar4 = l7lVar;
                            }
                            vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar2, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z10, lglVar2, hpkVar2, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                            if (z3) {
                                wceVar.F0(-320447577);
                                hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                            } else {
                                wceVar.F0(-320408176);
                                wceVar.w(false);
                            }
                            wceVar.w(true);
                            i42Var3 = i42Var4;
                            z8 = z4;
                            o7lVar3 = o7lVar6;
                            twrVar2 = twrVar3;
                            z7 = z10;
                        } else {
                            wceVar.w0();
                            twrVar2 = twrVar;
                            o7lVar3 = o7lVar2;
                            z7 = z5;
                            i42Var3 = i42Var2;
                            z8 = z4;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: swr
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 12582912;
                    i11 = i4;
                    if ((i2 & 100663296) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i11 |= i14;
                    }
                    if ((i11 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (wceVar.t0(i11 & 1, z6)) {
                        wceVar.y0();
                        i12 = i2 & 1;
                        l7lVar = l7l.b;
                        if (i12 != 0) {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        } else {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        }
                        boolean z11 = z5;
                        i13 = i11;
                        wceVar.x();
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = u.d(wceVar);
                        }
                        lgl lglVar3 = (lgl) objO0;
                        ja3 ja3Var3 = jy9.m;
                        o7l o7lVar7 = o7lVar2;
                        o7l o7lVarW3 = e78.w(oie.F(o7lVar7, z, lglVar3, null, z11, new put(3), function0));
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new jtr((byte) 2);
                            wceVar.R0(objO1);
                        }
                        o7l o7lVarC3 = yhv.c(o7lVarW3, false, (Function1) objO1);
                        idu iduVarA3 = hdu.a(i42Var4, ja3Var3, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                        int iHashCode3 = Long.hashCode(wceVar.T);
                        q2q q2qVarP3 = wceVar.p();
                        o7l o7lVarF3 = e78.F(wceVar, o7lVarC3);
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
                        if (z3) {
                            wceVar.F0(-321910777);
                            r3 = 0;
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            r3 = 0;
                            wceVar.F0(-321871376);
                            wceVar.w(false);
                        }
                        hpk hpkVar3 = new hpk(twrVar3, (byte) 8);
                        if (z4) {
                            bx9 bx9Var3 = lvg.a;
                            o7lVar4 = q4l.c;
                        } else {
                            o7lVar4 = l7lVar;
                        }
                        vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar3, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z11, lglVar3, hpkVar3, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                        if (z3) {
                            wceVar.F0(-320447577);
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            wceVar.F0(-320408176);
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                        i42Var3 = i42Var4;
                        z8 = z4;
                        o7lVar3 = o7lVar7;
                        twrVar2 = twrVar3;
                        z7 = z11;
                    } else {
                        wceVar.w0();
                        twrVar2 = twrVar;
                        o7lVar3 = o7lVar2;
                        z7 = z5;
                        i42Var3 = i42Var2;
                        z8 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: swr
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 196608;
                i42Var2 = i42Var;
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i4 |= i15;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    if ((i2 & 12582912) == 0) {
                        int i19 = i4;
                        if (wceVar.i(z4)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i11 = i19 | i10;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i11 |= i14;
                    }
                    if ((i11 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (wceVar.t0(i11 & 1, z6)) {
                        wceVar.y0();
                        i12 = i2 & 1;
                        l7lVar = l7l.b;
                        if (i12 != 0) {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        } else {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        }
                        boolean z12 = z5;
                        i13 = i11;
                        wceVar.x();
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = u.d(wceVar);
                        }
                        lgl lglVar4 = (lgl) objO0;
                        ja3 ja3Var4 = jy9.m;
                        o7l o7lVar8 = o7lVar2;
                        o7l o7lVarW4 = e78.w(oie.F(o7lVar8, z, lglVar4, null, z12, new put(3), function0));
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new jtr((byte) 2);
                            wceVar.R0(objO1);
                        }
                        o7l o7lVarC4 = yhv.c(o7lVarW4, false, (Function1) objO1);
                        idu iduVarA4 = hdu.a(i42Var4, ja3Var4, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                        int iHashCode4 = Long.hashCode(wceVar.T);
                        q2q q2qVarP4 = wceVar.p();
                        o7l o7lVarF4 = e78.F(wceVar, o7lVarC4);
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
                        if (z3) {
                            wceVar.F0(-321910777);
                            r3 = 0;
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            r3 = 0;
                            wceVar.F0(-321871376);
                            wceVar.w(false);
                        }
                        hpk hpkVar4 = new hpk(twrVar3, (byte) 8);
                        if (z4) {
                            bx9 bx9Var4 = lvg.a;
                            o7lVar4 = q4l.c;
                        } else {
                            o7lVar4 = l7lVar;
                        }
                        vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar4, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z12, lglVar4, hpkVar4, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                        if (z3) {
                            wceVar.F0(-320447577);
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            wceVar.F0(-320408176);
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                        i42Var3 = i42Var4;
                        z8 = z4;
                        o7lVar3 = o7lVar8;
                        twrVar2 = twrVar3;
                        z7 = z12;
                    } else {
                        wceVar.w0();
                        twrVar2 = twrVar;
                        o7lVar3 = o7lVar2;
                        z7 = z5;
                        i42Var3 = i42Var2;
                        z8 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: swr
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 12582912;
                i11 = i4;
                if ((i2 & 100663296) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i11 |= i14;
                }
                if ((i11 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar.t0(i11 & 1, z6)) {
                    wceVar.y0();
                    i12 = i2 & 1;
                    l7lVar = l7l.b;
                    if (i12 != 0) {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    } else {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    }
                    boolean z13 = z5;
                    i13 = i11;
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar5 = (lgl) objO0;
                    ja3 ja3Var5 = jy9.m;
                    o7l o7lVar9 = o7lVar2;
                    o7l o7lVarW5 = e78.w(oie.F(o7lVar9, z, lglVar5, null, z13, new put(3), function0));
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jtr((byte) 2);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarC5 = yhv.c(o7lVarW5, false, (Function1) objO1);
                    idu iduVarA5 = hdu.a(i42Var4, ja3Var5, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                    int iHashCode5 = Long.hashCode(wceVar.T);
                    q2q q2qVarP5 = wceVar.p();
                    o7l o7lVarF5 = e78.F(wceVar, o7lVarC5);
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
                    if (z3) {
                        wceVar.F0(-321910777);
                        r3 = 0;
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        r3 = 0;
                        wceVar.F0(-321871376);
                        wceVar.w(false);
                    }
                    hpk hpkVar5 = new hpk(twrVar3, (byte) 8);
                    if (z4) {
                        bx9 bx9Var5 = lvg.a;
                        o7lVar4 = q4l.c;
                    } else {
                        o7lVar4 = l7lVar;
                    }
                    vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar5, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z13, lglVar5, hpkVar5, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                    if (z3) {
                        wceVar.F0(-320447577);
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        wceVar.F0(-320408176);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    i42Var3 = i42Var4;
                    z8 = z4;
                    o7lVar3 = o7lVar9;
                    twrVar2 = twrVar3;
                    z7 = z13;
                } else {
                    wceVar.w0();
                    twrVar2 = twrVar;
                    o7lVar3 = o7lVar2;
                    z7 = z5;
                    i42Var3 = i42Var2;
                    z8 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: swr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            z5 = z2;
            if ((i2 & 24576) == 0) {
                if (wceVar.i(z3)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i4 |= i16;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    i42Var2 = i42Var;
                    if (wceVar.h(i42Var2)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i8;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i4 |= i15;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    if ((i2 & 12582912) == 0) {
                        int i110 = i4;
                        if (wceVar.i(z4)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i11 = i110 | i10;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i11 |= i14;
                    }
                    if ((i11 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (wceVar.t0(i11 & 1, z6)) {
                        wceVar.y0();
                        i12 = i2 & 1;
                        l7lVar = l7l.b;
                        if (i12 != 0) {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        } else {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        }
                        boolean z14 = z5;
                        i13 = i11;
                        wceVar.x();
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = u.d(wceVar);
                        }
                        lgl lglVar6 = (lgl) objO0;
                        ja3 ja3Var6 = jy9.m;
                        o7l o7lVar10 = o7lVar2;
                        o7l o7lVarW6 = e78.w(oie.F(o7lVar10, z, lglVar6, null, z14, new put(3), function0));
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new jtr((byte) 2);
                            wceVar.R0(objO1);
                        }
                        o7l o7lVarC6 = yhv.c(o7lVarW6, false, (Function1) objO1);
                        idu iduVarA6 = hdu.a(i42Var4, ja3Var6, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                        int iHashCode6 = Long.hashCode(wceVar.T);
                        q2q q2qVarP6 = wceVar.p();
                        o7l o7lVarF6 = e78.F(wceVar, o7lVarC6);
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
                        if (z3) {
                            wceVar.F0(-321910777);
                            r3 = 0;
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            r3 = 0;
                            wceVar.F0(-321871376);
                            wceVar.w(false);
                        }
                        hpk hpkVar6 = new hpk(twrVar3, (byte) 8);
                        if (z4) {
                            bx9 bx9Var6 = lvg.a;
                            o7lVar4 = q4l.c;
                        } else {
                            o7lVar4 = l7lVar;
                        }
                        vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar6, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z14, lglVar6, hpkVar6, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                        if (z3) {
                            wceVar.F0(-320447577);
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            wceVar.F0(-320408176);
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                        i42Var3 = i42Var4;
                        z8 = z4;
                        o7lVar3 = o7lVar10;
                        twrVar2 = twrVar3;
                        z7 = z14;
                    } else {
                        wceVar.w0();
                        twrVar2 = twrVar;
                        o7lVar3 = o7lVar2;
                        z7 = z5;
                        i42Var3 = i42Var2;
                        z8 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: swr
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 12582912;
                i11 = i4;
                if ((i2 & 100663296) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i11 |= i14;
                }
                if ((i11 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar.t0(i11 & 1, z6)) {
                    wceVar.y0();
                    i12 = i2 & 1;
                    l7lVar = l7l.b;
                    if (i12 != 0) {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    } else {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    }
                    boolean z15 = z5;
                    i13 = i11;
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar7 = (lgl) objO0;
                    ja3 ja3Var7 = jy9.m;
                    o7l o7lVar11 = o7lVar2;
                    o7l o7lVarW7 = e78.w(oie.F(o7lVar11, z, lglVar7, null, z15, new put(3), function0));
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jtr((byte) 2);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarC7 = yhv.c(o7lVarW7, false, (Function1) objO1);
                    idu iduVarA7 = hdu.a(i42Var4, ja3Var7, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                    int iHashCode7 = Long.hashCode(wceVar.T);
                    q2q q2qVarP7 = wceVar.p();
                    o7l o7lVarF7 = e78.F(wceVar, o7lVarC7);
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
                    if (z3) {
                        wceVar.F0(-321910777);
                        r3 = 0;
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        r3 = 0;
                        wceVar.F0(-321871376);
                        wceVar.w(false);
                    }
                    hpk hpkVar7 = new hpk(twrVar3, (byte) 8);
                    if (z4) {
                        bx9 bx9Var7 = lvg.a;
                        o7lVar4 = q4l.c;
                    } else {
                        o7lVar4 = l7lVar;
                    }
                    vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar7, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z15, lglVar7, hpkVar7, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                    if (z3) {
                        wceVar.F0(-320447577);
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        wceVar.F0(-320408176);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    i42Var3 = i42Var4;
                    z8 = z4;
                    o7lVar3 = o7lVar11;
                    twrVar2 = twrVar3;
                    z7 = z15;
                } else {
                    wceVar.w0();
                    twrVar2 = twrVar;
                    o7lVar3 = o7lVar2;
                    z7 = z5;
                    i42Var3 = i42Var2;
                    z8 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: swr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            i42Var2 = i42Var;
            if ((i2 & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i4 |= i15;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                if ((i2 & 12582912) == 0) {
                    int i111 = i4;
                    if (wceVar.i(z4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i11 = i111 | i10;
                }
                if ((i2 & 100663296) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i11 |= i14;
                }
                if ((i11 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar.t0(i11 & 1, z6)) {
                    wceVar.y0();
                    i12 = i2 & 1;
                    l7lVar = l7l.b;
                    if (i12 != 0) {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    } else {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    }
                    boolean z16 = z5;
                    i13 = i11;
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar8 = (lgl) objO0;
                    ja3 ja3Var8 = jy9.m;
                    o7l o7lVar12 = o7lVar2;
                    o7l o7lVarW8 = e78.w(oie.F(o7lVar12, z, lglVar8, null, z16, new put(3), function0));
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jtr((byte) 2);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarC8 = yhv.c(o7lVarW8, false, (Function1) objO1);
                    idu iduVarA8 = hdu.a(i42Var4, ja3Var8, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                    int iHashCode8 = Long.hashCode(wceVar.T);
                    q2q q2qVarP8 = wceVar.p();
                    o7l o7lVarF8 = e78.F(wceVar, o7lVarC8);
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
                    if (z3) {
                        wceVar.F0(-321910777);
                        r3 = 0;
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        r3 = 0;
                        wceVar.F0(-321871376);
                        wceVar.w(false);
                    }
                    hpk hpkVar8 = new hpk(twrVar3, (byte) 8);
                    if (z4) {
                        bx9 bx9Var8 = lvg.a;
                        o7lVar4 = q4l.c;
                    } else {
                        o7lVar4 = l7lVar;
                    }
                    vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar8, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z16, lglVar8, hpkVar8, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                    if (z3) {
                        wceVar.F0(-320447577);
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        wceVar.F0(-320408176);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    i42Var3 = i42Var4;
                    z8 = z4;
                    o7lVar3 = o7lVar12;
                    twrVar2 = twrVar3;
                    z7 = z16;
                } else {
                    wceVar.w0();
                    twrVar2 = twrVar;
                    o7lVar3 = o7lVar2;
                    z7 = z5;
                    i42Var3 = i42Var2;
                    z8 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: swr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            i11 = i4;
            if ((i2 & 100663296) == 0) {
                if (wceVar.j(gh5Var)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i11 |= i14;
            }
            if ((i11 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar.t0(i11 & 1, z6)) {
                wceVar.y0();
                i12 = i2 & 1;
                l7lVar = l7l.b;
                if (i12 != 0) {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                } else {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                }
                boolean z17 = z5;
                i13 = i11;
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar9 = (lgl) objO0;
                ja3 ja3Var9 = jy9.m;
                o7l o7lVar13 = o7lVar2;
                o7l o7lVarW9 = e78.w(oie.F(o7lVar13, z, lglVar9, null, z17, new put(3), function0));
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new jtr((byte) 2);
                    wceVar.R0(objO1);
                }
                o7l o7lVarC9 = yhv.c(o7lVarW9, false, (Function1) objO1);
                idu iduVarA9 = hdu.a(i42Var4, ja3Var9, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                int iHashCode9 = Long.hashCode(wceVar.T);
                q2q q2qVarP9 = wceVar.p();
                o7l o7lVarF9 = e78.F(wceVar, o7lVarC9);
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
                if (z3) {
                    wceVar.F0(-321910777);
                    r3 = 0;
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    r3 = 0;
                    wceVar.F0(-321871376);
                    wceVar.w(false);
                }
                hpk hpkVar9 = new hpk(twrVar3, (byte) 8);
                if (z4) {
                    bx9 bx9Var9 = lvg.a;
                    o7lVar4 = q4l.c;
                } else {
                    o7lVar4 = l7lVar;
                }
                vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar9, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z17, lglVar9, hpkVar9, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                if (z3) {
                    wceVar.F0(-320447577);
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    wceVar.F0(-320408176);
                    wceVar.w(false);
                }
                wceVar.w(true);
                i42Var3 = i42Var4;
                z8 = z4;
                o7lVar3 = o7lVar13;
                twrVar2 = twrVar3;
                z7 = z17;
            } else {
                wceVar.w0();
                twrVar2 = twrVar;
                o7lVar3 = o7lVar2;
                z7 = z5;
                i42Var3 = i42Var2;
                z8 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: swr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                z5 = z2;
                if (wceVar.i(z5)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if (wceVar.i(z3)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i4 |= i16;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    i42Var2 = i42Var;
                    if (wceVar.h(i42Var2)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i8;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 64) == 0) {
                        i15 = 524288;
                    } else {
                        i15 = 524288;
                    }
                    i4 |= i15;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    if ((i2 & 12582912) == 0) {
                        int i112 = i4;
                        if (wceVar.i(z4)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i11 = i112 | i10;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (wceVar.j(gh5Var)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i11 |= i14;
                    }
                    if ((i11 & 38347923) != 38347922) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (wceVar.t0(i11 & 1, z6)) {
                        wceVar.y0();
                        i12 = i2 & 1;
                        l7lVar = l7l.b;
                        if (i12 != 0) {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        } else {
                            if (i17 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            if (i5 != 0) {
                                z5 = true;
                            }
                            if (i7 != 0) {
                                i42Var2 = al6.b;
                            }
                            if ((i3 & 64) != 0) {
                                twrVarK = qej.K(wceVar);
                                i11 &= -3670017;
                            } else {
                                twrVarK = twrVar;
                            }
                            if (i9 != 0) {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                                z4 = true;
                            } else {
                                twrVar3 = twrVarK;
                                i42Var4 = i42Var2;
                            }
                        }
                        boolean z18 = z5;
                        i13 = i11;
                        wceVar.x();
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = u.d(wceVar);
                        }
                        lgl lglVar10 = (lgl) objO0;
                        ja3 ja3Var10 = jy9.m;
                        o7l o7lVar14 = o7lVar2;
                        o7l o7lVarW10 = e78.w(oie.F(o7lVar14, z, lglVar10, null, z18, new put(3), function0));
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new jtr((byte) 2);
                            wceVar.R0(objO1);
                        }
                        o7l o7lVarC10 = yhv.c(o7lVarW10, false, (Function1) objO1);
                        idu iduVarA10 = hdu.a(i42Var4, ja3Var10, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                        int iHashCode10 = Long.hashCode(wceVar.T);
                        q2q q2qVarP10 = wceVar.p();
                        o7l o7lVarF10 = e78.F(wceVar, o7lVarC10);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA10, ik5.g);
                        h7z.f(wceVar, q2qVarP10, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode10), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF10, ik5.d);
                        if (z3) {
                            wceVar.F0(-321910777);
                            r3 = 0;
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            r3 = 0;
                            wceVar.F0(-321871376);
                            wceVar.w(false);
                        }
                        hpk hpkVar10 = new hpk(twrVar3, (byte) 8);
                        if (z4) {
                            bx9 bx9Var10 = lvg.a;
                            o7lVar4 = q4l.c;
                        } else {
                            o7lVar4 = l7lVar;
                        }
                        vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar10, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z18, lglVar10, hpkVar10, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                        if (z3) {
                            wceVar.F0(-320447577);
                            hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                        } else {
                            wceVar.F0(-320408176);
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                        i42Var3 = i42Var4;
                        z8 = z4;
                        o7lVar3 = o7lVar14;
                        twrVar2 = twrVar3;
                        z7 = z18;
                    } else {
                        wceVar.w0();
                        twrVar2 = twrVar;
                        o7lVar3 = o7lVar2;
                        z7 = z5;
                        i42Var3 = i42Var2;
                        z8 = z4;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: swr
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 12582912;
                i11 = i4;
                if ((i2 & 100663296) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i11 |= i14;
                }
                if ((i11 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar.t0(i11 & 1, z6)) {
                    wceVar.y0();
                    i12 = i2 & 1;
                    l7lVar = l7l.b;
                    if (i12 != 0) {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    } else {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    }
                    boolean z19 = z5;
                    i13 = i11;
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar11 = (lgl) objO0;
                    ja3 ja3Var11 = jy9.m;
                    o7l o7lVar15 = o7lVar2;
                    o7l o7lVarW11 = e78.w(oie.F(o7lVar15, z, lglVar11, null, z19, new put(3), function0));
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jtr((byte) 2);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarC11 = yhv.c(o7lVarW11, false, (Function1) objO1);
                    idu iduVarA11 = hdu.a(i42Var4, ja3Var11, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                    int iHashCode11 = Long.hashCode(wceVar.T);
                    q2q q2qVarP11 = wceVar.p();
                    o7l o7lVarF11 = e78.F(wceVar, o7lVarC11);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA11, ik5.g);
                    h7z.f(wceVar, q2qVarP11, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode11), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF11, ik5.d);
                    if (z3) {
                        wceVar.F0(-321910777);
                        r3 = 0;
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        r3 = 0;
                        wceVar.F0(-321871376);
                        wceVar.w(false);
                    }
                    hpk hpkVar11 = new hpk(twrVar3, (byte) 8);
                    if (z4) {
                        bx9 bx9Var11 = lvg.a;
                        o7lVar4 = q4l.c;
                    } else {
                        o7lVar4 = l7lVar;
                    }
                    vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar11, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z19, lglVar11, hpkVar11, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                    if (z3) {
                        wceVar.F0(-320447577);
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        wceVar.F0(-320408176);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    i42Var3 = i42Var4;
                    z8 = z4;
                    o7lVar3 = o7lVar15;
                    twrVar2 = twrVar3;
                    z7 = z19;
                } else {
                    wceVar.w0();
                    twrVar2 = twrVar;
                    o7lVar3 = o7lVar2;
                    z7 = z5;
                    i42Var3 = i42Var2;
                    z8 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: swr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            i42Var2 = i42Var;
            if ((i2 & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i4 |= i15;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                if ((i2 & 12582912) == 0) {
                    int i113 = i4;
                    if (wceVar.i(z4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i11 = i113 | i10;
                }
                if ((i2 & 100663296) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i11 |= i14;
                }
                if ((i11 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar.t0(i11 & 1, z6)) {
                    wceVar.y0();
                    i12 = i2 & 1;
                    l7lVar = l7l.b;
                    if (i12 != 0) {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    } else {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    }
                    boolean z110 = z5;
                    i13 = i11;
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar12 = (lgl) objO0;
                    ja3 ja3Var12 = jy9.m;
                    o7l o7lVar16 = o7lVar2;
                    o7l o7lVarW12 = e78.w(oie.F(o7lVar16, z, lglVar12, null, z110, new put(3), function0));
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jtr((byte) 2);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarC12 = yhv.c(o7lVarW12, false, (Function1) objO1);
                    idu iduVarA12 = hdu.a(i42Var4, ja3Var12, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                    int iHashCode12 = Long.hashCode(wceVar.T);
                    q2q q2qVarP12 = wceVar.p();
                    o7l o7lVarF12 = e78.F(wceVar, o7lVarC12);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA12, ik5.g);
                    h7z.f(wceVar, q2qVarP12, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode12), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF12, ik5.d);
                    if (z3) {
                        wceVar.F0(-321910777);
                        r3 = 0;
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        r3 = 0;
                        wceVar.F0(-321871376);
                        wceVar.w(false);
                    }
                    hpk hpkVar12 = new hpk(twrVar3, (byte) 8);
                    if (z4) {
                        bx9 bx9Var12 = lvg.a;
                        o7lVar4 = q4l.c;
                    } else {
                        o7lVar4 = l7lVar;
                    }
                    vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar12, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z110, lglVar12, hpkVar12, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                    if (z3) {
                        wceVar.F0(-320447577);
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        wceVar.F0(-320408176);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    i42Var3 = i42Var4;
                    z8 = z4;
                    o7lVar3 = o7lVar16;
                    twrVar2 = twrVar3;
                    z7 = z110;
                } else {
                    wceVar.w0();
                    twrVar2 = twrVar;
                    o7lVar3 = o7lVar2;
                    z7 = z5;
                    i42Var3 = i42Var2;
                    z8 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: swr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            i11 = i4;
            if ((i2 & 100663296) == 0) {
                if (wceVar.j(gh5Var)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i11 |= i14;
            }
            if ((i11 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar.t0(i11 & 1, z6)) {
                wceVar.y0();
                i12 = i2 & 1;
                l7lVar = l7l.b;
                if (i12 != 0) {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                } else {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                }
                boolean z111 = z5;
                i13 = i11;
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar13 = (lgl) objO0;
                ja3 ja3Var13 = jy9.m;
                o7l o7lVar17 = o7lVar2;
                o7l o7lVarW13 = e78.w(oie.F(o7lVar17, z, lglVar13, null, z111, new put(3), function0));
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new jtr((byte) 2);
                    wceVar.R0(objO1);
                }
                o7l o7lVarC13 = yhv.c(o7lVarW13, false, (Function1) objO1);
                idu iduVarA13 = hdu.a(i42Var4, ja3Var13, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                int iHashCode13 = Long.hashCode(wceVar.T);
                q2q q2qVarP13 = wceVar.p();
                o7l o7lVarF13 = e78.F(wceVar, o7lVarC13);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA13, ik5.g);
                h7z.f(wceVar, q2qVarP13, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode13), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF13, ik5.d);
                if (z3) {
                    wceVar.F0(-321910777);
                    r3 = 0;
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    r3 = 0;
                    wceVar.F0(-321871376);
                    wceVar.w(false);
                }
                hpk hpkVar13 = new hpk(twrVar3, (byte) 8);
                if (z4) {
                    bx9 bx9Var13 = lvg.a;
                    o7lVar4 = q4l.c;
                } else {
                    o7lVar4 = l7lVar;
                }
                vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar13, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z111, lglVar13, hpkVar13, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                if (z3) {
                    wceVar.F0(-320447577);
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    wceVar.F0(-320408176);
                    wceVar.w(false);
                }
                wceVar.w(true);
                i42Var3 = i42Var4;
                z8 = z4;
                o7lVar3 = o7lVar17;
                twrVar2 = twrVar3;
                z7 = z111;
            } else {
                wceVar.w0();
                twrVar2 = twrVar;
                o7lVar3 = o7lVar2;
                z7 = z5;
                i42Var3 = i42Var2;
                z8 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: swr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        z5 = z2;
        if ((i2 & 24576) == 0) {
            if (wceVar.i(z3)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i4 |= i16;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                i42Var2 = i42Var;
                if (wceVar.h(i42Var2)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i4 |= i15;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                if ((i2 & 12582912) == 0) {
                    int i114 = i4;
                    if (wceVar.i(z4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i11 = i114 | i10;
                }
                if ((i2 & 100663296) == 0) {
                    if (wceVar.j(gh5Var)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i11 |= i14;
                }
                if ((i11 & 38347923) != 38347922) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wceVar.t0(i11 & 1, z6)) {
                    wceVar.y0();
                    i12 = i2 & 1;
                    l7lVar = l7l.b;
                    if (i12 != 0) {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    } else {
                        if (i17 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i5 != 0) {
                            z5 = true;
                        }
                        if (i7 != 0) {
                            i42Var2 = al6.b;
                        }
                        if ((i3 & 64) != 0) {
                            twrVarK = qej.K(wceVar);
                            i11 &= -3670017;
                        } else {
                            twrVarK = twrVar;
                        }
                        if (i9 != 0) {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                            z4 = true;
                        } else {
                            twrVar3 = twrVarK;
                            i42Var4 = i42Var2;
                        }
                    }
                    boolean z112 = z5;
                    i13 = i11;
                    wceVar.x();
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar);
                    }
                    lgl lglVar14 = (lgl) objO0;
                    ja3 ja3Var14 = jy9.m;
                    o7l o7lVar18 = o7lVar2;
                    o7l o7lVarW14 = e78.w(oie.F(o7lVar18, z, lglVar14, null, z112, new put(3), function0));
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new jtr((byte) 2);
                        wceVar.R0(objO1);
                    }
                    o7l o7lVarC14 = yhv.c(o7lVarW14, false, (Function1) objO1);
                    idu iduVarA14 = hdu.a(i42Var4, ja3Var14, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                    int iHashCode14 = Long.hashCode(wceVar.T);
                    q2q q2qVarP14 = wceVar.p();
                    o7l o7lVarF14 = e78.F(wceVar, o7lVarC14);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA14, ik5.g);
                    h7z.f(wceVar, q2qVarP14, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode14), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF14, ik5.d);
                    if (z3) {
                        wceVar.F0(-321910777);
                        r3 = 0;
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        r3 = 0;
                        wceVar.F0(-321871376);
                        wceVar.w(false);
                    }
                    hpk hpkVar14 = new hpk(twrVar3, (byte) 8);
                    if (z4) {
                        bx9 bx9Var14 = lvg.a;
                        o7lVar4 = q4l.c;
                    } else {
                        o7lVar4 = l7lVar;
                    }
                    vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar14, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z112, lglVar14, hpkVar14, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                    if (z3) {
                        wceVar.F0(-320447577);
                        hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                    } else {
                        wceVar.F0(-320408176);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    i42Var3 = i42Var4;
                    z8 = z4;
                    o7lVar3 = o7lVar18;
                    twrVar2 = twrVar3;
                    z7 = z112;
                } else {
                    wceVar.w0();
                    twrVar2 = twrVar;
                    o7lVar3 = o7lVar2;
                    z7 = z5;
                    i42Var3 = i42Var2;
                    z8 = z4;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: swr
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            i11 = i4;
            if ((i2 & 100663296) == 0) {
                if (wceVar.j(gh5Var)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i11 |= i14;
            }
            if ((i11 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar.t0(i11 & 1, z6)) {
                wceVar.y0();
                i12 = i2 & 1;
                l7lVar = l7l.b;
                if (i12 != 0) {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                } else {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                }
                boolean z113 = z5;
                i13 = i11;
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar15 = (lgl) objO0;
                ja3 ja3Var15 = jy9.m;
                o7l o7lVar19 = o7lVar2;
                o7l o7lVarW15 = e78.w(oie.F(o7lVar19, z, lglVar15, null, z113, new put(3), function0));
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new jtr((byte) 2);
                    wceVar.R0(objO1);
                }
                o7l o7lVarC15 = yhv.c(o7lVarW15, false, (Function1) objO1);
                idu iduVarA15 = hdu.a(i42Var4, ja3Var15, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                int iHashCode15 = Long.hashCode(wceVar.T);
                q2q q2qVarP15 = wceVar.p();
                o7l o7lVarF15 = e78.F(wceVar, o7lVarC15);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA15, ik5.g);
                h7z.f(wceVar, q2qVarP15, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode15), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF15, ik5.d);
                if (z3) {
                    wceVar.F0(-321910777);
                    r3 = 0;
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    r3 = 0;
                    wceVar.F0(-321871376);
                    wceVar.w(false);
                }
                hpk hpkVar15 = new hpk(twrVar3, (byte) 8);
                if (z4) {
                    bx9 bx9Var15 = lvg.a;
                    o7lVar4 = q4l.c;
                } else {
                    o7lVar4 = l7lVar;
                }
                vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar15, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z113, lglVar15, hpkVar15, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                if (z3) {
                    wceVar.F0(-320447577);
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    wceVar.F0(-320408176);
                    wceVar.w(false);
                }
                wceVar.w(true);
                i42Var3 = i42Var4;
                z8 = z4;
                o7lVar3 = o7lVar19;
                twrVar2 = twrVar3;
                z7 = z113;
            } else {
                wceVar.w0();
                twrVar2 = twrVar;
                o7lVar3 = o7lVar2;
                z7 = z5;
                i42Var3 = i42Var2;
                z8 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: swr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 196608;
        i42Var2 = i42Var;
        if ((i2 & 1572864) != 0) {
            if ((i3 & 64) == 0) {
                i15 = 524288;
            } else {
                i15 = 524288;
            }
            i4 |= i15;
        }
        i9 = i3 & 128;
        if (i9 != 0) {
            if ((i2 & 12582912) == 0) {
                int i115 = i4;
                if (wceVar.i(z4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i11 = i115 | i10;
            }
            if ((i2 & 100663296) == 0) {
                if (wceVar.j(gh5Var)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i11 |= i14;
            }
            if ((i11 & 38347923) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wceVar.t0(i11 & 1, z6)) {
                wceVar.y0();
                i12 = i2 & 1;
                l7lVar = l7l.b;
                if (i12 != 0) {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                } else {
                    if (i17 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i5 != 0) {
                        z5 = true;
                    }
                    if (i7 != 0) {
                        i42Var2 = al6.b;
                    }
                    if ((i3 & 64) != 0) {
                        twrVarK = qej.K(wceVar);
                        i11 &= -3670017;
                    } else {
                        twrVarK = twrVar;
                    }
                    if (i9 != 0) {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                        z4 = true;
                    } else {
                        twrVar3 = twrVarK;
                        i42Var4 = i42Var2;
                    }
                }
                boolean z114 = z5;
                i13 = i11;
                wceVar.x();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar);
                }
                lgl lglVar16 = (lgl) objO0;
                ja3 ja3Var16 = jy9.m;
                o7l o7lVar110 = o7lVar2;
                o7l o7lVarW16 = e78.w(oie.F(o7lVar110, z, lglVar16, null, z114, new put(3), function0));
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new jtr((byte) 2);
                    wceVar.R0(objO1);
                }
                o7l o7lVarC16 = yhv.c(o7lVarW16, false, (Function1) objO1);
                idu iduVarA16 = hdu.a(i42Var4, ja3Var16, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
                int iHashCode16 = Long.hashCode(wceVar.T);
                q2q q2qVarP16 = wceVar.p();
                o7l o7lVarF16 = e78.F(wceVar, o7lVarC16);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA16, ik5.g);
                h7z.f(wceVar, q2qVarP16, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode16), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF16, ik5.d);
                if (z3) {
                    wceVar.F0(-321910777);
                    r3 = 0;
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    r3 = 0;
                    wceVar.F0(-321871376);
                    wceVar.w(false);
                }
                hpk hpkVar16 = new hpk(twrVar3, (byte) 8);
                if (z4) {
                    bx9 bx9Var16 = lvg.a;
                    o7lVar4 = q4l.c;
                } else {
                    o7lVar4 = l7lVar;
                }
                vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar16, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z114, lglVar16, hpkVar16, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
                if (z3) {
                    wceVar.F0(-320447577);
                    hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
                } else {
                    wceVar.F0(-320408176);
                    wceVar.w(false);
                }
                wceVar.w(true);
                i42Var3 = i42Var4;
                z8 = z4;
                o7lVar3 = o7lVar110;
                twrVar2 = twrVar3;
                z7 = z114;
            } else {
                wceVar.w0();
                twrVar2 = twrVar;
                o7lVar3 = o7lVar2;
                z7 = z5;
                i42Var3 = i42Var2;
                z8 = z4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: swr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 12582912;
        i11 = i4;
        if ((i2 & 100663296) == 0) {
            if (wceVar.j(gh5Var)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i11 |= i14;
        }
        if ((i11 & 38347923) != 38347922) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (wceVar.t0(i11 & 1, z6)) {
            wceVar.y0();
            i12 = i2 & 1;
            l7lVar = l7l.b;
            if (i12 != 0) {
                if (i17 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i5 != 0) {
                    z5 = true;
                }
                if (i7 != 0) {
                    i42Var2 = al6.b;
                }
                if ((i3 & 64) != 0) {
                    twrVarK = qej.K(wceVar);
                    i11 &= -3670017;
                } else {
                    twrVarK = twrVar;
                }
                if (i9 != 0) {
                    twrVar3 = twrVarK;
                    i42Var4 = i42Var2;
                    z4 = true;
                } else {
                    twrVar3 = twrVarK;
                    i42Var4 = i42Var2;
                }
            } else {
                if (i17 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i5 != 0) {
                    z5 = true;
                }
                if (i7 != 0) {
                    i42Var2 = al6.b;
                }
                if ((i3 & 64) != 0) {
                    twrVarK = qej.K(wceVar);
                    i11 &= -3670017;
                } else {
                    twrVarK = twrVar;
                }
                if (i9 != 0) {
                    twrVar3 = twrVarK;
                    i42Var4 = i42Var2;
                    z4 = true;
                } else {
                    twrVar3 = twrVarK;
                    i42Var4 = i42Var2;
                }
            }
            boolean z115 = z5;
            i13 = i11;
            wceVar.x();
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            lgl lglVar17 = (lgl) objO0;
            ja3 ja3Var17 = jy9.m;
            o7l o7lVar111 = o7lVar2;
            o7l o7lVarW17 = e78.w(oie.F(o7lVar111, z, lglVar17, null, z115, new put(3), function0));
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new jtr((byte) 2);
                wceVar.R0(objO1);
            }
            o7l o7lVarC17 = yhv.c(o7lVarW17, false, (Function1) objO1);
            idu iduVarA17 = hdu.a(i42Var4, ja3Var17, wceVar, (((((i13 >> 12) & SyslogConstants.LOG_ALERT) | 384) >> 3) & 14) | 48);
            int iHashCode17 = Long.hashCode(wceVar.T);
            q2q q2qVarP17 = wceVar.p();
            o7l o7lVarF17 = e78.F(wceVar, o7lVarC17);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA17, ik5.g);
            h7z.f(wceVar, q2qVarP17, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode17), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF17, ik5.d);
            if (z3) {
                wceVar.F0(-321910777);
                r3 = 0;
                hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
            } else {
                r3 = 0;
                wceVar.F0(-321871376);
                wceVar.w(false);
            }
            hpk hpkVar17 = new hpk(twrVar3, (byte) 8);
            if (z4) {
                bx9 bx9Var17 = lvg.a;
                o7lVar4 = q4l.c;
            } else {
                o7lVar4 = l7lVar;
            }
            vwr.a(z, phw.k(ut3.F0(u2j.B(tig.a(o7lVar4, lglVar17, kut.a(4, 0L, r3)), new uwr(), wceVar, r3), 2.0f), 20.0f), z115, lglVar17, hpkVar17, wceVar, (i13 & 14) | 24624 | (i13 & 7168));
            if (z3) {
                wceVar.F0(-320447577);
                hza.i((i13 >> 24) & 14, gh5Var, wceVar, false);
            } else {
                wceVar.F0(-320408176);
                wceVar.w(false);
            }
            wceVar.w(true);
            i42Var3 = i42Var4;
            z8 = z4;
            o7lVar3 = o7lVar111;
            twrVar2 = twrVar3;
            z7 = z115;
        } else {
            wceVar.w0();
            twrVar2 = twrVar;
            o7lVar3 = o7lVar2;
            z7 = z5;
            i42Var3 = i42Var2;
            z8 = z4;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: swr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.p(z, function0, o7lVar3, z7, z3, i42Var3, twrVar2, z8, gh5Var, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public void q(boolean z, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(448567582);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.i(z) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            uz6 uz6Var = vx9.d;
            ipa ipaVarB = bpa.b(uq50.o0(400, 0, uz6Var, 2), 14);
            uz6 uz6Var2 = vx9.c;
            j740.g(z, null, ipaVarB.a(bpa.f(new j210(200, 400, uz6Var2), 2)), bpa.g(uq50.o0(200, 0, uz6Var2, 2), 2).a(bpa.i(new j210(400, 200, uz6Var), 14)), null, gh5Var, wceVar, (i3 & 14) | ((i3 << 12) & 458752), 18);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) this, z, (Object) gh5Var, i2, (byte) 1);
        }
    }

    @Override // defpackage.xi3
    public long r(bev bevVar, int i2) {
        String str = bevVar.f.a.a.c;
        return uny.a(baj.Q(i2, str), baj.P(i2, str));
    }

    public void s(String str, x8g x8gVar, a8g a8gVar, e9g e9gVar, zy4 zy4Var, String str2, boolean z, viy viyVar, rk5 rk5Var, int i2) {
        int i3;
        x8g x8gVar2;
        String str3;
        zy4 zy4Var2;
        viy viyVar2;
        m8g m8gVar;
        l29 l29Var = l29.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-404913427);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(l29Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            x8gVar2 = x8gVar;
            i3 |= wceVar.h(x8gVar2) ? 256 : 128;
        } else {
            x8gVar2 = x8gVar;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.f(a8gVar.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? wceVar.h(e9gVar) : wceVar.j(e9gVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.f(zy4Var.ordinal()) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            str3 = str2;
            i3 |= wceVar.h(str3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            str3 = str2;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.i(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar.f(viyVar.ordinal()) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= wceVar.h(this) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 306783379) != 306783378)) {
            float fM680getPaddingHorizontalCollapsedD9Ej5fM = z ? zy4Var.m680getPaddingHorizontalCollapsedD9Ej5fM() : zy4Var.m683getSpaceBetweenD9Ej5fM();
            w5x w5xVarA = ub1.a(z ? zy4Var.m680getPaddingHorizontalCollapsedD9Ej5fM() : zy4Var.m681getPaddingStartD9Ej5fM(), new j210(400, z ? 200 : 0, vx9.d), "padding_animation", wceVar, 384, 8);
            float f2 = fM680getPaddingHorizontalCollapsedD9Ej5fM;
            ofj ofjVar = ofj.p;
            o7l o7lVarH0 = ut3.H0(ut3.J0(l7l.b, ((fp9) w5xVarA.getValue()).b, 0.0f, f2, 0.0f, 10), 0.0f, zy4Var.m682getPaddingVerticalD9Ej5fM(), 1);
            switch (pp3.a[a8gVar.ordinal()]) {
                case 1:
                    m8gVar = m8g.ExtraSmall;
                    break;
                case 2:
                    m8gVar = m8g.Small;
                    break;
                case 3:
                case 4:
                case 5:
                    m8gVar = m8g.Medium;
                    break;
                case 6:
                    m8gVar = m8g.Large;
                    break;
                default:
                    k530.a();
                    return;
            }
            ofjVar.a(x8gVar2, e9gVar, str3, o7lVarH0, m8gVar, l29Var, wceVar, ((i4 >> 6) & 14) | ((i4 >> 9) & SyslogConstants.LOG_ALERT) | ((i4 >> 12) & 896) | (458752 & (i4 << 12)), 0);
            zy4Var2 = zy4Var;
            viyVar2 = viyVar;
            q(!z, szr.K(-2039969159, wceVar, new pk(zy4Var2, str, viyVar2)), wceVar, ((i4 >> 21) & 896) | 48);
        } else {
            zy4Var2 = zy4Var;
            viyVar2 = viyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mp3(this, str, x8gVar, a8gVar, e9gVar, zy4Var2, str2, z, viyVar2, i2);
        }
    }

    public void t(o7l o7lVar, Function0 function0, viy viyVar, a8g a8gVar, e9g e9gVar, zy4 zy4Var, boolean z, String str, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        Function0 function1;
        wce wceVar;
        viy viyVar2;
        a8g a8gVar2;
        e9g e9gVar2;
        zy4 zy4Var2;
        boolean z2;
        x8g x8gVar = gx8.l;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(408845688);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h("") ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.i(false) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            o7lVar2 = o7lVar;
            i3 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((i2 & 24576) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        int i4 = i3 | 920322048;
        int i5 = (wceVar2.h(str) ? 4 : 2) | (wceVar2.h(this) ? 32 : 16);
        if (wceVar2.t0(i4 & 1, ((306783379 & i4) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            viy viyVar3 = viy.Size200;
            a8g a8gVar3 = a8g.MEDIUM;
            zy4 zy4Var3 = zy4.MEDIUM;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            int i6 = i4 >> 6;
            int i7 = ((i4 >> 9) & 14) | ((i4 >> 12) & SyslogConstants.LOG_ALERT);
            e9g e9gVar3 = c9g.b;
            wceVar = wceVar2;
            o("", wy8.d, x8gVar, a8gVar3, e9gVar3, zy4Var3, str, false, function1, o7lVar2, viyVar3, true, wceVar, ((i4 >> 3) & 14) | ((i4 << 9) & 7168) | (57344 & i6) | (458752 & i6) | (i6 & 3670016) | ((i5 << 21) & 29360128) | ((i4 << 18) & 234881024) | ((i4 << 15) & 1879048192), ((i4 >> 21) & 896) | i7 | ((i5 << 6) & 7168));
            a8gVar2 = a8gVar3;
            e9gVar2 = e9gVar3;
            zy4Var2 = zy4Var3;
            viyVar2 = viyVar3;
            z2 = true;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            viyVar2 = viyVar;
            a8gVar2 = a8gVar;
            e9gVar2 = e9gVar;
            zy4Var2 = zy4Var;
            z2 = z;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mp3(this, o7lVar, function0, viyVar2, a8gVar2, e9gVar2, zy4Var2, z2, str, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0125  */
    /* JADX WARN: Code duplicated, block: B:79:0x0138  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public void u(boolean z, Function0 function0, o7l o7lVar, boolean z2, i42 i42Var, twr twrVar, boolean z3, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int i6;
        boolean z4;
        int i7;
        boolean z5;
        wce wceVar;
        i42 i42Var2;
        twr twrVar2;
        o7l o7lVar3;
        boolean z6;
        boolean z7;
        f6s f6sVarE;
        o7l o7lVar4;
        twr twrVarK;
        int i8;
        o7l o7lVar5;
        i42 i42Var3;
        int i9;
        boolean z8;
        twr twrVar3;
        boolean z9;
        int i10;
        int i11;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(927754662);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.i(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.j(function0) ? 32 : 16;
        }
        int i12 = i3 & 4;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 256 : 128;
            }
            i5 = i4 | 27648;
            if ((196608 & i2) == 0) {
                i5 = 93184 | i4;
            }
            i6 = i3 & 64;
            if (i6 != 0) {
                if ((1572864 & i2) == 0) {
                    z4 = z3;
                    if (wceVar2.i(z4)) {
                        i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i7 = 524288;
                    }
                    i5 |= i7;
                }
                if ((12582912 & i2) == 0) {
                    if (wceVar2.j(gh5Var)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((100663296 & i2) == 0) {
                    if (wceVar2.h(this)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i5 |= i10;
                }
                if ((38347923 & i5) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i5 & 1, z5)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0 || wceVar2.R()) {
                        if (i12 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        i42 i42Var4 = al6.b;
                        twrVarK = qej.K(wceVar2);
                        i8 = i5 & (-458753);
                        o7lVar5 = o7lVar4;
                        i42Var3 = i42Var4;
                        if (i6 != 0) {
                            i9 = i8;
                            twrVar3 = twrVarK;
                            z9 = true;
                            z8 = true;
                        } else {
                            i9 = i8;
                            z8 = z4;
                            twrVar3 = twrVarK;
                            z9 = true;
                        }
                    } else {
                        wceVar2.w0();
                        i9 = i5 & (-458753);
                        z9 = z2;
                        i42Var3 = i42Var;
                        twrVar3 = twrVar;
                        o7lVar5 = o7lVar2;
                        z8 = z4;
                    }
                    wceVar2.x();
                    int i13 = (i9 & 14) | 24576 | (i9 & SyslogConstants.LOG_ALERT) | (i9 & 896) | (i9 & 7168);
                    int i14 = i9 << 3;
                    wceVar = wceVar2;
                    p(z, function0, o7lVar5, z9, false, i42Var3, twrVar3, z8, gh5Var, wceVar, i13 | (458752 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), 0);
                    o7lVar3 = o7lVar5;
                    z7 = z9;
                    i42Var2 = i42Var3;
                    twrVar2 = twrVar3;
                    z6 = z8;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    i42Var2 = i42Var;
                    twrVar2 = twrVar;
                    o7lVar3 = o7lVar2;
                    z6 = z4;
                    z7 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new rwr(this, z, function0, o7lVar3, z7, i42Var2, twrVar2, z6, gh5Var, i2, i3, (byte) 1);
                }
            }
            i5 |= 1572864;
            z4 = z3;
            if ((12582912 & i2) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((100663296 & i2) == 0) {
                if (wceVar2.h(this)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i5 |= i10;
            }
            if ((38347923 & i5) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar2.t0(i5 & 1, z5)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    i42 i42Var5 = al6.b;
                    twrVarK = qej.K(wceVar2);
                    i8 = i5 & (-458753);
                    o7lVar5 = o7lVar4;
                    i42Var3 = i42Var5;
                    if (i6 != 0) {
                        i9 = i8;
                        twrVar3 = twrVarK;
                        z9 = true;
                        z8 = true;
                    } else {
                        i9 = i8;
                        z8 = z4;
                        twrVar3 = twrVarK;
                        z9 = true;
                    }
                } else {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    i42 i42Var6 = al6.b;
                    twrVarK = qej.K(wceVar2);
                    i8 = i5 & (-458753);
                    o7lVar5 = o7lVar4;
                    i42Var3 = i42Var6;
                    if (i6 != 0) {
                        i9 = i8;
                        twrVar3 = twrVarK;
                        z9 = true;
                        z8 = true;
                    } else {
                        i9 = i8;
                        z8 = z4;
                        twrVar3 = twrVarK;
                        z9 = true;
                    }
                }
                wceVar2.x();
                int i15 = (i9 & 14) | 24576 | (i9 & SyslogConstants.LOG_ALERT) | (i9 & 896) | (i9 & 7168);
                int i16 = i9 << 3;
                wceVar = wceVar2;
                p(z, function0, o7lVar5, z9, false, i42Var3, twrVar3, z8, gh5Var, wceVar, i15 | (458752 & i16) | (29360128 & i16) | (234881024 & i16) | (i16 & 1879048192), 0);
                o7lVar3 = o7lVar5;
                z7 = z9;
                i42Var2 = i42Var3;
                twrVar2 = twrVar3;
                z6 = z8;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                i42Var2 = i42Var;
                twrVar2 = twrVar;
                o7lVar3 = o7lVar2;
                z6 = z4;
                z7 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rwr(this, z, function0, o7lVar3, z7, i42Var2, twrVar2, z6, gh5Var, i2, i3, (byte) 1);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i5 = i4 | 27648;
        if ((196608 & i2) == 0) {
            i5 = 93184 | i4;
        }
        i6 = i3 & 64;
        if (i6 != 0) {
            if ((1572864 & i2) == 0) {
                z4 = z3;
                if (wceVar2.i(z4)) {
                    i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            }
            if ((12582912 & i2) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((100663296 & i2) == 0) {
                if (wceVar2.h(this)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i5 |= i10;
            }
            if ((38347923 & i5) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar2.t0(i5 & 1, z5)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    i42 i42Var7 = al6.b;
                    twrVarK = qej.K(wceVar2);
                    i8 = i5 & (-458753);
                    o7lVar5 = o7lVar4;
                    i42Var3 = i42Var7;
                    if (i6 != 0) {
                        i9 = i8;
                        twrVar3 = twrVarK;
                        z9 = true;
                        z8 = true;
                    } else {
                        i9 = i8;
                        z8 = z4;
                        twrVar3 = twrVarK;
                        z9 = true;
                    }
                } else {
                    if (i12 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    i42 i42Var8 = al6.b;
                    twrVarK = qej.K(wceVar2);
                    i8 = i5 & (-458753);
                    o7lVar5 = o7lVar4;
                    i42Var3 = i42Var8;
                    if (i6 != 0) {
                        i9 = i8;
                        twrVar3 = twrVarK;
                        z9 = true;
                        z8 = true;
                    } else {
                        i9 = i8;
                        z8 = z4;
                        twrVar3 = twrVarK;
                        z9 = true;
                    }
                }
                wceVar2.x();
                int i17 = (i9 & 14) | 24576 | (i9 & SyslogConstants.LOG_ALERT) | (i9 & 896) | (i9 & 7168);
                int i18 = i9 << 3;
                wceVar = wceVar2;
                p(z, function0, o7lVar5, z9, false, i42Var3, twrVar3, z8, gh5Var, wceVar, i17 | (458752 & i18) | (29360128 & i18) | (234881024 & i18) | (i18 & 1879048192), 0);
                o7lVar3 = o7lVar5;
                z7 = z9;
                i42Var2 = i42Var3;
                twrVar2 = twrVar3;
                z6 = z8;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                i42Var2 = i42Var;
                twrVar2 = twrVar;
                o7lVar3 = o7lVar2;
                z6 = z4;
                z7 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rwr(this, z, function0, o7lVar3, z7, i42Var2, twrVar2, z6, gh5Var, i2, i3, (byte) 1);
            }
        }
        i5 |= 1572864;
        z4 = z3;
        if ((12582912 & i2) == 0) {
            if (wceVar2.j(gh5Var)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        if ((100663296 & i2) == 0) {
            if (wceVar2.h(this)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i5 |= i10;
        }
        if ((38347923 & i5) != 38347922) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar2.t0(i5 & 1, z5)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                i42 i42Var9 = al6.b;
                twrVarK = qej.K(wceVar2);
                i8 = i5 & (-458753);
                o7lVar5 = o7lVar4;
                i42Var3 = i42Var9;
                if (i6 != 0) {
                    i9 = i8;
                    twrVar3 = twrVarK;
                    z9 = true;
                    z8 = true;
                } else {
                    i9 = i8;
                    z8 = z4;
                    twrVar3 = twrVarK;
                    z9 = true;
                }
            } else {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                i42 i42Var10 = al6.b;
                twrVarK = qej.K(wceVar2);
                i8 = i5 & (-458753);
                o7lVar5 = o7lVar4;
                i42Var3 = i42Var10;
                if (i6 != 0) {
                    i9 = i8;
                    twrVar3 = twrVarK;
                    z9 = true;
                    z8 = true;
                } else {
                    i9 = i8;
                    z8 = z4;
                    twrVar3 = twrVarK;
                    z9 = true;
                }
            }
            wceVar2.x();
            int i19 = (i9 & 14) | 24576 | (i9 & SyslogConstants.LOG_ALERT) | (i9 & 896) | (i9 & 7168);
            int i110 = i9 << 3;
            wceVar = wceVar2;
            p(z, function0, o7lVar5, z9, false, i42Var3, twrVar3, z8, gh5Var, wceVar, i19 | (458752 & i110) | (29360128 & i110) | (234881024 & i110) | (i110 & 1879048192), 0);
            o7lVar3 = o7lVar5;
            z7 = z9;
            i42Var2 = i42Var3;
            twrVar2 = twrVar3;
            z6 = z8;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            i42Var2 = i42Var;
            twrVar2 = twrVar;
            o7lVar3 = o7lVar2;
            z6 = z4;
            z7 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rwr(this, z, function0, o7lVar3, z7, i42Var2, twrVar2, z6, gh5Var, i2, i3, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0131  */
    /* JADX WARN: Code duplicated, block: B:107:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0157  */
    /* JADX WARN: Code duplicated, block: B:116:0x015e  */
    /* JADX WARN: Code duplicated, block: B:123:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x017e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0181  */
    /* JADX WARN: Code duplicated, block: B:127:0x0184  */
    /* JADX WARN: Code duplicated, block: B:128:0x0187  */
    /* JADX WARN: Code duplicated, block: B:130:0x018b  */
    /* JADX WARN: Code duplicated, block: B:131:0x018e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0192  */
    /* JADX WARN: Code duplicated, block: B:134:0x0195  */
    /* JADX WARN: Code duplicated, block: B:137:0x019d  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:141:0x021d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0234  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    public void v(final x8g x8gVar, final String str, final boolean z, o7l o7lVar, final Function0 function0, viy viyVar, a8g a8gVar, e9g e9gVar, final zy4 zy4Var, boolean z2, float f2, ufx ufxVar, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        boolean z3;
        o7l o7lVar2;
        Function0 function1;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        int iOrdinal2;
        int i8;
        int i9;
        boolean zJ;
        int i10;
        int i11;
        ufx ufxVar2;
        int i12;
        int i13;
        boolean z4;
        wce wceVar;
        final viy viyVar2;
        final a8g a8gVar2;
        final float f3;
        final ufx ufxVar3;
        final o7l o7lVar3;
        final e9g e9gVar2;
        final boolean z5;
        f6s f6sVarE;
        o7l o7lVar4;
        viy viyVar3;
        a8g a8gVar3;
        e9g e9gVar3;
        float f4;
        ufx ufxVar4;
        boolean z6;
        int i14;
        int i15;
        str.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(739987223);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(x8gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z3 = z;
            i4 |= wceVar2.i(z3) ? 256 : 128;
        } else {
            z3 = z;
        }
        int i16 = i3 & 8;
        if (i16 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                function1 = function0;
                if (wceVar2.j(function1)) {
                    i15 = 16384;
                } else {
                    i15 = 8192;
                }
                i4 |= i15;
            } else {
                function1 = function0;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (viyVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = viyVar.ordinal();
                }
                if (wceVar2.f(iOrdinal)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i6;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (a8gVar == null) {
                    iOrdinal2 = -1;
                } else {
                    iOrdinal2 = a8gVar.ordinal();
                }
                if (wceVar2.f(iOrdinal2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if ((i2 & 16777216) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i2 & 100663296) == 0) {
                if (wceVar2.f(zy4Var != null ? zy4Var.ordinal() : -1)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i4 |= i14;
            }
            i11 = i4 | 805306368;
            if ((i3 & 4096) == 0) {
                ufxVar2 = ufxVar;
                int i17 = wceVar2.h(ufxVar2) ? 256 : 128;
                int i18 = 54 | i17;
                if (wceVar2.h(this)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i13 = i18 | i12;
                if ((i11 & 306783379) == 306783378 || (i13 & 1171) != 1170) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar2.t0(i11 & 1, z4)) {
                    wceVar2.y0();
                    if ((i2 & 1) != 0 || wceVar2.R()) {
                        if (i16 != 0) {
                            o7lVar4 = l7l.b;
                        } else {
                            o7lVar4 = o7lVar2;
                        }
                        if (i5 != 0) {
                            viyVar3 = viy.Size200;
                        } else {
                            viyVar3 = viyVar;
                        }
                        if (i7 != 0) {
                            a8gVar3 = a8g.MEDIUM;
                        } else {
                            a8gVar3 = a8gVar;
                        }
                        if (i9 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        f4 = 4.0f;
                        if ((i3 & 4096) != 0) {
                            mx8 mx8Var = zfx.a;
                            i13 &= -897;
                            ufxVar4 = py8.d;
                        } else {
                            ufxVar4 = ufxVar2;
                        }
                        z6 = true;
                    } else {
                        wceVar2.w0();
                        if ((i3 & 4096) != 0) {
                            i13 &= -897;
                        }
                        viyVar3 = viyVar;
                        a8gVar3 = a8gVar;
                        e9gVar3 = e9gVar;
                        z6 = z2;
                        ufxVar4 = ufxVar2;
                        o7lVar4 = o7lVar2;
                        f4 = f2;
                    }
                    wceVar2.x();
                    o7l o7lVarX = isg.X(o7lVar4, f4, pwt.a, false, 28);
                    mx8 mx8Var2 = zfx.a;
                    l29 l29Var = l29.d;
                    int i19 = i11 >> 6;
                    wceVar = wceVar2;
                    o(str, ufxVar4, x8gVar, a8gVar3, e9gVar3, zy4Var, null, z3, function1, o7lVarX, viyVar3, z6, wceVar, ((i11 >> 3) & 14) | (i13 & 896) | ((i11 << 9) & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016) | 12582912 | ((i11 << 18) & 234881024) | ((i11 << 15) & 1879048192), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 21) & 896) | (i13 & 7168));
                    o7lVar3 = o7lVar4;
                    f3 = f4;
                    ufxVar3 = ufxVar4;
                    a8gVar2 = a8gVar3;
                    e9gVar2 = e9gVar3;
                    viyVar2 = viyVar3;
                    z5 = z6;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    viyVar2 = viyVar;
                    a8gVar2 = a8gVar;
                    f3 = f2;
                    ufxVar3 = ufxVar2;
                    o7lVar3 = o7lVar2;
                    e9gVar2 = e9gVar;
                    z5 = z2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: np3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i2 | 1);
                            this.b.v(x8gVar, str, z, o7lVar3, function0, viyVar2, a8gVar2, e9gVar2, zy4Var, z5, f3, ufxVar3, (rk5) obj, iI0, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            ufxVar2 = ufxVar;
            int i110 = 54 | i17;
            if (wceVar2.h(this)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i13 = i110 | i12;
            if ((i11 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i11 & 1, z4)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        viyVar3 = viy.Size200;
                    } else {
                        viyVar3 = viyVar;
                    }
                    if (i7 != 0) {
                        a8gVar3 = a8g.MEDIUM;
                    } else {
                        a8gVar3 = a8gVar;
                    }
                    if (i9 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    f4 = 4.0f;
                    if ((i3 & 4096) != 0) {
                        mx8 mx8Var3 = zfx.a;
                        i13 &= -897;
                        ufxVar4 = py8.d;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    z6 = true;
                } else {
                    if (i16 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        viyVar3 = viy.Size200;
                    } else {
                        viyVar3 = viyVar;
                    }
                    if (i7 != 0) {
                        a8gVar3 = a8g.MEDIUM;
                    } else {
                        a8gVar3 = a8gVar;
                    }
                    if (i9 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    f4 = 4.0f;
                    if ((i3 & 4096) != 0) {
                        mx8 mx8Var4 = zfx.a;
                        i13 &= -897;
                        ufxVar4 = py8.d;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    z6 = true;
                }
                wceVar2.x();
                o7l o7lVarX2 = isg.X(o7lVar4, f4, pwt.a, false, 28);
                mx8 mx8Var5 = zfx.a;
                l29 l29Var2 = l29.d;
                int i111 = i11 >> 6;
                wceVar = wceVar2;
                o(str, ufxVar4, x8gVar, a8gVar3, e9gVar3, zy4Var, null, z3, function1, o7lVarX2, viyVar3, z6, wceVar, ((i11 >> 3) & 14) | (i13 & 896) | ((i11 << 9) & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016) | 12582912 | ((i11 << 18) & 234881024) | ((i11 << 15) & 1879048192), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 21) & 896) | (i13 & 7168));
                o7lVar3 = o7lVar4;
                f3 = f4;
                ufxVar3 = ufxVar4;
                a8gVar2 = a8gVar3;
                e9gVar2 = e9gVar3;
                viyVar2 = viyVar3;
                z5 = z6;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                viyVar2 = viyVar;
                a8gVar2 = a8gVar;
                f3 = f2;
                ufxVar3 = ufxVar2;
                o7lVar3 = o7lVar2;
                e9gVar2 = e9gVar;
                z5 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: np3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.v(x8gVar, str, z, o7lVar3, function0, viyVar2, a8gVar2, e9gVar2, zy4Var, z5, f3, ufxVar3, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        o7lVar2 = o7lVar;
        if ((i2 & 24576) == 0) {
            function1 = function0;
            if (wceVar2.j(function1)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i4 |= i15;
        } else {
            function1 = function0;
        }
        i5 = i3 & 32;
        if (i5 != 0) {
            i4 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (viyVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = viyVar.ordinal();
            }
            if (wceVar2.f(iOrdinal)) {
                i6 = 131072;
            } else {
                i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i6;
        }
        i7 = i3 & 64;
        if (i7 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (a8gVar == null) {
                iOrdinal2 = -1;
            } else {
                iOrdinal2 = a8gVar.ordinal();
            }
            if (wceVar2.f(iOrdinal2)) {
                i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i8 = 524288;
            }
            i4 |= i8;
        }
        i9 = i3 & 128;
        if (i9 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if ((i2 & 16777216) == 0) {
                zJ = wceVar2.h(e9gVar);
            } else {
                zJ = wceVar2.j(e9gVar);
            }
            if (zJ) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i4 |= i10;
        }
        if ((i2 & 100663296) == 0) {
            if (wceVar2.f(zy4Var != null ? zy4Var.ordinal() : -1)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i4 |= i14;
        }
        i11 = i4 | 805306368;
        if ((i3 & 4096) == 0) {
            ufxVar2 = ufxVar;
            if (wceVar2.h(ufxVar2)) {
            }
            int i112 = 54 | i17;
            if (wceVar2.h(this)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i13 = i112 | i12;
            if ((i11 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (wceVar2.t0(i11 & 1, z4)) {
                wceVar2.y0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        viyVar3 = viy.Size200;
                    } else {
                        viyVar3 = viyVar;
                    }
                    if (i7 != 0) {
                        a8gVar3 = a8g.MEDIUM;
                    } else {
                        a8gVar3 = a8gVar;
                    }
                    if (i9 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    f4 = 4.0f;
                    if ((i3 & 4096) != 0) {
                        mx8 mx8Var6 = zfx.a;
                        i13 &= -897;
                        ufxVar4 = py8.d;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    z6 = true;
                } else {
                    if (i16 != 0) {
                        o7lVar4 = l7l.b;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        viyVar3 = viy.Size200;
                    } else {
                        viyVar3 = viyVar;
                    }
                    if (i7 != 0) {
                        a8gVar3 = a8g.MEDIUM;
                    } else {
                        a8gVar3 = a8gVar;
                    }
                    if (i9 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    f4 = 4.0f;
                    if ((i3 & 4096) != 0) {
                        mx8 mx8Var7 = zfx.a;
                        i13 &= -897;
                        ufxVar4 = py8.d;
                    } else {
                        ufxVar4 = ufxVar2;
                    }
                    z6 = true;
                }
                wceVar2.x();
                o7l o7lVarX3 = isg.X(o7lVar4, f4, pwt.a, false, 28);
                mx8 mx8Var8 = zfx.a;
                l29 l29Var3 = l29.d;
                int i113 = i11 >> 6;
                wceVar = wceVar2;
                o(str, ufxVar4, x8gVar, a8gVar3, e9gVar3, zy4Var, null, z3, function1, o7lVarX3, viyVar3, z6, wceVar, ((i11 >> 3) & 14) | (i13 & 896) | ((i11 << 9) & 7168) | (57344 & i113) | (458752 & i113) | (i113 & 3670016) | 12582912 | ((i11 << 18) & 234881024) | ((i11 << 15) & 1879048192), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 21) & 896) | (i13 & 7168));
                o7lVar3 = o7lVar4;
                f3 = f4;
                ufxVar3 = ufxVar4;
                a8gVar2 = a8gVar3;
                e9gVar2 = e9gVar3;
                viyVar2 = viyVar3;
                z5 = z6;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                viyVar2 = viyVar;
                a8gVar2 = a8gVar;
                f3 = f2;
                ufxVar3 = ufxVar2;
                o7lVar3 = o7lVar2;
                e9gVar2 = e9gVar;
                z5 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: np3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.v(x8gVar, str, z, o7lVar3, function0, viyVar2, a8gVar2, e9gVar2, zy4Var, z5, f3, ufxVar3, (rk5) obj, iI0, i3);
                        return Unit.a;
                    }
                };
            }
        }
        ufxVar2 = ufxVar;
        int i114 = 54 | i17;
        if (wceVar2.h(this)) {
            i12 = 2048;
        } else {
            i12 = 1024;
        }
        i13 = i114 | i12;
        if ((i11 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (wceVar2.t0(i11 & 1, z4)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i16 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    viyVar3 = viy.Size200;
                } else {
                    viyVar3 = viyVar;
                }
                if (i7 != 0) {
                    a8gVar3 = a8g.MEDIUM;
                } else {
                    a8gVar3 = a8gVar;
                }
                if (i9 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                f4 = 4.0f;
                if ((i3 & 4096) != 0) {
                    mx8 mx8Var9 = zfx.a;
                    i13 &= -897;
                    ufxVar4 = py8.d;
                } else {
                    ufxVar4 = ufxVar2;
                }
                z6 = true;
            } else {
                if (i16 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    viyVar3 = viy.Size200;
                } else {
                    viyVar3 = viyVar;
                }
                if (i7 != 0) {
                    a8gVar3 = a8g.MEDIUM;
                } else {
                    a8gVar3 = a8gVar;
                }
                if (i9 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                f4 = 4.0f;
                if ((i3 & 4096) != 0) {
                    mx8 mx8Var10 = zfx.a;
                    i13 &= -897;
                    ufxVar4 = py8.d;
                } else {
                    ufxVar4 = ufxVar2;
                }
                z6 = true;
            }
            wceVar2.x();
            o7l o7lVarX4 = isg.X(o7lVar4, f4, pwt.a, false, 28);
            mx8 mx8Var11 = zfx.a;
            l29 l29Var4 = l29.d;
            int i115 = i11 >> 6;
            wceVar = wceVar2;
            o(str, ufxVar4, x8gVar, a8gVar3, e9gVar3, zy4Var, null, z3, function1, o7lVarX4, viyVar3, z6, wceVar, ((i11 >> 3) & 14) | (i13 & 896) | ((i11 << 9) & 7168) | (57344 & i115) | (458752 & i115) | (i115 & 3670016) | 12582912 | ((i11 << 18) & 234881024) | ((i11 << 15) & 1879048192), ((i11 >> 12) & SyslogConstants.LOG_ALERT) | ((i11 >> 21) & 896) | (i13 & 7168));
            o7lVar3 = o7lVar4;
            f3 = f4;
            ufxVar3 = ufxVar4;
            a8gVar2 = a8gVar3;
            e9gVar2 = e9gVar3;
            viyVar2 = viyVar3;
            z5 = z6;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            viyVar2 = viyVar;
            a8gVar2 = a8gVar;
            f3 = f2;
            ufxVar3 = ufxVar2;
            o7lVar3 = o7lVar2;
            e9gVar2 = e9gVar;
            z5 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: np3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    this.b.v(x8gVar, str, z, o7lVar3, function0, viyVar2, a8gVar2, e9gVar2, zy4Var, z5, f3, ufxVar3, (rk5) obj, iI0, i3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public void w(boolean z, Function0 function0, o7l o7lVar, boolean z2, i42 i42Var, twr twrVar, boolean z3, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        i42 i42Var2;
        int i5;
        boolean z4;
        wce wceVar;
        boolean z5;
        twr twrVar2;
        boolean z6;
        i42 i42Var3;
        f6s f6sVarE;
        int i6;
        twr twrVarK;
        boolean z7;
        boolean z8;
        int i7;
        int i8;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-618870777);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.i(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        int i9 = i4 | 3072;
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                i42Var2 = i42Var;
                i9 |= wceVar2.h(i42Var2) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                i9 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i5 = i9 | 1572864;
            if ((12582912 & i2) == 0) {
                if (wceVar2.j(gh5Var)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i5 |= i8;
            }
            if ((100663296 & i2) == 0) {
                if (wceVar2.h(this)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i5 |= i7;
            }
            if ((38347923 & i5) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar2.t0(i5 & 1, z4)) {
                wceVar2.y0();
                if ((i2 & 1) != 0 || wceVar2.R()) {
                    if (i10 != 0) {
                        i42Var2 = al6.b;
                    }
                    i6 = i5 & (-458753);
                    twrVarK = qej.K(wceVar2);
                    z7 = true;
                    z8 = true;
                } else {
                    wceVar2.w0();
                    i6 = i5 & (-458753);
                    z7 = z2;
                    twrVarK = twrVar;
                    z8 = z3;
                }
                i42 i42Var4 = i42Var2;
                wceVar2.x();
                int i11 = (i6 & 14) | 24576 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168);
                int i12 = i6 << 3;
                wceVar = wceVar2;
                p(z, function0, o7lVar, z7, true, i42Var4, twrVarK, z8, gh5Var, wceVar, i11 | (458752 & i12) | (29360128 & i12) | (234881024 & i12) | (i12 & 1879048192), 0);
                z5 = z7;
                i42Var3 = i42Var4;
                twrVar2 = twrVarK;
                z6 = z8;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                z5 = z2;
                twrVar2 = twrVar;
                z6 = z3;
                i42Var3 = i42Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new rwr(this, z, function0, o7lVar, z5, i42Var3, twrVar2, z6, gh5Var, i2, i3, (byte) 0);
            }
        }
        i9 = i4 | 27648;
        i42Var2 = i42Var;
        if ((196608 & i2) == 0) {
            i9 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        i5 = i9 | 1572864;
        if ((12582912 & i2) == 0) {
            if (wceVar2.j(gh5Var)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i5 |= i8;
        }
        if ((100663296 & i2) == 0) {
            if (wceVar2.h(this)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i5 |= i7;
        }
        if ((38347923 & i5) != 38347922) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar2.t0(i5 & 1, z4)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    i42Var2 = al6.b;
                }
                i6 = i5 & (-458753);
                twrVarK = qej.K(wceVar2);
                z7 = true;
                z8 = true;
            } else {
                if (i10 != 0) {
                    i42Var2 = al6.b;
                }
                i6 = i5 & (-458753);
                twrVarK = qej.K(wceVar2);
                z7 = true;
                z8 = true;
            }
            i42 i42Var5 = i42Var2;
            wceVar2.x();
            int i13 = (i6 & 14) | 24576 | (i6 & SyslogConstants.LOG_ALERT) | (i6 & 896) | (i6 & 7168);
            int i14 = i6 << 3;
            wceVar = wceVar2;
            p(z, function0, o7lVar, z7, true, i42Var5, twrVarK, z8, gh5Var, wceVar, i13 | (458752 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), 0);
            z5 = z7;
            i42Var3 = i42Var5;
            twrVar2 = twrVarK;
            z6 = z8;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            z5 = z2;
            twrVar2 = twrVar;
            z6 = z3;
            i42Var3 = i42Var2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rwr(this, z, function0, o7lVar, z5, i42Var3, twrVar2, z6, gh5Var, i2, i3, (byte) 0);
        }
    }

    public void x(boolean z, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-910694097);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar.i(z) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            j740.g(z, null, bpa.e(null, null, 13).a(bpa.f(uq50.o0(250, 0, null, 6), 2)), bpa.l(null, null, 13).a(bpa.g(uq50.o0(250, 0, null, 6), 2)), null, szr.K(-2124372473, wceVar, new l9(gh5Var, (byte) 5)), wceVar, (i3 & 14) | 200064, 18);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) this, z, (Object) gh5Var, i2, (byte) 4);
        }
    }

    public void z(final tfg tfgVar, final boolean z, final Integer num, final Function0 function0, final Function1 function1, final Function2 function2, final Function0 function3, final o7l o7lVar, rk5 rk5Var, final int i2) {
        int i3;
        Function1 function4;
        final Function2 function5;
        final Function0 function6;
        boolean z2;
        Function0 function7;
        f6s f6sVarE;
        Function2 function8;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1209561343);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(num) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function4 = function1;
            i3 |= wceVar.j(function4) ? 16384 : 8192;
        } else {
            function4 = function1;
        }
        if ((196608 & i2) == 0) {
            function5 = function2;
            i3 |= wceVar.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function5 = function2;
        }
        if ((1572864 & i2) == 0) {
            function6 = function3;
            i3 |= wceVar.j(function6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function6 = function3;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            if (tfgVar.b.isEmpty()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                final Function1 function9 = function4;
                function8 = new Function2(this) { // from class: zth
                    public final /* synthetic */ fb20 c;

                    {
                        this.c = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = b;
                        int i5 = i2;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                this.c.z(tfgVar, z, num, function0, function9, function5, function6, o7lVar, (rk5) obj, p45.i0(i5 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                this.c.z(tfgVar, z, num, function0, function9, function5, function6, o7lVar, (rk5) obj, p45.i0(i5 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                z2 = z;
                function7 = function0;
                zfx.b.getClass();
                owt owtVarB = pwt.b(y29.o);
                o7l o7lVarI = hzg.i(yg8.n(isg.X(o7lVar, 8.0f, owtVarB, false, 28), py8.d.d(wceVar), owtVarB), owtVarB);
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
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                gh5 gh5VarK = szr.K(988177477, wceVar, new zw(function7, (byte) 18));
                fb20 fb20Var = j;
                fb20Var.x(!z2, gh5VarK, wceVar, 432);
                fb20Var.x(z2, szr.K(-1465062802, wceVar, new mb(tfgVar, num, function1, function2, function3)), wceVar, ((i4 >> 3) & 14) | 432);
                wceVar.w(true);
            }
            f6sVarE.d = function8;
        }
        z2 = z;
        function7 = function0;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            final boolean z3 = z2;
            final Function0 function10 = function7;
            function8 = new Function2(this) { // from class: zth
                public final /* synthetic */ fb20 c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b3 = b2;
                    int i5 = i2;
                    switch (b3) {
                        case 0:
                            ((Integer) obj2).getClass();
                            this.c.z(tfgVar, z3, num, function10, function1, function2, function3, o7lVar, (rk5) obj, p45.i0(i5 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            this.c.z(tfgVar, z3, num, function10, function1, function2, function3, o7lVar, (rk5) obj, p45.i0(i5 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function8;
        }
    }

    public /* synthetic */ fb20(byte b) {
        this.b = b;
    }

    @Override // defpackage.xc3
    public void i() {
    }

    @Override // defpackage.xc3
    public void b(int i2) {
    }
}
