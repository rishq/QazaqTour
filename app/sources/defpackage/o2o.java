package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import androidx.camera.camera2.internal.compat.quirk.FlashAvailabilityBufferUnderflowQuirk;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.net.URL;
import java.nio.BufferUnderflowException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o2o {
    public static final gh5 b = new gh5(false, -340492336, new xx4((byte) 18));
    public static final gh5 c = new gh5(false, 844565919, new if4(9));
    public static final gh5 d = new gh5(false, -1200232011, new if4(10));
    public static final gh5 e = new gh5(false, 399903403, new if4(11));
    public static final gh5 f = new gh5(false, -575678972, new xx4((byte) 19));
    public static final gh5 g = new gh5(false, -478458465, new if4(12));
    public static final gh5 h = new gh5(false, -832607087, new if4(HttpConstants.CR));
    public static final gh5 i = new gh5(false, 1448488468, new kh5(14));
    public static final gh5 j = new gh5(false, -1044204854, new kh5(15));
    public static final gh5 k = new gh5(false, 1836226789, new xh5(0));
    public static final gh5 l = new gh5(false, -182548049, new gi5(4));
    public static final gh5 m = new gh5(false, 755388514, new gi5(5));
    public static final gh5 n = new gh5(false, -1992094023, new gi5(28));
    public static final Object[] o = new Object[0];
    public static final StackTraceElement[] p = new StackTraceElement[0];
    public static final i650 q = new i650(6);

    public static final boolean A(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 128 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static boolean B() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static boolean C(pe peVar) {
        Boolean bool;
        try {
            CameraCharacteristics.Key key = CameraCharacteristics.FLASH_INFO_AVAILABLE;
            bool = (Boolean) ((g24) peVar.c).a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        } catch (BufferUnderflowException e2) {
            if (lb9.a.d(FlashAvailabilityBufferUnderflowQuirk.class) != null) {
                chj.D("FlashAvailability", String.format("Device is known to throw an exception while checking flash availability. Flash is not available. [Manufacturer: %s, Model: %s, API Level: %d].", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)));
            } else {
                chj.G("FlashAvailability", String.format("Exception thrown while checking for flash availability on device not known to throw exceptions during this check. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, API Level: %d].\nFlash is not available.", Build.MANUFACTURER, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT)), e2);
            }
            bool = Boolean.FALSE;
        }
        if (bool == null) {
            chj.c0("FlashAvailability", "Characteristics did not contain key FLASH_INFO_AVAILABLE. Flash is not available.");
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final void D(cvw cvwVar, ub2 ub2Var) {
        for (Map.Entry entry : sjk.m(ub2Var.c).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof kh1) {
                cvwVar.z(str, (kh1) value);
            } else if (value instanceof Boolean) {
                cvwVar.p(str, ((Boolean) value).booleanValue());
            } else if (value instanceof String) {
                cvwVar.s(str, (String) value);
            } else if (value instanceof Long) {
                cvwVar.u(((Number) value).longValue(), str);
            } else if (value instanceof Double) {
                cvwVar.k(((Number) value).doubleValue(), str);
            } else if (value instanceof Float) {
                cvwVar.k(((Number) value).floatValue(), str);
            } else if (value instanceof Number) {
                cvwVar.u(((Number) value).longValue(), str);
            } else if (value instanceof List) {
                Object objFirstOrNull = CollectionsKt.firstOrNull((List) value);
                if (objFirstOrNull instanceof Boolean) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : (Iterable) value) {
                        if (obj instanceof Boolean) {
                            arrayList.add(obj);
                        }
                    }
                    cvwVar.B(str, arrayList);
                } else if (objFirstOrNull instanceof String) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : (Iterable) value) {
                        if (obj2 instanceof String) {
                            arrayList2.add(obj2);
                        }
                    }
                    cvwVar.D(str, arrayList2);
                } else if (objFirstOrNull instanceof Long) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : (Iterable) value) {
                        if (obj3 instanceof Long) {
                            arrayList3.add(obj3);
                        }
                    }
                    cvwVar.F(str, arrayList3);
                } else if (objFirstOrNull instanceof Double) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : (Iterable) value) {
                        if (obj4 instanceof Double) {
                            arrayList4.add(obj4);
                        }
                    }
                    cvwVar.l(str, arrayList4);
                } else if (objFirstOrNull instanceof Float) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj5 : (Iterable) value) {
                        if (obj5 instanceof Float) {
                            arrayList5.add(obj5);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                    Iterator it = arrayList5.iterator();
                    while (it.hasNext()) {
                        arrayList6.add(Double.valueOf(((Number) it.next()).floatValue()));
                    }
                    cvwVar.l(str, arrayList6);
                } else if (objFirstOrNull instanceof Number) {
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj6 : (Iterable) value) {
                        if (obj6 instanceof Number) {
                            arrayList7.add(obj6);
                        }
                    }
                    ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList7));
                    Iterator it2 = arrayList7.iterator();
                    while (it2.hasNext()) {
                        arrayList8.add(Long.valueOf(((Number) it2.next()).longValue()));
                    }
                    cvwVar.F(str, arrayList8);
                }
            }
        }
    }

    public static final m17 E(h17 h17Var, List list) {
        Object next;
        x8g x8gVarN;
        lqq lqqVar;
        t010 t010Var;
        list.getClass();
        Long l2 = null;
        if (!(h17Var instanceof e17)) {
            if (!(h17Var instanceof f17)) {
                if (h17Var.equals(g17.a)) {
                    return new i17(t010.Continue);
                }
                k530.a();
                return null;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!ulq.b(((ilq) next).a, ((f17) h17Var).a));
            ilq ilqVar = (ilq) next;
            Long lValueOf = Long.valueOf(((f17) h17Var).a);
            if (ilqVar != null && ilqVar.i) {
                l2 = lValueOf;
            }
            if (ilqVar == null || (lqqVar = ilqVar.d) == null) {
                mx8 mx8Var = mx8.a;
                x8gVarN = gx8.g;
            } else {
                x8gVarN = swi.N(lqqVar);
            }
            return l2 != null ? new k17(l2.longValue(), x8gVarN) : new j17(x8gVarN);
        }
        s010 s010Var = t010.Companion;
        rwl rwlVar = ((e17) h17Var).a;
        s010Var.getClass();
        rwlVar.getClass();
        switch (r010.a[rwlVar.ordinal()]) {
            case 1:
                t010Var = t010.End;
                break;
            case 2:
                t010Var = t010.Continue;
                break;
            case 3:
                t010Var = t010.KeepLeft;
                break;
            case 4:
                t010Var = t010.KeepRight;
                break;
            case 5:
                t010Var = t010.Left;
                break;
            case 6:
                t010Var = t010.Right;
                break;
            case 7:
                t010Var = t010.RoundaboutLeft;
                break;
            case 8:
                t010Var = t010.RoundaboutRight;
                break;
            case 9:
                t010Var = t010.RoundaboutStraight;
                break;
            case 10:
                t010Var = t010.Start;
                break;
            case 11:
                t010Var = t010.SharpLeft;
                break;
            case 12:
                t010Var = t010.SharpRight;
                break;
            case 13:
                t010Var = t010.SlightLeft;
                break;
            case 14:
                t010Var = t010.SlightRight;
                break;
            case 15:
                t010Var = t010.UTurnLeft;
                break;
            case 16:
                t010Var = t010.UTurnRight;
                break;
            default:
                k530.a();
                return null;
        }
        return new i17(t010Var);
    }

    public static final c9e F(s8q s8qVar, Context context, k6q k6qVar) {
        String str;
        k6qVar.getClass();
        String strV = x2j.V(s8qVar, context, nbq.ExtraLarge);
        String strV2 = x2j.V(s8qVar, context, nbq.Large);
        r8q r8qVar = s8qVar.c;
        if (r8qVar != null) {
            nbq nbqVar = nbq.Small;
            nbqVar.getClass();
            ri1.a.getClass();
            str = new oeg(ri1.a(context), d6e.j(r8qVar.a, "v3/profile_photos/", "/image"), x2j.n0(nbqVar), null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
        } else {
            str = null;
        }
        return new c9e(strV, strV2, s8qVar.d, str, k6qVar.a(s8qVar.b), null, r8qVar != null ? r8qVar.b : null, r8qVar != null ? r8qVar.c : null, String.valueOf(s8qVar.a), r8qVar != null ? String.valueOf(r8qVar.a) : null, null, null);
    }

    public static final boolean G(PublicKey publicKey, String str, String str2) {
        publicKey.getClass();
        str2.getClass();
        try {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKey);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            signature.update(bytes);
            byte[] bArrDecode = Base64.decode(str2, 8);
            bArrDecode.getClass();
            return signature.verify(bArrDecode);
        } catch (Exception unused) {
            return false;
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
    public static final void a(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1754895171);
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            String strD0 = uq50.d0(wceVar, R.string.add_a_video);
            o7l o7lVarC = b.c(o7lVar, false, strD0, null, function0, 13);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new uk(strD0, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarF0 = ut3.F0(yhv.c(o7lVarC, true, (Function1) objO0), 2.5f);
            y29 y29Var = y29.a;
            mx8 mx8Var = zfx.a;
            c09 c09Var = c09.d;
            o7l o7lVarM = uq50.m(o7lVarF0, 2.0f, c09Var.d(wceVar), pwt.b(y29.l));
            mok mokVarC = rj3.c(jy9.g, false);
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
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.o(gx8.l, null, null, m8g.Medium, c09Var, wceVar, 3120, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i2, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018d  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:109:0x0208  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8 A[PHI: r0 r1
  0x00c8: PHI (r0v14 boolean) = (r0v3 boolean), (r0v15 boolean) binds: [B:74:0x00d2, B:67:0x00c4] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r1v13 o7l) = (r1v5 o7l), (r1v3 o7l) binds: [B:74:0x00d2, B:67:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:92:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:95:0x0131  */
    /* JADX WARN: Code duplicated, block: B:96:0x0135  */
    /* JADX WARN: Code duplicated, block: B:99:0x0159  */
    public static final void b(o7l o7lVar, fc3 fc3Var, boolean z, boolean z2, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        byte b2;
        boolean z4;
        boolean z5;
        boolean z6;
        gh5 gh5Var2;
        f6s f6sVarE;
        int i7;
        l7l l7lVar;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objO0;
        vuh vuhVar;
        boolean z11;
        qa0 qa0Var;
        vuh vuhVar2;
        qa0 qa0Var2;
        l7l l7lVar2;
        boolean z12;
        int i8;
        int i9;
        gh5 gh5Var3 = gh5Var;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1189597183);
        int i10 = i3 & 1;
        if (i10 != 0) {
            i4 = i2 | 6;
            o7lVar2 = o7lVar;
        } else if ((i2 & 6) == 0) {
            o7lVar2 = o7lVar;
            i4 = (wceVar.h(o7lVar2) ? 4 : 2) | i2;
        } else {
            o7lVar2 = o7lVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(fc3Var) ? 32 : 16;
        }
        int i11 = i3 & 4;
        if (i11 == 0) {
            if ((i2 & 384) == 0) {
                z3 = z;
                i4 |= wceVar.i(z3) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    if (wceVar.i(z2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    if (wceVar.j(function1)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i4 |= i9;
                }
                if ((196608 & i2) == 0) {
                    if (wceVar.j(gh5Var3)) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i8;
                }
                b2 = 1;
                if ((74899 & i4) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i4 & 1, z4)) {
                    wceVar.y0();
                    i7 = i2 & 1;
                    l7lVar = l7l.b;
                    if (i7 != 0 || wceVar.R()) {
                        if (i10 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        if (i11 != 0) {
                            z3 = true;
                        }
                        z7 = z3;
                        if (i5 != 0) {
                            z8 = true;
                        }
                        wceVar.x();
                        boolean z13 = (((i4 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar.h(fc3Var)) || (i4 & 48) == 32;
                        if ((57344 & i4) == 16384) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z13 | z9;
                        objO0 = wceVar.o0();
                        if (z10 || objO0 == qk5.a) {
                            objO0 = new gw1(fc3Var, function1, null, b2);
                            wceVar.R0(objO0);
                        }
                        isg.k(wceVar, fc3Var, (Function2) objO0);
                        ka3 ka3Var = jy9.c;
                        mok mokVarC = rj3.c(ka3Var, false);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVar2);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        z11 = z7;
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
                        qa0Var = ik5.k;
                        h7z.e(wceVar, qa0Var);
                        wa1 wa1Var4 = ik5.d;
                        h7z.f(wceVar, o7lVarF, wa1Var4);
                        if (z11) {
                            wceVar.F0(-828494737);
                            vuhVar2 = vuhVar;
                            qa0Var2 = qa0Var;
                            l7lVar2 = l7lVar;
                            z12 = false;
                            nw4.e(null, z8, 0.0f, 0L, 0L, wceVar, (i4 >> 6) & SyslogConstants.LOG_ALERT, 29);
                            wceVar.w(false);
                        } else {
                            vuhVar2 = vuhVar;
                            qa0Var2 = qa0Var;
                            l7lVar2 = l7lVar;
                            z12 = false;
                            wceVar.F0(-828410169);
                            wceVar.w(false);
                        }
                        o7l o7lVarV = u8o.v(l7lVar2, fc3Var);
                        ka3 ka3Var2 = jy9.g;
                        fk3 fk3Var = fk3.a;
                        o7l o7lVarA = fk3Var.a(o7lVarV, ka3Var2);
                        mok mokVarC2 = rj3.c(ka3Var, z12);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar2);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC2, wa1Var);
                        h7z.f(wceVar, q2qVarP2, wa1Var2);
                        u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var2);
                        h7z.f(wceVar, o7lVarF2, wa1Var4);
                        gh5 gh5Var4 = gh5Var;
                        gh5Var4.invoke(fk3Var, wceVar, Integer.valueOf(((i4 >> 12) & SyslogConstants.LOG_ALERT) | 6));
                        wceVar.w(true);
                        wceVar.w(true);
                        z6 = z11;
                        o7lVar2 = o7lVar2;
                        z5 = z8;
                        gh5Var2 = gh5Var4;
                    } else {
                        wceVar.w0();
                        z7 = z3;
                    }
                    z8 = z2;
                    wceVar.x();
                    if (((i4 & SyslogConstants.LOG_ALERT) ^ 48) <= 32) {
                    }
                    if ((57344 & i4) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z13 | z9;
                    objO0 = wceVar.o0();
                    if (z10) {
                        objO0 = new gw1(fc3Var, function1, null, b2);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new gw1(fc3Var, function1, null, b2);
                        wceVar.R0(objO0);
                    }
                    isg.k(wceVar, fc3Var, (Function2) objO0);
                    ka3 ka3Var3 = jy9.c;
                    mok mokVarC3 = rj3.c(ka3Var3, false);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVar2);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    z11 = z7;
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar, mokVarC3, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar, q2qVarP3, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar, numValueOf2, wa1Var7);
                    qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar, o7lVarF3, wa1Var8);
                    if (z11) {
                        wceVar.F0(-828494737);
                        vuhVar2 = vuhVar;
                        qa0Var2 = qa0Var;
                        l7lVar2 = l7lVar;
                        z12 = false;
                        nw4.e(null, z8, 0.0f, 0L, 0L, wceVar, (i4 >> 6) & SyslogConstants.LOG_ALERT, 29);
                        wceVar.w(false);
                    } else {
                        vuhVar2 = vuhVar;
                        qa0Var2 = qa0Var;
                        l7lVar2 = l7lVar;
                        z12 = false;
                        wceVar.F0(-828410169);
                        wceVar.w(false);
                    }
                    o7l o7lVarV2 = u8o.v(l7lVar2, fc3Var);
                    ka3 ka3Var4 = jy9.g;
                    fk3 fk3Var2 = fk3.a;
                    o7l o7lVarA2 = fk3Var2.a(o7lVarV2, ka3Var4);
                    mok mokVarC4 = rj3.c(ka3Var3, z12);
                    int iHashCode4 = Long.hashCode(wceVar.T);
                    q2q q2qVarP4 = wceVar.p();
                    o7l o7lVarF4 = e78.F(wceVar, o7lVarA2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar2);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC4, wa1Var5);
                    h7z.f(wceVar, q2qVarP4, wa1Var6);
                    u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
                    h7z.f(wceVar, o7lVarF4, wa1Var8);
                    gh5 gh5Var5 = gh5Var;
                    gh5Var5.invoke(fk3Var2, wceVar, Integer.valueOf(((i4 >> 12) & SyslogConstants.LOG_ALERT) | 6));
                    wceVar.w(true);
                    wceVar.w(true);
                    z6 = z11;
                    o7lVar2 = o7lVar2;
                    z5 = z8;
                    gh5Var2 = gh5Var5;
                } else {
                    wceVar.w0();
                    z5 = z2;
                    z6 = z3;
                    gh5Var2 = gh5Var3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new dc3(o7lVar2, fc3Var, z6, z5, function1, gh5Var2, i2, i3);
                }
            }
            i4 |= 3072;
            if ((i2 & 24576) == 0) {
                if (wceVar.j(function1)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((196608 & i2) == 0) {
                if (wceVar.j(gh5Var3)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            b2 = 1;
            if ((74899 & i4) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                i7 = i2 & 1;
                l7lVar = l7l.b;
                if (i7 != 0) {
                    if (i10 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i11 != 0) {
                        z3 = true;
                    }
                    z7 = z3;
                    if (i5 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                } else {
                    if (i10 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i11 != 0) {
                        z3 = true;
                    }
                    z7 = z3;
                    if (i5 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                }
                wceVar.x();
                if (((i4 & SyslogConstants.LOG_ALERT) ^ 48) <= 32) {
                }
                if ((57344 & i4) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z13 | z9;
                objO0 = wceVar.o0();
                if (z10) {
                    objO0 = new gw1(fc3Var, function1, null, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new gw1(fc3Var, function1, null, b2);
                    wceVar.R0(objO0);
                }
                isg.k(wceVar, fc3Var, (Function2) objO0);
                ka3 ka3Var5 = jy9.c;
                mok mokVarC5 = rj3.c(ka3Var5, false);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF5 = e78.F(wceVar, o7lVar2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                z11 = z7;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var9 = ik5.g;
                h7z.f(wceVar, mokVarC5, wa1Var9);
                wa1 wa1Var10 = ik5.f;
                h7z.f(wceVar, q2qVarP5, wa1Var10);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                wa1 wa1Var11 = ik5.j;
                h7z.b(wceVar, numValueOf3, wa1Var11);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var12 = ik5.d;
                h7z.f(wceVar, o7lVarF5, wa1Var12);
                if (z11) {
                    wceVar.F0(-828494737);
                    vuhVar2 = vuhVar;
                    qa0Var2 = qa0Var;
                    l7lVar2 = l7lVar;
                    z12 = false;
                    nw4.e(null, z8, 0.0f, 0L, 0L, wceVar, (i4 >> 6) & SyslogConstants.LOG_ALERT, 29);
                    wceVar.w(false);
                } else {
                    vuhVar2 = vuhVar;
                    qa0Var2 = qa0Var;
                    l7lVar2 = l7lVar;
                    z12 = false;
                    wceVar.F0(-828410169);
                    wceVar.w(false);
                }
                o7l o7lVarV3 = u8o.v(l7lVar2, fc3Var);
                ka3 ka3Var6 = jy9.g;
                fk3 fk3Var3 = fk3.a;
                o7l o7lVarA3 = fk3Var3.a(o7lVarV3, ka3Var6);
                mok mokVarC6 = rj3.c(ka3Var5, z12);
                int iHashCode6 = Long.hashCode(wceVar.T);
                q2q q2qVarP6 = wceVar.p();
                o7l o7lVarF6 = e78.F(wceVar, o7lVarA3);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC6, wa1Var9);
                h7z.f(wceVar, q2qVarP6, wa1Var10);
                u.A(iHashCode6, wceVar, wa1Var11, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF6, wa1Var12);
                gh5 gh5Var6 = gh5Var;
                gh5Var6.invoke(fk3Var3, wceVar, Integer.valueOf(((i4 >> 12) & SyslogConstants.LOG_ALERT) | 6));
                wceVar.w(true);
                wceVar.w(true);
                z6 = z11;
                o7lVar2 = o7lVar2;
                z5 = z8;
                gh5Var2 = gh5Var6;
            } else {
                wceVar.w0();
                z5 = z2;
                z6 = z3;
                gh5Var2 = gh5Var3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new dc3(o7lVar2, fc3Var, z6, z5, function1, gh5Var2, i2, i3);
            }
        }
        i4 |= 384;
        z3 = z;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                if (wceVar.i(z2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if (wceVar.j(function1)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((196608 & i2) == 0) {
                if (wceVar.j(gh5Var3)) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            b2 = 1;
            if ((74899 & i4) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i4 & 1, z4)) {
                wceVar.y0();
                i7 = i2 & 1;
                l7lVar = l7l.b;
                if (i7 != 0) {
                    if (i10 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i11 != 0) {
                        z3 = true;
                    }
                    z7 = z3;
                    if (i5 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                } else {
                    if (i10 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    if (i11 != 0) {
                        z3 = true;
                    }
                    z7 = z3;
                    if (i5 != 0) {
                        z8 = true;
                    } else {
                        z8 = z2;
                    }
                }
                wceVar.x();
                if (((i4 & SyslogConstants.LOG_ALERT) ^ 48) <= 32) {
                }
                if ((57344 & i4) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z13 | z9;
                objO0 = wceVar.o0();
                if (z10) {
                    objO0 = new gw1(fc3Var, function1, null, b2);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new gw1(fc3Var, function1, null, b2);
                    wceVar.R0(objO0);
                }
                isg.k(wceVar, fc3Var, (Function2) objO0);
                ka3 ka3Var7 = jy9.c;
                mok mokVarC7 = rj3.c(ka3Var7, false);
                int iHashCode7 = Long.hashCode(wceVar.T);
                q2q q2qVarP7 = wceVar.p();
                o7l o7lVarF7 = e78.F(wceVar, o7lVar2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                z11 = z7;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var13 = ik5.g;
                h7z.f(wceVar, mokVarC7, wa1Var13);
                wa1 wa1Var14 = ik5.f;
                h7z.f(wceVar, q2qVarP7, wa1Var14);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                wa1 wa1Var15 = ik5.j;
                h7z.b(wceVar, numValueOf4, wa1Var15);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var16 = ik5.d;
                h7z.f(wceVar, o7lVarF7, wa1Var16);
                if (z11) {
                    wceVar.F0(-828494737);
                    vuhVar2 = vuhVar;
                    qa0Var2 = qa0Var;
                    l7lVar2 = l7lVar;
                    z12 = false;
                    nw4.e(null, z8, 0.0f, 0L, 0L, wceVar, (i4 >> 6) & SyslogConstants.LOG_ALERT, 29);
                    wceVar.w(false);
                } else {
                    vuhVar2 = vuhVar;
                    qa0Var2 = qa0Var;
                    l7lVar2 = l7lVar;
                    z12 = false;
                    wceVar.F0(-828410169);
                    wceVar.w(false);
                }
                o7l o7lVarV4 = u8o.v(l7lVar2, fc3Var);
                ka3 ka3Var8 = jy9.g;
                fk3 fk3Var4 = fk3.a;
                o7l o7lVarA4 = fk3Var4.a(o7lVarV4, ka3Var8);
                mok mokVarC8 = rj3.c(ka3Var7, z12);
                int iHashCode8 = Long.hashCode(wceVar.T);
                q2q q2qVarP8 = wceVar.p();
                o7l o7lVarF8 = e78.F(wceVar, o7lVarA4);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC8, wa1Var13);
                h7z.f(wceVar, q2qVarP8, wa1Var14);
                u.A(iHashCode8, wceVar, wa1Var15, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF8, wa1Var16);
                gh5 gh5Var7 = gh5Var;
                gh5Var7.invoke(fk3Var4, wceVar, Integer.valueOf(((i4 >> 12) & SyslogConstants.LOG_ALERT) | 6));
                wceVar.w(true);
                wceVar.w(true);
                z6 = z11;
                o7lVar2 = o7lVar2;
                z5 = z8;
                gh5Var2 = gh5Var7;
            } else {
                wceVar.w0();
                z5 = z2;
                z6 = z3;
                gh5Var2 = gh5Var3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new dc3(o7lVar2, fc3Var, z6, z5, function1, gh5Var2, i2, i3);
            }
        }
        i4 |= 3072;
        if ((i2 & 24576) == 0) {
            if (wceVar.j(function1)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i4 |= i9;
        }
        if ((196608 & i2) == 0) {
            if (wceVar.j(gh5Var3)) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i8;
        }
        b2 = 1;
        if ((74899 & i4) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i4 & 1, z4)) {
            wceVar.y0();
            i7 = i2 & 1;
            l7lVar = l7l.b;
            if (i7 != 0) {
                if (i10 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i11 != 0) {
                    z3 = true;
                }
                z7 = z3;
                if (i5 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
            } else {
                if (i10 != 0) {
                    o7lVar2 = l7lVar;
                }
                if (i11 != 0) {
                    z3 = true;
                }
                z7 = z3;
                if (i5 != 0) {
                    z8 = true;
                } else {
                    z8 = z2;
                }
            }
            wceVar.x();
            if (((i4 & SyslogConstants.LOG_ALERT) ^ 48) <= 32) {
            }
            if ((57344 & i4) == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z13 | z9;
            objO0 = wceVar.o0();
            if (z10) {
                objO0 = new gw1(fc3Var, function1, null, b2);
                wceVar.R0(objO0);
            } else {
                objO0 = new gw1(fc3Var, function1, null, b2);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, fc3Var, (Function2) objO0);
            ka3 ka3Var9 = jy9.c;
            mok mokVarC9 = rj3.c(ka3Var9, false);
            int iHashCode9 = Long.hashCode(wceVar.T);
            q2q q2qVarP9 = wceVar.p();
            o7l o7lVarF9 = e78.F(wceVar, o7lVar2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            z11 = z7;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var17 = ik5.g;
            h7z.f(wceVar, mokVarC9, wa1Var17);
            wa1 wa1Var18 = ik5.f;
            h7z.f(wceVar, q2qVarP9, wa1Var18);
            Integer numValueOf5 = Integer.valueOf(iHashCode9);
            wa1 wa1Var19 = ik5.j;
            h7z.b(wceVar, numValueOf5, wa1Var19);
            qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var110 = ik5.d;
            h7z.f(wceVar, o7lVarF9, wa1Var110);
            if (z11) {
                wceVar.F0(-828494737);
                vuhVar2 = vuhVar;
                qa0Var2 = qa0Var;
                l7lVar2 = l7lVar;
                z12 = false;
                nw4.e(null, z8, 0.0f, 0L, 0L, wceVar, (i4 >> 6) & SyslogConstants.LOG_ALERT, 29);
                wceVar.w(false);
            } else {
                vuhVar2 = vuhVar;
                qa0Var2 = qa0Var;
                l7lVar2 = l7lVar;
                z12 = false;
                wceVar.F0(-828410169);
                wceVar.w(false);
            }
            o7l o7lVarV5 = u8o.v(l7lVar2, fc3Var);
            ka3 ka3Var10 = jy9.g;
            fk3 fk3Var5 = fk3.a;
            o7l o7lVarA5 = fk3Var5.a(o7lVarV5, ka3Var10);
            mok mokVarC10 = rj3.c(ka3Var9, z12);
            int iHashCode10 = Long.hashCode(wceVar.T);
            q2q q2qVarP10 = wceVar.p();
            o7l o7lVarF10 = e78.F(wceVar, o7lVarA5);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC10, wa1Var17);
            h7z.f(wceVar, q2qVarP10, wa1Var18);
            u.A(iHashCode10, wceVar, wa1Var19, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF10, wa1Var110);
            gh5 gh5Var8 = gh5Var;
            gh5Var8.invoke(fk3Var5, wceVar, Integer.valueOf(((i4 >> 12) & SyslogConstants.LOG_ALERT) | 6));
            wceVar.w(true);
            wceVar.w(true);
            z6 = z11;
            o7lVar2 = o7lVar2;
            z5 = z8;
            gh5Var2 = gh5Var8;
        } else {
            wceVar.w0();
            z5 = z2;
            z6 = z3;
            gh5Var2 = gh5Var3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dc3(o7lVar2, fc3Var, z6, z5, function1, gh5Var2, i2, i3);
        }
    }

    public static final void c(wu5 wu5Var, boolean z, Function0 function0, o7l o7lVar, xp3 xp3Var, rk5 rk5Var, int i2) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-873672113);
        int i3 = i2 | (wceVar.h(wu5Var) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            j740.g(wu5Var instanceof uu5, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(1161658029, wceVar, new ou5(wu5Var, z, function0, xp3Var, o7lVar)), wceVar, 200064, 18);
            j740.g(wu5Var instanceof vu5, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(557606244, wceVar, new ou5(wu5Var, z, xp3Var, function0, o7lVar)), wceVar, 200064, 18);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk(wu5Var, z, function0, o7lVar, xp3Var, i2);
        }
    }

    public static final void d(gzb gzbVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1906716922);
        int i3 = (wceVar.j(gzbVar) ? 4 : 2) | i2;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            chg.y.C(new apy("Explore Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-2012403735, wceVar, new uu1(gzbVar, (byte) 23)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zyb(gzbVar, i2, b2);
        }
    }

    public static final void e(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1465500271);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            long jD = ey8.d.d(wceVar);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(o7lVarD, jD, pwt.b(y29.m));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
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
            mx8 mx8Var2 = mx8.a;
            vlfVar.r(ex8.r, "Retry", "Retry loading static map", o7lVarA, false, a8g.LARGE, null, null, function0, wceVar, ((i4 << 24) & 234881024) | 197040, 208);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i2, (byte) 5);
        }
    }

    public static final void f(int i2, int i3, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i4;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-761662577);
        if ((i3 & 6) == 0) {
            i4 = i3 | (wceVar.f(i2) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        int i5 = i4 | 384;
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            wceVar.F0(-1813291608);
            tf1 tf1Var = new tf1();
            int iH = tf1Var.h(new nvw(0L, 0L, (grd) null, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, ujy.c, (fwv) null, 61439));
            try {
                tf1Var.e(new bpy(i2).c(wceVar, 0));
                Unit unit = Unit.a;
                tf1Var.g(iH);
                vf1 vf1VarI = tf1Var.i();
                wceVar.w(false);
                int i6 = i5 << 3;
                l7l l7lVar = l7l.b;
                jy9.r.B(new toy(vf1VarI), null, function0, l7lVar, xp3.SMALL, false, false, null, 0, 0, wceVar, (i6 & 896) | 24624 | (i6 & 7168), 4064);
                o7lVar2 = l7lVar;
            } catch (Throwable th) {
                tf1Var.g(iH);
                throw th;
            }
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ct9(i2, function0, o7lVar2, i3, (byte) 0);
        }
    }

    public static final void g(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(812745237);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.r;
            z19 z19Var = z19.d;
            py8 py8Var = py8.d;
            a8g a8gVar = a8g.MEDIUM;
            y7g y7gVar = y7g.b;
            String strD0 = uq50.d0(wceVar, R.string.navigator_map_ground_report_button_content_description);
            String strD1 = uq50.d0(wceVar, R.string.navigator_map_ground_report_button_content_description);
            int i5 = ((i4 >> 3) & 14) | ((i4 << 3) & SyslogConstants.LOG_ALERT);
            a9g a9gVar = a9g.b;
            o7lVar2 = l7l.b;
            vlfVar.o(true, bx8Var, strD0, strD1, z19Var, py8Var, a8gVar, a9gVar, y7gVar, o7lVar2, function0, wceVar, 920125446, i5);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i2, (byte) 9);
        }
    }

    public static final void h(String str, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1284482127);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            apy apyVar = new apy(str);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            vlfVar.J(apyVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 1020);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v94(str, i2, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0142  */
    /* JADX WARN: Code duplicated, block: B:58:0x0156  */
    /* JADX WARN: Code duplicated, block: B:65:0x0170  */
    /* JADX WARN: Code duplicated, block: B:67:0x019d  */
    public static final void i(final os1 os1Var, final Function1 function1, rk5 rk5Var, final int i2) {
        wce wceVar;
        final byte b2;
        pk5 pk5Var;
        js1 js1Var;
        Context context;
        boolean zJ;
        Object objO0;
        byte b3;
        os1Var.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2053752986);
        int i3 = (wceVar2.h(os1Var) ? 4 : 2) | i2 | (wceVar2.j(function1) ? 32 : 16);
        final byte b4 = 1;
        final byte b5 = 0;
        if (!wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            wceVar = wceVar2;
            b2 = 2;
            wceVar.w0();
        } else {
            if (!(os1Var instanceof ns1)) {
                f6s f6sVarE = wceVar2.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2(os1Var, function1, i2, b5) { // from class: toh
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ os1 c;
                        public final /* synthetic */ Function1 d;

                        {
                            this.b = b5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b6 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b6) {
                                case 0:
                                    o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                                case 1:
                                    o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            Object objO1 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO1 == pk5Var2) {
                objO1 = androidx.compose.runtime.b.d(Boolean.TRUE, vlf.t);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            ns1 ns1Var = (ns1) os1Var;
            if (ns1Var.a) {
                f6s f6sVarE2 = wceVar2.E();
                if (f6sVarE2 != null) {
                    f6sVarE2.d = new Function2(os1Var, function1, i2, b4) { // from class: toh
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ os1 c;
                        public final /* synthetic */ Function1 d;

                        {
                            this.b = b4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b6 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b6) {
                                case 0:
                                    o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                                case 1:
                                    o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            vlf vlfVar = vlf.j;
            mx8 mx8Var = zfx.a;
            xz8 xz8Var = xz8.d;
            long jD = xz8Var.d(wceVar2);
            owt owtVar = pwt.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(l7lVar, jD, owtVar);
            if (ns1Var.b) {
                o7lVarN = a930.P(o7lVarN, 45.0f);
            }
            o7l o7lVar = o7lVarN;
            mx8 mx8Var2 = mx8.a;
            bx8 bx8Var = bx8.g;
            a8g a8gVar = a8g.SMALL;
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO2 = wceVar2.o0();
            if (z || objO2 == pk5Var2) {
                objO2 = new fsf(function1, (byte) 3);
                wceVar2.R0(objO2);
            }
            vlfVar.r(bx8Var, null, null, o7lVar, false, a8gVar, null, null, (Function0) objO2, wceVar2, 197040, 208);
            o7l o7lVarN2 = yg8.n(l7lVar, xz8Var.d(wceVar2), owtVar);
            ex8 ex8Var = ex8.j;
            boolean z2 = i4 == 32;
            Object objO3 = wceVar2.o0();
            if (z2) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO3 == pk5Var) {
                }
                pk5 pk5Var3 = pk5Var;
                vlfVar.r(ex8Var, null, null, o7lVarN2, false, a8gVar, null, null, (Function0) objO3, wceVar2, 197040, 208);
                wceVar = wceVar2;
                js1Var = (js1) wceVar.n(u3j.a);
                context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar.F0(-1544650760);
                    o7l o7lVarN3 = yg8.n(l7lVar, xz8Var.d(wceVar), owtVar);
                    bx8 bx8Var2 = bx8.t;
                    zJ = (i4 == 32) | wceVar.j(js1Var) | wceVar.j(context);
                    objO0 = wceVar.o0();
                    if (!zJ || objO0 == pk5Var3) {
                        b3 = 2;
                        f32 f32Var = new f32(function1, js1Var, context, uhlVar, (byte) 12);
                        wceVar.R0(f32Var);
                        objO0 = f32Var;
                    } else {
                        b3 = 2;
                    }
                    b2 = b3;
                    vlfVar.r(bx8Var2, null, null, o7lVarN3, false, a8gVar, null, null, (Function0) objO0, wceVar, 197040, 208);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    b2 = 2;
                    wceVar.F0(-1544025924);
                    wceVar.w(false);
                }
            }
            objO3 = new fsf(function1, (byte) 4);
            wceVar2.R0(objO3);
            pk5 pk5Var4 = pk5Var;
            vlfVar.r(ex8Var, null, null, o7lVarN2, false, a8gVar, null, null, (Function0) objO3, wceVar2, 197040, 208);
            wceVar = wceVar2;
            js1Var = (js1) wceVar.n(u3j.a);
            context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(-1544650760);
                o7l o7lVarN4 = yg8.n(l7lVar, xz8Var.d(wceVar), owtVar);
                bx8 bx8Var3 = bx8.t;
                zJ = (i4 == 32) | wceVar.j(js1Var) | wceVar.j(context);
                objO0 = wceVar.o0();
                if (zJ) {
                    b3 = 2;
                    f32 f32Var2 = new f32(function1, js1Var, context, uhlVar, (byte) 12);
                    wceVar.R0(f32Var2);
                    objO0 = f32Var2;
                } else {
                    b3 = 2;
                    f32 f32Var3 = new f32(function1, js1Var, context, uhlVar, (byte) 12);
                    wceVar.R0(f32Var3);
                    objO0 = f32Var3;
                }
                b2 = b3;
                vlfVar.r(bx8Var3, null, null, o7lVarN4, false, a8gVar, null, null, (Function0) objO0, wceVar, 197040, 208);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                b2 = 2;
                wceVar.F0(-1544025924);
                wceVar.w(false);
            }
        }
        f6s f6sVarE3 = wceVar.E();
        if (f6sVarE3 != null) {
            f6sVarE3.d = new Function2(os1Var, function1, i2, b2) { // from class: toh
                public final /* synthetic */ byte b;
                public final /* synthetic */ os1 c;
                public final /* synthetic */ Function1 d;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b6 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b6) {
                        case 0:
                            o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                        case 1:
                            o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                        default:
                            o2o.i(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void j(cpy cpyVar, boolean z, Function0 function0, xp3 xp3Var, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(716202040);
        int i3 = i2 | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.f(xp3Var.ordinal()) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            jy9 jy9Var = jy9.r;
            boolean z2 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new qu5(z, function0, (byte) 0);
                wceVar.R0(objO0);
            }
            jy9Var.E(cpyVar, null, (Function0) objO0, o7lVar, xp3Var, false, z, null, null, 0, 0, wceVar, (i3 & 14) | 48 | ((i3 >> 3) & 7168) | (57344 & (i3 << 3)) | ((i3 << 15) & 3670016), 4000);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) cpyVar, z, function0, (Object) xp3Var, (Object) o7lVar, i2, (byte) 4);
        }
    }

    public static final void k(gzb gzbVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1986605405);
        int i3 = i2 | (wceVar.j(gzbVar) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            vlfVar.J(new apy("Most recent search"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            if (gzbVar == null) {
                vlfVar.I(jg3.d(wceVar, -1687556052, "No search captured yet"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                String str = gzbVar.c;
                vlfVar.J(jg3.d(wceVar, -1687399254, "Location anchors"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
                egc egcVar = egc.j;
                l7l l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                tfg tfgVar = gzbVar.a;
                bgg bggVar = gzbVar.b;
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new rjb((byte) 9);
                    wceVar.R0(objO0);
                }
                egcVar.r(tfgVar, o7lVarE, (Function1) objO0, bggVar, null, wceVar, 3120, 36);
                if (str != null) {
                    syi.m(jg3.d(wceVar, -1686908214, "ExploreLocation"), new apy(str), null, null, wceVar, 0, 12);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-1686790011);
                    wceVar.w(false);
                }
                vlfVar.J(new apy("Result counts"), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
                fzb fzbVar = gzbVar.g;
                l(fzbVar.a, fzbVar.b, fzbVar.c, wceVar, 0);
                zfx.b.getClass();
                x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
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
                syi.m(new apy("Distance away"), new apy(gzbVar.d), null, null, wceVar, 0, 12);
                syi.m(new apy("Has isochrone"), dpy.f(gzbVar.e), null, null, wceVar, 0, 12);
                syi.m(new apy("Expand search"), dpy.f(gzbVar.f), null, null, wceVar, 0, 12);
                syi.m(new apy("Result state"), new apy(gzbVar.h), null, null, wceVar, 0, 12);
                syi.m(new apy("Captured at"), dpy.f(gzbVar.i), null, null, wceVar, 0, 12);
                wceVar.w(true);
                syi.l(new apy(d6e.h(gzbVar.j.size(), "System-list trail IDs (", ")")), null, false, false, szr.K(796462904, wceVar, new zyb(gzbVar)), wceVar, 24576, 14);
                wceVar = wceVar;
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zyb(gzbVar, i2, (byte) 2);
        }
    }

    public static final void l(String str, String str2, String str3, rk5 rk5Var, int i2) {
        String str4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-23723813);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h42 h42Var = al6.b;
            ja3 ja3Var = jy9.l;
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 0);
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
            h("POIs", wceVar, 54);
            h("Parks", wceVar, 54);
            h("Trails", wceVar, 54);
            wceVar.w(true);
            o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
            idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarE3);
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
            n(str, wceVar, ((i3 << 3) & SyslogConstants.LOG_ALERT) | 6);
            n(str2, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 6);
            int i4 = ((i3 >> 3) & SyslogConstants.LOG_ALERT) | 6;
            str4 = str3;
            n(str4, wceVar, i4);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            str4 = str3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new azb(str, str2, str4, i2, (byte) 0);
        }
    }

    public static final void m(cpy cpyVar, wu5 wu5Var, boolean z, xp3 xp3Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        boolean z2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1704881955);
        int i3 = i2 | (wceVar2.h(cpyVar) ? 4 : 2) | (wceVar2.h(wu5Var) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.f(xp3Var.ordinal()) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        byte b2 = 0;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            jy9 jy9Var = jy9.r;
            boolean z3 = (i3 & 896) == 256;
            Object objO1 = wceVar2.o0();
            if (z3 || objO1 == pk5Var) {
                objO1 = new ru5(z, uhlVar, b2);
                wceVar2.R0(objO1);
            }
            wceVar = wceVar2;
            jy9Var.y(cpyVar, null, (Function0) objO1, o7lVar, xp3Var, false, z, null, null, 0, 0, wceVar, (i3 & 14) | 48 | ((i3 >> 6) & 7168) | ((i3 << 3) & 57344) | ((i3 << 12) & 3670016), 4000);
            z2 = z;
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new k9(uhlVar, (byte) 18);
                wceVar.R0(objO2);
            }
            k71.a(zBooleanValue, (Function0) objO2, null, 0L, null, null, szr.K(2127516688, wceVar, new ml(wu5Var, z2, function0, uhlVar)), wceVar, 1572912, 60);
        } else {
            z2 = z;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0((Object) cpyVar, (Object) wu5Var, z2, (Object) xp3Var, function0, o7lVar, i2, (byte) 2);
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
    public static final void n(String str, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(711438537);
        int i4 = i2 & 6;
        kdu kduVar = kdu.a;
        if (i4 == 0) {
            i3 = (wceVar.h(kduVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            vlf.u.I(dpy.f(str), kduVar.a(1.0f, l7l.b, true), null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1020);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z94(str, i2, (byte) 1);
        }
    }

    public static final jrj o(y34 y34Var, jrj jrjVar, drj drjVar) {
        xq10 xq10Var = drjVar.a;
        return jrj.a(jrjVar, null, null, null, Double.valueOf(xq10Var.a), Double.valueOf(xq10Var.b), Double.valueOf(xq10Var.c), Double.valueOf(xq10Var.d), Double.valueOf(xq10Var.e), null, null, y34Var, null, false, false, false, false, false, 522503);
    }

    public static final jrj p(jrj jrjVar) {
        return jrj.a(jrjVar, null, null, null, null, null, null, Double.valueOf(0.0d), null, null, null, b44.a, null, false, false, false, false, false, 522687);
    }

    public static final jrj q(jrj jrjVar, ofy ofyVar) {
        Double d2;
        Double d3 = jrjVar.a;
        if ((d3 == null || Intrinsics.a(0.0d, d3)) && ((d2 = jrjVar.b) == null || Intrinsics.a(0.0d, d2))) {
            tfj.i(ofyVar.a(), "CameraStateReducerClassic", "Centering with unknown location", luv.b(pfj.a), 4);
        }
        return jrj.a(jrjVar, null, null, null, jrjVar.a, jrjVar.b, null, null, null, null, null, x34.a, null, false, false, false, false, false, 522727);
    }

    public static final f44 r(f44 f44Var) {
        return f44Var.a() ? new y34(noj.b) : f44Var;
    }

    public static final void s(ycd ycdVar, Function1 function1, rk5 rk5Var, int i2) {
        ycd ycdVar2;
        ycdVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-389860510);
        int i3 = (wceVar.h(ycdVar) ? 4 : 2) | i2;
        byte b2 = 14;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ycdVar2 = ycdVar;
            uhl uhlVarT = hvo.t(ycdVar2, puq.e, null, null, null, wceVar, i3 & 14, 14);
            boolean zH = wceVar.h((puq) uhlVarT.getValue());
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = (cuq) CollectionsKt.f0(((puq) uhlVarT.getValue()).a);
                wceVar.R0(objO0);
            }
            cuq cuqVar = (cuq) objO0;
            if (cuqVar == null || !((puq) uhlVarT.getValue()).b) {
                wceVar.F0(-741502827);
                wceVar.w(false);
                function1.invoke((puq) uhlVarT.getValue());
            } else {
                wceVar.F0(-742443243);
                puq puqVar = (puq) uhlVarT.getValue();
                boolean zJ = wceVar.j(cuqVar) | wceVar.h(uhlVarT);
                Object objO1 = wceVar.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new xb1(cuqVar, function1, uhlVarT, (Continuation) null);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, puqVar, (Function2) objO1);
                wceVar.w(false);
            }
        } else {
            ycdVar2 = ycdVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(ycdVar2, function1, i2, b2);
        }
    }

    public static rei u(goi goiVar, Context context, long j2, lxm lxmVar) {
        int i2;
        String strD;
        context.getClass();
        lxmVar.getClass();
        boolean z = goiVar instanceof foi;
        if (z) {
            i2 = R.drawable.ic_heart_with_background_gray;
        } else if (goiVar instanceof doi) {
            i2 = R.drawable.ic_list_with_background_gray;
        } else {
            if (!(goiVar instanceof eoi)) {
                k530.a();
                return null;
            }
            i2 = R.drawable.ic_map_with_background_gray;
        }
        int i3 = i2;
        int iC = doy.c(goiVar.d());
        boolean z2 = goiVar instanceof doi;
        int iC2 = doy.c(!z2);
        if (z2) {
            strD = hj30.L(context, ((doi) goiVar).a.b, j2);
        } else if (z) {
            strD = hj30.L(context, ((foi) goiVar).a.b, j2);
        } else {
            if (!(goiVar instanceof eoi)) {
                k530.a();
                return null;
            }
            Long l2 = ((eoi) goiVar).e;
            strD = l2 != null ? obq.d(l2.longValue(), context) : "";
        }
        return new rei(goiVar.g(), goiVar.b(), a.c(strD), doy.c(z2), i3, iC2, goiVar.h(), goiVar.e(), goiVar.i(), goiVar.c(), iC, lxmVar, 768);
    }

    public static ckl v() {
        return kr4.e;
    }

    public static p7 w(Locale locale) {
        p7 p7Var = p7.f;
        if (p7Var != null) {
            return p7Var;
        }
        p7 p7Var2 = new p7((byte) 1);
        p7Var2.d = BreakIterator.getWordInstance(locale);
        p7.f = p7Var2;
        return p7Var2;
    }

    public static final PublicKey x(String str) throws InvalidKeySpecException {
        byte[] bArrDecode = Base64.decode(c.q(c.q(c.q(str, "\n", "", false), "-----BEGIN PUBLIC KEY-----", "", false), "-----END PUBLIC KEY-----", "", false), 0);
        bArrDecode.getClass();
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArrDecode));
        publicKeyGeneratePublic.getClass();
        return publicKeyGeneratePublic;
    }

    public static final String y(String str) {
        str.getClass();
        y8c y8cVar = y8c.a;
        URL url = new URL("https", Intrinsics.j(y8c.q, "www."), "/.well-known/oauth/openid/keys/");
        ReentrantLock reentrantLock = new ReentrantLock();
        Condition conditionNewCondition = reentrantLock.newCondition();
        els elsVar = new els();
        y8c.c().execute(new y83(url, elsVar, str, reentrantLock, conditionNewCondition, (byte) 5));
        reentrantLock.lock();
        try {
            conditionNewCondition.await(5000L, TimeUnit.MILLISECONDS);
            return (String) elsVar.b;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static y9a z() {
        return y9a.b;
    }

    public abstract String t();
}
