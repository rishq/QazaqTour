package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.health.platform.client.error.ErrorStatus;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.android.billingclient.api.Purchase;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class doj {
    public static volatile dif a = null;
    public static final gh5 b = new gh5(false, 1225656676, new if4(6));
    public static final gh5 c = new gh5(false, 1650719085, new if4(7));
    public static final gh5 d = new gh5(false, -108947465, new qh5(20));
    public static final gh5 e = new gh5(false, -378196120, new rh5(27));
    public static final gh5 f = new gh5(false, 97421793, new gi5(2));
    public static final gh5 g = new gh5(false, 900435265, new li5(8));
    public static final mr5 h = new mr5();
    public static final int[] i = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    public static final i650 j = new i650(0);
    public static volatile boolean k = true;

    public static o5c A(String str, ut2 ut2Var, xaz xazVar, wu2 wu2Var) {
        return new o5c(str, ut2Var, xazVar, wu2Var);
    }

    public static Drawable B(Context context, Context context2, int i2, Resources.Theme theme) {
        try {
            if (k) {
                return I(context2, i2, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e2) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e2;
            }
            return context2.getDrawable(i2);
        } catch (NoClassDefFoundError unused2) {
            k = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = gbt.a;
        return resources.getDrawable(i2, theme);
    }

    public static p7 C(Locale locale) {
        p7 p7Var = p7.e;
        if (p7Var != null) {
            return p7Var;
        }
        p7 p7Var2 = new p7((byte) 0);
        p7Var2.d = BreakIterator.getCharacterInstance(locale);
        p7.e = p7Var2;
        return p7Var2;
    }

    public static ScheduledExecutorService D() {
        if (a != null) {
            return a;
        }
        synchronized (doj.class) {
            try {
                if (a == null) {
                    a = new dif(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object E(ua3 ua3Var, String str, zfq zfqVar, zfq zfqVar2, yk6 yk6Var) throws Throwable {
        sa3 sa3Var;
        gcr gcrVar;
        Object next;
        if (yk6Var instanceof sa3) {
            sa3Var = (sa3) yk6Var;
            int i2 = sa3Var.l;
            if ((i2 & Level.ALL_INT) != 0) {
                sa3Var.l = i2 - Level.ALL_INT;
            } else {
                sa3Var = new sa3(yk6Var);
            }
        } else {
            sa3Var = new sa3(yk6Var);
        }
        Object objS = sa3Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = sa3Var.l;
        if (i3 == 0) {
            hzg.W(objS);
            swf swfVar = new swf((byte) 14);
            m860 m860Var = new m860((byte) 3);
            m860Var.c = str;
            if (str == null) {
                k530.l("Product id must be provided.");
                return null;
            }
            List listC = a.c(new otr(m860Var));
            if (listC == null || listC.isEmpty()) {
                k530.l("Product list cannot be empty.");
                return null;
            }
            HashSet hashSet = new HashSet();
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                ((otr) it.next()).getClass();
                hashSet.add("subs");
            }
            if (hashSet.size() > 1) {
                k530.l("All products should be of the same product type.");
                return null;
            }
            tl40 tl40VarS = tl40.s(listC);
            swfVar.c = tl40VarS;
            if (tl40VarS == null) {
                k530.l("Product list must be set to a non empty list.");
                return null;
            }
            ecf ecfVar = new ecf(swfVar);
            sa3Var.h = str;
            sa3Var.i = zfqVar;
            sa3Var.j = zfqVar2;
            sa3Var.l = 1;
            ge5 ge5VarD = cn3.d();
            xi50 xi50Var = new xi50((byte) 8, false);
            xi50Var.c = ge5VarD;
            ua3Var.d(ecfVar, xi50Var);
            objS = ge5VarD.s(sa3Var);
            vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
            if (objS == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zfqVar2 = sa3Var.j;
            zfqVar = sa3Var.i;
            str = sa3Var.h;
            hzg.W(objS);
        }
        hcr hcrVar = (hcr) objS;
        List list = hcrVar.b;
        if (list != null) {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.f(((gcr) next).c, str));
            gcrVar = (gcr) next;
        } else {
            gcrVar = null;
        }
        int i4 = hcrVar.a.a;
        if (i4 != 0 || gcrVar == null) {
            zfqVar2.invoke("Error finding subscription ProductDetails responseCode: " + i4);
            return null;
        }
        zfqVar.invoke("Found subscription ProductDetails - " + gcrVar);
        return gcrVar;
    }

    public static int F(int i2, int i3, boolean z) {
        int i4 = z ? ((i3 - i2) + 360) % 360 : (i3 + i2) % 360;
        if (chj.L(2, "CameraOrientationUtil")) {
            StringBuilder sbS = d6e.s(i2, i3, "getRelativeImageRotation: destRotationDegrees=", ", sourceRotationDegrees=", ", isOppositeFacing=");
            sbS.append(z);
            sbS.append(", result=");
            sbS.append(i4);
            chj.D("CameraOrientationUtil", sbS.toString());
        }
        return i4;
    }

    public static final int H(Paint.FontMetricsInt fontMetricsInt) {
        return fontMetricsInt.descent - fontMetricsInt.ascent;
    }

    public static Drawable I(Context context, int i2, Resources.Theme theme) {
        if (theme != null) {
            qj6 qj6Var = new qj6(context);
            qj6Var.b = theme;
            qj6Var.a(theme.getResources().getConfiguration());
            context = qj6Var;
        }
        return cn1.Q(context, i2);
    }

    public static final r91 J(Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
        boolean zH = wceVar.h(view);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = new r91(view, null, function0);
            wceVar.R0(objO0);
        }
        r91 r91Var = (r91) objO0;
        boolean zJ = wceVar.j(r91Var);
        Object objO1 = wceVar.o0();
        if (zJ || objO1 == pk5Var) {
            objO1 = new m91(r91Var, (byte) 3);
            wceVar.R0(objO1);
        }
        isg.f(r91Var, (Function1) objO1, wceVar);
        return r91Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Serializable K(ua3 ua3Var, zfq zfqVar, zfq zfqVar2, yk6 yk6Var) throws Throwable {
        ta3 ta3Var;
        zfq zfqVar3;
        Object obj;
        zfq zfqVar4;
        if (yk6Var instanceof ta3) {
            ta3Var = (ta3) yk6Var;
            int i2 = ta3Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                ta3Var.k = i2 - Level.ALL_INT;
            } else {
                ta3Var = new ta3(yk6Var);
            }
        } else {
            ta3Var = new ta3(yk6Var);
        }
        Object obj2 = ta3Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = ta3Var.k;
        byte b2 = 1;
        if (i3 == 0) {
            hzg.W(obj2);
            zfqVar3 = zfqVar;
            ta3Var.h = zfqVar3;
            ta3Var.i = zfqVar2;
            ta3Var.k = 1;
            ge5 ge5VarD = cn3.d();
            ox50 ox50Var = new ox50((byte) 9, false);
            ox50Var.c = ge5VarD;
            ua3Var.getClass();
            if (ua3.g(new os30(ua3Var, ox50Var, b2), 30000L, new g050(ua3Var, ox50Var, (byte) 11), ua3Var.s(), ua3Var.f()) == null) {
                db3 db3VarV = ua3Var.v();
                ua3Var.z(do60.MISSING_RESULT_FROM_EXECUTE_ASYNC, 9, db3VarV);
                ok40 ok40Var = tl40.c;
                ox50Var.h(db3VarV, fr40.f);
            }
            Object objS = ge5VarD.s(ta3Var);
            if (objS == vo6Var) {
                return vo6Var;
            }
            obj = objS;
            zfqVar4 = zfqVar2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zfqVar4 = ta3Var.i;
            zfq zfqVar5 = ta3Var.h;
            hzg.W(obj2);
            obj = obj2;
            zfqVar3 = zfqVar5;
        }
        asr asrVar = (asr) obj;
        List list = asrVar.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            Purchase purchase = (Purchase) obj3;
            if (!purchase.b().isEmpty() && purchase.c.optInt("purchaseState", 1) != 4) {
                arrayList.add(obj3);
            }
        }
        if (asrVar.a.a == 0 && !arrayList.isEmpty()) {
            zfqVar3.invoke("queryPurchasesAsync found purchases: " + arrayList);
            return arrayList;
        }
        zfqVar4.invoke("Error queryingPurchases - result: " + asrVar + ", purchases: " + asrVar.b);
        return null;
    }

    public static final ks L(f7w f7wVar, rk5 rk5Var, int i2) {
        if ((i2 & 1) != 0) {
            f7wVar = f7w.Collapsed;
        }
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = new e21(f7wVar);
            wceVar.R0(objO0);
        }
        e21 e21Var = (e21) objO0;
        j210 j210Var = u01.a;
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = new z9((byte) 19);
            wceVar.R0(objO1);
        }
        Function1 function1 = (Function1) objO1;
        byte b2 = 0;
        j210 j210VarO0 = uq50.o0(0, 0, null, 7);
        j39 j39Var = (j39) wceVar.n(lm5.h);
        boolean zH = wceVar.h(j39Var) | wceVar.h(j210VarO0);
        Object objO2 = wceVar.o0();
        if (zH || objO2 == pk5Var) {
            objO2 = new hpw(new x01(e21Var, function1, new w01(j39Var, b2)), j62.b, j210VarO0);
            wceVar.R0(objO2);
        }
        hpw hpwVar = (hpw) objO2;
        boolean zH2 = wceVar.h(hpwVar);
        Object objO3 = wceVar.o0();
        if (zH2 || objO3 == pk5Var) {
            objO3 = new ks(e21Var, hpwVar);
            wceVar.R0(objO3);
        }
        return (ks) objO3;
    }

    public static final void M(gwh gwhVar, tfg tfgVar, q5f q5fVar) {
        gwhVar.f(tfgVar.b.size(), null, new p49(new iqc((byte) 16), tfgVar, (byte) 2), new l94(tfgVar, (byte) 3), new gh5(true, -1117249557, new g01(tfgVar, q5fVar, (byte) 6)));
    }

    public static final String N(Object obj) {
        StringBuilder sbT = d6e.t(obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName(), '@');
        sbT.append(String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1)));
        return sbT.toString();
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0170  */
    /* JADX WARN: Code duplicated, block: B:112:0x0173  */
    /* JADX WARN: Code duplicated, block: B:114:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0179  */
    /* JADX WARN: Code duplicated, block: B:117:0x017c  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public static yqw O(d7c d7cVar, boolean z) {
        yqw yqwVar;
        boolean z2;
        long jT;
        int i2;
        int i3;
        long j2;
        boolean z3;
        int[] iArr;
        long length = d7cVar.getLength();
        long j3 = -1;
        long j4 = 4096;
        if (length != -1 && length <= 4096) {
            j4 = length;
        }
        int i4 = (int) j4;
        lop lopVar = new lop(64);
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (true) {
            if (i6 < i4) {
                lopVar.J(8);
                if (d7cVar.g(lopVar.a, i5, 8, true)) {
                    long jB = lopVar.B();
                    int iM = lopVar.m();
                    if (jB == 1) {
                        d7cVar.J(lopVar.a, 8, 8);
                        i2 = 16;
                        lopVar.L(16);
                        jT = lopVar.t();
                    } else {
                        if (jB == 0) {
                            long length2 = d7cVar.getLength();
                            if (length2 != j3) {
                                jB = (length2 - d7cVar.q()) + 8;
                            }
                        }
                        jT = jB;
                        i2 = 8;
                    }
                    long j5 = i2;
                    if (jT < j5) {
                        yqwVar = null;
                        if (iM != 1718773093 || i2 != 8) {
                            return new x82(iM, i2, jT);
                        }
                        jT = j5;
                    } else {
                        yqwVar = null;
                    }
                    int i7 = i6 + i2;
                    if (iM == 1836019574 || iM == 1970628964) {
                        i4 += (int) jT;
                        i3 = iM;
                        if (length != -1 && i4 > length) {
                            i4 = (int) length;
                        }
                        if (i3 == 1836019574) {
                            i6 = i7;
                        }
                        j3 = -1;
                        i5 = 0;
                    } else {
                        i3 = iM;
                    }
                    if (i3 == 1953653099 || i3 == 1835297121 || i3 == 1835626086) {
                        j2 = length;
                        i6 = i7;
                    } else if (i3 == 1836019558 || i3 == 1836475768) {
                        z2 = true;
                    } else {
                        if (i3 == 1835295092) {
                            z4 = true;
                        }
                        if (i3 != 1937007212 || jT <= 1000000) {
                            j2 = length;
                            if ((((long) i7) + jT) - j5 < i4) {
                                int i8 = (int) (jT - j5);
                                i6 = i7 + i8;
                                if (i3 == 1718909296) {
                                    if (i8 < 8) {
                                        return new x82(i3, 8, i8);
                                    }
                                    lopVar.J(i8);
                                    int i9 = 0;
                                    d7cVar.J(lopVar.a, 0, i8);
                                    int iM2 = lopVar.m();
                                    int i10 = iM2 >>> 8;
                                    int[] iArr2 = i;
                                    if (i10 == 3368816) {
                                        z4 = true;
                                        break;
                                    }
                                    for (int i11 = 0; i11 < 29; i11++) {
                                        if (iArr2[i11] == iM2) {
                                            z4 = true;
                                            break;
                                        }
                                    }
                                    lopVar.N(4);
                                    int iA = lopVar.a() / 4;
                                    if (!z4 && iA > 0) {
                                        int[] iArr3 = new int[iA];
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= iA) {
                                                iArr = iArr3;
                                                z3 = z4;
                                                break;
                                            }
                                            int iM3 = lopVar.m();
                                            iArr3[i12] = iM3;
                                            if ((iM3 >>> 8) != 3368816) {
                                                int i13 = i9;
                                                while (true) {
                                                    if (i13 >= 29) {
                                                        i12++;
                                                        i9 = 0;
                                                    } else if (iArr2[i13] != iM3) {
                                                        i13++;
                                                    }
                                                }
                                            }
                                            iArr = iArr3;
                                            z3 = true;
                                            break;
                                        }
                                    }
                                    z3 = z4;
                                    iArr = yqwVar;
                                    if (!z3) {
                                        return new kz2(iM2, iArr);
                                    }
                                    z4 = z3;
                                } else if (i8 != 0) {
                                    d7cVar.r(i8);
                                }
                            }
                        }
                        z2 = false;
                    }
                    length = j2;
                    j3 = -1;
                    i5 = 0;
                }
                if (!z4) {
                    return ss4.p;
                }
                if (z != z2) {
                    return z2 ? eig.d : eig.e;
                }
                return yqwVar;
            }
            yqwVar = null;
            z2 = false;
            if (!z4) {
                return ss4.p;
            }
            if (z != z2) {
                if (z2) {
                }
            }
            return yqwVar;
        }
    }

    public static int P(int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (i2 == 1) {
            return 90;
        }
        if (i2 == 2) {
            return 180;
        }
        if (i2 == 3) {
            return 270;
        }
        k530.l(fbu.f(i2, "Unsupported surface rotation: "));
        return 0;
    }

    public static void Q(gwh gwhVar, tfg tfgVar, q5f q5fVar, o7l o7lVar, rud rudVar, int i2) {
        if ((i2 & 8) != 0) {
            o7lVar = l7l.b;
        }
        o7l o7lVar2 = o7lVar;
        Object bxeVar = rudVar;
        if ((i2 & 16) != 0) {
            bxeVar = new bxe((byte) 7);
        }
        iqc iqcVar = new iqc((byte) 15);
        gwhVar.f(tfgVar.b.size(), null, new p49(iqcVar, tfgVar, (byte) 3), new l94(tfgVar, (byte) 4), new gh5(true, -1117249557, new f64(tfgVar, bxeVar, o7lVar2, q5fVar, (byte) 1)));
    }

    public static /* synthetic */ void a(int i2) {
        Object[] objArr = new Object[3];
        if (i2 == 1 || i2 == 2) {
            objArr[0] = "companionObject";
        } else if (i2 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i2 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i2 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i2 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void b(i90 i90Var, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        byte b2;
        i90Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1826354257);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(i90Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            Unit unit = Unit.a;
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new v80(function0, b3);
                wceVar.R0(objO0);
            }
            o7l o7lVarA = owx.a(o7lVarE, unit, (PointerInputEventHandler) objO0);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarA);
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
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, wa1Var4, 1.0f, true);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, uvhVarC);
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
            c(i90Var.e, i90Var.d, wceVar, 0);
            pjf.f(i90Var.f, i90Var.g, wceVar, 0);
            wceVar.w(true);
            o90 o90Var = i90Var.b;
            if (o90Var == null) {
                wceVar.F0(-1435312527);
                wceVar.w(false);
            } else if (o90Var instanceof l90) {
                wceVar.F0(-1435318248);
                nn1.f(null, wceVar, 0);
                wceVar.w(false);
            } else if (o90Var instanceof m90) {
                wceVar.F0(-1435315960);
                nn1.n(((m90) o90Var).a, 0, wceVar, null);
                wceVar.w(false);
            } else {
                if (!(o90Var instanceof n90)) {
                    throw yjx.p(wceVar, -1435320949, false);
                }
                wceVar.F0(-1435312527);
                wceVar.w(false);
            }
            b2 = 1;
            wceVar.w(true);
        } else {
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new u80(i90Var, function0, i2, b2);
        }
    }

    public static final void c(uoy uoyVar, x1a x1aVar, rk5 rk5Var, int i2) {
        uoy uoyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1997633595);
        int i3 = i2 | (wceVar.h(uoyVar) ? 4 : 2) | (wceVar.f(x1aVar.ordinal()) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            long j2 = x1aVar.getPillColor().a(wceVar, 0).a;
            o7l o7lVarN = phw.n(l7lVar, 12.0f);
            boolean zG = wceVar.g(j2);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zG || objO0 == pk5Var) {
                objO0 = new n9(j2, (byte) 5);
                wceVar.R0(objO0);
            }
            o41.a(6, wceVar, o7lVarN, (Function1) objO0);
            e78.d(wceVar, phw.r(l7lVar, y29.C));
            vlf vlfVar = vlf.u;
            Boolean bool = Boolean.TRUE;
            tbi tbiVar = p80.a;
            tbi tbiVar2 = tbi.d;
            vlfVar.J(uoyVar, null, null, null, null, 0, 0, null, bool, tbiVar, wceVar, (i3 & 14) | 100663296, 254);
            apy apyVar = new apy("·");
            mx8 mx8Var = zfx.a;
            r29 r29Var = r29.d;
            uiy uiyVar = uiy.Size100;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new xi4((byte) 4);
                wceVar.R0(objO1);
            }
            vlfVar.I(apyVar, ut3.H0(yhv.b(l7lVar, (Function1) objO1), y29.A, 0.0f, 2), null, r29Var, uiyVar, 0, 0, null, bool, tbiVar, wceVar, 100687872, 0, 228);
            uoyVar2 = uoyVar;
            vlfVar.J(new bpy(x1aVar.getLabel()), null, null, null, null, 0, 0, null, bool, tbiVar, wceVar, 100663296, 254);
            wceVar.w(true);
        } else {
            uoyVar2 = uoyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(uoyVar2, x1aVar, i2, (byte) 9);
        }
    }

    public static final void d(pp5 pp5Var, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        riy riyVar;
        wce wceVar;
        l7l l7lVar;
        vlf vlfVar = vlf.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-187678537);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(pp5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar2.t0(i4 & 1, (i4 & 19) != 18)) {
            riy riyVar2 = riy.Size500;
            wceVar2.F0(29558282);
            float fT = ((j39) wceVar2.n(lm5.h)).t(al6.k0(wceVar2, riyVar2.getSize()));
            wceVar2.w(false);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar2);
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
            x8g x8gVar = pp5Var.a;
            if (x8gVar == null) {
                wceVar2.F0(1377725723);
                wceVar2.w(false);
                l7lVar = l7lVar2;
                wceVar = wceVar2;
                riyVar = riyVar2;
            } else {
                wceVar2.F0(1377725724);
                riyVar = riyVar2;
                wceVar = wceVar2;
                l7lVar = l7lVar2;
                ofj.p.o(x8gVar, "Conditions icon", ut3.H0(phw.g(l7lVar2, fT), 0.0f, 2.0f, 1), m8g.Medium, null, wceVar, 3120, 16);
                wceVar.w(false);
            }
            op5 op5Var = pp5Var.b;
            if (op5Var instanceof mp5) {
                wceVar.F0(875741893);
                wceVar2 = wceVar;
                vlfVar.y(p9q.T(((mp5) op5Var).a, riyVar, wceVar, 48), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
                wceVar2.w(false);
            } else {
                if (!(op5Var instanceof np5)) {
                    throw yjx.p(wceVar, 875738023, false);
                }
                wceVar.F0(875749297);
                riy riyVar3 = riyVar;
                wceVar2 = wceVar;
                vlfVar.y(((np5) op5Var).a, null, null, null, riyVar3, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
                wceVar2.w(false);
            }
            wceVar2.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(pp5Var, o7lVar2, i2, (byte) 10);
        }
    }

    public static final void e(int i2, int i3, rk5 rk5Var, o7l o7lVar) {
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1641576535);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 3) != 2)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVarG = phw.g(phw.e(o7lVar, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i07(b2, i2, i3, o7lVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r3v0, types: [vlf] */
    /* JADX WARN: Type inference failed for: r4v27, types: [jy9] */
    /* JADX WARN: Type inference failed for: r4v9, types: [ry8, tfx] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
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
    public static final void f(r48 r48Var, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        cpy cpyVar;
        int i3;
        boolean z;
        l7l l7lVar;
        tfg tfgVar = r48Var.a;
        ?? r3 = vlf.u;
        ?? r14 = (wce) rk5Var;
        r14.H0(-281947564);
        int i4 = ((i2 & 6) == 0 ? (r14.h(r48Var) ? 4 : 2) | i2 : i2) | 48;
        ?? r9 = 0;
        if (r14.t0(i4 & 1, (i4 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(r14);
            float f2 = y29.m;
            owt owtVarB = pwt.b(f2);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarI = hzg.i(yg8.n(l7lVar2, jD, owtVarB), pwt.b(f2));
            x05 x05VarA = v05.a(al6.d, jy9.o, r14, 0);
            int iHashCode = Long.hashCode(r14.T);
            q2q q2qVarP = r14.p();
            o7l o7lVarF = e78.F(r14, o7lVarI);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            r14.J0();
            if (r14.S) {
                r14.o(vuhVar);
            } else {
                r14.U0();
            }
            h7z.f(r14, x05VarA, ik5.g);
            h7z.f(r14, q2qVarP, ik5.f);
            h7z.b(r14, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(r14, ik5.k);
            h7z.f(r14, o7lVarF, ik5.d);
            r14.F0(-1627782535);
            int i5 = 0;
            for (Object obj : tfgVar.b) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    iz4.p();
                    throw null;
                }
                q48 q48Var = (q48) obj;
                o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                float f3 = y29.E;
                float f4 = y29.G;
                o7l o7lVarJ0 = ut3.J0(o7lVarE, f4, f3, f4, 0.0f, 8);
                idu iduVarA = hdu.a(al6.b, jy9.l, r14, r9);
                int iHashCode2 = Long.hashCode(r14.T);
                q2q q2qVarP2 = r14.p();
                o7l o7lVarF2 = e78.F(r14, o7lVarJ0);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                r14.J0();
                if (r14.S) {
                    r14.o(vuhVar2);
                } else {
                    r14.U0();
                }
                h7z.f(r14, iduVarA, ik5.g);
                h7z.f(r14, q2qVarP2, ik5.f);
                h7z.b(r14, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(r14, ik5.k);
                h7z.f(r14, o7lVarF2, ik5.d);
                boolean z2 = q48Var.c;
                int i7 = i5;
                apy apyVar = q48Var.a;
                cpy cpyVar2 = q48Var.b;
                if (z2) {
                    r14.F0(-1735477443);
                    i3 = i7;
                    cpyVar = cpyVar2;
                    z = false;
                    r3.J(apyVar, null, null, null, viy.Size200, 0, 0, null, null, null, r14, 24576, 1006);
                    r14.w(false);
                } else {
                    cpyVar = cpyVar2;
                    i3 = i7;
                    z = false;
                    r14.F0(-1735261435);
                    r3.I(apyVar, null, null, null, uiy.Size200, 0, 0, null, null, null, r14, 24576, 0, 1006);
                    r14.w(false);
                }
                if (cpyVar instanceof woy) {
                    r14.F0(-1734949327);
                    woy woyVar = (woy) cpyVar;
                    uiy uiyVar = uiy.Size100;
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    r3.z(woyVar, uiyVar, new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), null, new uhy(2), 0, 0, null, null, null, r14, 48, 2024);
                    r14.w(z);
                } else {
                    r14.F0(-1734628756);
                    uiy uiyVar2 = uiy.Size100;
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    r3.I(cpyVar, new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), new uhy(2), null, uiyVar2, 0, 0, null, null, null, r14, 24576, 0, 1000);
                    r14.w(z);
                }
                r14.w(true);
                if (i3 != tfgVar.size() - 1) {
                    r14.F0(255072874);
                    l7lVar = l7lVar2;
                    jy9.t.C(phw.e(ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), 1.0f), null, 0.0f, r14, 0, 6);
                    r14.w(z);
                } else {
                    l7lVar = l7lVar2;
                    r14.F0(255299360);
                    e78.d(r14, phw.g(l7lVar, f3));
                    r14.w(z);
                }
                r9 = z;
                l7lVar2 = l7lVar;
                i5 = i6;
                tfgVar = tfgVar;
            }
            o7lVar2 = l7lVar2;
            r14.w(r9);
            r14.w(true);
        } else {
            r14.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = r14.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(r48Var, o7lVar2, i2, (byte) 18);
        }
    }

    public static final void g(tfg tfgVar, kvb kvbVar, vi7 vi7Var, Function0 function0, acb acbVar, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        tfgVar.getClass();
        kvbVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1213945127);
        int i3 = i2 | (wceVar2.h(tfgVar) ? 4 : 2) | (wceVar2.f(kvbVar.ordinal()) ? 32 : 16) | (wceVar2.j(vi7Var) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(acbVar) ? 16384 : 8192) | 196608;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            j39 j39Var = (j39) wceVar2.n(lm5.h);
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            zfx.b.getClass();
            float f2 = y29.D;
            float f3 = 4.0f + f2 + y29.E;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(new fp9(0.0f), vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object l6wVar = fp9.a(((fp9) uhlVar.getValue()).b, 0.0f) > 0 ? new l6w(((fp9) uhlVar.getValue()).b + f3 + f2 + fA) : n6w.b;
            Unit unit = Unit.a;
            boolean z = (57344 & i3) == 16384;
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new or(acbVar, null, (byte) 29);
                wceVar2.R0(objO1);
            }
            isg.k(wceVar2, unit, (Function2) objO1);
            egc egcVar = egc.w;
            f7w f7wVar = f7w.MidExpanded;
            Map mapE = sjk.e(new Pair(f7wVar, l6wVar), new Pair(f7w.Hidden, m6w.b));
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            egcVar.j(l7lVar, szr.K(652805315, wceVar2, new lb(tfgVar, kvbVar, vi7Var, j39Var, uhlVar)), mapE, false, f7wVar, null, null, null, null, null, function0, null, null, wceVar, 24630, (i3 >> 9) & 14, 7144);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(tfgVar, kvbVar, vi7Var, function0, acbVar, o7lVar2, i2, (byte) 6);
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
    public static final void h(tfg tfgVar, kvb kvbVar, vi7 vi7Var, o7l o7lVar, rk5 rk5Var, int i2) {
        tfgVar.getClass();
        kvbVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1333659262);
        int i3 = i2 | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.f(kvbVar.ordinal()) ? 32 : 16) | (wceVar.j(vi7Var) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            zfx.b.getClass();
            float f2 = y29.G;
            float f3 = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVar, f2, f3, f2, f3);
            float f4 = y29.C;
            x05 x05VarA = v05.a(new j42(f4, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.y(new bpy(R.string.sort), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, f4, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            wceVar = wceVar;
            wceVar.F0(544325072);
            for (jvb jvbVar : tfgVar.b) {
                bpy bpyVar = jvbVar.b;
                x8g x8gVar = jvbVar.c;
                boolean z = jvbVar.a == kvbVar;
                boolean zH = ((i3 & 896) == 256) | wceVar.h(jvbVar);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new p2a(vi7Var, jvbVar, HttpConstants.CR);
                    wceVar.R0(objO0);
                }
                coj.h(bpyVar, x8gVar, z, (Function0) objO0, null, wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) tfgVar, (Object) kvbVar, (Object) vi7Var, (Object) o7lVar, i2, (byte) 15);
        }
    }

    public static final void i(qnt qntVar, cot cotVar, pjt pjtVar, boolean z, Function0 function0, rk5 rk5Var, int i2) {
        qntVar.getClass();
        cotVar.getClass();
        pjtVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1123125106);
        int i3 = (wceVar.h(qntVar) ? 4 : 2) | i2 | (wceVar.j(cotVar) ? 32 : 16) | (wceVar.f(pjtVar.ordinal()) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            zkt zktVar = new zkt(isg.H(nnt.c, mnt.c), z);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new hua(function0, (byte) 11);
                wceVar.R0(objO0);
            }
            Function0 function1 = (Function0) objO0;
            boolean zJ = ((i3 & 14) == 4) | wceVar.j(cotVar) | ((i3 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new gd8((Object) qntVar, (Object) cotVar, (Object) pjtVar, (byte) 14);
                wceVar.R0(objO1);
            }
            wgj.r(zktVar, function1, (Function1) objO1, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) qntVar, cotVar, (Enum) pjtVar, z, function0, i2, (byte) 8);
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
    public static final void j(Object obj, boolean z, boolean z2, o7l o7lVar, rk5 rk5Var, int i2) {
        wa1 wa1Var;
        boolean z3;
        boolean z4;
        l7l l7lVar;
        fk3 fk3Var;
        wa1 wa1Var2;
        ka3 ka3Var;
        wce wceVar;
        uhl uhlVar;
        wa1 wa1Var3;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(505260449);
        int i3 = i2 | (wceVar2.j(obj) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.i(z2) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(obj == null ? xof.Error : xof.Loading, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            ka3 ka3Var2 = jy9.c;
            mok mokVarC = rj3.c(ka3Var2, false);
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
            wa1 wa1Var4 = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var4);
            wa1 wa1Var5 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var6 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var6);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var7 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var7);
            l7l l7lVar2 = l7l.b;
            fk3 fk3Var2 = fk3.a;
            if (obj == null) {
                wceVar2.F0(-1038592496);
                wceVar2.w(false);
                wa1Var = wa1Var6;
                z3 = false;
            } else {
                wceVar2.F0(-1038592495);
                String strD0 = uq50.d0(wceVar2, R.string.photo_content_description);
                yh6 yh6Var = ofj.g;
                o7l o7lVarB = fk3Var2.b(l7lVar2);
                Object objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new edc(uhlVar2, (byte) 4);
                    wceVar2.R0(objO1);
                }
                wa1Var = wa1Var6;
                p45.c(obj, strD0, o7lVarB, (Function1) objO1, yh6Var, wceVar2, (i3 & 14) | 1597440, 4008);
                z3 = false;
                wceVar2.w(false);
            }
            if (z) {
                wceVar2.F0(-1038187418);
                wa1Var2 = wa1Var5;
                wa1Var3 = wa1Var7;
                z4 = z3;
                l7lVar = l7lVar2;
                ka3Var = ka3Var2;
                uhlVar = uhlVar2;
                fk3Var = fk3Var2;
                j740.g(!z2, null, bpa.f(null, 3), bpa.g(null, 3), null, uwm.d, wceVar2, 200064, 18);
                wceVar = wceVar2;
                wceVar.w(z4);
            } else {
                z4 = z3;
                l7lVar = l7lVar2;
                fk3Var = fk3Var2;
                wa1Var2 = wa1Var5;
                ka3Var = ka3Var2;
                wceVar = wceVar2;
                uhlVar = uhlVar2;
                wa1Var3 = wa1Var7;
                wceVar.F0(-1037992025);
                wceVar.w(z4);
            }
            int i4 = vnf.a[((xof) uhlVar.getValue()).ordinal()];
            boolean z5 = true;
            if (i4 == 1) {
                wceVar2 = wceVar;
                boolean z6 = z4;
                wceVar2.F0(797802641);
                q(fk3Var.b(l7lVar), wceVar2, z6 ? 1 : 0);
                wceVar2.w(z6);
                Unit unit = Unit.a;
            } else if (i4 == 2) {
                wceVar.F0(797807257);
                o7l o7lVarD = phw.d(l7lVar, 1.0f);
                mx8 mx8Var = zfx.a;
                o7l o7lVarN = yg8.n(o7lVarD, vy8.d.d(wceVar), bb20.k);
                mok mokVarC2 = rj3.c(ka3Var, z4);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, wa1Var4);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var3);
                ofj ofjVar = ofj.p;
                o7l o7lVarA = fk3Var.a(e78.T(l7lVar, "HeroImageCarousel.EmptyContent"), jy9.g);
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                wceVar2 = wceVar;
                z5 = true;
                ofjVar.r(ex8.n, uq50.d0(wceVar, R.string.no_photos_content_description), o7lVarA, m8g.ExtraLarge, wceVar2, 3072, 16);
                wceVar2.w(true);
                wceVar2.w(z4);
                Unit unit2 = Unit.a;
            } else {
                if (i4 != 3) {
                    throw yjx.p(wceVar, 797801548, z4);
                }
                wceVar.F0(797828415);
                wceVar.w(z4);
                Unit unit3 = Unit.a;
                wceVar2 = wceVar;
            }
            wceVar2.w(z5);
        } else {
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rnf(obj, z, z2, o7lVar, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:110:0x020a  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:76:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0107  */
    /* JADX WARN: Code duplicated, block: B:80:0x0117  */
    /* JADX WARN: Code duplicated, block: B:82:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0121  */
    /* JADX WARN: Code duplicated, block: B:87:0x0131  */
    /* JADX WARN: Code duplicated, block: B:89:0x0134  */
    /* JADX WARN: Code duplicated, block: B:90:0x0138  */
    /* JADX WARN: Code duplicated, block: B:93:0x013e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0153  */
    /* JADX WARN: Code duplicated, block: B:96:0x015a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0199  */
    /* JADX WARN: Code duplicated, block: B:99:0x019f  */
    public static final void k(hpf hpfVar, y3e y3eVar, o7l o7lVar, Function1 function1, Function2 function2, Function0 function0, Function0 function3, Function0 function4, boolean z, a4e a4eVar, rk5 rk5Var, int i2, int i3) {
        Function0 function5;
        int i4;
        Function0 function6;
        int i5;
        Function0 function7;
        int i6;
        boolean z2;
        int i7;
        int i8;
        boolean z3;
        Function1 function8;
        wce wceVar;
        Function0 function9;
        Function0 function10;
        a4e a4eVar2;
        Function0 function11;
        boolean z4;
        f6s f6sVarE;
        Object objO0;
        pk5 pk5Var;
        Function1 function12;
        Function0 function13;
        byte b2;
        Function0 function14;
        a4e a4eVar3;
        Function0 function15;
        boolean z5;
        Function0 function16;
        Object objO1;
        Object objO2;
        o7l o7lVar2 = o7lVar;
        hpfVar.getClass();
        y3eVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1131661021);
        int i9 = i2 | (wceVar2.h(hpfVar) ? 4 : 2) | (wceVar2.j(y3eVar) ? 32 : 16) | (wceVar2.h(o7lVar2) ? 256 : 128) | 3072 | (wceVar2.j(function2) ? 16384 : 8192);
        int i10 = i3 & 32;
        if (i10 != 0) {
            i4 = i9 | 196608;
            function5 = function0;
        } else {
            function5 = function0;
            i4 = i9 | (wceVar2.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        int i11 = i3 & 64;
        if (i11 != 0) {
            i5 = i4 | 1572864;
            function6 = function3;
        } else {
            function6 = function3;
            i5 = i4 | (wceVar2.j(function6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        int i12 = i3 & 128;
        if (i12 != 0) {
            i6 = i5 | 12582912;
            function7 = function4;
        } else {
            function7 = function4;
            i6 = i5 | (wceVar2.j(function7) ? 8388608 : 4194304);
        }
        int i13 = i3 & 256;
        if (i13 != 0) {
            i7 = i6 | 100663296;
            z2 = z;
        } else {
            z2 = z;
            i7 = i6 | (wceVar2.i(z2) ? 67108864 : 33554432);
        }
        int i14 = i3 & 512;
        if (i14 == 0) {
            if ((i2 & 805306368) == 0) {
                i8 = i7 | (wceVar2.j(a4eVar) ? 536870912 : 268435456);
            }
            if ((i8 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i8 & 1, z3)) {
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new bxe((byte) 23);
                    wceVar2.R0(objO0);
                }
                function12 = (Function1) objO0;
                if (i10 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                b2 = 15;
                if (i11 != 0) {
                    objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new a7f(b2);
                        wceVar2.R0(objO2);
                    }
                    function14 = (Function0) objO2;
                } else {
                    function14 = function6;
                }
                if (i12 != 0) {
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new a7f((byte) 16);
                        wceVar2.R0(objO1);
                    }
                    function7 = (Function0) objO1;
                }
                if (i13 != 0) {
                    z2 = false;
                }
                if (i14 != 0) {
                    a4eVar3 = uwm.c;
                } else {
                    a4eVar3 = a4eVar;
                }
                if (hpfVar instanceof cpf) {
                    wceVar2.F0(899533578);
                    o(o7lVar2, wceVar2, (i8 >> 6) & 14);
                    wceVar2.w(false);
                    function15 = function14;
                    function16 = function13;
                } else if (hpfVar instanceof gpf) {
                    wceVar2.F0(899536640);
                    int i15 = i8 >> 9;
                    a4e a4eVar4 = a4eVar3;
                    boolean z6 = z2;
                    p((gpf) hpfVar, y3eVar, function12, function2, function14, z6, a4eVar4, o7lVar2, wceVar2, (57344 & (i8 >> 6)) | (i8 & 126) | 384 | ((i8 >> 3) & 7168) | (458752 & i15) | (i15 & 3670016) | ((i8 << 15) & 29360128));
                    a4eVar3 = a4eVar4;
                    wceVar2 = wceVar2;
                    function15 = function14;
                    wceVar2.w(false);
                    z2 = z6;
                    function16 = function13;
                    o7lVar2 = o7lVar;
                } else {
                    function15 = function14;
                    z5 = z2;
                    if (hpfVar instanceof apf) {
                        wceVar2.F0(2116221643);
                        function16 = function13;
                        l(function16, z5, ((apf) hpfVar).a, a4eVar3, o7lVar, wceVar2, ((i8 >> 15) & 14) | ((i8 >> 21) & SyslogConstants.LOG_ALERT) | ((i8 >> 18) & 7168) | ((i8 << 6) & 57344));
                        z2 = z5;
                        o7lVar2 = o7lVar;
                        wceVar2.w(false);
                    } else {
                        z2 = z5;
                        function16 = function13;
                        o7lVar2 = o7lVar;
                        if (hpfVar instanceof bpf) {
                            throw yjx.p(wceVar2, 899532561, false);
                        }
                        wceVar2.F0(899558378);
                        n(((i8 >> 21) & 14) | ((i8 >> 3) & SyslogConstants.LOG_ALERT), wceVar2, o7lVar2, function7);
                        wceVar2.w(false);
                    }
                }
                function8 = function12;
                function9 = function16;
                wceVar = wceVar2;
                function10 = function15;
                a4eVar2 = a4eVar3;
            } else {
                wceVar2.w0();
                function8 = function1;
                wceVar = wceVar2;
                function9 = function5;
                function10 = function6;
                a4eVar2 = a4eVar;
            }
            function11 = function7;
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new tq(hpfVar, y3eVar, o7lVar2, function8, function2, function9, function10, function11, z4, a4eVar2, i2, i3);
            }
        }
        i7 |= 805306368;
        i8 = i7;
        if ((i8 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i8 & 1, z3)) {
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new bxe((byte) 23);
                wceVar2.R0(objO0);
            }
            function12 = (Function1) objO0;
            if (i10 != 0) {
                function13 = null;
            } else {
                function13 = function5;
            }
            b2 = 15;
            if (i11 != 0) {
                objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = new a7f(b2);
                    wceVar2.R0(objO2);
                }
                function14 = (Function0) objO2;
            } else {
                function14 = function6;
            }
            if (i12 != 0) {
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = new a7f((byte) 16);
                    wceVar2.R0(objO1);
                }
                function7 = (Function0) objO1;
            }
            if (i13 != 0) {
                z2 = false;
            }
            if (i14 != 0) {
                a4eVar3 = uwm.c;
            } else {
                a4eVar3 = a4eVar;
            }
            if (hpfVar instanceof cpf) {
                wceVar2.F0(899533578);
                o(o7lVar2, wceVar2, (i8 >> 6) & 14);
                wceVar2.w(false);
                function15 = function14;
                function16 = function13;
            } else if (hpfVar instanceof gpf) {
                wceVar2.F0(899536640);
                int i16 = i8 >> 9;
                a4e a4eVar5 = a4eVar3;
                boolean z7 = z2;
                p((gpf) hpfVar, y3eVar, function12, function2, function14, z7, a4eVar5, o7lVar2, wceVar2, (57344 & (i8 >> 6)) | (i8 & 126) | 384 | ((i8 >> 3) & 7168) | (458752 & i16) | (i16 & 3670016) | ((i8 << 15) & 29360128));
                a4eVar3 = a4eVar5;
                wceVar2 = wceVar2;
                function15 = function14;
                wceVar2.w(false);
                z2 = z7;
                function16 = function13;
                o7lVar2 = o7lVar;
            } else {
                function15 = function14;
                z5 = z2;
                if (hpfVar instanceof apf) {
                    wceVar2.F0(2116221643);
                    function16 = function13;
                    l(function16, z5, ((apf) hpfVar).a, a4eVar3, o7lVar, wceVar2, ((i8 >> 15) & 14) | ((i8 >> 21) & SyslogConstants.LOG_ALERT) | ((i8 >> 18) & 7168) | ((i8 << 6) & 57344));
                    z2 = z5;
                    o7lVar2 = o7lVar;
                    wceVar2.w(false);
                } else {
                    z2 = z5;
                    function16 = function13;
                    o7lVar2 = o7lVar;
                    if (hpfVar instanceof bpf) {
                        throw yjx.p(wceVar2, 899532561, false);
                    }
                    wceVar2.F0(899558378);
                    n(((i8 >> 21) & 14) | ((i8 >> 3) & SyslogConstants.LOG_ALERT), wceVar2, o7lVar2, function7);
                    wceVar2.w(false);
                }
            }
            function8 = function12;
            function9 = function16;
            wceVar = wceVar2;
            function10 = function15;
            a4eVar2 = a4eVar3;
        } else {
            wceVar2.w0();
            function8 = function1;
            wceVar = wceVar2;
            function9 = function5;
            function10 = function6;
            a4eVar2 = a4eVar;
        }
        function11 = function7;
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tq(hpfVar, y3eVar, o7lVar2, function8, function2, function9, function10, function11, z4, a4eVar2, i2, i3);
        }
    }

    public static final void l(Function0 function0, boolean z, boolean z2, a4e a4eVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-8933811);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(a4eVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarT = e78.T(o7lVar, "HeroImageCarousel.EmptyState");
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarT, vy8.d.d(wceVar), bb20.k);
            boolean z3 = (i3 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new e54(z2, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarR = yg8.R(o7lVarN, function0, (Function2) objO0);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarR);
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
            m(function0 != null, wceVar, 6);
            a4eVar.invoke(fk3.a, Boolean.valueOf(!z), wceVar, Integer.valueOf(((i3 >> 3) & 896) | 6));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(function0, z, z2, a4eVar, o7lVar, i2);
        }
    }

    public static final void m(boolean z, rk5 rk5Var, int i2) {
        ofj ofjVar = ofj.p;
        ka3 ka3Var = jy9.g;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1732840669);
        int i3 = (wceVar.i(z) ? 32 : 16) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            fk3 fk3Var = fk3.a;
            if (z) {
                wceVar.F0(-1844296705);
                jy9 jy9Var = al6.f;
                ia3 ia3Var = jy9.p;
                o7l o7lVarA = fk3Var.a(e78.T(l7lVar, "HeroImageCarousel.UploadContent"), ka3Var);
                x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar, 54);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarA);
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
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                ofjVar.o(ex8.o, "Photos", null, m8g.ExtraLarge, null, wceVar, 3120, 20);
                vlf.u.I(new bpy(R.string.add_a_photo), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(-1843598740);
                o7l o7lVarA2 = fk3Var.a(e78.T(l7lVar, "HeroImageCarousel.EmptyContent"), ka3Var);
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                ofjVar.r(ex8.n, "No Photos", o7lVarA2, m8g.ExtraLarge, wceVar, 3120, 16);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e54((byte) 3, i2, z);
        }
    }

    public static final void n(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1074513589);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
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
            int i4 = i3;
            vlf vlfVar = vlf.j;
            o7l o7lVarA = fk3.a.a(l7l.b, jy9.g);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.r(ex8.r, null, "Reload", o7lVarA, true, a8g.MEDIUM, c9g.b, x7g.b, function0, wceVar, ((i4 << 24) & 234881024) | 14377392, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i2, (byte) 10);
        }
    }

    public static final void o(o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(908279715);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            jy9.G.G(i3 & 14, wceVar, o7lVar, false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i2, (byte) 3);
        }
    }

    public static final void p(gpf gpfVar, y3e y3eVar, Function1 function1, Function2 function2, Function0 function0, boolean z, a4e a4eVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        gpf gpfVar2;
        wce wceVar;
        Object unfVar;
        pk5 pk5Var;
        yp8 yp8Var;
        gpf gpfVar3;
        boolean z2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1115948018);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(gpfVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(y3eVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.j(a4eVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 8388608 : 4194304;
        }
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean z3 = (57344 & i3) == 16384;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z3 || objO0 == pk5Var2) {
                objO0 = new zw(function0, (byte) 15);
                wceVar2.R0(objO0);
            }
            v5g.v((Function2) objO0, wceVar2, 0);
            int i4 = i3 & 14;
            boolean z4 = i4 == 4;
            Object objO1 = wceVar2.o0();
            boolean z5 = z4;
            byte b2 = 24;
            if (z5 || objO1 == pk5Var2) {
                objO1 = new s7c(gpfVar, b2);
                wceVar2.R0(objO1);
            }
            yp8 yp8VarB = k0p.b(0, 0, 3, wceVar2, (Function0) objO1);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var2) {
                objO2 = b.d(Boolean.TRUE, vlf.t);
                wceVar2.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            int i5 = i3;
            boolean zH = ((i3 & 7168) == 2048) | (i4 == 4) | wceVar2.h(yp8VarB);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var2) {
                pk5Var = pk5Var2;
                unfVar = new unf((Object) yp8VarB, (Object) gpfVar, (Object) uhlVar, (Object) function2, (Continuation) null, (byte) 0);
                yp8Var = yp8VarB;
                gpfVar3 = gpfVar;
                wceVar2.R0(unfVar);
            } else {
                yp8Var = yp8VarB;
                unfVar = objO3;
                pk5Var = pk5Var2;
                gpfVar3 = gpfVar;
            }
            isg.k(wceVar2, yp8Var, (Function2) unfVar);
            boolean zH2 = wceVar2.h(yp8Var);
            Object objO4 = wceVar2.o0();
            if (zH2 || objO4 == pk5Var) {
                final boolean z6 = gpfVar3.c.b.size() > 1;
                final boolean z7 = yp8Var.p() == gpfVar3.c.size() - 1;
                objO4 = pqw.b(new Function0() { // from class: snf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(z6 && z7);
                    }
                });
                wceVar2.R0(objO4);
            }
            w5x w5xVar = (w5x) objO4;
            boolean z8 = gpfVar3.h;
            List list = gpfVar3.c.b;
            if (!z8 || list.size() <= 1) {
                z2 = false;
                wceVar2.F0(-2132807216);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-2133104165);
                Integer numValueOf = Integer.valueOf(list.size());
                boolean zH3 = wceVar2.h(yp8Var) | (i4 == 4);
                Object objO5 = wceVar2.o0();
                if (zH3 || objO5 == pk5Var) {
                    objO5 = new ibd(yp8Var, gpfVar3, null, (byte) 5);
                    wceVar2.R0(objO5);
                }
                isg.m(yp8Var, numValueOf, (Function2) objO5, wceVar2);
                z2 = false;
                wceVar2.w(false);
            }
            mok mokVarC = rj3.c(jy9.c, z2);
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
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            boolean z9 = gpfVar3.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarT = e78.T(phw.d(l7lVar, 1.0f), "trail_details_hero_image");
            gh5 gh5VarK = szr.K(647892409, wceVar2, new tnf(function1, gpfVar3, z, y3eVar));
            yp8 yp8Var2 = yp8Var;
            ln1.c(yp8Var2, o7lVarT, null, null, 2, 0.0f, null, null, z9, null, null, null, null, gh5VarK, wceVar2, 24624, 24576, 16108);
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                objO6 = new bxe((byte) 24);
                wceVar2.R0(objO6);
            }
            gpfVar2 = gpfVar;
            b0f.e(o7lVarD, 0.4f, (Function1) objO6, false, wceVar2, 438, 8);
            wceVar = wceVar2;
            boolean z10 = !z && gpfVar2.g;
            ka3 ka3Var = jy9.j;
            fk3 fk3Var = fk3.a;
            j740.g(z10, ut3.J0(fk3Var.a(l7lVar, ka3Var), 0.0f, 0.0f, 0.0f, gpfVar2.f + 24.0f, 7), null, null, null, szr.K(610384848, wceVar, new sbe(yp8Var2, gpfVar2, (byte) 3)), wceVar, 196608, 28);
            a4eVar.invoke(fk3Var, Boolean.valueOf((!gpfVar2.d || z || ((Boolean) w5xVar.getValue()).booleanValue()) ? false : true), wceVar, Integer.valueOf(((i5 >> 12) & 896) | 6));
            wceVar.w(true);
        } else {
            gpfVar2 = gpfVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(gpfVar2, y3eVar, function1, function2, function0, z, a4eVar, o7lVar, i2);
        }
    }

    public static final void q(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(823885091);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            jy9.G.G(i3 & 14, wceVar, o7lVar, false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, (byte) 12);
        }
    }

    public static final void r(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(961156980);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            e3o e3oVar = e3o.u;
            bpy bpyVar = new bpy(R.string.land_boundaries_select_at_least_one);
            o7l o7lVarA = fk3.a.a(l7l.b, jy9.j);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new alg((byte) 14);
                wceVar.R0(objO0);
            }
            e3oVar.g(bpyVar, (Function0) objO0, o7lVarA, null, null, null, null, null, null, null, null, false, wceVar, 48, 48, 2040);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i2, (byte) 4);
        }
    }

    public static final void s(rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(979404115);
        if (wceVar.t0(i2 & 1, i2 != 0)) {
            mx8 mx8Var = zfx.a;
            long jC = vz4.c(x19.d.d(wceVar), 0.6f);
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
            v(0, 0, wceVar, fk3.a.a(l7lVar, jy9.g));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqc(i2, (byte) 24);
        }
    }

    public static final void t(int i2, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2064964257);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(gh5Var) ? 32 : 16;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            u(((i3 << 3) & 896) | (i3 & 14) | 48, gh5Var, wceVar, o7lVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s91(o7lVar, gh5Var, i2, b2);
        }
    }

    public static final void u(int i2, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(771959668);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(gh5Var) ? 256 : 128;
        }
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(null, jy9.B);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new k9(uhlVar, (byte) 6);
                wceVar.R0(objO1);
            }
            isg.b(ojy.b.a(J((Function0) objO1, wceVar, 0)), szr.K(-291176396, wceVar, new me(o7lVar, uhlVar, gh5Var)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s91(o7lVar, gh5Var, i2, b2);
        }
    }

    public static final void v(int i2, int i3, rk5 rk5Var, o7l o7lVar) {
        o7l o7lVar2;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(691306808);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i2 | (wceVar.h(o7lVar2) ? 4 : 2);
        }
        if (wceVar.t0(i4 & 1, (i4 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar3 = i5 != 0 ? l7lVar : o7lVar2;
            mx8 mx8Var = zfx.a;
            o7l o7lVarM = uq50.m(o7lVar3, 1.0f, gz8.d.d(wceVar), pwt.b(32.0f));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarM);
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
            vlf.u.I(new bpy(R.string.hero_image_carousel_see_all_photos_cta), ut3.G0(l7lVar, 18.0f, 12.0f), null, e19.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24624, 0, 996);
            wceVar.w(true);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51((byte) 3, i2, i3, o7lVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object w(ua3 ua3Var, Purchase purchase, zfq zfqVar, yk6 yk6Var) throws Throwable {
        qa3 qa3Var;
        if (yk6Var instanceof qa3) {
            qa3Var = (qa3) yk6Var;
            int i2 = qa3Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                qa3Var.j = i2 - Level.ALL_INT;
            } else {
                qa3Var = new qa3(yk6Var);
            }
        } else {
            qa3Var = new qa3(yk6Var);
        }
        Object objS = qa3Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = qa3Var.j;
        if (i3 == 0) {
            hzg.W(objS);
            zfqVar.invoke("acknowledgePurchase attempt");
            String strA = purchase.a();
            if (strA == null) {
                k530.l("Purchase token must be set");
                return null;
            }
            m860 m860Var = new m860((byte) 1);
            m860Var.c = strA;
            qa3Var.h = zfqVar;
            qa3Var.j = 1;
            ge5 ge5VarD = cn3.d();
            kx50 kx50Var = new kx50((byte) 6, false);
            kx50Var.c = ge5VarD;
            ua3Var.a(m860Var, kx50Var);
            objS = ge5VarD.s(qa3Var);
            if (objS == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zfqVar = qa3Var.h;
            hzg.W(objS);
        }
        db3 db3Var = (db3) objS;
        int i4 = db3Var.a;
        String str = db3Var.c;
        str.getClass();
        zfqVar.invoke("acknowledgePurchases responseCode: " + i4 + " message: " + str);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object x(ua3 ua3Var, zfq zfqVar, qyn qynVar, yk6 yk6Var) {
        ra3 ra3Var;
        if (yk6Var instanceof ra3) {
            ra3Var = (ra3) yk6Var;
            int i2 = ra3Var.i;
            if ((i2 & Level.ALL_INT) != 0) {
                ra3Var.i = i2 - Level.ALL_INT;
            } else {
                ra3Var = new ra3(yk6Var);
            }
        } else {
            ra3Var = new ra3(yk6Var);
        }
        Object objO = ra3Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = ra3Var.i;
        if (i3 == 0) {
            hzg.W(objO);
            ra3Var.i = 1;
            d74 d74Var = new d74(1, ozg.b(ra3Var));
            d74Var.q();
            ua3Var.e(new ko40(d74Var, zfqVar, qynVar, (byte) 8));
            objO = d74Var.o();
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        return ((gct) objO).b;
    }

    public static void y() {
        Exception exc = new Exception();
        String simpleName = uf30.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static ErrorStatus z(int i2, String str) {
        int iIntValue;
        Object obj;
        Field[] declaredFields = fta.class.getDeclaredFields();
        declaredFields.getClass();
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (field.getType().isAssignableFrom(Integer.TYPE)) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            iIntValue = fta.INTERNAL_ERROR;
            obj = null;
            if (!zHasNext) {
                break;
            }
            try {
                Object obj2 = ((Field) it.next()).get(null);
                obj2.getClass();
                iIntValue = ((Integer) obj2).intValue();
            } catch (IllegalAccessException unused) {
            }
            arrayList2.add(Integer.valueOf(iIntValue));
        }
        for (Object obj3 : arrayList2) {
            if (((Number) obj3).intValue() == i2) {
                obj = obj3;
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return new ErrorStatus(iIntValue, str);
    }

    public abstract long G();
}
