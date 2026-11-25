package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Base64;
import androidx.compose.foundation.b;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.e;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.google.android.gms.internal.ads.zzauj;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.extension.compose.annotation.IconImage;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e0t implements tl6, sv5, sg5, nfy, pox, kax, hb3 {
    public static Boolean c;
    public static vhj m;
    public static s1s t;
    public static Cipher y;
    public static final e0t b = new e0t();
    public static final e0t d = new e0t();
    public static final e0t e = new e0t();
    public static final e0t f = new e0t();
    public static final e0t g = new e0t();
    public static final e0t h = new e0t();
    public static final e0t i = new e0t();
    public static final e0t j = new e0t();
    public static final e0t k = new e0t();
    public static final e0t l = new e0t();
    public static final e0t n = new e0t();
    public static final e0t o = new e0t();
    public static final e0t p = new e0t();
    public static final e0t q = new e0t();
    public static final e0t r = new e0t();
    public static final e0t s = new e0t();
    public static final e0t u = new e0t();
    public static final e0t v = new e0t();
    public static final e0t w = new e0t();
    public static final e0t x = new e0t();
    public static final Object z = new Object();
    public static final Object A = new Object();
    public static final /* synthetic */ e0t B = new e0t();

    public static ArrayList F() {
        rzk qzkVar;
        gkq[] gkqVarArrValues = gkq.values();
        ArrayList<hkq> arrayList = new ArrayList();
        for (gkq gkqVar : gkqVarArrValues) {
            oz4.w(arrayList, gkqVar.getSectionList());
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (hkq hkqVar : arrayList) {
            if (hkqVar != null) {
                if (hkqVar instanceof fkq) {
                    qzkVar = new pzk((fkq) hkqVar, false);
                } else if (hkqVar instanceof gkq) {
                    qzkVar = new qzk((gkq) hkqVar);
                }
                arrayList2.add(qzkVar);
            }
            k530.a();
            return null;
        }
        return arrayList2;
    }

    public static boolean M(b40 b40Var) {
        pbk pbkVarC = cv5.c(b40Var, null);
        return (pbkVarC != null ? pbkVarC.a : 0.0d) > 161.0d;
    }

    public static String R(byte[] bArr, byte[] bArr2) throws zzauj {
        byte[] bArrDoFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (z) {
                T().init(1, secretKeySpec, (SecureRandom) null);
                bArrDoFinal = T().doFinal(bArr2);
                iv = T().getIV();
            }
            int length2 = bArrDoFinal.length + iv.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(iv).put(bArrDoFinal);
            byteBufferAllocate.flip();
            byte[] bArr3 = new byte[length2];
            byteBufferAllocate.get(bArr3);
            return Base64.encodeToString(bArr3, 2);
        } catch (InvalidKeyException e2) {
            throw new zzauj(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new zzauj(e3);
        } catch (BadPaddingException e4) {
            throw new zzauj(e4);
        } catch (IllegalBlockSizeException e5) {
            throw new zzauj(e5);
        } catch (NoSuchPaddingException e6) {
            throw new zzauj(e6);
        }
    }

    public static byte[] S(String str, byte[] bArr) throws zzauj {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode.length == 0 && str.length() > 0) {
                throw new IllegalArgumentException("Unable to decode ".concat(str));
            }
            int length2 = bArrDecode.length;
            if (length2 <= 16) {
                throw new zzauj();
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrDecode);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (z) {
                T().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = T().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e2) {
            throw new zzauj(e2);
        } catch (InvalidAlgorithmParameterException e3) {
            throw new zzauj(e3);
        } catch (InvalidKeyException e4) {
            throw new zzauj(e4);
        } catch (NoSuchAlgorithmException e5) {
            throw new zzauj(e5);
        } catch (BadPaddingException e6) {
            throw new zzauj(e6);
        } catch (IllegalBlockSizeException e7) {
            throw new zzauj(e7);
        } catch (NoSuchPaddingException e8) {
            throw new zzauj(e8);
        }
    }

    public static final Cipher T() {
        Cipher cipher;
        synchronized (A) {
            try {
                cipher = y;
                if (cipher == null) {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    y = cipher;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    public void A(final int i2, final int i3, final float f2, o7l o7lVar, ufx ufxVar, rk5 rk5Var, final int i4) {
        final o7l o7lVar2;
        final ufx ufxVar2;
        ufx ufxVar3;
        int i5;
        o7l o7lVar3;
        float f3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(490746546);
        int i6 = i4 | (wceVar.f(i2) ? 32 : 16) | (wceVar.f(i3) ? 256 : 128) | (wceVar.e(f2) ? 2048 : 1024) | 90112;
        byte b2 = 1;
        if (wceVar.t0(i6 & 1, (74899 & i6) != 74898)) {
            wceVar.y0();
            if ((i4 & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                ufxVar3 = my8.d;
                i5 = i6 & (-458753);
                o7lVar3 = l7l.b;
            } else {
                wceVar.w0();
                ufxVar3 = ufxVar;
                i5 = i6 & (-458753);
                o7lVar3 = o7lVar;
            }
            wceVar.x();
            o7l o7lVarE = phw.e(o7lVar3, 1.0f);
            boolean z2 = ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((i5 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new uyo(i3, i2, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarE, false, (Function1) objO0);
            idu iduVarA = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(1680637040);
            int i7 = 0;
            while (i7 < i2) {
                boolean z3 = i7 < i3;
                boolean z4 = i7 == i3;
                if (z3) {
                    f3 = 1.0f;
                } else {
                    f3 = z4 ? f2 : 0.0f;
                }
                ufx ufxVar4 = ufxVar3;
                o.B(ufxVar4, f3, null, wceVar, 196662);
                i7++;
                ufxVar3 = ufxVar4;
            }
            wceVar.w(false);
            wceVar.w(true);
            ufxVar2 = ufxVar3;
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            ufxVar2 = ufxVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(i2, i3, f2, o7lVar2, ufxVar2, i4) { // from class: vyo
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;
                public final /* synthetic */ float e;
                public final /* synthetic */ o7l f;
                public final /* synthetic */ ufx g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(7);
                    this.b.A(this.c, this.d, this.e, this.f, this.g, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public void B(ufx ufxVar, float f2, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        float f3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-130176380);
        int i4 = i2 & 6;
        kdu kduVar = kdu.a;
        if (i4 == 0) {
            i3 = (wceVar.h(kduVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(true) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(ufxVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            f3 = f2;
            i3 |= wceVar.e(f3) ? 2048 : 1024;
        } else {
            f3 = f2;
        }
        int i5 = i3 | 24576;
        if (wceVar.t0(i5 & 1, (i5 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(phw.g(kduVar.a(1.0f, l7lVar, true), 3.0f), pwt.a(50));
            int i6 = (i5 >> 6) & 14;
            mgr.c(f3, o7lVarI, ufxVar.a(wceVar, i6).a, vz4.c(ufxVar.a(wceVar, i6).a, 0.2f), wceVar, (i5 >> 9) & 14);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1((Object) this, (Object) ufxVar, f2, (Object) o7lVar2, i2, (byte) 5);
        }
    }

    public void C(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1486392046);
        int i3 = i2 & 1;
        byte b2 = 1;
        if (wceVar.t0(i3, i3 != 0)) {
            o7l o7lVarR = phw.r(phw.c(l7l.b, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarR, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d8g(this, i2, b2);
        }
    }

    public void D(gu20 gu20Var, Function1 function1, rk5 rk5Var, int i2) {
        int i3;
        e0t e0tVar;
        gu20Var.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2013291567);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(gu20Var) : wceVar.j(gu20Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            e0t e0tVar2 = this;
            i3 |= wceVar.h(e0tVar2) ? 256 : 128;
            e0tVar = e0tVar2;
        } else {
            e0tVar = this;
        }
        boolean z2 = false;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            gh5 gh5VarK = szr.K(-1347276558, wceVar, new xj00(gu20Var, (byte) 12));
            apy apyVar = gu20Var.b;
            apy apyVar2 = gu20Var.c;
            boolean z3 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar.j(gu20Var))) {
                z2 = true;
            }
            boolean z4 = z3 | z2;
            Object objO0 = wceVar.o0();
            if (z4 || objO0 == qk5.a) {
                objO0 = new xp10(function1, gu20Var, (byte) 9);
                wceVar.R0(objO0);
            }
            e0tVar.E(gh5VarK, apyVar, apyVar2, null, false, (Function0) objO0, wceVar, ((i3 << 12) & 3670016) | 6, 24);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(this, gu20Var, function1, i2, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8 A[PHI: r1 r3
  0x00b8: PHI (r1v20 int) = (r1v11 int), (r1v9 int), (r1v22 int) binds: [B:71:0x00c5, B:65:0x00b4, B:66:0x00b6] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r3v16 ufx) = (r3v6 ufx), (r3v4 ufx), (r3v4 ufx) binds: [B:71:0x00c5, B:65:0x00b4, B:66:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0122  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x0208  */
    /* JADX WARN: Code duplicated, block: B:90:0x0218  */
    /* JADX WARN: Code duplicated, block: B:93:0x0223  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public void E(gh5 gh5Var, cpy cpyVar, cpy cpyVar2, ufx ufxVar, boolean z2, Function0 function0, rk5 rk5Var, int i2, int i3) {
        int i4;
        ufx ufxVar2;
        boolean z3;
        boolean z4;
        ufx ufxVar3;
        boolean z5;
        f6s f6sVarE;
        int i5;
        boolean z6;
        vuh vuhVar;
        boolean z7;
        vlf vlfVar;
        int i6;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-640643926);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(gh5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(cpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(cpyVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                ufxVar2 = ufxVar;
                int i7 = wceVar.h(ufxVar2) ? 2048 : 1024;
                i4 |= i7;
            } else {
                ufxVar2 = ufxVar;
            }
            i4 |= i7;
        } else {
            ufxVar2 = ufxVar;
        }
        int i8 = i3 & 16;
        if (i8 == 0) {
            if ((i2 & 24576) == 0) {
                z3 = z2;
                i4 |= wceVar.i(z3) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if (wceVar.j(function0)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i6;
            }
            if ((74899 & i4) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                if ((i2 & 1) != 0 || wceVar.R()) {
                    if ((i3 & 8) != 0) {
                        mx8 mx8Var = zfx.a;
                        ufxVar2 = l29.d;
                        i4 &= -7169;
                    }
                    if (i8 != 0) {
                        i5 = i4;
                        z6 = true;
                    }
                    wceVar.x();
                    o7l o7lVarC = b.c(phw.e(l7l.b, 1.0f), false, null, null, function0, 15);
                    float f2 = y29.D;
                    o7l o7lVarH0 = ut3.H0(o7lVarC, 0.0f, f2, 1);
                    ja3 ja3Var = jy9.m;
                    zfx.b.getClass();
                    byte b2 = 25;
                    idu iduVarA = hdu.a(new j42(f2, true, new b31(b2)), ja3Var, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarH0);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    gh5Var.invoke(wceVar, Integer.valueOf(i5 & 14));
                    z7 = z6;
                    j42 j42Var = new j42(y29.A, true, new b31(b2));
                    uvh uvhVar = new uvh(1.0f, true);
                    x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
                    ufx ufxVar4 = ufxVar2;
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
                    vlfVar = vlf.u;
                    vlfVar.J(cpyVar, null, null, ufxVar4, null, 0, 0, null, null, null, wceVar, ((i5 >> 3) & 14) | (i5 & 7168), 1014);
                    wceVar = wceVar;
                    if (cpyVar2 == null) {
                        wceVar.F0(-843787165);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-843787164);
                        vlfVar.I(cpyVar2, null, null, o29.d, uiy.Size100, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
                        wceVar = wceVar;
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    if (z7) {
                        wceVar.F0(1064794462);
                        ofj ofjVar = ofj.p;
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        ofjVar.o(bx8.z, null, null, null, null, wceVar, 48, 28);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1064977052);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    z5 = z7;
                    ufxVar3 = ufxVar4;
                } else {
                    wceVar.w0();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                }
                i5 = i4;
                z6 = z3;
                wceVar.x();
                o7l o7lVarC2 = b.c(phw.e(l7l.b, 1.0f), false, null, null, function0, 15);
                float f3 = y29.D;
                o7l o7lVarH1 = ut3.H0(o7lVarC2, 0.0f, f3, 1);
                ja3 ja3Var2 = jy9.m;
                zfx.b.getClass();
                byte b3 = 25;
                idu iduVarA2 = hdu.a(new j42(f3, true, new b31(b3)), ja3Var2, wceVar, 48);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarH1);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar, iduVarA2, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar, q2qVarP3, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar, o7lVarF3, wa1Var8);
                gh5Var.invoke(wceVar, Integer.valueOf(i5 & 14));
                z7 = z6;
                j42 j42Var2 = new j42(y29.A, true, new b31(b3));
                uvh uvhVar2 = new uvh(1.0f, true);
                x05 x05VarA2 = v05.a(j42Var2, jy9.o, wceVar, 0);
                ufx ufxVar5 = ufxVar2;
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, uvhVar2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, wa1Var5);
                h7z.f(wceVar, q2qVarP4, wa1Var6);
                u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF4, wa1Var8);
                vlfVar = vlf.u;
                vlfVar.J(cpyVar, null, null, ufxVar5, null, 0, 0, null, null, null, wceVar, ((i5 >> 3) & 14) | (i5 & 7168), 1014);
                wceVar = wceVar;
                if (cpyVar2 == null) {
                    wceVar.F0(-843787165);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-843787164);
                    vlfVar.I(cpyVar2, null, null, o29.d, uiy.Size100, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
                    wceVar = wceVar;
                    wceVar.w(false);
                }
                wceVar.w(true);
                if (z7) {
                    wceVar.F0(1064794462);
                    ofj ofjVar2 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    ofjVar2.o(bx8.z, null, null, null, null, wceVar, 48, 28);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1064977052);
                    wceVar.w(false);
                }
                wceVar.w(true);
                z5 = z7;
                ufxVar3 = ufxVar5;
            } else {
                wceVar.w0();
                ufxVar3 = ufxVar2;
                z5 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ow2(this, gh5Var, cpyVar, cpyVar2, ufxVar3, z5, function0, i2, i3);
            }
        }
        i4 |= 24576;
        z3 = z2;
        if ((196608 & i2) == 0) {
            if (wceVar.j(function0)) {
                i6 = 131072;
            } else {
                i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i6;
        }
        if ((74899 & i4) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i4 & 1, z4)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if ((i3 & 8) != 0) {
                    mx8 mx8Var4 = zfx.a;
                    ufxVar2 = l29.d;
                    i4 &= -7169;
                }
                if (i8 != 0) {
                    i5 = i4;
                    z6 = true;
                } else {
                    i5 = i4;
                    z6 = z3;
                }
            } else {
                if ((i3 & 8) != 0) {
                    mx8 mx8Var5 = zfx.a;
                    ufxVar2 = l29.d;
                    i4 &= -7169;
                }
                if (i8 != 0) {
                    i5 = i4;
                    z6 = true;
                } else {
                    i5 = i4;
                    z6 = z3;
                }
            }
            wceVar.x();
            o7l o7lVarC3 = b.c(phw.e(l7l.b, 1.0f), false, null, null, function0, 15);
            float f4 = y29.D;
            o7l o7lVarH2 = ut3.H0(o7lVarC3, 0.0f, f4, 1);
            ja3 ja3Var3 = jy9.m;
            zfx.b.getClass();
            byte b4 = 25;
            idu iduVarA3 = hdu.a(new j42(f4, true, new b31(b4)), ja3Var3, wceVar, 48);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarH2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var9 = ik5.g;
            h7z.f(wceVar, iduVarA3, wa1Var9);
            wa1 wa1Var10 = ik5.f;
            h7z.f(wceVar, q2qVarP5, wa1Var10);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            wa1 wa1Var11 = ik5.j;
            h7z.b(wceVar, numValueOf3, wa1Var11);
            qa0 qa0Var3 = ik5.k;
            h7z.e(wceVar, qa0Var3);
            wa1 wa1Var12 = ik5.d;
            h7z.f(wceVar, o7lVarF5, wa1Var12);
            gh5Var.invoke(wceVar, Integer.valueOf(i5 & 14));
            z7 = z6;
            j42 j42Var3 = new j42(y29.A, true, new b31(b4));
            uvh uvhVar3 = new uvh(1.0f, true);
            x05 x05VarA3 = v05.a(j42Var3, jy9.o, wceVar, 0);
            ufx ufxVar6 = ufxVar2;
            int iHashCode6 = Long.hashCode(wceVar.T);
            q2q q2qVarP6 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, uvhVar3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var9);
            h7z.f(wceVar, q2qVarP6, wa1Var10);
            u.A(iHashCode6, wceVar, wa1Var11, wceVar, qa0Var3);
            h7z.f(wceVar, o7lVarF6, wa1Var12);
            vlfVar = vlf.u;
            vlfVar.J(cpyVar, null, null, ufxVar6, null, 0, 0, null, null, null, wceVar, ((i5 >> 3) & 14) | (i5 & 7168), 1014);
            wceVar = wceVar;
            if (cpyVar2 == null) {
                wceVar.F0(-843787165);
                wceVar.w(false);
            } else {
                wceVar.F0(-843787164);
                vlfVar.I(cpyVar2, null, null, o29.d, uiy.Size100, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
                wceVar = wceVar;
                wceVar.w(false);
            }
            wceVar.w(true);
            if (z7) {
                wceVar.F0(1064794462);
                ofj ofjVar3 = ofj.p;
                zfx.a.getClass();
                mx8 mx8Var6 = mx8.a;
                ofjVar3.o(bx8.z, null, null, null, null, wceVar, 48, 28);
                wceVar.w(false);
            } else {
                wceVar.F0(1064977052);
                wceVar.w(false);
            }
            wceVar.w(true);
            z5 = z7;
            ufxVar3 = ufxVar6;
        } else {
            wceVar.w0();
            ufxVar3 = ufxVar2;
            z5 = z3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ow2(this, gh5Var, cpyVar, cpyVar2, ufxVar3, z5, function0, i2, i3);
        }
    }

    public synchronized s1s G(Context context) {
        s1s s1sVarA;
        try {
            s1sVarA = t;
            if (s1sVarA == null) {
                ih9 ih9Var = new ih9();
                Bitmap.Config[] configArr = i.a;
                File cacheDir = context.getCacheDir();
                if (cacheDir == null) {
                    throw new IllegalStateException("cacheDir == null");
                }
                cacheDir.mkdirs();
                File fileL = byc.l(cacheDir, new File("image_cache"));
                String str = oqp.c;
                ih9Var.a = pk5.F(fileL);
                s1sVarA = ih9Var.a();
                t = s1sVarA;
            }
        } catch (Throwable th) {
            throw th;
        }
        return s1sVarA;
    }

    public synchronized vhj H(Context context) {
        vhj vhjVar;
        if (context == null) {
            try {
                context = y8c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        vhjVar = m;
        if (vhjVar == null) {
            vhjVar = new vhj(context, y8c.b());
            m = vhjVar;
        }
        return vhjVar;
    }

    public Intent I(Context context) {
        if (!qp6.a.contains(this)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    Intent intent = new Intent("ReceiverService");
                    intent.setPackage("com.facebook.katana");
                    if (packageManager.resolveService(intent, 0) != null && a9c.a(context, "com.facebook.katana")) {
                        return intent;
                    }
                    Intent intent2 = new Intent("ReceiverService");
                    intent2.setPackage("com.facebook.wakizashi");
                    if (packageManager.resolveService(intent2, 0) != null && a9c.a(context, "com.facebook.wakizashi")) {
                        return intent2;
                    }
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return null;
            }
        }
        return null;
    }

    public void J(ty9 ty9Var, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2020530913);
        int i3 = i2 | (wceVar2.j(ty9Var) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16);
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            uhl uhlVarD0 = ut3.d0(ty9Var.i, wceVar2, 0);
            int i4 = i3 & 14;
            boolean z2 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | (i4 == 4 || wceVar2.j(ty9Var));
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new ym7((Object) ty9Var, (Object) function0, (Continuation) null, (byte) 24);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, ty9Var, (Function2) objO0);
            qy9 qy9Var = (qy9) uhlVarD0.getValue();
            boolean z3 = i4 == 4 || wceVar2.j(ty9Var);
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                vi7 vi7Var = new vi7(1, ty9Var, ty9.class, "onNameChange", "onNameChange$feature_debugdrawer(Ljava/lang/String;)V", 0, (byte) 16);
                wceVar2.R0(vi7Var);
                objO1 = vi7Var;
            }
            Function1 function1 = (Function1) ((dfh) objO1);
            boolean z4 = i4 == 4 || wceVar2.j(ty9Var);
            Object objO2 = wceVar2.o0();
            if (z4 || objO2 == pk5Var) {
                vi7 vi7Var2 = new vi7(1, ty9Var, ty9.class, "onJsonChange", "onJsonChange$feature_debugdrawer(Ljava/lang/String;)V", 0, (byte) 17);
                wceVar2.R0(vi7Var2);
                objO2 = vi7Var2;
            }
            Function1 function2 = (Function1) ((dfh) objO2);
            boolean z5 = i4 == 4 || wceVar2.j(ty9Var);
            Object objO3 = wceVar2.o0();
            if (z5 || objO3 == pk5Var) {
                ui7 ui7Var = new ui7(0, ty9Var, ty9.class, "onSave", "onSave$feature_debugdrawer()V", 0, (byte) 26);
                wceVar2.R0(ui7Var);
                objO3 = ui7Var;
            }
            Function0 function3 = (Function0) ((dfh) objO3);
            boolean z6 = i4 == 4 || wceVar2.j(ty9Var);
            Object objO4 = wceVar2.o0();
            if (z6 || objO4 == pk5Var) {
                objO4 = new ui7(0, ty9Var, ty9.class, "onCancel", "onCancel$feature_debugdrawer()V", 0, (byte) 27);
                wceVar2.R0(objO4);
            }
            wceVar = wceVar2;
            nat.e(qy9Var, function1, function2, function3, (Function0) ((dfh) objO4), wceVar, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(this, ty9Var, function0, i2, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x011d  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public void K(List list, o7l o7lVar, g8g g8gVar, nwv nwvVar, boolean z2, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        int i5;
        int iOrdinal;
        int i6;
        int i7;
        boolean zJ;
        int i8;
        boolean z3;
        g8g g8gVar2;
        o7l o7lVar3;
        nwv nwvVar2;
        f6s f6sVarE;
        int i9;
        o7l o7lVar4;
        g8g g8gVar3;
        int size;
        int i10;
        int i11;
        nwv nwvVar3 = nwvVar;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(886626486);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                if (g8gVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = g8gVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                if ((i2 & 4096) == 0) {
                    zJ = wceVar.h(nwvVar3);
                } else {
                    zJ = wceVar.j(nwvVar3);
                }
                if (zJ) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i4 |= i8;
            }
            if ((i2 & 24576) == 0) {
                if (wceVar.i(z2)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i4 |= i11;
            }
            if ((196608 & i2) == 0) {
                if (wceVar.h(this)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i10;
            }
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i12 != 0) {
                    o7lVar4 = l7l.b;
                    i9 = i7;
                } else {
                    i9 = i7;
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    g8gVar3 = g8g.Vertical;
                } else {
                    g8gVar3 = g8gVar;
                }
                if (i9 != 0) {
                    nwvVar3 = kwv.b;
                }
                nwv nwvVar4 = nwvVar3;
                size = list.size();
                if (2 <= size || size >= 7) {
                    wg3.l(fbu.f(list.size(), "IconButtonGroup requires between 2 and 6 buttons, but got "));
                    return;
                }
                int i13 = ((i4 >> 3) & 14) | 448;
                int i14 = i4 >> 6;
                q(o7lVar4, nwvVar4, szr.K(204294002, wceVar, new dy((Object) g8gVar3, (Object) list, z2, (byte) 15)), wceVar, i13 | (i14 & SyslogConstants.LOG_ALERT) | (i14 & 7168));
                g8gVar2 = g8gVar3;
                o7lVar3 = o7lVar4;
                nwvVar2 = nwvVar4;
            } else {
                wceVar.w0();
                g8gVar2 = g8gVar;
                o7lVar3 = o7lVar2;
                nwvVar2 = nwvVar3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(this, list, o7lVar3, g8gVar2, nwvVar2, z2, i2, i3);
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            if (g8gVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = g8gVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i4 |= i6;
        }
        i7 = i3 & 8;
        if (i7 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            if ((i2 & 4096) == 0) {
                zJ = wceVar.h(nwvVar3);
            } else {
                zJ = wceVar.j(nwvVar3);
            }
            if (zJ) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i4 |= i8;
        }
        if ((i2 & 24576) == 0) {
            if (wceVar.i(z2)) {
                i11 = 16384;
            } else {
                i11 = 8192;
            }
            i4 |= i11;
        }
        if ((196608 & i2) == 0) {
            if (wceVar.h(this)) {
                i10 = 131072;
            } else {
                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i10;
        }
        if ((74899 & i4) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i12 != 0) {
                o7lVar4 = l7l.b;
                i9 = i7;
            } else {
                i9 = i7;
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                g8gVar3 = g8g.Vertical;
            } else {
                g8gVar3 = g8gVar;
            }
            if (i9 != 0) {
                nwvVar3 = kwv.b;
            }
            nwv nwvVar5 = nwvVar3;
            size = list.size();
            if (2 <= size) {
            }
            wg3.l(fbu.f(list.size(), "IconButtonGroup requires between 2 and 6 buttons, but got "));
            return;
        }
        wceVar.w0();
        g8gVar2 = g8gVar;
        o7lVar3 = o7lVar2;
        nwvVar2 = nwvVar3;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j71(this, list, o7lVar3, g8gVar2, nwvVar2, z2, i2, i3);
        }
    }

    public void L(Function0 function0, Function0 function1, o7l o7lVar, int i2, String str, rk5 rk5Var, int i3) {
        int i4;
        o7l o7lVar2;
        String str2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1620867749);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.j(function0) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.j(function1) ? 32 : 16;
        }
        int i5 = i4 | 384;
        if ((i3 & 3072) == 0) {
            i5 |= wceVar.f(i2) ? 2048 : 1024;
        }
        if (wceVar.t0(i5 & 1, (i5 & 1171) != 1170)) {
            e8g e8gVar = i2 > 0 ? new e8g(String.valueOf(i2)) : null;
            mx8 mx8Var = mx8.a;
            List listJ = iz4.j(new f8g(fx8.r, uq50.d0(wceVar, R.string.layer_menu_content_description), uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), function0, false, e8gVar, 48), new f8g(ex8.s, cy3.h(R.string.accessibility_custom_routes_search_button_content_description, 0, wceVar), uq50.d0(wceVar, R.string.accessibility_custom_routes_search_button_onclicklabel), function1, false, null, SyslogConstants.LOG_ALERT));
            int i6 = ((i5 >> 3) & SyslogConstants.LOG_ALERT) | 24576;
            e0t e0tVar = j;
            l7l l7lVar = l7l.b;
            e0tVar.K(listJ, l7lVar, null, null, true, wceVar, i6, 12);
            str2 = "";
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            str2 = str;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yl(this, function0, function1, o7lVar2, i2, str2, i3);
        }
    }

    public Object N(InputStream inputStream, yk6 yk6Var) throws CorruptionException {
        byte[] bArr;
        inputStream.getClass();
        try {
            k0r k0rVarO = k0r.o(inputStream);
            ghl ghlVar = new ghl(false);
            e0r[] e0rVarArr = (e0r[]) Arrays.copyOf(new e0r[0], 0);
            ghlVar.b();
            if (e0rVarArr.length > 0) {
                e0r e0rVar = e0rVarArr[0];
                throw null;
            }
            Map mapL = k0rVarO.l();
            mapL.getClass();
            for (Map.Entry entry : mapL.entrySet()) {
                String str = (String) entry.getKey();
                p0r p0rVar = (p0r) entry.getValue();
                str.getClass();
                p0rVar.getClass();
                o0r o0rVarU = p0rVar.u();
                switch (o0rVarU == null ? -1 : f0r.a[o0rVarU.ordinal()]) {
                    case -1:
                        throw new CorruptionException("Value case is null.", null);
                    case 0:
                    default:
                        k530.a();
                        return null;
                    case 1:
                        ghlVar.f(new d0r(str), Boolean.valueOf(p0rVar.l()));
                        break;
                    case 2:
                        ghlVar.f(new d0r(str), Float.valueOf(p0rVar.p()));
                        break;
                    case 3:
                        ghlVar.f(new d0r(str), Double.valueOf(p0rVar.o()));
                        break;
                    case 4:
                        ghlVar.f(new d0r(str), Integer.valueOf(p0rVar.q()));
                        break;
                    case 5:
                        ghlVar.f(new d0r(str), Long.valueOf(p0rVar.r()));
                        break;
                    case 6:
                        ghlVar.f(new d0r(str), p0rVar.s());
                        break;
                    case 7:
                        d0r d0rVar = new d0r(str);
                        bwg bwgVarO = p0rVar.t().o();
                        bwgVarO.getClass();
                        ghlVar.f(d0rVar, CollectionsKt.Q0(bwgVarO));
                        break;
                    case 8:
                        d0r d0rVar2 = new d0r(str);
                        yr3 yr3VarM = p0rVar.m();
                        int size = yr3VarM.size();
                        if (size == 0) {
                            bArr = fwg.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            yr3VarM.l(size, bArr2);
                            bArr = bArr2;
                        }
                        ghlVar.f(d0rVar2, bArr);
                        break;
                    case 9:
                        throw new CorruptionException("Value not set.", null);
                }
            }
            return new ghl(new LinkedHashMap(ghlVar.a()), true);
        } catch (InvalidProtocolBufferException e2) {
            throw new CorruptionException("Unable to parse preferences proto.", e2);
        }
    }

    public d0t O(b0t b0tVar, String str, List list) {
        d0t d0tVar;
        if (qp6.a.contains(this)) {
            return null;
        }
        try {
            d0t d0tVar2 = d0t.SERVICE_NOT_AVAILABLE;
            Context contextA = y8c.a();
            Intent intentI = I(contextA);
            if (intentI == null) {
                return d0tVar2;
            }
            c0t c0tVar = new c0t();
            try {
                if (!contextA.bindService(intentI, c0tVar, 1)) {
                    return d0t.SERVICE_ERROR;
                }
                try {
                    c0tVar.b.await(5L, TimeUnit.SECONDS);
                    IBinder iBinder = c0tVar.c;
                    if (iBinder != null) {
                        k7g k7gVarG0 = j7g.g0(iBinder);
                        Bundle bundleV = a0t.V(b0tVar, str, list);
                        if (bundleV != null) {
                            ((i7g) k7gVarG0).g0(bundleV);
                            Intrinsics.j(bundleV, "Successfully sent events to the remote service: ");
                        }
                        d0tVar2 = d0t.OPERATION_SUCCESS;
                    }
                    contextA.unbindService(c0tVar);
                    return d0tVar2;
                } catch (RemoteException unused) {
                    d0tVar = d0t.SERVICE_ERROR;
                    y8c y8cVar = y8c.a;
                    contextA.unbindService(c0tVar);
                    return d0tVar;
                } catch (InterruptedException unused2) {
                    d0tVar = d0t.SERVICE_ERROR;
                    y8c y8cVar2 = y8c.a;
                    contextA.unbindService(c0tVar);
                    return d0tVar;
                }
            } catch (Throwable th) {
                contextA.unbindService(c0tVar);
                y8c y8cVar3 = y8c.a;
                throw th;
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
            return null;
        }
    }

    public Object P(Object obj, OutputStream outputStream, yk6 yk6Var) {
        e eVarA;
        Map mapA = ((ghl) obj).a();
        i0r i0rVarN = k0r.n();
        for (Map.Entry entry : mapA.entrySet()) {
            d0r d0rVar = (d0r) entry.getKey();
            Object value = entry.getValue();
            String str = d0rVar.a;
            if (value instanceof Boolean) {
                n0r n0rVarV = p0r.v();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                n0rVarV.c();
                ((p0r) n0rVarV.c).w(zBooleanValue);
                eVarA = n0rVarV.a();
            } else if (value instanceof Float) {
                n0r n0rVarV2 = p0r.v();
                float fFloatValue = ((Number) value).floatValue();
                n0rVarV2.c();
                ((p0r) n0rVarV2.c).z(fFloatValue);
                eVarA = n0rVarV2.a();
            } else if (value instanceof Double) {
                n0r n0rVarV3 = p0r.v();
                double dDoubleValue = ((Number) value).doubleValue();
                n0rVarV3.c();
                ((p0r) n0rVarV3.c).y(dDoubleValue);
                eVarA = n0rVarV3.a();
            } else if (value instanceof Integer) {
                n0r n0rVarV4 = p0r.v();
                int iIntValue = ((Number) value).intValue();
                n0rVarV4.c();
                ((p0r) n0rVarV4.c).A(iIntValue);
                eVarA = n0rVarV4.a();
            } else if (value instanceof Long) {
                n0r n0rVarV5 = p0r.v();
                long jLongValue = ((Number) value).longValue();
                n0rVarV5.c();
                ((p0r) n0rVarV5.c).B(jLongValue);
                eVarA = n0rVarV5.a();
            } else if (value instanceof String) {
                n0r n0rVarV6 = p0r.v();
                n0rVarV6.c();
                ((p0r) n0rVarV6.c).C((String) value);
                eVarA = n0rVarV6.a();
            } else if (value instanceof Set) {
                n0r n0rVarV7 = p0r.v();
                l0r l0rVarP = m0r.p();
                l0rVarP.c();
                ((m0r) l0rVarP.c).m((Set) value);
                n0rVarV7.c();
                ((p0r) n0rVarV7.c).D((m0r) l0rVarP.a());
                eVarA = n0rVarV7.a();
            } else {
                if (!(value instanceof byte[])) {
                    k530.f("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                n0r n0rVarV8 = p0r.v();
                byte[] bArr = (byte[]) value;
                yr3 yr3VarK = yr3.k(bArr, 0, bArr.length);
                n0rVarV8.c();
                ((p0r) n0rVarV8.c).x(yr3VarK);
                eVarA = n0rVarV8.a();
            }
            i0rVarN.getClass();
            str.getClass();
            i0rVarN.c();
            ((k0r) i0rVarN.c).m().put(str, (p0r) eVarA);
        }
        k0r k0rVar = (k0r) i0rVarN.a();
        int iA = k0rVar.a(null);
        Logger logger = ns4.f;
        if (iA > 4096) {
            iA = 4096;
        }
        ns4 ns4Var = new ns4(outputStream, iA);
        k0rVar.k(ns4Var);
        if (ns4Var.d > 0) {
            ns4Var.k();
        }
        return Unit.a;
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        return (pbt) obj;
    }

    public void b(final p2v p2vVar, final boolean z2, final i2v i2vVar, final long j2, final boolean z3, rk5 rk5Var, final int i2) {
        int i3;
        Unit unit;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(63960848);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(p2vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(i2vVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.g(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.i(z3) ? 16384 : 8192;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            x8g x8gVar = p2vVar.f;
            if (x8gVar == null) {
                wceVar.F0(-1507610112);
                wceVar.w(false);
            } else {
                wceVar.F0(-1507610111);
                cpy cpyVar = p2vVar.g;
                e0t e0tVar = r;
                if (cpyVar == null) {
                    wceVar.F0(643819365);
                    wceVar.w(false);
                    unit = null;
                } else {
                    wceVar.F0(643819366);
                    int i5 = i4 << 3;
                    e0tVar.l(cpyVar, z2, p2vVar, i2vVar, j2, x8gVar, wceVar, (i4 & SyslogConstants.LOG_ALERT) | 1572864 | ((i4 << 6) & 896) | (i5 & 7168) | (i5 & 57344));
                    wceVar.w(false);
                    unit = Unit.a;
                }
                if (unit == null) {
                    wceVar.F0(1544800666);
                    e0tVar.m(z3, i2vVar, x8gVar, p2vVar, wceVar, ((i4 >> 12) & 14) | 24576 | ((i4 >> 3) & SyslogConstants.LOG_ALERT) | ((i4 << 9) & 7168));
                } else {
                    wceVar.F0(1544788204);
                }
                wceVar.w(false);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: g2v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.b(p2vVar, z2, i2vVar, j2, z3, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public void c(bpy bpyVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-211441267);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(this) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            ufx ufxVar = r29.d;
            gh5 gh5Var = zi3.g;
            int i4 = ((i3 << 3) & SyslogConstants.LOG_ALERT) | 24966;
            int i5 = i3 << 12;
            E(gh5Var, bpyVar, null, ufxVar, false, function0, wceVar, i4 | (458752 & i5) | (i5 & 3670016), 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(this, bpyVar, function0, i2, (byte) 14);
        }
    }

    public void d(p2v p2vVar, i2v i2vVar, n2v n2vVar, boolean z2, vmd vmdVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-529709759);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(p2vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(i2vVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(n2vVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(vmdVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                wceVar.R0(vmdVar);
                objO0 = vmdVar;
            }
            vmd vmdVar2 = (vmd) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = u.d(wceVar);
            }
            lgl lglVar = (lgl) objO2;
            a0t a0tVar = a0t.p;
            w5x w5xVarB = ub1.b(((Boolean) uhlVar.getValue()).booleanValue() ? 1.0f : 0.0f, uq50.o0(250, 0, null, 6), "searchbox-animation-progress", wceVar, 3120, 20);
            long jD = n2vVar.a.d(wceVar);
            long jD2 = py8.d.d(wceVar);
            float fFloatValue = ((Number) w5xVarB.getValue()).floatValue();
            float fMax = Math.max(0.0f, (fFloatValue - 0.9f) * 5.0f);
            float f2 = 1.0f - fFloatValue;
            long jA = uq50.a((vz4.h(jD2) * fFloatValue) + (vz4.h(jD) * f2), (vz4.g(jD2) * fFloatValue) + (vz4.g(jD) * f2), (fFloatValue * vz4.e(jD2)) + (f2 * vz4.e(jD)), (fMax * vz4.d(jD2)) + ((1.0f - fMax) * vz4.d(jD)), j05.e);
            long jP = uq50.P(((Number) w5xVarB.getValue()).floatValue(), n2vVar.b.d(wceVar), cz8.d.d(wceVar));
            o7l o7lVar = p2vVar.e;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new a2v(lglVar, (byte) 1);
                wceVar.R0(objO3);
            }
            o7l o7lVarB = b.b(o7lVar, lglVar, null, false, null, null, (Function0) objO3, 28);
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new gru((byte) 17);
                wceVar.R0(objO4);
            }
            a0tVar.H(((Boolean) uhlVar.getValue()).booleanValue(), jA, jP, u2j.B(yhv.c(o7lVarB, false, (Function1) objO4), new q2v(p2vVar.c.b(wceVar).toString(), p2vVar.d.b(wceVar).toString(), z2 ? "subtle_search_box" : "default_search_box"), wceVar, 0), szr.K(-1353161410, wceVar, new d97(p2vVar, vmdVar2, i2vVar, p2vVar, n2vVar, z2, uhlVar)), wceVar, 221184);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Object) this, (Object) p2vVar, (Object) i2vVar, (Object) n2vVar, z2, (Object) vmdVar, i2, (byte) 15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121  */
    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x012f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0171  */
    /* JADX WARN: Code duplicated, block: B:110:0x0175  */
    /* JADX WARN: Code duplicated, block: B:113:0x019b  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:121:0x0248  */
    /* JADX WARN: Code duplicated, block: B:123:0x0253  */
    /* JADX WARN: Code duplicated, block: B:126:0x028e  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:136:0x031e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0333  */
    /* JADX WARN: Code duplicated, block: B:141:0x0343  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf A[PHI: r17
  0x00bf: PHI (r17v11 int) = (r17v0 int), (r17v6 int), (r17v7 int) binds: [B:67:0x00bd, B:77:0x00da, B:76:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0118  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x011f  */
    public void e(final cpy cpyVar, final y5y y5yVar, final o7l o7lVar, int i2, cpy cpyVar2, final x8g x8gVar, e9g e9gVar, ja3 ja3Var, rk5 rk5Var, final int i3, final int i4) {
        int i5;
        int i6;
        cpy cpyVar3;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean zJ;
        int i11;
        int i12;
        int i13;
        boolean z2;
        final int i14;
        final e9g e9gVar2;
        final ja3 ja3Var2;
        final cpy cpyVar4;
        f6s f6sVarE;
        int i15;
        cpy cpyVar5;
        e9g e9gVar3;
        ja3 ja3Var3;
        float f2;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        cpy cpyVar6;
        wa1 wa1Var4;
        vlf vlfVar;
        float f3;
        ja3 ja3Var4;
        boolean z3;
        e9g e9gVar4;
        int i16;
        ja3 ja3Var5 = jy9.m;
        cpyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2088115260);
        if ((i3 & 6) == 0) {
            i5 = (wceVar.h(cpyVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= (i3 & 64) == 0 ? wceVar.h(y5yVar) : wceVar.j(y5yVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i17 = i4 & 8;
        if (i17 == 0) {
            if ((i3 & 3072) == 0) {
                i5 |= wceVar.f(i2) ? 2048 : 1024;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    cpyVar3 = cpyVar2;
                    if (wceVar.h(cpyVar3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i5 |= i7;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (wceVar.h(null)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i5 |= i8;
                }
                if ((1572864 & i3) == 0) {
                    if (wceVar.h(x8gVar)) {
                        i16 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i16 = 524288;
                    }
                    i5 |= i16;
                }
                i9 = i4 & 128;
                i10 = 12582912;
                if (i9 == 0) {
                    i5 |= i10;
                } else if ((i3 & 12582912) == 0) {
                    if ((i3 & 16777216) == 0) {
                        zJ = wceVar.h(e9gVar);
                    } else {
                        zJ = wceVar.j(e9gVar);
                    }
                    if (zJ) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 256;
                if (i11 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (wceVar.h(ja3Var)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                i13 = i5;
                if ((i13 & 38347923) != 38347922) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i13 & 1, z2)) {
                    if (i17 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i2;
                    }
                    if (i6 != 0) {
                        cpyVar5 = null;
                    } else {
                        cpyVar5 = cpyVar3;
                    }
                    if (i9 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i11 != 0) {
                        ja3Var3 = ja3Var5;
                    } else {
                        ja3Var3 = ja3Var;
                    }
                    o7l o7lVarG0 = ut3.G0(phw.e(o7lVar, 1.0f), y29.G, y29.E);
                    f2 = y29.D;
                    idu iduVarA = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarG0);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1Var = ik5.g;
                    h7z.f(wceVar, iduVarA, wa1Var);
                    wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf, wa1Var3);
                    qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    cpyVar6 = cpyVar5;
                    wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF, wa1Var4);
                    if (y5yVar == null) {
                        wceVar.F0(2080376472);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(2080376473);
                        u.t(y5yVar, wceVar, 48);
                        Unit unit = Unit.a;
                        wceVar.w(false);
                    }
                    uvh uvhVar = new uvh(1.0f, true);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 48);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, uvhVar);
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
                    vlfVar = vlf.u;
                    uiy uiyVar = uiy.Size200;
                    f3 = qbi.b;
                    ja3Var4 = ja3Var3;
                    vlfVar.t(cpyVar, uiyVar, null, false, null, new tbi(0, f3, 0), null, null, null, null, 0, i15, null, 0, wceVar, (i13 & 14) | 48, ((i13 >> 3) & 896) | 196608, 28636);
                    int i18 = i15;
                    wceVar = wceVar;
                    if (cpyVar6 == null) {
                        wceVar.F0(-1367498066);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1367498065);
                        uiy uiyVar2 = uiy.Size100;
                        mx8 mx8Var = zfx.a;
                        vlfVar.t(cpyVar6, uiyVar2, null, false, null, new tbi(0, f3, 0), null, o29.d, null, null, 0, 0, null, 0, wceVar, 48, 196608, 32476);
                        wceVar = wceVar;
                        Unit unit2 = Unit.a;
                        wceVar.w(false);
                    }
                    z3 = true;
                    wceVar.w(true);
                    if (x8gVar != null) {
                        wceVar.F0(2081611451);
                        tf20 tf20Var = new tf20(ja3Var4);
                        idu iduVarA2 = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                        int iHashCode3 = Long.hashCode(wceVar.T);
                        q2q q2qVarP3 = wceVar.p();
                        o7l o7lVarF3 = e78.F(wceVar, tf20Var);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA2, wa1Var);
                        h7z.f(wceVar, q2qVarP3, wa1Var2);
                        u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF3, wa1Var4);
                        wceVar.F0(-359844151);
                        wceVar.w(false);
                        if (x8gVar == null) {
                            wceVar.F0(-359593888);
                            wceVar.w(false);
                            e9gVar4 = e9gVar3;
                        } else {
                            wceVar.F0(-359593887);
                            e9gVar4 = e9gVar3;
                            ofj.p.a(x8gVar, e9gVar4, null, null, null, null, wceVar, ((i13 >> 18) & SyslogConstants.LOG_ALERT) | 1573248, 56);
                            Unit unit3 = Unit.a;
                            wceVar.w(false);
                        }
                        z3 = true;
                        wceVar.w(true);
                        wceVar.w(false);
                    } else {
                        e9gVar4 = e9gVar3;
                        wceVar.F0(2082417730);
                        wceVar.w(false);
                    }
                    wceVar.w(z3);
                    ja3Var2 = ja3Var4;
                    e9gVar2 = e9gVar4;
                    cpyVar4 = cpyVar6;
                    i14 = i18;
                } else {
                    wceVar.w0();
                    i14 = i2;
                    e9gVar2 = e9gVar;
                    ja3Var2 = ja3Var;
                    cpyVar4 = cpyVar3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: t5y
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.b.e(cpyVar, y5yVar, o7lVar, i14, cpyVar4, x8gVar, e9gVar2, ja3Var2, (rk5) obj, p45.i0(i3 | 1), i4);
                            return Unit.a;
                        }
                    };
                }
            }
            i5 |= 24576;
            cpyVar3 = cpyVar2;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (wceVar.h(null)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i5 |= i8;
            }
            if ((1572864 & i3) == 0) {
                if (wceVar.h(x8gVar)) {
                    i16 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            }
            i9 = i4 & 128;
            i10 = 12582912;
            if (i9 == 0) {
                i5 |= i10;
            } else if ((i3 & 12582912) == 0) {
                if ((i3 & 16777216) == 0) {
                    zJ = wceVar.h(e9gVar);
                } else {
                    zJ = wceVar.j(e9gVar);
                }
                if (zJ) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            i11 = i4 & 256;
            if (i11 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (wceVar.h(ja3Var)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i5 |= i12;
            }
            i13 = i5;
            if ((i13 & 38347923) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i13 & 1, z2)) {
                if (i17 != 0) {
                    i15 = 2;
                } else {
                    i15 = i2;
                }
                if (i6 != 0) {
                    cpyVar5 = null;
                } else {
                    cpyVar5 = cpyVar3;
                }
                if (i9 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i11 != 0) {
                    ja3Var3 = ja3Var5;
                } else {
                    ja3Var3 = ja3Var;
                }
                o7l o7lVarG1 = ut3.G0(phw.e(o7lVar, 1.0f), y29.G, y29.E);
                f2 = y29.D;
                idu iduVarA3 = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarG1);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, iduVarA3, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP4, wa1Var2);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                cpyVar6 = cpyVar5;
                wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF4, wa1Var4);
                if (y5yVar == null) {
                    wceVar.F0(2080376472);
                    wceVar.w(false);
                } else {
                    wceVar.F0(2080376473);
                    u.t(y5yVar, wceVar, 48);
                    Unit unit4 = Unit.a;
                    wceVar.w(false);
                }
                uvh uvhVar2 = new uvh(1.0f, true);
                x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 48);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF5 = e78.F(wceVar, uvhVar2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, wa1Var);
                h7z.f(wceVar, q2qVarP5, wa1Var2);
                u.A(iHashCode5, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF5, wa1Var4);
                vlfVar = vlf.u;
                uiy uiyVar3 = uiy.Size200;
                f3 = qbi.b;
                ja3Var4 = ja3Var3;
                vlfVar.t(cpyVar, uiyVar3, null, false, null, new tbi(0, f3, 0), null, null, null, null, 0, i15, null, 0, wceVar, (i13 & 14) | 48, ((i13 >> 3) & 896) | 196608, 28636);
                int i19 = i15;
                wceVar = wceVar;
                if (cpyVar6 == null) {
                    wceVar.F0(-1367498066);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1367498065);
                    uiy uiyVar4 = uiy.Size100;
                    mx8 mx8Var2 = zfx.a;
                    vlfVar.t(cpyVar6, uiyVar4, null, false, null, new tbi(0, f3, 0), null, o29.d, null, null, 0, 0, null, 0, wceVar, 48, 196608, 32476);
                    wceVar = wceVar;
                    Unit unit5 = Unit.a;
                    wceVar.w(false);
                }
                z3 = true;
                wceVar.w(true);
                if (x8gVar != null) {
                    wceVar.F0(2081611451);
                    tf20 tf20Var2 = new tf20(ja3Var4);
                    idu iduVarA4 = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                    int iHashCode6 = Long.hashCode(wceVar.T);
                    q2q q2qVarP6 = wceVar.p();
                    o7l o7lVarF6 = e78.F(wceVar, tf20Var2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA4, wa1Var);
                    h7z.f(wceVar, q2qVarP6, wa1Var2);
                    u.A(iHashCode6, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF6, wa1Var4);
                    wceVar.F0(-359844151);
                    wceVar.w(false);
                    if (x8gVar == null) {
                        wceVar.F0(-359593888);
                        wceVar.w(false);
                        e9gVar4 = e9gVar3;
                    } else {
                        wceVar.F0(-359593887);
                        e9gVar4 = e9gVar3;
                        ofj.p.a(x8gVar, e9gVar4, null, null, null, null, wceVar, ((i13 >> 18) & SyslogConstants.LOG_ALERT) | 1573248, 56);
                        Unit unit6 = Unit.a;
                        wceVar.w(false);
                    }
                    z3 = true;
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    e9gVar4 = e9gVar3;
                    wceVar.F0(2082417730);
                    wceVar.w(false);
                }
                wceVar.w(z3);
                ja3Var2 = ja3Var4;
                e9gVar2 = e9gVar4;
                cpyVar4 = cpyVar6;
                i14 = i19;
            } else {
                wceVar.w0();
                i14 = i2;
                e9gVar2 = e9gVar;
                ja3Var2 = ja3Var;
                cpyVar4 = cpyVar3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: t5y
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.e(cpyVar, y5yVar, o7lVar, i14, cpyVar4, x8gVar, e9gVar2, ja3Var2, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 3072;
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                cpyVar3 = cpyVar2;
                if (wceVar.h(cpyVar3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i5 |= i7;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (wceVar.h(null)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i5 |= i8;
            }
            if ((1572864 & i3) == 0) {
                if (wceVar.h(x8gVar)) {
                    i16 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            }
            i9 = i4 & 128;
            i10 = 12582912;
            if (i9 == 0) {
                i5 |= i10;
            } else if ((i3 & 12582912) == 0) {
                if ((i3 & 16777216) == 0) {
                    zJ = wceVar.h(e9gVar);
                } else {
                    zJ = wceVar.j(e9gVar);
                }
                if (zJ) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            i11 = i4 & 256;
            if (i11 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (wceVar.h(ja3Var)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i5 |= i12;
            }
            i13 = i5;
            if ((i13 & 38347923) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i13 & 1, z2)) {
                if (i17 != 0) {
                    i15 = 2;
                } else {
                    i15 = i2;
                }
                if (i6 != 0) {
                    cpyVar5 = null;
                } else {
                    cpyVar5 = cpyVar3;
                }
                if (i9 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i11 != 0) {
                    ja3Var3 = ja3Var5;
                } else {
                    ja3Var3 = ja3Var;
                }
                o7l o7lVarG2 = ut3.G0(phw.e(o7lVar, 1.0f), y29.G, y29.E);
                f2 = y29.D;
                idu iduVarA5 = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                int iHashCode7 = Long.hashCode(wceVar.T);
                q2q q2qVarP7 = wceVar.p();
                o7l o7lVarF7 = e78.F(wceVar, o7lVarG2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, iduVarA5, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP7, wa1Var2);
                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf3, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                cpyVar6 = cpyVar5;
                wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF7, wa1Var4);
                if (y5yVar == null) {
                    wceVar.F0(2080376472);
                    wceVar.w(false);
                } else {
                    wceVar.F0(2080376473);
                    u.t(y5yVar, wceVar, 48);
                    Unit unit7 = Unit.a;
                    wceVar.w(false);
                }
                uvh uvhVar3 = new uvh(1.0f, true);
                x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar, 48);
                int iHashCode8 = Long.hashCode(wceVar.T);
                q2q q2qVarP8 = wceVar.p();
                o7l o7lVarF8 = e78.F(wceVar, uvhVar3);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA3, wa1Var);
                h7z.f(wceVar, q2qVarP8, wa1Var2);
                u.A(iHashCode8, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF8, wa1Var4);
                vlfVar = vlf.u;
                uiy uiyVar5 = uiy.Size200;
                f3 = qbi.b;
                ja3Var4 = ja3Var3;
                vlfVar.t(cpyVar, uiyVar5, null, false, null, new tbi(0, f3, 0), null, null, null, null, 0, i15, null, 0, wceVar, (i13 & 14) | 48, ((i13 >> 3) & 896) | 196608, 28636);
                int i110 = i15;
                wceVar = wceVar;
                if (cpyVar6 == null) {
                    wceVar.F0(-1367498066);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1367498065);
                    uiy uiyVar6 = uiy.Size100;
                    mx8 mx8Var3 = zfx.a;
                    vlfVar.t(cpyVar6, uiyVar6, null, false, null, new tbi(0, f3, 0), null, o29.d, null, null, 0, 0, null, 0, wceVar, 48, 196608, 32476);
                    wceVar = wceVar;
                    Unit unit8 = Unit.a;
                    wceVar.w(false);
                }
                z3 = true;
                wceVar.w(true);
                if (x8gVar != null) {
                    wceVar.F0(2081611451);
                    tf20 tf20Var3 = new tf20(ja3Var4);
                    idu iduVarA6 = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                    int iHashCode9 = Long.hashCode(wceVar.T);
                    q2q q2qVarP9 = wceVar.p();
                    o7l o7lVarF9 = e78.F(wceVar, tf20Var3);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA6, wa1Var);
                    h7z.f(wceVar, q2qVarP9, wa1Var2);
                    u.A(iHashCode9, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF9, wa1Var4);
                    wceVar.F0(-359844151);
                    wceVar.w(false);
                    if (x8gVar == null) {
                        wceVar.F0(-359593888);
                        wceVar.w(false);
                        e9gVar4 = e9gVar3;
                    } else {
                        wceVar.F0(-359593887);
                        e9gVar4 = e9gVar3;
                        ofj.p.a(x8gVar, e9gVar4, null, null, null, null, wceVar, ((i13 >> 18) & SyslogConstants.LOG_ALERT) | 1573248, 56);
                        Unit unit9 = Unit.a;
                        wceVar.w(false);
                    }
                    z3 = true;
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    e9gVar4 = e9gVar3;
                    wceVar.F0(2082417730);
                    wceVar.w(false);
                }
                wceVar.w(z3);
                ja3Var2 = ja3Var4;
                e9gVar2 = e9gVar4;
                cpyVar4 = cpyVar6;
                i14 = i110;
            } else {
                wceVar.w0();
                i14 = i2;
                e9gVar2 = e9gVar;
                ja3Var2 = ja3Var;
                cpyVar4 = cpyVar3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: t5y
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.e(cpyVar, y5yVar, o7lVar, i14, cpyVar4, x8gVar, e9gVar2, ja3Var2, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 24576;
        cpyVar3 = cpyVar2;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (wceVar.h(null)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i5 |= i8;
        }
        if ((1572864 & i3) == 0) {
            if (wceVar.h(x8gVar)) {
                i16 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i16 = 524288;
            }
            i5 |= i16;
        }
        i9 = i4 & 128;
        i10 = 12582912;
        if (i9 == 0) {
            i5 |= i10;
        } else if ((i3 & 12582912) == 0) {
            if ((i3 & 16777216) == 0) {
                zJ = wceVar.h(e9gVar);
            } else {
                zJ = wceVar.j(e9gVar);
            }
            if (zJ) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i5 |= i10;
        }
        i11 = i4 & 256;
        if (i11 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (wceVar.h(ja3Var)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i5 |= i12;
        }
        i13 = i5;
        if ((i13 & 38347923) != 38347922) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i13 & 1, z2)) {
            if (i17 != 0) {
                i15 = 2;
            } else {
                i15 = i2;
            }
            if (i6 != 0) {
                cpyVar5 = null;
            } else {
                cpyVar5 = cpyVar3;
            }
            if (i9 != 0) {
                e9gVar3 = c9g.b;
            } else {
                e9gVar3 = e9gVar;
            }
            if (i11 != 0) {
                ja3Var3 = ja3Var5;
            } else {
                ja3Var3 = ja3Var;
            }
            o7l o7lVarG3 = ut3.G0(phw.e(o7lVar, 1.0f), y29.G, y29.E);
            f2 = y29.D;
            idu iduVarA7 = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
            int iHashCode10 = Long.hashCode(wceVar.T);
            q2q q2qVarP10 = wceVar.p();
            o7l o7lVarF10 = e78.F(wceVar, o7lVarG3);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar, iduVarA7, wa1Var);
            wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP10, wa1Var2);
            Integer numValueOf4 = Integer.valueOf(iHashCode10);
            wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf4, wa1Var3);
            qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            cpyVar6 = cpyVar5;
            wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF10, wa1Var4);
            if (y5yVar == null) {
                wceVar.F0(2080376472);
                wceVar.w(false);
            } else {
                wceVar.F0(2080376473);
                u.t(y5yVar, wceVar, 48);
                Unit unit10 = Unit.a;
                wceVar.w(false);
            }
            uvh uvhVar4 = new uvh(1.0f, true);
            x05 x05VarA4 = v05.a(al6.d, jy9.o, wceVar, 48);
            int iHashCode11 = Long.hashCode(wceVar.T);
            q2q q2qVarP11 = wceVar.p();
            o7l o7lVarF11 = e78.F(wceVar, uvhVar4);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA4, wa1Var);
            h7z.f(wceVar, q2qVarP11, wa1Var2);
            u.A(iHashCode11, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF11, wa1Var4);
            vlfVar = vlf.u;
            uiy uiyVar7 = uiy.Size200;
            f3 = qbi.b;
            ja3Var4 = ja3Var3;
            vlfVar.t(cpyVar, uiyVar7, null, false, null, new tbi(0, f3, 0), null, null, null, null, 0, i15, null, 0, wceVar, (i13 & 14) | 48, ((i13 >> 3) & 896) | 196608, 28636);
            int i111 = i15;
            wceVar = wceVar;
            if (cpyVar6 == null) {
                wceVar.F0(-1367498066);
                wceVar.w(false);
            } else {
                wceVar.F0(-1367498065);
                uiy uiyVar8 = uiy.Size100;
                mx8 mx8Var4 = zfx.a;
                vlfVar.t(cpyVar6, uiyVar8, null, false, null, new tbi(0, f3, 0), null, o29.d, null, null, 0, 0, null, 0, wceVar, 48, 196608, 32476);
                wceVar = wceVar;
                Unit unit11 = Unit.a;
                wceVar.w(false);
            }
            z3 = true;
            wceVar.w(true);
            if (x8gVar != null) {
                wceVar.F0(2081611451);
                tf20 tf20Var4 = new tf20(ja3Var4);
                idu iduVarA8 = hdu.a(new j42(f2, true, new b31((byte) 25)), ja3Var5, wceVar, 48);
                int iHashCode12 = Long.hashCode(wceVar.T);
                q2q q2qVarP12 = wceVar.p();
                o7l o7lVarF12 = e78.F(wceVar, tf20Var4);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA8, wa1Var);
                h7z.f(wceVar, q2qVarP12, wa1Var2);
                u.A(iHashCode12, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF12, wa1Var4);
                wceVar.F0(-359844151);
                wceVar.w(false);
                if (x8gVar == null) {
                    wceVar.F0(-359593888);
                    wceVar.w(false);
                    e9gVar4 = e9gVar3;
                } else {
                    wceVar.F0(-359593887);
                    e9gVar4 = e9gVar3;
                    ofj.p.a(x8gVar, e9gVar4, null, null, null, null, wceVar, ((i13 >> 18) & SyslogConstants.LOG_ALERT) | 1573248, 56);
                    Unit unit12 = Unit.a;
                    wceVar.w(false);
                }
                z3 = true;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                e9gVar4 = e9gVar3;
                wceVar.F0(2082417730);
                wceVar.w(false);
            }
            wceVar.w(z3);
            ja3Var2 = ja3Var4;
            e9gVar2 = e9gVar4;
            cpyVar4 = cpyVar6;
            i14 = i111;
        } else {
            wceVar.w0();
            i14 = i2;
            e9gVar2 = e9gVar;
            ja3Var2 = ja3Var;
            cpyVar4 = cpyVar3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: t5y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.e(cpyVar, y5yVar, o7lVar, i14, cpyVar4, x8gVar, e9gVar2, ja3Var2, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    public void f(p2v p2vVar, boolean z2, i2v i2vVar, n2v n2vVar, boolean z3, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(651414082);
        int i3 = i2 | (wceVar.h(p2vVar) ? 4 : 2) | (wceVar.i(z2) ? 32 : 16) | (wceVar.h(i2vVar) ? 256 : 128) | (wceVar.h(n2vVar) ? 2048 : 1024) | (wceVar.i(z3) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i3 & 1, (74899 & i3) != 74898)) {
            o7l o7lVarJ0 = ut3.J0(phw.c(o7lVar, 1.0f), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            x05 x05VarA = v05.a(al6.f, jy9.o, wceVar, 6);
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
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7l.b);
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
            if (p2vVar.b.length() > 0 && z2) {
                wceVar.F0(457331277);
                a0t.p.i(i2vVar, wceVar, ((i3 >> 6) & 14) | 48);
                wceVar.w(false);
            } else if (z2) {
                wceVar.F0(457835492);
                wceVar.w(false);
            } else {
                wceVar.F0(457499545);
                r.b(p2vVar, z2, i2vVar, n2vVar.c.d(wceVar), z3, wceVar, (i3 & 14) | 196608 | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896) | (i3 & 57344));
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sn(this, p2vVar, z2, i2vVar, n2vVar, z3, o7lVar, i2);
        }
    }

    public void g(x5y x5yVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(859945513);
        int i3 = (wceVar.h(x5yVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            ofj.p.a(x5yVar.a, x5yVar.b, null, x5yVar.c, x5yVar.d, x5yVar.e, wceVar, 0, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(this, x5yVar, i2, (byte) 22);
        }
    }

    @Override // defpackage.nfy
    public String getName() {
        return "PerfettoPerformanceLogger";
    }

    public void h(p2v p2vVar, i2v i2vVar, vmd vmdVar, rk5 rk5Var, int i2) {
        i2v i2vVar2;
        p2v p2vVar2;
        e0t e0tVar;
        vmd vmdVar2;
        p2vVar.getClass();
        i2vVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-268069480);
        int i3 = (wceVar.h(p2vVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(i2vVar) ? 32 : 16;
        }
        int i4 = i3 | 128 | (wceVar.h(this) ? 2048 : 1024);
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                vmdVar = new vmd();
            } else {
                wceVar.w0();
            }
            int i5 = i4 & (-897);
            vmd vmdVar3 = vmdVar;
            wceVar.x();
            mx8 mx8Var = zfx.a;
            py8 py8Var = py8.d;
            gz8 gz8Var = gz8.d;
            cz8 cz8Var = cz8.d;
            i2vVar2 = i2vVar;
            d(p2vVar, i2vVar2, new n2v(py8Var, gz8Var, ry8.d), false, vmdVar3, wceVar, (i5 & 14) | 3072 | (i5 & SyslogConstants.LOG_ALERT) | ((i5 << 6) & 458752));
            e0tVar = this;
            p2vVar2 = p2vVar;
            vmdVar2 = vmdVar3;
        } else {
            i2vVar2 = i2vVar;
            p2vVar2 = p2vVar;
            e0tVar = this;
            wceVar.w0();
            vmdVar2 = vmdVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n49(e0tVar, p2vVar2, i2vVar2, vmdVar2, i2);
        }
    }

    public void i(final apy apyVar, final o7l o7lVar, int i2, final x8g x8gVar, final e9g e9gVar, final cpy cpyVar, final x8g x8gVar2, e9g e9gVar2, ja3 ja3Var, rk5 rk5Var, final int i3) {
        final int i4;
        final ja3 ja3Var2;
        final e9g e9gVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-584674040);
        int i5 = i3 | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16) | 384 | (wceVar.h(x8gVar) ? 2048 : 1024) | (wceVar.h(e9gVar) ? 16384 : 8192) | (wceVar.h(cpyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864 | (wceVar.h(x8gVar2) ? 8388608 : 4194304) | 905969664;
        int i6 = wceVar.h(this) ? 4 : 2;
        if (wceVar.t0(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 3) == 2) ? false : true)) {
            ja3 ja3Var3 = jy9.m;
            y5y x5yVar = x8gVar != null ? new x5y(x8gVar, e9gVar, null, null, null, 60) : null;
            int i7 = i5 >> 3;
            i4 = 2;
            e9g e9gVar4 = c9g.b;
            e(apyVar, x5yVar, o7lVar, 2, cpyVar, x8gVar2, e9gVar4, ja3Var3, wceVar, (i5 & 14) | ((i5 << 3) & 896) | 3072 | (57344 & i7) | 196608 | (i7 & 3670016) | 113246208 | ((i6 << 27) & 1879048192), 0);
            ja3Var2 = ja3Var3;
            e9gVar3 = e9gVar4;
        } else {
            wceVar.w0();
            i4 = i2;
            ja3Var2 = ja3Var;
            e9gVar3 = e9gVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(apyVar, o7lVar, i4, x8gVar, e9gVar, cpyVar, x8gVar2, e9gVar3, ja3Var2, i3) { // from class: s5y
                public final /* synthetic */ apy c;
                public final /* synthetic */ o7l d;
                public final /* synthetic */ byte e;
                public final /* synthetic */ x8g f;
                public final /* synthetic */ e9g g;
                public final /* synthetic */ cpy h;
                public final /* synthetic */ x8g i;
                public final /* synthetic */ e9g j;
                public final /* synthetic */ ja3 k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    this.b.i(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        Object objC = lxcVar.c(new ftr(j9i.class, Executor.class));
        objC.getClass();
        return oo3.J((Executor) objC);
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i2 = ldu.h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? Tasks.d(bundle) : Tasks.d(null);
    }

    public void l(final cpy cpyVar, final boolean z2, final p2v p2vVar, final i2v i2vVar, final long j2, final x8g x8gVar, rk5 rk5Var, final int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(400590873);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(p2vVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(i2vVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.g(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.h(x8gVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 & 14;
            String strC = cpyVar.c(wceVar2, i4);
            String string = p2vVar.d.b(wceVar2).toString();
            boolean zH = ((i3 & 896) == 256) | wceVar2.h(strC);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new suu((Object) strC, (Object) p2vVar, (byte) 8);
                wceVar2.R0(objO0);
            }
            o7l o7lVarC = yhv.c(l7l.b, false, (Function1) objO0);
            put putVar = new put(0);
            boolean z3 = (i3 & 7168) == 2048;
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new lju(i2vVar, HttpConstants.CR);
                wceVar2.R0(objO1);
            }
            o7l o7lVarN = yg8.n(b.c(o7lVarC, false, string, putVar, (Function0) objO1, 9), j2, pwt.b(48.0f));
            float f2 = z2 ? 1.5f : 1.0f;
            mx8 mx8Var = zfx.a;
            o7l o7lVarJ0 = ut3.J0(uq50.m(o7lVarN, f2, cz8.d.d(wceVar2), pwt.b(48.0f)), 12.0f, 0.0f, 0.0f, 0.0f, 14);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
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
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf.u.J(cpyVar, null, null, null, viy.Size100, 0, 0, null, null, null, wceVar2, i4 | 24576, 1006);
            vlf.j.x(x8gVar, null, null, null, false, a8g.SMALL, null, null, null, wceVar2, ((i3 >> 15) & 14) | 100860336, 216);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: h2v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.l(cpyVar, z2, p2vVar, i2vVar, j2, x8gVar, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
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
    public void m(boolean z2, i2v i2vVar, x8g x8gVar, p2v p2vVar, rk5 rk5Var, int i2) {
        int i3;
        x8g x8gVar2;
        boolean z3;
        Object fruVar;
        vlf vlfVar = vlf.j;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(654805144);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.i(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(i2vVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            x8gVar2 = x8gVar;
            i3 |= wceVar.h(x8gVar2) ? 256 : 128;
        } else {
            x8gVar2 = x8gVar;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(p2vVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar.F0(-441138463);
                z3 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z3 || objO0 == pk5Var) {
                    fruVar = new fru(0, i2vVar, i2v.class, "onActionIconClick", "onActionIconClick()V", 0, (byte) 19);
                    wceVar.R0(fruVar);
                } else {
                    fruVar = objO0;
                }
                a8g a8gVar = a8g.SMALL;
                mx8 mx8Var = zfx.a;
                x8g x8gVar3 = x8gVar2;
                vlfVar.o(true, x8gVar3, p2vVar.c.b(wceVar).toString(), p2vVar.d.b(wceVar).toString(), l29.d, py8.d, a8gVar, c9g.b, x7g.b, l7l.b, (Function0) ((dfh) fruVar), wceVar, ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 920125446, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-440385504);
                z3 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    fru fruVar2 = new fru(0, i2vVar, i2v.class, "onActionIconClick", "onActionIconClick()V", 0, (byte) 20);
                    wceVar.R0(fruVar2);
                    objO1 = fruVar2;
                }
                vlfVar.r(x8gVar, p2vVar.c.b(wceVar).toString(), p2vVar.d.b(wceVar).toString(), null, false, a8g.SMALL, null, null, (Function0) ((dfh) objO1), wceVar, ((i3 >> 6) & 14) | 196608, 216);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) this, z2, (Object) i2vVar, (Object) x8gVar, (Object) p2vVar, i2, (byte) 9);
        }
    }

    public void n(final oku okuVar, final cku ckuVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        int i4;
        gsv gsvVar = gsv.e;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-861434153);
        final byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? wceVar2.h(okuVar) : wceVar2.j(okuVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(ckuVar) ? 32 : 16;
        }
        final byte b3 = 1;
        final byte b4 = 0;
        if (!wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (Intrinsics.f(okuVar, lku.a)) {
            wceVar2.F0(1090473083);
            wceVar2.w(false);
            wceVar = wceVar2;
        } else {
            boolean z2 = okuVar instanceof kku;
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar2.F0(1090476169);
                int i5 = i3 & SyslogConstants.LOG_ALERT;
                boolean z3 = ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar2.j(okuVar))) | (i5 == 32);
                Object objO0 = wceVar2.o0();
                if (z3 || objO0 == pk5Var) {
                    objO0 = new Function0() { // from class: jku
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (b4) {
                                case 0:
                                    ckuVar.Z(((kku) okuVar).a);
                                    break;
                                case 1:
                                    ckuVar.t3(((mku) okuVar).b);
                                    break;
                                case 2:
                                    ckuVar.o5(((nku) okuVar).a);
                                    break;
                                default:
                                    ckuVar.Z(((nku) okuVar).a);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar2.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean z4 = i5 == 32;
                Object objO1 = wceVar2.o0();
                if (z4 || objO1 == pk5Var) {
                    vau vauVar = new vau(0, ckuVar, cku.class, "dismissDialog", "dismissDialog()V", 0, (byte) 8);
                    wceVar2.R0(vauVar);
                    objO1 = vauVar;
                }
                Function0 function1 = (Function0) ((dfh) objO1);
                b3 = i5 != 32 ? (byte) 0 : (byte) 1;
                Object objO2 = wceVar2.o0();
                if (b3 != 0 || objO2 == pk5Var) {
                    objO2 = new vau(0, ckuVar, cku.class, "dismissDialog", "dismissDialog()V", 0, (byte) 9);
                    wceVar2.R0(objO2);
                }
                gsvVar.m(function0, function1, (Function0) ((dfh) objO2), wceVar2, 3072);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                if (okuVar instanceof mku) {
                    wceVar.F0(1090486782);
                    String str = ((mku) okuVar).a;
                    zz1 zz1Var = zz1.RemoveArea;
                    int i6 = i3 & SyslogConstants.LOG_ALERT;
                    boolean z5 = ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar.j(okuVar))) | (i6 == 32);
                    Object objO3 = wceVar.o0();
                    if (z5 || objO3 == pk5Var) {
                        objO3 = new Function0() { // from class: jku
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b3) {
                                    case 0:
                                        ckuVar.Z(((kku) okuVar).a);
                                        break;
                                    case 1:
                                        ckuVar.t3(((mku) okuVar).b);
                                        break;
                                    case 2:
                                        ckuVar.o5(((nku) okuVar).a);
                                        break;
                                    default:
                                        ckuVar.Z(((nku) okuVar).a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO3);
                    }
                    Function0 function2 = (Function0) objO3;
                    boolean z6 = i6 == 32;
                    Object objO4 = wceVar.o0();
                    if (z6 || objO4 == pk5Var) {
                        i4 = i6;
                        vau vauVar2 = new vau(0, ckuVar, cku.class, "dismissDialog", "dismissDialog()V", 0, (byte) 10);
                        wceVar.R0(vauVar2);
                        objO4 = vauVar2;
                    } else {
                        i4 = i6;
                    }
                    Function0 function3 = (Function0) ((dfh) objO4);
                    boolean z7 = i4 == 32;
                    Object objO5 = wceVar.o0();
                    if (z7 || objO5 == pk5Var) {
                        objO5 = new vau(0, ckuVar, cku.class, "dismissDialog", "dismissDialog()V", 0, (byte) 11);
                        wceVar.R0(objO5);
                    }
                    gsvVar.p(str, zz1Var, function2, function3, (Function0) ((dfh) objO5), wceVar, 196656);
                    wceVar.w(false);
                } else {
                    if (!(okuVar instanceof nku)) {
                        throw yjx.p(wceVar, 1090472079, false);
                    }
                    wceVar.F0(1090500899);
                    int i7 = i3 & SyslogConstants.LOG_ALERT;
                    int i8 = i3 & 14;
                    boolean z8 = (i7 == 32) | (i8 == 4 || ((i3 & 8) != 0 && wceVar.j(okuVar)));
                    Object objO6 = wceVar.o0();
                    if (z8 || objO6 == pk5Var) {
                        objO6 = new Function0() { // from class: jku
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b2) {
                                    case 0:
                                        ckuVar.Z(((kku) okuVar).a);
                                        break;
                                    case 1:
                                        ckuVar.t3(((mku) okuVar).b);
                                        break;
                                    case 2:
                                        ckuVar.o5(((nku) okuVar).a);
                                        break;
                                    default:
                                        ckuVar.Z(((nku) okuVar).a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO6);
                    }
                    Function0 function4 = (Function0) objO6;
                    boolean z9 = (i8 == 4 || ((i3 & 8) != 0 && wceVar.j(okuVar))) | (i7 == 32);
                    Object objO7 = wceVar.o0();
                    if (z9 || objO7 == pk5Var) {
                        final byte b5 = 3;
                        objO7 = new Function0() { // from class: jku
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                switch (b5) {
                                    case 0:
                                        ckuVar.Z(((kku) okuVar).a);
                                        break;
                                    case 1:
                                        ckuVar.t3(((mku) okuVar).b);
                                        break;
                                    case 2:
                                        ckuVar.o5(((nku) okuVar).a);
                                        break;
                                    default:
                                        ckuVar.Z(((nku) okuVar).a);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar.R0(objO7);
                    }
                    Function0 function5 = (Function0) objO7;
                    boolean z10 = i7 == 32;
                    Object objO8 = wceVar.o0();
                    if (z10 || objO8 == pk5Var) {
                        vau vauVar3 = new vau(0, ckuVar, cku.class, "dismissDialog", "dismissDialog()V", 0, (byte) 12);
                        wceVar.R0(vauVar3);
                        objO8 = vauVar3;
                    }
                    gsvVar.q(function4, function5, (Function0) ((dfh) objO8), wceVar, 3072);
                    wceVar.w(false);
                }
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) this, (Object) okuVar, (Object) ckuVar, i2, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0142 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:102:0x0144  */
    /* JADX WARN: Code duplicated, block: B:105:0x015d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0176  */
    /* JADX WARN: Code duplicated, block: B:111:0x0193 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x0198  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01df  */
    /* JADX WARN: Code duplicated, block: B:125:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:132:0x0205  */
    /* JADX WARN: Code duplicated, block: B:133:0x0207  */
    /* JADX WARN: Code duplicated, block: B:136:0x020e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0210  */
    /* JADX WARN: Code duplicated, block: B:140:0x022d  */
    /* JADX WARN: Code duplicated, block: B:141:0x022f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0236 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x023b  */
    /* JADX WARN: Code duplicated, block: B:151:0x0258  */
    /* JADX WARN: Code duplicated, block: B:154:0x0261 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:155:0x0263  */
    /* JADX WARN: Code duplicated, block: B:158:0x028d  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:164:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:174:0x0315  */
    /* JADX WARN: Code duplicated, block: B:175:0x0318  */
    /* JADX WARN: Code duplicated, block: B:177:0x0320  */
    /* JADX WARN: Code duplicated, block: B:178:0x0323  */
    /* JADX WARN: Code duplicated, block: B:180:0x032b  */
    /* JADX WARN: Code duplicated, block: B:181:0x032e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0336  */
    /* JADX WARN: Code duplicated, block: B:184:0x0339  */
    /* JADX WARN: Code duplicated, block: B:186:0x0341  */
    /* JADX WARN: Code duplicated, block: B:187:0x0344  */
    /* JADX WARN: Code duplicated, block: B:189:0x034c  */
    /* JADX WARN: Code duplicated, block: B:190:0x034f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0357  */
    /* JADX WARN: Code duplicated, block: B:193:0x035a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0362  */
    /* JADX WARN: Code duplicated, block: B:196:0x0365  */
    /* JADX WARN: Code duplicated, block: B:199:0x037f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0398  */
    /* JADX WARN: Code duplicated, block: B:204:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:206:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:207:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:209:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:210:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:213:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:214:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:216:0x03d2 A[LOOP:0: B:202:0x03ae->B:216:0x03d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x03de A[EDGE_INSN: B:217:0x03de->B:219:0x03e4 BREAK  A[LOOP:0: B:202:0x03ae->B:216:0x03d2]] */
    /* JADX WARN: Code duplicated, block: B:221:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:222:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:225:0x0400  */
    /* JADX WARN: Code duplicated, block: B:227:0x040a  */
    /* JADX WARN: Code duplicated, block: B:228:0x040d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0410  */
    /* JADX WARN: Code duplicated, block: B:231:0x0419  */
    /* JADX WARN: Code duplicated, block: B:235:0x042f  */
    /* JADX WARN: Code duplicated, block: B:238:0x043d  */
    /* JADX WARN: Code duplicated, block: B:240:0x03e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Code duplicated, block: B:98:0x013b  */
    /* JADX WARN: Type inference failed for: r2v50, types: [boolean] */
    public void o(vie vieVar, x6d x6dVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function0, boolean z2, rk5 rk5Var, int i2, int i3) {
        int i4;
        Function1 function5;
        int i5;
        int i6;
        Function0 function6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        int i10;
        int i11;
        boolean z4;
        Function1 function7;
        Function0 function8;
        Function1 function9;
        boolean z5;
        f6s f6sVarE;
        pk5 pk5Var;
        Function1 function10;
        Object objO0;
        Function1 function11;
        boolean z6;
        Object objO1;
        fjk fjkVar;
        Object objO2;
        uhl uhlVar;
        Object objD;
        boolean z7;
        boolean z8;
        Object objO3;
        boolean z9;
        Object objO4;
        boolean z10;
        Object objO5;
        boolean z11;
        Object objO6;
        byte b2;
        Object objO7;
        byte b3;
        Object objO8;
        hsq hsqVar;
        Object contents;
        String str;
        Object contents2;
        Number number;
        Double dValueOf;
        yhy yhyVar;
        why whyVar;
        Value value;
        List listM0;
        s05 s05Var;
        vz4 vz4VarB;
        rl9 rl9Var;
        Double dValueOf2;
        Object contents3;
        Number number2;
        ArrayList arrayList;
        ?? F;
        ArrayList arrayList2;
        Iterator it;
        Object next;
        Value value2;
        Object contents4;
        Double d2;
        Object objO9;
        Object objO10;
        int i12;
        vieVar.getClass();
        x6dVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1036025652);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(vieVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar.h(x6dVar) : wceVar.j(x6dVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function1) ? 256 : 128;
        }
        int i13 = i3 & 8;
        if (i13 == 0) {
            if ((i2 & 3072) == 0) {
                function5 = function2;
                i4 |= wceVar.j(function5) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (wceVar.j(function3)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i4 |= i12;
            }
            i5 = 196608 | i4;
            i6 = i3 & 64;
            if (i6 != 0) {
                if ((1572864 & i2) == 0) {
                    function6 = function0;
                    if (wceVar.j(function6)) {
                        i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i7 = 524288;
                    }
                    i5 |= i7;
                }
                i8 = i5 | 12582912;
                i9 = i3 & 256;
                if (i9 != 0) {
                    if ((100663296 & i2) == 0) {
                        z3 = z2;
                        if (wceVar.i(z3)) {
                            i10 = 67108864;
                        } else {
                            i10 = 33554432;
                        }
                        i8 |= i10;
                    }
                    i11 = i8;
                    if ((i11 & 38347923) != 38347922) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i11 & 1, z4)) {
                        pk5Var = qk5.a;
                        if (i13 != 0) {
                            objO10 = wceVar.o0();
                            if (objO10 == pk5Var) {
                                objO10 = new wd1((byte) 3);
                                wceVar.R0(objO10);
                            }
                            function10 = (Function1) objO10;
                        } else {
                            function10 = function5;
                        }
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new wd1((byte) 4);
                            wceVar.R0(objO0);
                        }
                        function11 = (Function1) objO0;
                        if (i6 != 0) {
                            objO9 = wceVar.o0();
                            if (objO9 == pk5Var) {
                                objO9 = new u6((byte) 23);
                                wceVar.R0(objO9);
                            }
                            function6 = (Function0) objO9;
                        }
                        if (i9 != 0) {
                            z3 = true;
                        }
                        ygk ygkVarO = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
                        if ((((i11 >> 21) & 14) ^ 6) > 4 || !wceVar.h(null)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        objO1 = wceVar.o0();
                        if (z6 || objO1 == pk5Var) {
                            wceVar.R0(null);
                            objO1 = null;
                        }
                        fjkVar = (fjk) objO1;
                        IconImage iconImageG = wv7.G(ygkVarO.a, cn3.o0(ygkVarO.b, wceVar, 0), wceVar);
                        objO2 = wceVar.o0();
                        if (objO2 == pk5Var) {
                            objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                            wceVar.R0(objO2);
                        }
                        uhlVar = (uhl) objO2;
                        objD = d6e.d(-975634703, -492369756, wceVar);
                        if (objD == pk5Var) {
                            objD = new yrq();
                            wceVar.R0(objD);
                        }
                        wceVar.w(false);
                        yrq yrqVar = (yrq) objD;
                        yrqVar.getClass();
                        if (((Boolean) uhlVar.getValue()).booleanValue() || !z3) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        ((nqw) yrqVar.i).setValue(Boolean.valueOf(z7));
                        Unit unit = Unit.a;
                        wceVar.w(false);
                        if ((3670016 & i11) == 1048576) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objO3 = wceVar.o0();
                        if (z8 || objO3 == pk5Var) {
                            objO3 = new cg1(function6, uhlVar, (byte) 0);
                            wceVar.R0(objO3);
                        }
                        Function1 function12 = (Function1) objO3;
                        yrqVar.getClass();
                        function12.getClass();
                        ((nqw) yrqVar.e).setValue(function12);
                        if ((i11 & 896) == 256) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objO4 = wceVar.o0();
                        if (z9 || objO4 == pk5Var) {
                            objO4 = new qq(function1, (byte) 6);
                            wceVar.R0(objO4);
                        }
                        Function1 function13 = (Function1) objO4;
                        function13.getClass();
                        ((nqw) yrqVar.d).setValue(function13);
                        if ((i11 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar.o0();
                        if (z10 || objO5 == pk5Var) {
                            objO5 = new qq(function10, (byte) 7);
                            wceVar.R0(objO5);
                        }
                        Function1 function14 = (Function1) objO5;
                        function14.getClass();
                        ((nqw) yrqVar.f).setValue(function14);
                        if ((57344 & i11) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objO6 = wceVar.o0();
                        if (!z11 || objO6 == pk5Var) {
                            b2 = 1;
                            objO6 = new ou(function3, uhlVar, b2);
                            wceVar.R0(objO6);
                        } else {
                            b2 = 1;
                        }
                        Function1 function15 = (Function1) objO6;
                        function15.getClass();
                        ((nqw) yrqVar.h).setValue(function15);
                        if ((458752 & i11) != 131072) {
                            b2 = 0;
                        }
                        objO7 = wceVar.o0();
                        b3 = 8;
                        if (b2 == 0 || objO7 == pk5Var) {
                            objO7 = new qq(function11, b3);
                            wceVar.R0(objO7);
                        }
                        Function1 function16 = (Function1) objO7;
                        function16.getClass();
                        ((nqw) yrqVar.g).setValue(function16);
                        Point pointR = tsi.R(vieVar);
                        wceVar.G0(593153859);
                        wceVar.G0(-492369756);
                        objO8 = wceVar.o0();
                        if (objO8 == pk5Var) {
                            objO8 = new hsq();
                            wceVar.R0(objO8);
                        }
                        wceVar.w(false);
                        hsqVar = (hsq) objO8;
                        hsqVar.getClass();
                        ((nqw) hsqVar.a).setValue(yrqVar);
                        ((nqw) hsqVar.c).setValue(iconImageG);
                        ((nqw) hsqVar.b).setValue(fos.S(ygkVarO.c));
                        ((nqw) hsqVar.d).setValue(ygkVarO.f);
                        if (fjkVar != null) {
                            contents = fjkVar.a.a.getContents();
                            if (contents instanceof String) {
                                str = (String) contents;
                            } else {
                                str = null;
                            }
                            ((nqw) hsqVar.j).setValue(str);
                            contents2 = fjkVar.d.a.getContents();
                            if (contents2 instanceof Number) {
                                number = (Number) contents2;
                            } else {
                                number = null;
                            }
                            if (number != null) {
                                dValueOf = Double.valueOf(number.doubleValue());
                            } else {
                                dValueOf = null;
                            }
                            ((nqw) hsqVar.r).setValue(dValueOf);
                            ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                            yhyVar = fjkVar.h;
                            if (Intrinsics.f(yhyVar, yhy.g)) {
                                whyVar = why.e;
                            } else if (Intrinsics.f(yhyVar, yhy.i)) {
                                whyVar = why.g;
                            } else if (Intrinsics.f(yhyVar, yhy.j)) {
                                whyVar = why.h;
                            } else if (Intrinsics.f(yhyVar, yhy.h)) {
                                whyVar = why.f;
                            } else if (Intrinsics.f(yhyVar, yhy.k)) {
                                whyVar = why.i;
                            } else if (Intrinsics.f(yhyVar, yhy.l)) {
                                whyVar = why.j;
                            } else if (Intrinsics.f(yhyVar, yhy.e)) {
                                whyVar = why.c;
                            } else if (Intrinsics.f(yhyVar, yhy.f)) {
                                whyVar = why.d;
                            } else {
                                Intrinsics.f(yhyVar, yhy.d);
                                whyVar = why.b;
                            }
                            ((nqw) hsqVar.i).setValue(whyVar);
                            value = fjkVar.e.a;
                            if (value.getContents() instanceof ArrayList) {
                                listM0 = null;
                                break;
                            }
                            Object contents5 = value.getContents();
                            contents5.getClass();
                            arrayList = (ArrayList) contents5;
                            F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                            if (arrayList.size() > F) {
                                listM0 = null;
                                break;
                            }
                            arrayList2 = new ArrayList();
                            List listSubList = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                            listSubList.getClass();
                            it = listSubList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    listM0 = CollectionsKt.M0(arrayList2);
                                    break;
                                }
                                next = it.next();
                                if (next instanceof Value) {
                                    value2 = (Value) next;
                                } else {
                                    value2 = null;
                                }
                                if (value2 != null) {
                                    contents4 = value2.getContents();
                                } else {
                                    contents4 = null;
                                }
                                if (contents4 instanceof Double) {
                                    d2 = (Double) contents4;
                                } else {
                                    d2 = null;
                                }
                                if (d2 != null) {
                                    listM0 = null;
                                    break;
                                }
                                arrayList2.add(Double.valueOf(d2.doubleValue()));
                            }
                            ((nqw) hsqVar.o).setValue(listM0);
                            s05Var = fjkVar.i;
                            if (s05Var != null) {
                                vz4VarB = s05Var.b();
                            } else {
                                vz4VarB = null;
                            }
                            ((nqw) hsqVar.E).setValue(vz4VarB);
                            rl9Var = fjkVar.j;
                            if (rl9Var != null) {
                                contents3 = rl9Var.a.getContents();
                                if (contents3 instanceof Number) {
                                    number2 = (Number) contents3;
                                } else {
                                    number2 = null;
                                }
                                if (number2 != null) {
                                    dValueOf2 = Double.valueOf(number2.doubleValue());
                                } else {
                                    dValueOf2 = null;
                                }
                            } else {
                                dValueOf2 = null;
                            }
                            ((nqw) hsqVar.F).setValue(dValueOf2);
                            Unit unit2 = Unit.a;
                        }
                        p2j.o(pointR, hsqVar, wceVar, 8);
                        wceVar.w(false);
                        function8 = function6;
                        function9 = function10;
                        function7 = function11;
                    } else {
                        wceVar.w0();
                        function7 = function4;
                        function8 = function6;
                        function9 = function5;
                    }
                    z5 = z3;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
                    }
                }
                i8 = i5 | 113246208;
                z3 = z2;
                i11 = i8;
                if ((i11 & 38347923) != 38347922) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i11 & 1, z4)) {
                    pk5Var = qk5.a;
                    if (i13 != 0) {
                        objO10 = wceVar.o0();
                        if (objO10 == pk5Var) {
                            objO10 = new wd1((byte) 3);
                            wceVar.R0(objO10);
                        }
                        function10 = (Function1) objO10;
                    } else {
                        function10 = function5;
                    }
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new wd1((byte) 4);
                        wceVar.R0(objO0);
                    }
                    function11 = (Function1) objO0;
                    if (i6 != 0) {
                        objO9 = wceVar.o0();
                        if (objO9 == pk5Var) {
                            objO9 = new u6((byte) 23);
                            wceVar.R0(objO9);
                        }
                        function6 = (Function0) objO9;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    ygk ygkVarO2 = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
                    if ((((i11 >> 21) & 14) ^ 6) > 4) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z6) {
                        wceVar.R0(null);
                        objO1 = null;
                    } else {
                        wceVar.R0(null);
                        objO1 = null;
                    }
                    fjkVar = (fjk) objO1;
                    IconImage iconImageG2 = wv7.G(ygkVarO2.a, cn3.o0(ygkVarO2.b, wceVar, 0), wceVar);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                        wceVar.R0(objO2);
                    }
                    uhlVar = (uhl) objO2;
                    objD = d6e.d(-975634703, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new yrq();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    yrq yrqVar2 = (yrq) objD;
                    yrqVar2.getClass();
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    ((nqw) yrqVar2.i).setValue(Boolean.valueOf(z7));
                    Unit unit3 = Unit.a;
                    wceVar.w(false);
                    if ((3670016 & i11) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO3 = wceVar.o0();
                    if (z8) {
                        objO3 = new cg1(function6, uhlVar, (byte) 0);
                        wceVar.R0(objO3);
                    } else {
                        objO3 = new cg1(function6, uhlVar, (byte) 0);
                        wceVar.R0(objO3);
                    }
                    Function1 function17 = (Function1) objO3;
                    yrqVar2.getClass();
                    function17.getClass();
                    ((nqw) yrqVar2.e).setValue(function17);
                    if ((i11 & 896) == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z9) {
                        objO4 = new qq(function1, (byte) 6);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new qq(function1, (byte) 6);
                        wceVar.R0(objO4);
                    }
                    Function1 function18 = (Function1) objO4;
                    function18.getClass();
                    ((nqw) yrqVar2.d).setValue(function18);
                    if ((i11 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z10) {
                        objO5 = new qq(function10, (byte) 7);
                        wceVar.R0(objO5);
                    } else {
                        objO5 = new qq(function10, (byte) 7);
                        wceVar.R0(objO5);
                    }
                    Function1 function19 = (Function1) objO5;
                    function19.getClass();
                    ((nqw) yrqVar2.f).setValue(function19);
                    if ((57344 & i11) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO6 = wceVar.o0();
                    if (z11) {
                        b2 = 1;
                        objO6 = new ou(function3, uhlVar, b2);
                        wceVar.R0(objO6);
                    } else {
                        b2 = 1;
                        objO6 = new ou(function3, uhlVar, b2);
                        wceVar.R0(objO6);
                    }
                    Function1 function110 = (Function1) objO6;
                    function110.getClass();
                    ((nqw) yrqVar2.h).setValue(function110);
                    if ((458752 & i11) != 131072) {
                        b2 = 0;
                    }
                    objO7 = wceVar.o0();
                    b3 = 8;
                    if (b2 == 0) {
                        objO7 = new qq(function11, b3);
                        wceVar.R0(objO7);
                    } else {
                        objO7 = new qq(function11, b3);
                        wceVar.R0(objO7);
                    }
                    Function1 function111 = (Function1) objO7;
                    function111.getClass();
                    ((nqw) yrqVar2.g).setValue(function111);
                    Point pointR2 = tsi.R(vieVar);
                    wceVar.G0(593153859);
                    wceVar.G0(-492369756);
                    objO8 = wceVar.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new hsq();
                        wceVar.R0(objO8);
                    }
                    wceVar.w(false);
                    hsqVar = (hsq) objO8;
                    hsqVar.getClass();
                    ((nqw) hsqVar.a).setValue(yrqVar2);
                    ((nqw) hsqVar.c).setValue(iconImageG2);
                    ((nqw) hsqVar.b).setValue(fos.S(ygkVarO2.c));
                    ((nqw) hsqVar.d).setValue(ygkVarO2.f);
                    if (fjkVar != null) {
                        contents = fjkVar.a.a.getContents();
                        if (contents instanceof String) {
                            str = (String) contents;
                        } else {
                            str = null;
                        }
                        ((nqw) hsqVar.j).setValue(str);
                        contents2 = fjkVar.d.a.getContents();
                        if (contents2 instanceof Number) {
                            number = (Number) contents2;
                        } else {
                            number = null;
                        }
                        if (number != null) {
                            dValueOf = Double.valueOf(number.doubleValue());
                        } else {
                            dValueOf = null;
                        }
                        ((nqw) hsqVar.r).setValue(dValueOf);
                        ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                        yhyVar = fjkVar.h;
                        if (Intrinsics.f(yhyVar, yhy.g)) {
                            whyVar = why.e;
                        } else if (Intrinsics.f(yhyVar, yhy.i)) {
                            whyVar = why.g;
                        } else if (Intrinsics.f(yhyVar, yhy.j)) {
                            whyVar = why.h;
                        } else if (Intrinsics.f(yhyVar, yhy.h)) {
                            whyVar = why.f;
                        } else if (Intrinsics.f(yhyVar, yhy.k)) {
                            whyVar = why.i;
                        } else if (Intrinsics.f(yhyVar, yhy.l)) {
                            whyVar = why.j;
                        } else if (Intrinsics.f(yhyVar, yhy.e)) {
                            whyVar = why.c;
                        } else if (Intrinsics.f(yhyVar, yhy.f)) {
                            whyVar = why.d;
                        } else {
                            Intrinsics.f(yhyVar, yhy.d);
                            whyVar = why.b;
                        }
                        ((nqw) hsqVar.i).setValue(whyVar);
                        value = fjkVar.e.a;
                        if (value.getContents() instanceof ArrayList) {
                            listM0 = null;
                            break;
                        }
                        Object contents6 = value.getContents();
                        contents6.getClass();
                        arrayList = (ArrayList) contents6;
                        F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                        if (arrayList.size() > F) {
                            listM0 = null;
                            break;
                        }
                        arrayList2 = new ArrayList();
                        List listSubList2 = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                        listSubList2.getClass();
                        it = listSubList2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                listM0 = CollectionsKt.M0(arrayList2);
                                break;
                            }
                            next = it.next();
                            if (next instanceof Value) {
                                value2 = (Value) next;
                            } else {
                                value2 = null;
                            }
                            if (value2 != null) {
                                contents4 = value2.getContents();
                            } else {
                                contents4 = null;
                            }
                            if (contents4 instanceof Double) {
                                d2 = (Double) contents4;
                            } else {
                                d2 = null;
                            }
                            if (d2 != null) {
                                listM0 = null;
                                break;
                            }
                            arrayList2.add(Double.valueOf(d2.doubleValue()));
                        }
                        ((nqw) hsqVar.o).setValue(listM0);
                        s05Var = fjkVar.i;
                        if (s05Var != null) {
                            vz4VarB = s05Var.b();
                        } else {
                            vz4VarB = null;
                        }
                        ((nqw) hsqVar.E).setValue(vz4VarB);
                        rl9Var = fjkVar.j;
                        if (rl9Var != null) {
                            contents3 = rl9Var.a.getContents();
                            if (contents3 instanceof Number) {
                                number2 = (Number) contents3;
                            } else {
                                number2 = null;
                            }
                            if (number2 != null) {
                                dValueOf2 = Double.valueOf(number2.doubleValue());
                            } else {
                                dValueOf2 = null;
                            }
                        } else {
                            dValueOf2 = null;
                        }
                        ((nqw) hsqVar.F).setValue(dValueOf2);
                        Unit unit4 = Unit.a;
                    }
                    p2j.o(pointR2, hsqVar, wceVar, 8);
                    wceVar.w(false);
                    function8 = function6;
                    function9 = function10;
                    function7 = function11;
                } else {
                    wceVar.w0();
                    function7 = function4;
                    function8 = function6;
                    function9 = function5;
                }
                z5 = z3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
                }
            }
            i5 = 1769472 | i4;
            function6 = function0;
            i8 = i5 | 12582912;
            i9 = i3 & 256;
            if (i9 != 0) {
                if ((100663296 & i2) == 0) {
                    z3 = z2;
                    if (wceVar.i(z3)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                i11 = i8;
                if ((i11 & 38347923) != 38347922) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i11 & 1, z4)) {
                    pk5Var = qk5.a;
                    if (i13 != 0) {
                        objO10 = wceVar.o0();
                        if (objO10 == pk5Var) {
                            objO10 = new wd1((byte) 3);
                            wceVar.R0(objO10);
                        }
                        function10 = (Function1) objO10;
                    } else {
                        function10 = function5;
                    }
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new wd1((byte) 4);
                        wceVar.R0(objO0);
                    }
                    function11 = (Function1) objO0;
                    if (i6 != 0) {
                        objO9 = wceVar.o0();
                        if (objO9 == pk5Var) {
                            objO9 = new u6((byte) 23);
                            wceVar.R0(objO9);
                        }
                        function6 = (Function0) objO9;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    ygk ygkVarO3 = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
                    if ((((i11 >> 21) & 14) ^ 6) > 4) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z6) {
                        wceVar.R0(null);
                        objO1 = null;
                    } else {
                        wceVar.R0(null);
                        objO1 = null;
                    }
                    fjkVar = (fjk) objO1;
                    IconImage iconImageG3 = wv7.G(ygkVarO3.a, cn3.o0(ygkVarO3.b, wceVar, 0), wceVar);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                        wceVar.R0(objO2);
                    }
                    uhlVar = (uhl) objO2;
                    objD = d6e.d(-975634703, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new yrq();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    yrq yrqVar3 = (yrq) objD;
                    yrqVar3.getClass();
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    ((nqw) yrqVar3.i).setValue(Boolean.valueOf(z7));
                    Unit unit5 = Unit.a;
                    wceVar.w(false);
                    if ((3670016 & i11) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO3 = wceVar.o0();
                    if (z8) {
                        objO3 = new cg1(function6, uhlVar, (byte) 0);
                        wceVar.R0(objO3);
                    } else {
                        objO3 = new cg1(function6, uhlVar, (byte) 0);
                        wceVar.R0(objO3);
                    }
                    Function1 function112 = (Function1) objO3;
                    yrqVar3.getClass();
                    function112.getClass();
                    ((nqw) yrqVar3.e).setValue(function112);
                    if ((i11 & 896) == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z9) {
                        objO4 = new qq(function1, (byte) 6);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new qq(function1, (byte) 6);
                        wceVar.R0(objO4);
                    }
                    Function1 function113 = (Function1) objO4;
                    function113.getClass();
                    ((nqw) yrqVar3.d).setValue(function113);
                    if ((i11 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z10) {
                        objO5 = new qq(function10, (byte) 7);
                        wceVar.R0(objO5);
                    } else {
                        objO5 = new qq(function10, (byte) 7);
                        wceVar.R0(objO5);
                    }
                    Function1 function114 = (Function1) objO5;
                    function114.getClass();
                    ((nqw) yrqVar3.f).setValue(function114);
                    if ((57344 & i11) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO6 = wceVar.o0();
                    if (z11) {
                        b2 = 1;
                        objO6 = new ou(function3, uhlVar, b2);
                        wceVar.R0(objO6);
                    } else {
                        b2 = 1;
                        objO6 = new ou(function3, uhlVar, b2);
                        wceVar.R0(objO6);
                    }
                    Function1 function115 = (Function1) objO6;
                    function115.getClass();
                    ((nqw) yrqVar3.h).setValue(function115);
                    if ((458752 & i11) != 131072) {
                        b2 = 0;
                    }
                    objO7 = wceVar.o0();
                    b3 = 8;
                    if (b2 == 0) {
                        objO7 = new qq(function11, b3);
                        wceVar.R0(objO7);
                    } else {
                        objO7 = new qq(function11, b3);
                        wceVar.R0(objO7);
                    }
                    Function1 function116 = (Function1) objO7;
                    function116.getClass();
                    ((nqw) yrqVar3.g).setValue(function116);
                    Point pointR3 = tsi.R(vieVar);
                    wceVar.G0(593153859);
                    wceVar.G0(-492369756);
                    objO8 = wceVar.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new hsq();
                        wceVar.R0(objO8);
                    }
                    wceVar.w(false);
                    hsqVar = (hsq) objO8;
                    hsqVar.getClass();
                    ((nqw) hsqVar.a).setValue(yrqVar3);
                    ((nqw) hsqVar.c).setValue(iconImageG3);
                    ((nqw) hsqVar.b).setValue(fos.S(ygkVarO3.c));
                    ((nqw) hsqVar.d).setValue(ygkVarO3.f);
                    if (fjkVar != null) {
                        contents = fjkVar.a.a.getContents();
                        if (contents instanceof String) {
                            str = (String) contents;
                        } else {
                            str = null;
                        }
                        ((nqw) hsqVar.j).setValue(str);
                        contents2 = fjkVar.d.a.getContents();
                        if (contents2 instanceof Number) {
                            number = (Number) contents2;
                        } else {
                            number = null;
                        }
                        if (number != null) {
                            dValueOf = Double.valueOf(number.doubleValue());
                        } else {
                            dValueOf = null;
                        }
                        ((nqw) hsqVar.r).setValue(dValueOf);
                        ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                        yhyVar = fjkVar.h;
                        if (Intrinsics.f(yhyVar, yhy.g)) {
                            whyVar = why.e;
                        } else if (Intrinsics.f(yhyVar, yhy.i)) {
                            whyVar = why.g;
                        } else if (Intrinsics.f(yhyVar, yhy.j)) {
                            whyVar = why.h;
                        } else if (Intrinsics.f(yhyVar, yhy.h)) {
                            whyVar = why.f;
                        } else if (Intrinsics.f(yhyVar, yhy.k)) {
                            whyVar = why.i;
                        } else if (Intrinsics.f(yhyVar, yhy.l)) {
                            whyVar = why.j;
                        } else if (Intrinsics.f(yhyVar, yhy.e)) {
                            whyVar = why.c;
                        } else if (Intrinsics.f(yhyVar, yhy.f)) {
                            whyVar = why.d;
                        } else {
                            Intrinsics.f(yhyVar, yhy.d);
                            whyVar = why.b;
                        }
                        ((nqw) hsqVar.i).setValue(whyVar);
                        value = fjkVar.e.a;
                        if (value.getContents() instanceof ArrayList) {
                            listM0 = null;
                            break;
                        }
                        Object contents7 = value.getContents();
                        contents7.getClass();
                        arrayList = (ArrayList) contents7;
                        F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                        if (arrayList.size() > F) {
                            listM0 = null;
                            break;
                        }
                        arrayList2 = new ArrayList();
                        List listSubList3 = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                        listSubList3.getClass();
                        it = listSubList3.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                listM0 = CollectionsKt.M0(arrayList2);
                                break;
                            }
                            next = it.next();
                            if (next instanceof Value) {
                                value2 = (Value) next;
                            } else {
                                value2 = null;
                            }
                            if (value2 != null) {
                                contents4 = value2.getContents();
                            } else {
                                contents4 = null;
                            }
                            if (contents4 instanceof Double) {
                                d2 = (Double) contents4;
                            } else {
                                d2 = null;
                            }
                            if (d2 != null) {
                                listM0 = null;
                                break;
                            }
                            arrayList2.add(Double.valueOf(d2.doubleValue()));
                        }
                        ((nqw) hsqVar.o).setValue(listM0);
                        s05Var = fjkVar.i;
                        if (s05Var != null) {
                            vz4VarB = s05Var.b();
                        } else {
                            vz4VarB = null;
                        }
                        ((nqw) hsqVar.E).setValue(vz4VarB);
                        rl9Var = fjkVar.j;
                        if (rl9Var != null) {
                            contents3 = rl9Var.a.getContents();
                            if (contents3 instanceof Number) {
                                number2 = (Number) contents3;
                            } else {
                                number2 = null;
                            }
                            if (number2 != null) {
                                dValueOf2 = Double.valueOf(number2.doubleValue());
                            } else {
                                dValueOf2 = null;
                            }
                        } else {
                            dValueOf2 = null;
                        }
                        ((nqw) hsqVar.F).setValue(dValueOf2);
                        Unit unit6 = Unit.a;
                    }
                    p2j.o(pointR3, hsqVar, wceVar, 8);
                    wceVar.w(false);
                    function8 = function6;
                    function9 = function10;
                    function7 = function11;
                } else {
                    wceVar.w0();
                    function7 = function4;
                    function8 = function6;
                    function9 = function5;
                }
                z5 = z3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
                }
            }
            i8 = i5 | 113246208;
            z3 = z2;
            i11 = i8;
            if ((i11 & 38347923) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i11 & 1, z4)) {
                pk5Var = qk5.a;
                if (i13 != 0) {
                    objO10 = wceVar.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new wd1((byte) 3);
                        wceVar.R0(objO10);
                    }
                    function10 = (Function1) objO10;
                } else {
                    function10 = function5;
                }
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new wd1((byte) 4);
                    wceVar.R0(objO0);
                }
                function11 = (Function1) objO0;
                if (i6 != 0) {
                    objO9 = wceVar.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new u6((byte) 23);
                        wceVar.R0(objO9);
                    }
                    function6 = (Function0) objO9;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                ygk ygkVarO4 = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
                if ((((i11 >> 21) & 14) ^ 6) > 4) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                objO1 = wceVar.o0();
                if (z6) {
                    wceVar.R0(null);
                    objO1 = null;
                } else {
                    wceVar.R0(null);
                    objO1 = null;
                }
                fjkVar = (fjk) objO1;
                IconImage iconImageG4 = wv7.G(ygkVarO4.a, cn3.o0(ygkVarO4.b, wceVar, 0), wceVar);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO2);
                }
                uhlVar = (uhl) objO2;
                objD = d6e.d(-975634703, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new yrq();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                yrq yrqVar4 = (yrq) objD;
                yrqVar4.getClass();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                ((nqw) yrqVar4.i).setValue(Boolean.valueOf(z7));
                Unit unit7 = Unit.a;
                wceVar.w(false);
                if ((3670016 & i11) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO3 = wceVar.o0();
                if (z8) {
                    objO3 = new cg1(function6, uhlVar, (byte) 0);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new cg1(function6, uhlVar, (byte) 0);
                    wceVar.R0(objO3);
                }
                Function1 function117 = (Function1) objO3;
                yrqVar4.getClass();
                function117.getClass();
                ((nqw) yrqVar4.e).setValue(function117);
                if ((i11 & 896) == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO4 = wceVar.o0();
                if (z9) {
                    objO4 = new qq(function1, (byte) 6);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new qq(function1, (byte) 6);
                    wceVar.R0(objO4);
                }
                Function1 function118 = (Function1) objO4;
                function118.getClass();
                ((nqw) yrqVar4.d).setValue(function118);
                if ((i11 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar.o0();
                if (z10) {
                    objO5 = new qq(function10, (byte) 7);
                    wceVar.R0(objO5);
                } else {
                    objO5 = new qq(function10, (byte) 7);
                    wceVar.R0(objO5);
                }
                Function1 function119 = (Function1) objO5;
                function119.getClass();
                ((nqw) yrqVar4.f).setValue(function119);
                if ((57344 & i11) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO6 = wceVar.o0();
                if (z11) {
                    b2 = 1;
                    objO6 = new ou(function3, uhlVar, b2);
                    wceVar.R0(objO6);
                } else {
                    b2 = 1;
                    objO6 = new ou(function3, uhlVar, b2);
                    wceVar.R0(objO6);
                }
                Function1 function1110 = (Function1) objO6;
                function1110.getClass();
                ((nqw) yrqVar4.h).setValue(function1110);
                if ((458752 & i11) != 131072) {
                    b2 = 0;
                }
                objO7 = wceVar.o0();
                b3 = 8;
                if (b2 == 0) {
                    objO7 = new qq(function11, b3);
                    wceVar.R0(objO7);
                } else {
                    objO7 = new qq(function11, b3);
                    wceVar.R0(objO7);
                }
                Function1 function1111 = (Function1) objO7;
                function1111.getClass();
                ((nqw) yrqVar4.g).setValue(function1111);
                Point pointR4 = tsi.R(vieVar);
                wceVar.G0(593153859);
                wceVar.G0(-492369756);
                objO8 = wceVar.o0();
                if (objO8 == pk5Var) {
                    objO8 = new hsq();
                    wceVar.R0(objO8);
                }
                wceVar.w(false);
                hsqVar = (hsq) objO8;
                hsqVar.getClass();
                ((nqw) hsqVar.a).setValue(yrqVar4);
                ((nqw) hsqVar.c).setValue(iconImageG4);
                ((nqw) hsqVar.b).setValue(fos.S(ygkVarO4.c));
                ((nqw) hsqVar.d).setValue(ygkVarO4.f);
                if (fjkVar != null) {
                    contents = fjkVar.a.a.getContents();
                    if (contents instanceof String) {
                        str = (String) contents;
                    } else {
                        str = null;
                    }
                    ((nqw) hsqVar.j).setValue(str);
                    contents2 = fjkVar.d.a.getContents();
                    if (contents2 instanceof Number) {
                        number = (Number) contents2;
                    } else {
                        number = null;
                    }
                    if (number != null) {
                        dValueOf = Double.valueOf(number.doubleValue());
                    } else {
                        dValueOf = null;
                    }
                    ((nqw) hsqVar.r).setValue(dValueOf);
                    ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                    yhyVar = fjkVar.h;
                    if (Intrinsics.f(yhyVar, yhy.g)) {
                        whyVar = why.e;
                    } else if (Intrinsics.f(yhyVar, yhy.i)) {
                        whyVar = why.g;
                    } else if (Intrinsics.f(yhyVar, yhy.j)) {
                        whyVar = why.h;
                    } else if (Intrinsics.f(yhyVar, yhy.h)) {
                        whyVar = why.f;
                    } else if (Intrinsics.f(yhyVar, yhy.k)) {
                        whyVar = why.i;
                    } else if (Intrinsics.f(yhyVar, yhy.l)) {
                        whyVar = why.j;
                    } else if (Intrinsics.f(yhyVar, yhy.e)) {
                        whyVar = why.c;
                    } else if (Intrinsics.f(yhyVar, yhy.f)) {
                        whyVar = why.d;
                    } else {
                        Intrinsics.f(yhyVar, yhy.d);
                        whyVar = why.b;
                    }
                    ((nqw) hsqVar.i).setValue(whyVar);
                    value = fjkVar.e.a;
                    if (value.getContents() instanceof ArrayList) {
                        listM0 = null;
                        break;
                    }
                    Object contents8 = value.getContents();
                    contents8.getClass();
                    arrayList = (ArrayList) contents8;
                    F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                    if (arrayList.size() > F) {
                        listM0 = null;
                        break;
                    }
                    arrayList2 = new ArrayList();
                    List listSubList4 = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                    listSubList4.getClass();
                    it = listSubList4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            listM0 = CollectionsKt.M0(arrayList2);
                            break;
                        }
                        next = it.next();
                        if (next instanceof Value) {
                            value2 = (Value) next;
                        } else {
                            value2 = null;
                        }
                        if (value2 != null) {
                            contents4 = value2.getContents();
                        } else {
                            contents4 = null;
                        }
                        if (contents4 instanceof Double) {
                            d2 = (Double) contents4;
                        } else {
                            d2 = null;
                        }
                        if (d2 != null) {
                            listM0 = null;
                            break;
                        }
                        arrayList2.add(Double.valueOf(d2.doubleValue()));
                    }
                    ((nqw) hsqVar.o).setValue(listM0);
                    s05Var = fjkVar.i;
                    if (s05Var != null) {
                        vz4VarB = s05Var.b();
                    } else {
                        vz4VarB = null;
                    }
                    ((nqw) hsqVar.E).setValue(vz4VarB);
                    rl9Var = fjkVar.j;
                    if (rl9Var != null) {
                        contents3 = rl9Var.a.getContents();
                        if (contents3 instanceof Number) {
                            number2 = (Number) contents3;
                        } else {
                            number2 = null;
                        }
                        if (number2 != null) {
                            dValueOf2 = Double.valueOf(number2.doubleValue());
                        } else {
                            dValueOf2 = null;
                        }
                    } else {
                        dValueOf2 = null;
                    }
                    ((nqw) hsqVar.F).setValue(dValueOf2);
                    Unit unit8 = Unit.a;
                }
                p2j.o(pointR4, hsqVar, wceVar, 8);
                wceVar.w(false);
                function8 = function6;
                function9 = function10;
                function7 = function11;
            } else {
                wceVar.w0();
                function7 = function4;
                function8 = function6;
                function9 = function5;
            }
            z5 = z3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
            }
        }
        i4 |= 3072;
        function5 = function2;
        if ((i2 & 24576) == 0) {
            if (wceVar.j(function3)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i4 |= i12;
        }
        i5 = 196608 | i4;
        i6 = i3 & 64;
        if (i6 != 0) {
            if ((1572864 & i2) == 0) {
                function6 = function0;
                if (wceVar.j(function6)) {
                    i7 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i7 = 524288;
                }
                i5 |= i7;
            }
            i8 = i5 | 12582912;
            i9 = i3 & 256;
            if (i9 != 0) {
                if ((100663296 & i2) == 0) {
                    z3 = z2;
                    if (wceVar.i(z3)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                i11 = i8;
                if ((i11 & 38347923) != 38347922) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i11 & 1, z4)) {
                    pk5Var = qk5.a;
                    if (i13 != 0) {
                        objO10 = wceVar.o0();
                        if (objO10 == pk5Var) {
                            objO10 = new wd1((byte) 3);
                            wceVar.R0(objO10);
                        }
                        function10 = (Function1) objO10;
                    } else {
                        function10 = function5;
                    }
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new wd1((byte) 4);
                        wceVar.R0(objO0);
                    }
                    function11 = (Function1) objO0;
                    if (i6 != 0) {
                        objO9 = wceVar.o0();
                        if (objO9 == pk5Var) {
                            objO9 = new u6((byte) 23);
                            wceVar.R0(objO9);
                        }
                        function6 = (Function0) objO9;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    ygk ygkVarO5 = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
                    if ((((i11 >> 21) & 14) ^ 6) > 4) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    objO1 = wceVar.o0();
                    if (z6) {
                        wceVar.R0(null);
                        objO1 = null;
                    } else {
                        wceVar.R0(null);
                        objO1 = null;
                    }
                    fjkVar = (fjk) objO1;
                    IconImage iconImageG5 = wv7.G(ygkVarO5.a, cn3.o0(ygkVarO5.b, wceVar, 0), wceVar);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                        wceVar.R0(objO2);
                    }
                    uhlVar = (uhl) objO2;
                    objD = d6e.d(-975634703, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new yrq();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    yrq yrqVar5 = (yrq) objD;
                    yrqVar5.getClass();
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    ((nqw) yrqVar5.i).setValue(Boolean.valueOf(z7));
                    Unit unit9 = Unit.a;
                    wceVar.w(false);
                    if ((3670016 & i11) == 1048576) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objO3 = wceVar.o0();
                    if (z8) {
                        objO3 = new cg1(function6, uhlVar, (byte) 0);
                        wceVar.R0(objO3);
                    } else {
                        objO3 = new cg1(function6, uhlVar, (byte) 0);
                        wceVar.R0(objO3);
                    }
                    Function1 function1112 = (Function1) objO3;
                    yrqVar5.getClass();
                    function1112.getClass();
                    ((nqw) yrqVar5.e).setValue(function1112);
                    if ((i11 & 896) == 256) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO4 = wceVar.o0();
                    if (z9) {
                        objO4 = new qq(function1, (byte) 6);
                        wceVar.R0(objO4);
                    } else {
                        objO4 = new qq(function1, (byte) 6);
                        wceVar.R0(objO4);
                    }
                    Function1 function1113 = (Function1) objO4;
                    function1113.getClass();
                    ((nqw) yrqVar5.d).setValue(function1113);
                    if ((i11 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar.o0();
                    if (z10) {
                        objO5 = new qq(function10, (byte) 7);
                        wceVar.R0(objO5);
                    } else {
                        objO5 = new qq(function10, (byte) 7);
                        wceVar.R0(objO5);
                    }
                    Function1 function1114 = (Function1) objO5;
                    function1114.getClass();
                    ((nqw) yrqVar5.f).setValue(function1114);
                    if ((57344 & i11) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objO6 = wceVar.o0();
                    if (z11) {
                        b2 = 1;
                        objO6 = new ou(function3, uhlVar, b2);
                        wceVar.R0(objO6);
                    } else {
                        b2 = 1;
                        objO6 = new ou(function3, uhlVar, b2);
                        wceVar.R0(objO6);
                    }
                    Function1 function1115 = (Function1) objO6;
                    function1115.getClass();
                    ((nqw) yrqVar5.h).setValue(function1115);
                    if ((458752 & i11) != 131072) {
                        b2 = 0;
                    }
                    objO7 = wceVar.o0();
                    b3 = 8;
                    if (b2 == 0) {
                        objO7 = new qq(function11, b3);
                        wceVar.R0(objO7);
                    } else {
                        objO7 = new qq(function11, b3);
                        wceVar.R0(objO7);
                    }
                    Function1 function1116 = (Function1) objO7;
                    function1116.getClass();
                    ((nqw) yrqVar5.g).setValue(function1116);
                    Point pointR5 = tsi.R(vieVar);
                    wceVar.G0(593153859);
                    wceVar.G0(-492369756);
                    objO8 = wceVar.o0();
                    if (objO8 == pk5Var) {
                        objO8 = new hsq();
                        wceVar.R0(objO8);
                    }
                    wceVar.w(false);
                    hsqVar = (hsq) objO8;
                    hsqVar.getClass();
                    ((nqw) hsqVar.a).setValue(yrqVar5);
                    ((nqw) hsqVar.c).setValue(iconImageG5);
                    ((nqw) hsqVar.b).setValue(fos.S(ygkVarO5.c));
                    ((nqw) hsqVar.d).setValue(ygkVarO5.f);
                    if (fjkVar != null) {
                        contents = fjkVar.a.a.getContents();
                        if (contents instanceof String) {
                            str = (String) contents;
                        } else {
                            str = null;
                        }
                        ((nqw) hsqVar.j).setValue(str);
                        contents2 = fjkVar.d.a.getContents();
                        if (contents2 instanceof Number) {
                            number = (Number) contents2;
                        } else {
                            number = null;
                        }
                        if (number != null) {
                            dValueOf = Double.valueOf(number.doubleValue());
                        } else {
                            dValueOf = null;
                        }
                        ((nqw) hsqVar.r).setValue(dValueOf);
                        ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                        yhyVar = fjkVar.h;
                        if (Intrinsics.f(yhyVar, yhy.g)) {
                            whyVar = why.e;
                        } else if (Intrinsics.f(yhyVar, yhy.i)) {
                            whyVar = why.g;
                        } else if (Intrinsics.f(yhyVar, yhy.j)) {
                            whyVar = why.h;
                        } else if (Intrinsics.f(yhyVar, yhy.h)) {
                            whyVar = why.f;
                        } else if (Intrinsics.f(yhyVar, yhy.k)) {
                            whyVar = why.i;
                        } else if (Intrinsics.f(yhyVar, yhy.l)) {
                            whyVar = why.j;
                        } else if (Intrinsics.f(yhyVar, yhy.e)) {
                            whyVar = why.c;
                        } else if (Intrinsics.f(yhyVar, yhy.f)) {
                            whyVar = why.d;
                        } else {
                            Intrinsics.f(yhyVar, yhy.d);
                            whyVar = why.b;
                        }
                        ((nqw) hsqVar.i).setValue(whyVar);
                        value = fjkVar.e.a;
                        if (value.getContents() instanceof ArrayList) {
                            listM0 = null;
                            break;
                        }
                        Object contents9 = value.getContents();
                        contents9.getClass();
                        arrayList = (ArrayList) contents9;
                        F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                        if (arrayList.size() > F) {
                            listM0 = null;
                            break;
                        }
                        arrayList2 = new ArrayList();
                        List listSubList5 = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                        listSubList5.getClass();
                        it = listSubList5.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                listM0 = CollectionsKt.M0(arrayList2);
                                break;
                            }
                            next = it.next();
                            if (next instanceof Value) {
                                value2 = (Value) next;
                            } else {
                                value2 = null;
                            }
                            if (value2 != null) {
                                contents4 = value2.getContents();
                            } else {
                                contents4 = null;
                            }
                            if (contents4 instanceof Double) {
                                d2 = (Double) contents4;
                            } else {
                                d2 = null;
                            }
                            if (d2 != null) {
                                listM0 = null;
                                break;
                            }
                            arrayList2.add(Double.valueOf(d2.doubleValue()));
                        }
                        ((nqw) hsqVar.o).setValue(listM0);
                        s05Var = fjkVar.i;
                        if (s05Var != null) {
                            vz4VarB = s05Var.b();
                        } else {
                            vz4VarB = null;
                        }
                        ((nqw) hsqVar.E).setValue(vz4VarB);
                        rl9Var = fjkVar.j;
                        if (rl9Var != null) {
                            contents3 = rl9Var.a.getContents();
                            if (contents3 instanceof Number) {
                                number2 = (Number) contents3;
                            } else {
                                number2 = null;
                            }
                            if (number2 != null) {
                                dValueOf2 = Double.valueOf(number2.doubleValue());
                            } else {
                                dValueOf2 = null;
                            }
                        } else {
                            dValueOf2 = null;
                        }
                        ((nqw) hsqVar.F).setValue(dValueOf2);
                        Unit unit10 = Unit.a;
                    }
                    p2j.o(pointR5, hsqVar, wceVar, 8);
                    wceVar.w(false);
                    function8 = function6;
                    function9 = function10;
                    function7 = function11;
                } else {
                    wceVar.w0();
                    function7 = function4;
                    function8 = function6;
                    function9 = function5;
                }
                z5 = z3;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
                }
            }
            i8 = i5 | 113246208;
            z3 = z2;
            i11 = i8;
            if ((i11 & 38347923) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i11 & 1, z4)) {
                pk5Var = qk5.a;
                if (i13 != 0) {
                    objO10 = wceVar.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new wd1((byte) 3);
                        wceVar.R0(objO10);
                    }
                    function10 = (Function1) objO10;
                } else {
                    function10 = function5;
                }
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new wd1((byte) 4);
                    wceVar.R0(objO0);
                }
                function11 = (Function1) objO0;
                if (i6 != 0) {
                    objO9 = wceVar.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new u6((byte) 23);
                        wceVar.R0(objO9);
                    }
                    function6 = (Function0) objO9;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                ygk ygkVarO6 = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
                if ((((i11 >> 21) & 14) ^ 6) > 4) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                objO1 = wceVar.o0();
                if (z6) {
                    wceVar.R0(null);
                    objO1 = null;
                } else {
                    wceVar.R0(null);
                    objO1 = null;
                }
                fjkVar = (fjk) objO1;
                IconImage iconImageG6 = wv7.G(ygkVarO6.a, cn3.o0(ygkVarO6.b, wceVar, 0), wceVar);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO2);
                }
                uhlVar = (uhl) objO2;
                objD = d6e.d(-975634703, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new yrq();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                yrq yrqVar6 = (yrq) objD;
                yrqVar6.getClass();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                ((nqw) yrqVar6.i).setValue(Boolean.valueOf(z7));
                Unit unit11 = Unit.a;
                wceVar.w(false);
                if ((3670016 & i11) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO3 = wceVar.o0();
                if (z8) {
                    objO3 = new cg1(function6, uhlVar, (byte) 0);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new cg1(function6, uhlVar, (byte) 0);
                    wceVar.R0(objO3);
                }
                Function1 function1117 = (Function1) objO3;
                yrqVar6.getClass();
                function1117.getClass();
                ((nqw) yrqVar6.e).setValue(function1117);
                if ((i11 & 896) == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO4 = wceVar.o0();
                if (z9) {
                    objO4 = new qq(function1, (byte) 6);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new qq(function1, (byte) 6);
                    wceVar.R0(objO4);
                }
                Function1 function1118 = (Function1) objO4;
                function1118.getClass();
                ((nqw) yrqVar6.d).setValue(function1118);
                if ((i11 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar.o0();
                if (z10) {
                    objO5 = new qq(function10, (byte) 7);
                    wceVar.R0(objO5);
                } else {
                    objO5 = new qq(function10, (byte) 7);
                    wceVar.R0(objO5);
                }
                Function1 function1119 = (Function1) objO5;
                function1119.getClass();
                ((nqw) yrqVar6.f).setValue(function1119);
                if ((57344 & i11) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO6 = wceVar.o0();
                if (z11) {
                    b2 = 1;
                    objO6 = new ou(function3, uhlVar, b2);
                    wceVar.R0(objO6);
                } else {
                    b2 = 1;
                    objO6 = new ou(function3, uhlVar, b2);
                    wceVar.R0(objO6);
                }
                Function1 function11110 = (Function1) objO6;
                function11110.getClass();
                ((nqw) yrqVar6.h).setValue(function11110);
                if ((458752 & i11) != 131072) {
                    b2 = 0;
                }
                objO7 = wceVar.o0();
                b3 = 8;
                if (b2 == 0) {
                    objO7 = new qq(function11, b3);
                    wceVar.R0(objO7);
                } else {
                    objO7 = new qq(function11, b3);
                    wceVar.R0(objO7);
                }
                Function1 function11111 = (Function1) objO7;
                function11111.getClass();
                ((nqw) yrqVar6.g).setValue(function11111);
                Point pointR6 = tsi.R(vieVar);
                wceVar.G0(593153859);
                wceVar.G0(-492369756);
                objO8 = wceVar.o0();
                if (objO8 == pk5Var) {
                    objO8 = new hsq();
                    wceVar.R0(objO8);
                }
                wceVar.w(false);
                hsqVar = (hsq) objO8;
                hsqVar.getClass();
                ((nqw) hsqVar.a).setValue(yrqVar6);
                ((nqw) hsqVar.c).setValue(iconImageG6);
                ((nqw) hsqVar.b).setValue(fos.S(ygkVarO6.c));
                ((nqw) hsqVar.d).setValue(ygkVarO6.f);
                if (fjkVar != null) {
                    contents = fjkVar.a.a.getContents();
                    if (contents instanceof String) {
                        str = (String) contents;
                    } else {
                        str = null;
                    }
                    ((nqw) hsqVar.j).setValue(str);
                    contents2 = fjkVar.d.a.getContents();
                    if (contents2 instanceof Number) {
                        number = (Number) contents2;
                    } else {
                        number = null;
                    }
                    if (number != null) {
                        dValueOf = Double.valueOf(number.doubleValue());
                    } else {
                        dValueOf = null;
                    }
                    ((nqw) hsqVar.r).setValue(dValueOf);
                    ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                    yhyVar = fjkVar.h;
                    if (Intrinsics.f(yhyVar, yhy.g)) {
                        whyVar = why.e;
                    } else if (Intrinsics.f(yhyVar, yhy.i)) {
                        whyVar = why.g;
                    } else if (Intrinsics.f(yhyVar, yhy.j)) {
                        whyVar = why.h;
                    } else if (Intrinsics.f(yhyVar, yhy.h)) {
                        whyVar = why.f;
                    } else if (Intrinsics.f(yhyVar, yhy.k)) {
                        whyVar = why.i;
                    } else if (Intrinsics.f(yhyVar, yhy.l)) {
                        whyVar = why.j;
                    } else if (Intrinsics.f(yhyVar, yhy.e)) {
                        whyVar = why.c;
                    } else if (Intrinsics.f(yhyVar, yhy.f)) {
                        whyVar = why.d;
                    } else {
                        Intrinsics.f(yhyVar, yhy.d);
                        whyVar = why.b;
                    }
                    ((nqw) hsqVar.i).setValue(whyVar);
                    value = fjkVar.e.a;
                    if (value.getContents() instanceof ArrayList) {
                        listM0 = null;
                        break;
                    }
                    Object contents10 = value.getContents();
                    contents10.getClass();
                    arrayList = (ArrayList) contents10;
                    F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                    if (arrayList.size() > F) {
                        listM0 = null;
                        break;
                    }
                    arrayList2 = new ArrayList();
                    List listSubList6 = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                    listSubList6.getClass();
                    it = listSubList6.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            listM0 = CollectionsKt.M0(arrayList2);
                            break;
                        }
                        next = it.next();
                        if (next instanceof Value) {
                            value2 = (Value) next;
                        } else {
                            value2 = null;
                        }
                        if (value2 != null) {
                            contents4 = value2.getContents();
                        } else {
                            contents4 = null;
                        }
                        if (contents4 instanceof Double) {
                            d2 = (Double) contents4;
                        } else {
                            d2 = null;
                        }
                        if (d2 != null) {
                            listM0 = null;
                            break;
                        }
                        arrayList2.add(Double.valueOf(d2.doubleValue()));
                    }
                    ((nqw) hsqVar.o).setValue(listM0);
                    s05Var = fjkVar.i;
                    if (s05Var != null) {
                        vz4VarB = s05Var.b();
                    } else {
                        vz4VarB = null;
                    }
                    ((nqw) hsqVar.E).setValue(vz4VarB);
                    rl9Var = fjkVar.j;
                    if (rl9Var != null) {
                        contents3 = rl9Var.a.getContents();
                        if (contents3 instanceof Number) {
                            number2 = (Number) contents3;
                        } else {
                            number2 = null;
                        }
                        if (number2 != null) {
                            dValueOf2 = Double.valueOf(number2.doubleValue());
                        } else {
                            dValueOf2 = null;
                        }
                    } else {
                        dValueOf2 = null;
                    }
                    ((nqw) hsqVar.F).setValue(dValueOf2);
                    Unit unit12 = Unit.a;
                }
                p2j.o(pointR6, hsqVar, wceVar, 8);
                wceVar.w(false);
                function8 = function6;
                function9 = function10;
                function7 = function11;
            } else {
                wceVar.w0();
                function7 = function4;
                function8 = function6;
                function9 = function5;
            }
            z5 = z3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
            }
        }
        i5 = 1769472 | i4;
        function6 = function0;
        i8 = i5 | 12582912;
        i9 = i3 & 256;
        if (i9 != 0) {
            if ((100663296 & i2) == 0) {
                z3 = z2;
                if (wceVar.i(z3)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            i11 = i8;
            if ((i11 & 38347923) != 38347922) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i11 & 1, z4)) {
                pk5Var = qk5.a;
                if (i13 != 0) {
                    objO10 = wceVar.o0();
                    if (objO10 == pk5Var) {
                        objO10 = new wd1((byte) 3);
                        wceVar.R0(objO10);
                    }
                    function10 = (Function1) objO10;
                } else {
                    function10 = function5;
                }
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = new wd1((byte) 4);
                    wceVar.R0(objO0);
                }
                function11 = (Function1) objO0;
                if (i6 != 0) {
                    objO9 = wceVar.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new u6((byte) 23);
                        wceVar.R0(objO9);
                    }
                    function6 = (Function0) objO9;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                ygk ygkVarO7 = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
                if ((((i11 >> 21) & 14) ^ 6) > 4) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                objO1 = wceVar.o0();
                if (z6) {
                    wceVar.R0(null);
                    objO1 = null;
                } else {
                    wceVar.R0(null);
                    objO1 = null;
                }
                fjkVar = (fjk) objO1;
                IconImage iconImageG7 = wv7.G(ygkVarO7.a, cn3.o0(ygkVarO7.b, wceVar, 0), wceVar);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO2);
                }
                uhlVar = (uhl) objO2;
                objD = d6e.d(-975634703, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new yrq();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                yrq yrqVar7 = (yrq) objD;
                yrqVar7.getClass();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                ((nqw) yrqVar7.i).setValue(Boolean.valueOf(z7));
                Unit unit13 = Unit.a;
                wceVar.w(false);
                if ((3670016 & i11) == 1048576) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objO3 = wceVar.o0();
                if (z8) {
                    objO3 = new cg1(function6, uhlVar, (byte) 0);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new cg1(function6, uhlVar, (byte) 0);
                    wceVar.R0(objO3);
                }
                Function1 function11112 = (Function1) objO3;
                yrqVar7.getClass();
                function11112.getClass();
                ((nqw) yrqVar7.e).setValue(function11112);
                if ((i11 & 896) == 256) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO4 = wceVar.o0();
                if (z9) {
                    objO4 = new qq(function1, (byte) 6);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new qq(function1, (byte) 6);
                    wceVar.R0(objO4);
                }
                Function1 function11113 = (Function1) objO4;
                function11113.getClass();
                ((nqw) yrqVar7.d).setValue(function11113);
                if ((i11 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar.o0();
                if (z10) {
                    objO5 = new qq(function10, (byte) 7);
                    wceVar.R0(objO5);
                } else {
                    objO5 = new qq(function10, (byte) 7);
                    wceVar.R0(objO5);
                }
                Function1 function11114 = (Function1) objO5;
                function11114.getClass();
                ((nqw) yrqVar7.f).setValue(function11114);
                if ((57344 & i11) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objO6 = wceVar.o0();
                if (z11) {
                    b2 = 1;
                    objO6 = new ou(function3, uhlVar, b2);
                    wceVar.R0(objO6);
                } else {
                    b2 = 1;
                    objO6 = new ou(function3, uhlVar, b2);
                    wceVar.R0(objO6);
                }
                Function1 function11115 = (Function1) objO6;
                function11115.getClass();
                ((nqw) yrqVar7.h).setValue(function11115);
                if ((458752 & i11) != 131072) {
                    b2 = 0;
                }
                objO7 = wceVar.o0();
                b3 = 8;
                if (b2 == 0) {
                    objO7 = new qq(function11, b3);
                    wceVar.R0(objO7);
                } else {
                    objO7 = new qq(function11, b3);
                    wceVar.R0(objO7);
                }
                Function1 function11116 = (Function1) objO7;
                function11116.getClass();
                ((nqw) yrqVar7.g).setValue(function11116);
                Point pointR7 = tsi.R(vieVar);
                wceVar.G0(593153859);
                wceVar.G0(-492369756);
                objO8 = wceVar.o0();
                if (objO8 == pk5Var) {
                    objO8 = new hsq();
                    wceVar.R0(objO8);
                }
                wceVar.w(false);
                hsqVar = (hsq) objO8;
                hsqVar.getClass();
                ((nqw) hsqVar.a).setValue(yrqVar7);
                ((nqw) hsqVar.c).setValue(iconImageG7);
                ((nqw) hsqVar.b).setValue(fos.S(ygkVarO7.c));
                ((nqw) hsqVar.d).setValue(ygkVarO7.f);
                if (fjkVar != null) {
                    contents = fjkVar.a.a.getContents();
                    if (contents instanceof String) {
                        str = (String) contents;
                    } else {
                        str = null;
                    }
                    ((nqw) hsqVar.j).setValue(str);
                    contents2 = fjkVar.d.a.getContents();
                    if (contents2 instanceof Number) {
                        number = (Number) contents2;
                    } else {
                        number = null;
                    }
                    if (number != null) {
                        dValueOf = Double.valueOf(number.doubleValue());
                    } else {
                        dValueOf = null;
                    }
                    ((nqw) hsqVar.r).setValue(dValueOf);
                    ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                    yhyVar = fjkVar.h;
                    if (Intrinsics.f(yhyVar, yhy.g)) {
                        whyVar = why.e;
                    } else if (Intrinsics.f(yhyVar, yhy.i)) {
                        whyVar = why.g;
                    } else if (Intrinsics.f(yhyVar, yhy.j)) {
                        whyVar = why.h;
                    } else if (Intrinsics.f(yhyVar, yhy.h)) {
                        whyVar = why.f;
                    } else if (Intrinsics.f(yhyVar, yhy.k)) {
                        whyVar = why.i;
                    } else if (Intrinsics.f(yhyVar, yhy.l)) {
                        whyVar = why.j;
                    } else if (Intrinsics.f(yhyVar, yhy.e)) {
                        whyVar = why.c;
                    } else if (Intrinsics.f(yhyVar, yhy.f)) {
                        whyVar = why.d;
                    } else {
                        Intrinsics.f(yhyVar, yhy.d);
                        whyVar = why.b;
                    }
                    ((nqw) hsqVar.i).setValue(whyVar);
                    value = fjkVar.e.a;
                    if (value.getContents() instanceof ArrayList) {
                        listM0 = null;
                        break;
                    }
                    Object contents11 = value.getContents();
                    contents11.getClass();
                    arrayList = (ArrayList) contents11;
                    F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                    if (arrayList.size() > F) {
                        listM0 = null;
                        break;
                    }
                    arrayList2 = new ArrayList();
                    List listSubList7 = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                    listSubList7.getClass();
                    it = listSubList7.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            listM0 = CollectionsKt.M0(arrayList2);
                            break;
                        }
                        next = it.next();
                        if (next instanceof Value) {
                            value2 = (Value) next;
                        } else {
                            value2 = null;
                        }
                        if (value2 != null) {
                            contents4 = value2.getContents();
                        } else {
                            contents4 = null;
                        }
                        if (contents4 instanceof Double) {
                            d2 = (Double) contents4;
                        } else {
                            d2 = null;
                        }
                        if (d2 != null) {
                            listM0 = null;
                            break;
                        }
                        arrayList2.add(Double.valueOf(d2.doubleValue()));
                    }
                    ((nqw) hsqVar.o).setValue(listM0);
                    s05Var = fjkVar.i;
                    if (s05Var != null) {
                        vz4VarB = s05Var.b();
                    } else {
                        vz4VarB = null;
                    }
                    ((nqw) hsqVar.E).setValue(vz4VarB);
                    rl9Var = fjkVar.j;
                    if (rl9Var != null) {
                        contents3 = rl9Var.a.getContents();
                        if (contents3 instanceof Number) {
                            number2 = (Number) contents3;
                        } else {
                            number2 = null;
                        }
                        if (number2 != null) {
                            dValueOf2 = Double.valueOf(number2.doubleValue());
                        } else {
                            dValueOf2 = null;
                        }
                    } else {
                        dValueOf2 = null;
                    }
                    ((nqw) hsqVar.F).setValue(dValueOf2);
                    Unit unit14 = Unit.a;
                }
                p2j.o(pointR7, hsqVar, wceVar, 8);
                wceVar.w(false);
                function8 = function6;
                function9 = function10;
                function7 = function11;
            } else {
                wceVar.w0();
                function7 = function4;
                function8 = function6;
                function9 = function5;
            }
            z5 = z3;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
            }
        }
        i8 = i5 | 113246208;
        z3 = z2;
        i11 = i8;
        if ((i11 & 38347923) != 38347922) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i11 & 1, z4)) {
            pk5Var = qk5.a;
            if (i13 != 0) {
                objO10 = wceVar.o0();
                if (objO10 == pk5Var) {
                    objO10 = new wd1((byte) 3);
                    wceVar.R0(objO10);
                }
                function10 = (Function1) objO10;
            } else {
                function10 = function5;
            }
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = new wd1((byte) 4);
                wceVar.R0(objO0);
            }
            function11 = (Function1) objO0;
            if (i6 != 0) {
                objO9 = wceVar.o0();
                if (objO9 == pk5Var) {
                    objO9 = new u6((byte) 23);
                    wceVar.R0(objO9);
                }
                function6 = (Function0) objO9;
            }
            if (i9 != 0) {
                z3 = true;
            }
            ygk ygkVarO8 = fos.O(x6dVar, wceVar, (i11 >> 3) & 14);
            if ((((i11 >> 21) & 14) ^ 6) > 4) {
                z6 = false;
            } else {
                z6 = false;
            }
            objO1 = wceVar.o0();
            if (z6) {
                wceVar.R0(null);
                objO1 = null;
            } else {
                wceVar.R0(null);
                objO1 = null;
            }
            fjkVar = (fjk) objO1;
            IconImage iconImageG8 = wv7.G(ygkVarO8.a, cn3.o0(ygkVarO8.b, wceVar, 0), wceVar);
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhlVar = (uhl) objO2;
            objD = d6e.d(-975634703, -492369756, wceVar);
            if (objD == pk5Var) {
                objD = new yrq();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            yrq yrqVar8 = (yrq) objD;
            yrqVar8.getClass();
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                z7 = false;
            } else {
                z7 = false;
            }
            ((nqw) yrqVar8.i).setValue(Boolean.valueOf(z7));
            Unit unit15 = Unit.a;
            wceVar.w(false);
            if ((3670016 & i11) == 1048576) {
                z8 = true;
            } else {
                z8 = false;
            }
            objO3 = wceVar.o0();
            if (z8) {
                objO3 = new cg1(function6, uhlVar, (byte) 0);
                wceVar.R0(objO3);
            } else {
                objO3 = new cg1(function6, uhlVar, (byte) 0);
                wceVar.R0(objO3);
            }
            Function1 function11117 = (Function1) objO3;
            yrqVar8.getClass();
            function11117.getClass();
            ((nqw) yrqVar8.e).setValue(function11117);
            if ((i11 & 896) == 256) {
                z9 = true;
            } else {
                z9 = false;
            }
            objO4 = wceVar.o0();
            if (z9) {
                objO4 = new qq(function1, (byte) 6);
                wceVar.R0(objO4);
            } else {
                objO4 = new qq(function1, (byte) 6);
                wceVar.R0(objO4);
            }
            Function1 function11118 = (Function1) objO4;
            function11118.getClass();
            ((nqw) yrqVar8.d).setValue(function11118);
            if ((i11 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            objO5 = wceVar.o0();
            if (z10) {
                objO5 = new qq(function10, (byte) 7);
                wceVar.R0(objO5);
            } else {
                objO5 = new qq(function10, (byte) 7);
                wceVar.R0(objO5);
            }
            Function1 function11119 = (Function1) objO5;
            function11119.getClass();
            ((nqw) yrqVar8.f).setValue(function11119);
            if ((57344 & i11) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            objO6 = wceVar.o0();
            if (z11) {
                b2 = 1;
                objO6 = new ou(function3, uhlVar, b2);
                wceVar.R0(objO6);
            } else {
                b2 = 1;
                objO6 = new ou(function3, uhlVar, b2);
                wceVar.R0(objO6);
            }
            Function1 function111110 = (Function1) objO6;
            function111110.getClass();
            ((nqw) yrqVar8.h).setValue(function111110);
            if ((458752 & i11) != 131072) {
                b2 = 0;
            }
            objO7 = wceVar.o0();
            b3 = 8;
            if (b2 == 0) {
                objO7 = new qq(function11, b3);
                wceVar.R0(objO7);
            } else {
                objO7 = new qq(function11, b3);
                wceVar.R0(objO7);
            }
            Function1 function111111 = (Function1) objO7;
            function111111.getClass();
            ((nqw) yrqVar8.g).setValue(function111111);
            Point pointR8 = tsi.R(vieVar);
            wceVar.G0(593153859);
            wceVar.G0(-492369756);
            objO8 = wceVar.o0();
            if (objO8 == pk5Var) {
                objO8 = new hsq();
                wceVar.R0(objO8);
            }
            wceVar.w(false);
            hsqVar = (hsq) objO8;
            hsqVar.getClass();
            ((nqw) hsqVar.a).setValue(yrqVar8);
            ((nqw) hsqVar.c).setValue(iconImageG8);
            ((nqw) hsqVar.b).setValue(fos.S(ygkVarO8.c));
            ((nqw) hsqVar.d).setValue(ygkVarO8.f);
            if (fjkVar != null) {
                contents = fjkVar.a.a.getContents();
                if (contents instanceof String) {
                    str = (String) contents;
                } else {
                    str = null;
                }
                ((nqw) hsqVar.j).setValue(str);
                contents2 = fjkVar.d.a.getContents();
                if (contents2 instanceof Number) {
                    number = (Number) contents2;
                } else {
                    number = null;
                }
                if (number != null) {
                    dValueOf = Double.valueOf(number.doubleValue());
                } else {
                    dValueOf = null;
                }
                ((nqw) hsqVar.r).setValue(dValueOf);
                ((nqw) hsqVar.B).setValue(fjkVar.b.b());
                yhyVar = fjkVar.h;
                if (Intrinsics.f(yhyVar, yhy.g)) {
                    whyVar = why.e;
                } else if (Intrinsics.f(yhyVar, yhy.i)) {
                    whyVar = why.g;
                } else if (Intrinsics.f(yhyVar, yhy.j)) {
                    whyVar = why.h;
                } else if (Intrinsics.f(yhyVar, yhy.h)) {
                    whyVar = why.f;
                } else if (Intrinsics.f(yhyVar, yhy.k)) {
                    whyVar = why.i;
                } else if (Intrinsics.f(yhyVar, yhy.l)) {
                    whyVar = why.j;
                } else if (Intrinsics.f(yhyVar, yhy.e)) {
                    whyVar = why.c;
                } else if (Intrinsics.f(yhyVar, yhy.f)) {
                    whyVar = why.d;
                } else {
                    Intrinsics.f(yhyVar, yhy.d);
                    whyVar = why.b;
                }
                ((nqw) hsqVar.i).setValue(whyVar);
                value = fjkVar.e.a;
                if (value.getContents() instanceof ArrayList) {
                    listM0 = null;
                    break;
                }
                Object contents12 = value.getContents();
                contents12.getClass();
                arrayList = (ArrayList) contents12;
                F = Intrinsics.f(CollectionsKt.firstOrNull(arrayList), "array");
                if (arrayList.size() > F) {
                    listM0 = null;
                    break;
                }
                arrayList2 = new ArrayList();
                List listSubList8 = arrayList.subList(F == true ? 1 : 0, arrayList.size());
                listSubList8.getClass();
                it = listSubList8.iterator();
                while (true) {
                    if (it.hasNext()) {
                        listM0 = CollectionsKt.M0(arrayList2);
                        break;
                    }
                    next = it.next();
                    if (next instanceof Value) {
                        value2 = (Value) next;
                    } else {
                        value2 = null;
                    }
                    if (value2 != null) {
                        contents4 = value2.getContents();
                    } else {
                        contents4 = null;
                    }
                    if (contents4 instanceof Double) {
                        d2 = (Double) contents4;
                    } else {
                        d2 = null;
                    }
                    if (d2 != null) {
                        listM0 = null;
                        break;
                    }
                    arrayList2.add(Double.valueOf(d2.doubleValue()));
                }
                ((nqw) hsqVar.o).setValue(listM0);
                s05Var = fjkVar.i;
                if (s05Var != null) {
                    vz4VarB = s05Var.b();
                } else {
                    vz4VarB = null;
                }
                ((nqw) hsqVar.E).setValue(vz4VarB);
                rl9Var = fjkVar.j;
                if (rl9Var != null) {
                    contents3 = rl9Var.a.getContents();
                    if (contents3 instanceof Number) {
                        number2 = (Number) contents3;
                    } else {
                        number2 = null;
                    }
                    if (number2 != null) {
                        dValueOf2 = Double.valueOf(number2.doubleValue());
                    } else {
                        dValueOf2 = null;
                    }
                } else {
                    dValueOf2 = null;
                }
                ((nqw) hsqVar.F).setValue(dValueOf2);
                Unit unit16 = Unit.a;
            }
            p2j.o(pointR8, hsqVar, wceVar, 8);
            wceVar.w(false);
            function8 = function6;
            function9 = function10;
            function7 = function11;
        } else {
            wceVar.w0();
            function7 = function4;
            function8 = function6;
            function9 = function5;
        }
        z5 = z3;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bg1(this, vieVar, x6dVar, function1, function9, function3, function7, function8, z5, i2, i3);
        }
    }

    public void p(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1968350180);
        int i3 = i2 & 1;
        byte b2 = 0;
        if (wceVar.t0(i3, i3 != 0)) {
            o7l o7lVarG = phw.g(phw.e(l7l.b, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d8g(this, i2, b2);
        }
    }

    public void q(o7l o7lVar, nwv nwvVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-650928740);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? wceVar.h(nwvVar) : wceVar.j(nwvVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            owt owtVarA = pwt.a(100);
            o7l o7lVarW = e78.w(o7lVar);
            Object objO0 = wceVar.o0();
            byte b2 = 14;
            if (objO0 == qk5.a) {
                objO0 = new hyf(b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarW, false, (Function1) objO0);
            mok mokVarC = rj3.c(jy9.c, false);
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
            o7l o7lVarB = fk3.a.b(l7l.b);
            o7lVarB.getClass();
            nwvVar.getClass();
            o7l o7lVarI = hzg.i(isg.X(o7lVarB, nwvVar.a(), owtVarA, false, 28), owtVarA);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarI, py8.d.d(wceVar), bb20.k), wceVar, 0);
            hza.i((i3 >> 6) & 14, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) this, (Object) o7lVar, (Object) nwvVar, (Object) gh5Var, i2, (byte) 28);
        }
    }

    public void r(f8g f8gVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2142261943);
        int i3 = i2 | (wceVar.h(f8gVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            mok mokVarC = rj3.c(jy9.c, false);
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
            vlf.j.x(f8gVar.a, f8gVar.b, f8gVar.c, null, f8gVar.e, a8g.MEDIUM, f8gVar.f, null, f8gVar.d, wceVar, 196608, SyslogConstants.LOG_LOCAL1);
            e8g e8gVar = f8gVar.g;
            if (e8gVar == null) {
                wceVar.F0(-1374650465);
                wceVar.w(false);
            } else {
                wceVar.F0(-1374650464);
                u84.h(e8gVar.a, fk3.a.a(l7l.b, jy9.e), e8gVar.b, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(this, f8gVar, o7lVar, i2, (byte) 9);
        }
    }

    @Override // defpackage.kax
    public l91 s(va0 va0Var) {
        jt5 jt5Var = va0Var.a;
        SharedPreferences sharedPreferences = jt5Var.b.getSharedPreferences("amplitude-events-" + jt5Var.e, 0);
        String str = jt5Var.e;
        zgj zgjVarT = jt5Var.g.t(va0Var);
        sharedPreferences.getClass();
        return new l91(str, zgjVarT, sharedPreferences, new File(jt5Var.a(), "events"), va0Var.m, new v51(va0Var, (byte) 0));
    }

    public void t(final y5y y5yVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1758436733);
        int i3 = (wceVar.h(y5yVar) ? 4 : 2) | i2;
        final byte b2 = 0;
        final byte b3 = 1;
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar.w0();
        } else if (y5yVar instanceof x5y) {
            wceVar.F0(1935565429);
            g((x5y) y5yVar, wceVar, i3 & 126);
            wceVar.w(false);
        } else {
            if (!(y5yVar instanceof w5y)) {
                throw yjx.p(wceVar, 1935556916, false);
            }
            wceVar.F0(-126879675);
            w5y w5yVar = (w5y) y5yVar;
            thj.s(w5yVar.a, null, w5yVar.d, szr.K(2043977092, wceVar, new a4e() { // from class: u5y
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    byte b4 = b2;
                    y5y y5yVar2 = y5yVar;
                    f2s f2sVar = (f2s) obj;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj3;
                            int iA = sh5.a((Integer) obj4, f2sVar, (j72) obj2);
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iA & 1, (iA & 129) != 128)) {
                                w5y w5yVar2 = (w5y) y5yVar2;
                                v5y v5yVar = w5yVar2.c;
                                wceVar2.F0(-1924571585);
                                bx9 bx9Var = biw.a;
                                jy9.G.F(w5yVar2.c.a, 24.0f, true, wceVar2, 0, 0);
                                wceVar2.w(false);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj3;
                            int iD = cy3.d((Integer) obj4, f2sVar, (i72) obj2);
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iD & 1, (iD & 129) != 128)) {
                                e0t.u.g(((w5y) y5yVar2).b, wceVar3, 48);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), null, szr.K(-1419651910, wceVar, new a4e() { // from class: u5y
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    byte b4 = b3;
                    y5y y5yVar2 = y5yVar;
                    f2s f2sVar = (f2s) obj;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj3;
                            int iA = sh5.a((Integer) obj4, f2sVar, (j72) obj2);
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iA & 1, (iA & 129) != 128)) {
                                w5y w5yVar2 = (w5y) y5yVar2;
                                v5y v5yVar = w5yVar2.c;
                                wceVar2.F0(-1924571585);
                                bx9 bx9Var = biw.a;
                                jy9.G.F(w5yVar2.c.a, 24.0f, true, wceVar2, 0, 0);
                                wceVar2.w(false);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj3;
                            int iD = cy3.d((Integer) obj4, f2sVar, (i72) obj2);
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iD & 1, (iD & 129) != 128)) {
                                e0t.u.g(((w5y) y5yVar2).b, wceVar3, 48);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), null, null, null, null, wceVar, 1597440, 0, 130984);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(this, y5yVar, i2, (byte) 21);
        }
    }

    public void u(int i2, int i3, o7l o7lVar, ufx ufxVar, rk5 rk5Var, int i4) {
        ufx ufxVar2;
        int i5;
        ufx ufxVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1866624131);
        int i6 = i4 | (wceVar.f(i2) ? 256 : 128) | (wceVar.f(i3) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192) | AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        byte b2 = 0;
        if (wceVar.t0(i6 & 1, (74899 & i6) != 74898)) {
            wceVar.y0();
            if ((i4 & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                i5 = i6 & (-458753);
                ufxVar3 = my8.d;
            } else {
                wceVar.w0();
                i5 = i6 & (-458753);
                ufxVar3 = ufxVar;
            }
            wceVar.x();
            boolean z2 = ((i5 & 7168) == 2048) | ((i5 & 896) == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new uyo(i2, i3, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVar, true, (Function1) objO0);
            idu iduVarA = hdu.a(new j42(4.0f, true, new b31((byte) 25)), jy9.l, wceVar, 6);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(1196987401);
            int i7 = 0;
            while (i7 < i3) {
                boolean z3 = i7 < i2;
                wceVar.F0(613527680);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new ixn((byte) 27);
                    wceVar.R0(objO1);
                }
                o.x(z3, ufxVar3, yhv.b(l7l.b, (Function1) objO1), wceVar, 196662);
                wceVar.w(false);
                i7++;
            }
            wceVar.w(false);
            wceVar.w(true);
            ufxVar2 = ufxVar3;
        } else {
            wceVar.w0();
            ufxVar2 = ufxVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nw2(this, i2, i3, o7lVar, ufxVar2, i4);
        }
    }

    public void v(vku vkuVar, cku ckuVar, o7l o7lVar, e1i e1iVar, rk5 rk5Var, int i2) {
        vkuVar.getClass();
        ckuVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-564104984);
        int i3 = i2 | (wceVar.h(vkuVar) ? 4 : 2) | (wceVar.h(ckuVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128) | (wceVar.h(e1iVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            o7l o7lVarO = o41.O(o7lVar);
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
            d3j.l(vkuVar.b, vkuVar.d, ckuVar, e1iVar, wceVar, ((i3 << 3) & 896) | (i3 & 7168), 0);
            q.n(vkuVar.c, ckuVar, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 384);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(this, vkuVar, ckuVar, o7lVar, e1iVar, i2, (byte) 22);
        }
    }

    public void w(int i2, Function0 function0, rk5 rk5Var, int i3) {
        int i4;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1190156179);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.f(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= wceVar.h(this) ? 256 : 128;
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            int i5 = i4 << 12;
            E(zi3.f, dpy.e(R.string.plus_count_more, dpy.f(String.valueOf(i2))), null, null, false, function0, wceVar, (458752 & i5) | 390 | (i5 & 3670016), 24);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ll((byte) 4, i2, i3, this, function0);
        }
    }

    public void x(boolean z2, ufx ufxVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-646479466);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(kdu.a) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(false) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(ufxVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            rj3.a(yg8.n(phw.g(phw.r(o7lVar, 12.0f), 3.0f), vz4.c(ufxVar.a(wceVar, (i3 >> 9) & 14).a, z2 ? 1.0f : 0.2f), pwt.a(50)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) this, z2, (Object) ufxVar, (Object) o7lVar, i2, (byte) 17);
        }
    }

    public void y(vie vieVar, x6d x6dVar, rk5 rk5Var, int i2) {
        vieVar.getClass();
        x6dVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(589882044);
        int i3 = (wceVar.h(vieVar) ? 4 : 2) | i2 | (wceVar.h(x6dVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ygk ygkVarO = fos.O(x6dVar, wceVar, (i3 >> 3) & 14);
            IconImage iconImageG = wv7.G(ygkVarO.a, cn3.o0(ygkVarO.b, wceVar, 0), wceVar);
            Point pointR = tsi.R(vieVar);
            wceVar.G0(593153859);
            wceVar.G0(-492369756);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new hsq();
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            hsq hsqVar = (hsq) objO0;
            ((nqw) hsqVar.c).setValue(iconImageG);
            ((nqw) hsqVar.b).setValue(fos.S(ygkVarO.c));
            p2j.o(pointR, hsqVar, wceVar, 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) this, (Object) vieVar, (Object) x6dVar, i2, (byte) 10);
        }
    }

    public void z(p2v p2vVar, i2v i2vVar, vmd vmdVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        vmd vmdVar2;
        p2vVar.getClass();
        i2vVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1749439648);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(p2vVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(i2vVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ((i3 & 4) == 0 && wceVar.h(vmdVar)) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(this) ? 2048 : 1024;
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else if ((i3 & 4) != 0) {
                vmdVar = new vmd();
                i4 &= -897;
            }
            vmd vmdVar3 = vmdVar;
            wceVar.x();
            mx8 mx8Var = zfx.a;
            wy8 wy8Var = wy8.d;
            py8 py8Var = py8.d;
            d19 d19Var = d19.d;
            cz8 cz8Var = cz8.d;
            n2v n2vVar = new n2v(wy8Var, d19Var, py8Var);
            int i5 = (i4 & 14) | 3072 | (i4 & SyslogConstants.LOG_ALERT);
            int i6 = i4 << 6;
            d(p2vVar, i2vVar, n2vVar, true, vmdVar3, wceVar, i5 | (57344 & i6) | (i6 & 458752));
            vmdVar2 = vmdVar3;
        } else {
            wceVar.w0();
            vmdVar2 = vmdVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((byte) 10, i2, i3, (Object) this, (Object) p2vVar, (Object) i2vVar, (Object) vmdVar2);
        }
    }

    @Override // defpackage.hb3
    public long a(long j2) {
        return j2;
    }
}
