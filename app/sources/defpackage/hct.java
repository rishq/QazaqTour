package defpackage;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.util.Log;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLSocket;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hct implements yx4, mcw, sg5, abd, g, mc20, zta, ga3, ht8, tvg, i42, l42, cp2 {
    public static final hct c = new hct(1);
    public static final hct d = new hct(2);
    public static final hct e = new hct(3);
    public static final hct f = new hct(4);
    public static final hct g = new hct(5);
    public static final hct h = new hct(6);
    public static final /* synthetic */ hct i = new hct(7);
    public static final /* synthetic */ hct j = new hct(8);
    public static final hct k = new hct(9);
    public static final hct l = new hct(10);
    public static final hct m = new hct(11);
    public static final hct n = new hct(12);
    public static final hct o = new hct(HttpConstants.CR);
    public static final hct p = new hct(15);
    public static final hct q = new hct(16);
    public static final hct r = new hct(17);
    public static final hct s = new hct(18);
    public static final a630 t = new a630();
    public final /* synthetic */ byte b;

    public /* synthetic */ hct(byte b) {
        this.b = b;
    }

    public static i6l A(zlr zlrVar) {
        int i2 = zlrVar == null ? -1 : jnr.a[zlrVar.ordinal()];
        if (i2 == 1) {
            return i6l.FINAL;
        }
        if (i2 == 2) {
            return i6l.OPEN;
        }
        if (i2 != 3) {
            return i2 != 4 ? i6l.FINAL : i6l.SEALED;
        }
        return i6l.ABSTRACT;
    }

    public static cs3 B(int i2, byte[] bArr) {
        bArr.getClass();
        if (i2 == -1234567890) {
            i2 = bArr.length;
        }
        o41.h(bArr.length, 0L, i2);
        return new cs3(t52.j(bArr, 0, i2));
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d6 A[RETURN] */
    public static cs3 o(String str) {
        int i2;
        char cCharAt;
        str.getClass();
        byte[] bArr = a.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i3 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i3];
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i4 >= length) {
                int i8 = i5 % 4;
                if (i8 != 1) {
                    if (i8 == 2) {
                        bArrCopyOf[i7] = (byte) ((i6 << 12) >> 16);
                        i7++;
                    } else if (i8 == 3) {
                        int i9 = i6 << 6;
                        int i10 = i7 + 1;
                        bArrCopyOf[i7] = (byte) (i9 >> 16);
                        i7 += 2;
                        bArrCopyOf[i10] = (byte) (i9 >> 8);
                    }
                    if (i7 != i3) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i7);
                    }
                }
                if (bArrCopyOf != null) {
                    return new cs3(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i4);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i2 = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i2 = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i2 = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i2 = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i2 = 63;
                }
                i4++;
            }
            i6 = (i6 << 6) | i2;
            i5++;
            if (i5 % 4 == 0) {
                bArrCopyOf[i7] = (byte) (i6 >> 16);
                int i11 = i7 + 2;
                bArrCopyOf[i7 + 1] = (byte) (i6 >> 8);
                i7 += 3;
                bArrCopyOf[i11] = (byte) i6;
            }
            i4++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new cs3(bArrCopyOf);
        }
        return null;
    }

    public static cs3 r(String str) {
        if (str.length() % 2 != 0) {
            wg3.l("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (p45.A(str.charAt(i3 + 1)) + (p45.A(str.charAt(i3)) << 4));
        }
        return new cs3(bArr);
    }

    public static cs3 s(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        cs3 cs3Var = new cs3(bytes);
        cs3Var.d = str;
        return cs3Var;
    }

    public static riz u(k60 k60Var, z70 z70Var, s60 s60Var, y60 y60Var, i70 i70Var, m80 m80Var, Context context, d4y d4yVar, dhb dhbVar, w6v w6vVar, qiz qizVar, i9p i9pVar, lxm lxmVar) {
        String strR;
        z70Var.getClass();
        s60Var.getClass();
        y60Var.getClass();
        i70Var.getClass();
        m80Var.getClass();
        context.getClass();
        d4yVar.getClass();
        w6vVar.getClass();
        lxmVar.getClass();
        boolean z = qizVar.a;
        if (s60Var.c() != null) {
            ri1.a.getClass();
            String strA = ri1.a(context);
            long jB = y60Var.b();
            eeg eegVar = eeg.c;
            strR = d0f.R(jB, strA);
        } else {
            strR = null;
        }
        String str = strR;
        String strB = s60Var.b();
        ArrayList arrayListC = jq6.C(m80Var, context, shj.O(z));
        String strE = fhz.e(context, w6vVar, k60Var != null ? k60Var.a() : null, i70Var.a().a(), i70Var.a().b());
        l80 l80VarC = m80Var.c();
        cc10 cc10VarO = shj.O(z);
        String string = context.getString(R.string.list_item_separator_one_space);
        string.getClass();
        String strF = fhz.f(l80VarC, context, cc10VarO, string);
        int iA = z70Var.a();
        if (str == null) {
            str = "";
        }
        String strB2 = s60Var.b();
        ri1.a.getClass();
        return new riz(Long.hashCode(y60Var.b()), new liz(y60Var, strB, arrayListC, strE, strF, iA, str, strB2, new oeg(ri1.a(context), d6e.j(y60Var.b(), "v4/trails/", "/static_map"), new ydg(1080, 812), new sdg(2), null, false, null, false, false, null, null, null, null, null, null, 65520).p, m80Var.b().a(), z70Var.b()), new niz(mcj.a0(y60Var, d4yVar)), new miz(false), new kiz(fhz.o(y60Var, d4yVar)), new oiz(y60Var, j0k.toComparableMapIdentifier(dhbVar != null ? dhbVar.a(y60Var) : null)), i9pVar, lxmVar);
    }

    public static riz v(t60 t60Var, Context context, d4y d4yVar, dhb dhbVar, w6v w6vVar, qiz qizVar, i9p i9pVar, lxm lxmVar) {
        t60Var.getClass();
        d4yVar.getClass();
        w6vVar.getClass();
        lxmVar.getClass();
        return u(t60Var.b(), t60Var.f(), t60Var.c(), t60Var.d(), t60Var.e(), t60Var.h(), context, d4yVar, dhbVar, w6vVar, qizVar, i9pVar, lxmVar);
    }

    public static zl4 x(String str) {
        zl4 zl4Var = new zl4(str);
        zl4.d.put(str, zl4Var);
        return zl4Var;
    }

    public void C(String str) {
        if (k(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public void D(String str, Exception exc) {
        if (k(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override // defpackage.ht8
    public boolean a(SSLSocket sSLSocket) {
        return c.t(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return new Pair(obj, obj2);
    }

    @Override // defpackage.cp2
    public void b(q0e q0eVar) {
        q0eVar.getClass();
        q0eVar.g("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }

    @Override // defpackage.i42, defpackage.l42
    public float c() {
        return 0.0f;
    }

    @Override // defpackage.ht8
    public rrw e(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                k530.h(fbu.i(cls, "No OpenSSLSocketImpl superclass of socket of type "));
                return null;
            }
        }
        return new c91(superclass);
    }

    @Override // defpackage.i42
    public void f(j39 j39Var, int i2, int[] iArr, huh huhVar, int[] iArr2) {
        if (huhVar == huh.Ltr) {
            al6.A0(i2, iArr, iArr2, false);
        } else {
            al6.A0(i2, iArr, iArr2, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x0110  */
    /* JADX WARN: Code duplicated, block: B:50:0x013d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0169  */
    /* JADX WARN: Code duplicated, block: B:55:0x0174  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public void g(final int i2, final int i3, rk5 rk5Var, o7l o7lVar, final ufx ufxVar) {
        final o7l o7lVar2;
        boolean z;
        wce wceVar;
        f6s f6sVarE;
        o7l o7lVar3;
        rkj rkjVarM;
        ColorFilter colorFilter;
        int iG0;
        ge3 ge3Var;
        PorterDuff.Mode modeF;
        ColorFilter porterDuffColorFilter;
        String[] strArr;
        boolean zH;
        Object objO0;
        qhh qhhVar;
        boolean zH2;
        Object objO1;
        bmj[] bmjVarArr;
        boolean zF;
        Object objO2;
        boolean zH3;
        Object objO3;
        Object objG;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1250421538);
        int i4 = i2 | (wceVar2.h(ufxVar) ? 4 : 2);
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            if ((i4 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                if (i5 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                mlj mljVarM0 = ut3.M0(new nlj(R.raw.loading_dots_fade), wceVar2);
                rkjVarM = a930.m((elj) mljVarM0.getValue(), false, null, Integer.MAX_VALUE, wceVar2, 958);
                colorFilter = gmj.I;
                iG0 = uq50.g0(ufxVar.a(wceVar2, i4 & 14).a);
                ge3Var = ge3.SRC_ATOP;
                if (Build.VERSION.SDK_INT >= 29) {
                    objG = c31.g(ge3Var);
                    if (objG != null) {
                        porterDuffColorFilter = c31.a(iG0, objG);
                    } else {
                        porterDuffColorFilter = null;
                    }
                } else {
                    modeF = c5q.F(ge3Var);
                    if (modeF != null) {
                        porterDuffColorFilter = new PorterDuffColorFilter(iG0, modeF);
                    } else {
                        porterDuffColorFilter = null;
                    }
                }
                strArr = new String[]{"**"};
                wceVar2.G0(-1788530187);
                wceVar2.G0(1613443961);
                zH = wceVar2.h(strArr);
                objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new qhh((String[]) Arrays.copyOf(strArr, 1));
                    wceVar2.R0(objO0);
                }
                qhhVar = (qhh) objO0;
                wceVar2.D();
                wceVar2.G0(1613444012);
                zH2 = wceVar2.h(qhhVar) | wceVar2.h(porterDuffColorFilter);
                objO1 = wceVar2.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new bmj(colorFilter, qhhVar, porterDuffColorFilter);
                    wceVar2.R0(objO1);
                }
                wceVar2.D();
                wceVar2.D();
                bmjVarArr = new bmj[]{(bmj) objO1};
                wceVar2.G0(-395574495);
                int iHashCode = Arrays.hashCode(bmjVarArr);
                wceVar2.G0(34468001);
                zF = wceVar2.f(iHashCode);
                objO2 = wceVar2.o0();
                if (zF || objO2 == pk5Var) {
                    objO2 = new zlj(w52.X(bmjVarArr));
                    wceVar2.R0(objO2);
                }
                zlj zljVar = (zlj) objO2;
                wceVar2.D();
                wceVar2.D();
                o7l o7lVarW = e78.w(o7lVar3);
                elj eljVar = (elj) mljVarM0.getValue();
                yh6 yh6Var = ofj.h;
                zH3 = wceVar2.h(rkjVarM);
                objO3 = wceVar2.o0();
                if (zH3 || objO3 == pk5Var) {
                    objO3 = new de1(rkjVarM, HttpConstants.CR);
                    wceVar2.R0(objO3);
                }
                wceVar = wceVar2;
                e78.c(eljVar, (Function0) objO3, o7lVarW, false, false, false, false, null, false, zljVar, null, yh6Var, false, false, null, null, false, wceVar, Pow2.MAX_POW2, 48, 128504);
                o7lVar2 = o7lVar3;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: j2j
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i2 | 1);
                        this.b.g(iI0, i3, (rk5) obj, o7lVar2, ufxVar);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 48;
        o7lVar2 = o7lVar;
        if ((i4 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            if (i5 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            mlj mljVarM1 = ut3.M0(new nlj(R.raw.loading_dots_fade), wceVar2);
            rkjVarM = a930.m((elj) mljVarM1.getValue(), false, null, Integer.MAX_VALUE, wceVar2, 958);
            colorFilter = gmj.I;
            iG0 = uq50.g0(ufxVar.a(wceVar2, i4 & 14).a);
            ge3Var = ge3.SRC_ATOP;
            if (Build.VERSION.SDK_INT >= 29) {
                objG = c31.g(ge3Var);
                if (objG != null) {
                    porterDuffColorFilter = c31.a(iG0, objG);
                } else {
                    porterDuffColorFilter = null;
                }
            } else {
                modeF = c5q.F(ge3Var);
                if (modeF != null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(iG0, modeF);
                } else {
                    porterDuffColorFilter = null;
                }
            }
            strArr = new String[]{"**"};
            wceVar2.G0(-1788530187);
            wceVar2.G0(1613443961);
            zH = wceVar2.h(strArr);
            objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (zH) {
                objO0 = new qhh((String[]) Arrays.copyOf(strArr, 1));
                wceVar2.R0(objO0);
            } else {
                objO0 = new qhh((String[]) Arrays.copyOf(strArr, 1));
                wceVar2.R0(objO0);
            }
            qhhVar = (qhh) objO0;
            wceVar2.D();
            wceVar2.G0(1613444012);
            zH2 = wceVar2.h(qhhVar) | wceVar2.h(porterDuffColorFilter);
            objO1 = wceVar2.o0();
            if (zH2) {
                objO1 = new bmj(colorFilter, qhhVar, porterDuffColorFilter);
                wceVar2.R0(objO1);
            } else {
                objO1 = new bmj(colorFilter, qhhVar, porterDuffColorFilter);
                wceVar2.R0(objO1);
            }
            wceVar2.D();
            wceVar2.D();
            bmjVarArr = new bmj[]{(bmj) objO1};
            wceVar2.G0(-395574495);
            int iHashCode2 = Arrays.hashCode(bmjVarArr);
            wceVar2.G0(34468001);
            zF = wceVar2.f(iHashCode2);
            objO2 = wceVar2.o0();
            if (zF) {
                objO2 = new zlj(w52.X(bmjVarArr));
                wceVar2.R0(objO2);
            } else {
                objO2 = new zlj(w52.X(bmjVarArr));
                wceVar2.R0(objO2);
            }
            zlj zljVar2 = (zlj) objO2;
            wceVar2.D();
            wceVar2.D();
            o7l o7lVarW2 = e78.w(o7lVar3);
            elj eljVar2 = (elj) mljVarM1.getValue();
            yh6 yh6Var2 = ofj.h;
            zH3 = wceVar2.h(rkjVarM);
            objO3 = wceVar2.o0();
            if (zH3) {
                objO3 = new de1(rkjVarM, HttpConstants.CR);
                wceVar2.R0(objO3);
            } else {
                objO3 = new de1(rkjVarM, HttpConstants.CR);
                wceVar2.R0(objO3);
            }
            wceVar = wceVar2;
            e78.c(eljVar2, (Function0) objO3, o7lVarW2, false, false, false, false, null, false, zljVar2, null, yh6Var2, false, false, null, null, false, wceVar, Pow2.MAX_POW2, 48, 128504);
            o7lVar2 = o7lVar3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: j2j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i2 | 1);
                    this.b.g(iI0, i3, (rk5) obj, o7lVar2, ufxVar);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:52:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x012b  */
    /* JADX WARN: Code duplicated, block: B:56:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    /* JADX WARN: Code duplicated, block: B:63:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    /* JADX WARN: Code duplicated, block: B:72:0x0189  */
    /* JADX WARN: Code duplicated, block: B:73:0x018c  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0237  */
    public void h(final rng rngVar, final long j2, final long j3, final rky rkyVar, final boolean z, final gh5 gh5Var, rk5 rk5Var, final int i2) {
        float f2;
        float f3;
        byte b;
        int i3;
        float f4;
        int i4;
        rng rngVar2;
        long j4;
        h05 h05VarF;
        boolean zH;
        Object objO0;
        rng rngVar3;
        long j5;
        rng rngVar4;
        long j6;
        h05 h05VarF2;
        boolean zH2;
        Object objO1;
        ja1 ja1Var = ja1.s;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(509439888);
        int i5 = i2 | (wceVar.f(rngVar.ordinal()) ? 4 : 2) | (wceVar.g(j2) ? 32 : 16) | (wceVar.g(j3) ? 256 : 128) | (wceVar.j(rkyVar) ? 2048 : 1024) | (wceVar.i(z) ? 16384 : 8192);
        if (wceVar.t0(i5 & 1, (74899 & i5) != 74898)) {
            pp00 pp00VarF0 = hzg.f0(rngVar, "TextFieldInputState", wceVar, (i5 & 14) | 48, 0);
            df1 df1Var = pp00VarF0.a;
            uhl uhlVar = pp00VarF0.d;
            o210 o210Var = szr.e;
            rng rngVar5 = (rng) df1Var.j0();
            wceVar.F0(389927550);
            int[] iArr = tly.a;
            int i6 = iArr[rngVar5.ordinal()];
            float f5 = 0.0f;
            if (i6 == 1) {
                f2 = 1.0f;
            } else if (i6 != 2) {
                if (i6 != 3) {
                    k530.a();
                    return;
                }
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            wceVar.C();
            Float fValueOf = Float.valueOf(f2);
            nqw nqwVar = (nqw) uhlVar;
            rng rngVar6 = (rng) nqwVar.getValue();
            wceVar.F0(389927550);
            int i7 = iArr[rngVar6.ordinal()];
            if (i7 != 1) {
                if (i7 == 2) {
                    f3 = 0.0f;
                } else if (i7 != 3) {
                    k530.a();
                    return;
                }
                wceVar.C();
                Float fValueOf2 = Float.valueOf(f3);
                pp00VarF0.f();
                wceVar.F0(-883519390);
                j210 j210VarO0 = uq50.o0(150, 0, null, 6);
                wceVar.C();
                b = 3;
                ip00 ip00VarR = hzg.r(pp00VarF0, fValueOf, fValueOf2, j210VarO0, o210Var, wceVar, 196608);
                vh5 vh5Var = new vh5((byte) 7);
                rng rngVar7 = (rng) df1Var.j0();
                wceVar.F0(1246942589);
                i3 = iArr[rngVar7.ordinal()];
                if (i3 == 1) {
                    f4 = 1.0f;
                } else {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            k530.a();
                            return;
                        }
                    } else if (z) {
                        f4 = 1.0f;
                    }
                    f4 = 0.0f;
                }
                wceVar.C();
                Float fValueOf3 = Float.valueOf(f4);
                rng rngVar8 = (rng) nqwVar.getValue();
                wceVar.F0(1246942589);
                i4 = iArr[rngVar8.ordinal()];
                if (i4 == 1) {
                    f5 = 1.0f;
                } else if (i4 != 2) {
                    if (i4 != 3) {
                        k530.a();
                        return;
                    }
                } else if (!z) {
                    f5 = 1.0f;
                }
                wceVar.C();
                ip00 ip00VarR2 = hzg.r(pp00VarF0, fValueOf3, Float.valueOf(f5), (u2d) vh5Var.invoke(pp00VarF0.f(), wceVar, 0), o210Var, wceVar, 196608);
                rngVar2 = (rng) nqwVar.getValue();
                wceVar.F0(-2001931362);
                if (iArr[rngVar2.ordinal()] == 1) {
                    j4 = j2;
                } else {
                    j4 = j3;
                }
                wceVar.C();
                h05VarF = vz4.f(j4);
                zH = wceVar.h(h05VarF);
                objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new o210(ja1Var, new y31(h05VarF, b));
                    wceVar.R0(objO0);
                }
                o210 o210Var2 = (o210) objO0;
                rngVar3 = (rng) df1Var.j0();
                wceVar.F0(-2001931362);
                if (iArr[rngVar3.ordinal()] == 1) {
                    j5 = j2;
                } else {
                    j5 = j3;
                }
                wceVar.C();
                vz4 vz4Var = new vz4(j5);
                rngVar4 = (rng) nqwVar.getValue();
                wceVar.F0(-2001931362);
                if (iArr[rngVar4.ordinal()] == 1) {
                    j6 = j2;
                } else {
                    j6 = j3;
                }
                wceVar.C();
                vz4 vz4Var2 = new vz4(j6);
                pp00VarF0.f();
                wceVar.F0(-2017811095);
                j210 j210VarO1 = uq50.o0(150, 0, null, 6);
                wceVar.C();
                ip00 ip00VarR3 = hzg.r(pp00VarF0, vz4Var, vz4Var2, j210VarO1, o210Var2, wceVar, 196608);
                int i8 = (i5 & 7168) | 384;
                h05VarF2 = vz4.f(((vz4) rkyVar.invoke(nqwVar.getValue(), wceVar, Integer.valueOf((i8 >> 6) & SyslogConstants.LOG_ALERT))).a);
                zH2 = wceVar.h(h05VarF2);
                objO1 = wceVar.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new o210(ja1Var, new y31(h05VarF2, (byte) 3));
                    wceVar.R0(objO1);
                }
                o210 o210Var3 = (o210) objO1;
                Object objJ0 = df1Var.j0();
                int i9 = ((((i8 << 3) & 57344) | 3072) >> 9) & SyslogConstants.LOG_ALERT;
                Object objInvoke = rkyVar.invoke(objJ0, wceVar, Integer.valueOf(i9));
                Object objInvoke2 = rkyVar.invoke(nqwVar.getValue(), wceVar, Integer.valueOf(i9));
                pp00VarF0.f();
                wceVar.F0(-1176639650);
                j210 j210VarO2 = uq50.o0(150, 0, null, 6);
                wceVar.C();
                ip00 ip00VarR4 = hzg.r(pp00VarF0, objInvoke, objInvoke2, j210VarO2, o210Var3, wceVar, 196608);
                Object objValueOf = Float.valueOf(((Number) ip00VarR.getValue()).floatValue());
                vz4 vz4Var3 = (vz4) ip00VarR3.getValue();
                long j7 = vz4Var3.a;
                vz4 vz4Var4 = (vz4) ip00VarR4.getValue();
                long j8 = vz4Var4.a;
                gh5Var.n(objValueOf, vz4Var3, vz4Var4, Float.valueOf(((Number) ip00VarR2.getValue()).floatValue()), wceVar, 24576);
            }
            f3 = 1.0f;
            wceVar.C();
            Float fValueOf4 = Float.valueOf(f3);
            pp00VarF0.f();
            wceVar.F0(-883519390);
            j210 j210VarO3 = uq50.o0(150, 0, null, 6);
            wceVar.C();
            b = 3;
            ip00 ip00VarR5 = hzg.r(pp00VarF0, fValueOf, fValueOf4, j210VarO3, o210Var, wceVar, 196608);
            vh5 vh5Var2 = new vh5((byte) 7);
            rng rngVar9 = (rng) df1Var.j0();
            wceVar.F0(1246942589);
            i3 = iArr[rngVar9.ordinal()];
            if (i3 == 1) {
                f4 = 1.0f;
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        k530.a();
                        return;
                    }
                } else if (z) {
                    f4 = 1.0f;
                }
                f4 = 0.0f;
            }
            wceVar.C();
            Float fValueOf5 = Float.valueOf(f4);
            rng rngVar10 = (rng) nqwVar.getValue();
            wceVar.F0(1246942589);
            i4 = iArr[rngVar10.ordinal()];
            if (i4 == 1) {
                f5 = 1.0f;
            } else if (i4 != 2) {
                if (i4 != 3) {
                    k530.a();
                    return;
                }
            } else if (!z) {
                f5 = 1.0f;
            }
            wceVar.C();
            ip00 ip00VarR6 = hzg.r(pp00VarF0, fValueOf5, Float.valueOf(f5), (u2d) vh5Var2.invoke(pp00VarF0.f(), wceVar, 0), o210Var, wceVar, 196608);
            rngVar2 = (rng) nqwVar.getValue();
            wceVar.F0(-2001931362);
            if (iArr[rngVar2.ordinal()] == 1) {
                j4 = j2;
            } else {
                j4 = j3;
            }
            wceVar.C();
            h05VarF = vz4.f(j4);
            zH = wceVar.h(h05VarF);
            objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (zH) {
                objO0 = new o210(ja1Var, new y31(h05VarF, b));
                wceVar.R0(objO0);
            } else {
                objO0 = new o210(ja1Var, new y31(h05VarF, b));
                wceVar.R0(objO0);
            }
            o210 o210Var4 = (o210) objO0;
            rngVar3 = (rng) df1Var.j0();
            wceVar.F0(-2001931362);
            if (iArr[rngVar3.ordinal()] == 1) {
                j5 = j2;
            } else {
                j5 = j3;
            }
            wceVar.C();
            vz4 vz4Var5 = new vz4(j5);
            rngVar4 = (rng) nqwVar.getValue();
            wceVar.F0(-2001931362);
            if (iArr[rngVar4.ordinal()] == 1) {
                j6 = j2;
            } else {
                j6 = j3;
            }
            wceVar.C();
            vz4 vz4Var6 = new vz4(j6);
            pp00VarF0.f();
            wceVar.F0(-2017811095);
            j210 j210VarO4 = uq50.o0(150, 0, null, 6);
            wceVar.C();
            ip00 ip00VarR7 = hzg.r(pp00VarF0, vz4Var5, vz4Var6, j210VarO4, o210Var4, wceVar, 196608);
            int i10 = (i5 & 7168) | 384;
            h05VarF2 = vz4.f(((vz4) rkyVar.invoke(nqwVar.getValue(), wceVar, Integer.valueOf((i10 >> 6) & SyslogConstants.LOG_ALERT))).a);
            zH2 = wceVar.h(h05VarF2);
            objO1 = wceVar.o0();
            if (zH2) {
                objO1 = new o210(ja1Var, new y31(h05VarF2, (byte) 3));
                wceVar.R0(objO1);
            } else {
                objO1 = new o210(ja1Var, new y31(h05VarF2, (byte) 3));
                wceVar.R0(objO1);
            }
            o210 o210Var5 = (o210) objO1;
            Object objJ1 = df1Var.j0();
            int i11 = ((((i10 << 3) & 57344) | 3072) >> 9) & SyslogConstants.LOG_ALERT;
            Object objInvoke3 = rkyVar.invoke(objJ1, wceVar, Integer.valueOf(i11));
            Object objInvoke4 = rkyVar.invoke(nqwVar.getValue(), wceVar, Integer.valueOf(i11));
            pp00VarF0.f();
            wceVar.F0(-1176639650);
            j210 j210VarO5 = uq50.o0(150, 0, null, 6);
            wceVar.C();
            ip00 ip00VarR8 = hzg.r(pp00VarF0, objInvoke3, objInvoke4, j210VarO5, o210Var5, wceVar, 196608);
            Object objValueOf2 = Float.valueOf(((Number) ip00VarR5.getValue()).floatValue());
            vz4 vz4Var7 = (vz4) ip00VarR7.getValue();
            long j9 = vz4Var7.a;
            vz4 vz4Var8 = (vz4) ip00VarR8.getValue();
            long j10 = vz4Var8.a;
            gh5Var.n(objValueOf2, vz4Var7, vz4Var8, Float.valueOf(((Number) ip00VarR6.getValue()).floatValue()), wceVar, 24576);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(rngVar, j2, j3, rkyVar, z, gh5Var, i2) { // from class: sly
                public final /* synthetic */ rng c;
                public final /* synthetic */ long d;
                public final /* synthetic */ long e;
                public final /* synthetic */ rky f;
                public final /* synthetic */ boolean g;
                public final /* synthetic */ gh5 h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1769473);
                    this.b.h(this.c, this.d, this.e, this.f, this.g, this.h, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.abd
    public vmh i(pmr pmrVar, String str, vcw vcwVar, vcw vcwVar2) {
        pmrVar.getClass();
        str.getClass();
        vcwVar.getClass();
        vcwVar2.getClass();
        throw new IllegalArgumentException("This method should not be used.");
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        Object objC = lxcVar.c(new ftr(gy2.class, Executor.class));
        objC.getClass();
        return oo3.J((Executor) objC);
    }

    public boolean k(int i2) {
        return 4 <= i2 || Log.isLoggable("FirebaseCrashlytics", i2);
    }

    public void l(String str) {
        if (k(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override // defpackage.l42
    public void m(j39 j39Var, int i2, int[] iArr, int[] iArr2) {
        al6.A0(i2, iArr, iArr2, false);
    }

    @Override // defpackage.mc20
    public Object n(mah mahVar, float f2) {
        return xah.b(mahVar, f2);
    }

    @Override // defpackage.yx4
    public c6x p() {
        return al6.O(new du4(isg.H(new ex4[0]), false));
    }

    @Override // defpackage.zta
    public void q(x9l x9lVar, ArrayList arrayList) {
        throw new IllegalStateException("Incomplete hierarchy for class " + x9lVar.getName() + ", unresolved classes " + arrayList);
    }

    public synchronized zl4 t(String str) {
        zl4 zl4Var;
        String strConcat;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = zl4.d;
            zl4Var = (zl4) linkedHashMap.get(str);
            if (zl4Var == null) {
                if (c.t(str, "TLS_", false)) {
                    strConcat = "SSL_".concat(str.substring(4));
                } else {
                    strConcat = c.t(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
                }
                zl4Var = (zl4) linkedHashMap.get(strConcat);
                if (zl4Var == null) {
                    zl4Var = new zl4(str);
                }
                linkedHashMap.put(str, zl4Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zl4Var;
    }

    public String toString() {
        switch (this.b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.zta
    public void y(fw3 fw3Var) {
        throw new IllegalStateException("Cannot infer visibility for " + fw3Var);
    }

    public boolean z(int i2) {
        return Build.VERSION.SDK_INT >= i2;
    }

    @Override // defpackage.mcw
    public void lock() {
    }

    @Override // defpackage.mcw
    public void unlock() {
    }
}
