package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Looper;
import androidx.compose.runtime.b;
import androidx.fragment.app.y;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageState;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cd2 {
    public static AudioManager a;
    public static final e0t b = new e0t();
    public static final ug5 c = new ug5();
    public static final elv d = new elv();
    public static final gh5 e;
    public static final gh5 f;
    public static final gh5 g;
    public static final gh5 h;
    public static final gh5 i;
    public static final gh5 j;
    public static final gh5 k;
    public static final gh5 l;
    public static final gh5 m;
    public static final gh5 n;
    public static final nb40 o;
    public static final a860 p;
    public static final lb60 q;
    public static Constructor r;

    static {
        new gh5(false, -2014578098, new rh5((byte) 16));
        e = new gh5(false, 812261151, new rh5((byte) 17));
        f = new gh5(false, 91520352, new zh5((byte) 16));
        g = new gh5(false, -945596225, new zh5((byte) 17));
        h = new gh5(false, -92798108, new gi5((byte) 24));
        i = new gh5(false, 1564178483, new gi5((byte) 25));
        j = new gh5(false, -510254650, new hi5((byte) 15));
        k = new gh5(false, -978061531, new hi5((byte) 16));
        l = new gh5(false, -1997474181, new ti5((byte) 6));
        m = new gh5(false, 1448966665, new ti5((byte) 7));
        n = new gh5(false, -1667887143, new ti5((byte) 8));
        o = new nb40(4, "gads:sdk_csi_server", "https://csi.gstatic.com/csi");
        p = new a860((byte) 7);
        q = new lb60(m960.class, s660.class, new t360((byte) 2));
    }

    public static ImageHeaderParser$ImageType A(ArrayList arrayList, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = ((qbg) arrayList.get(i2)).b(byteBuffer);
                AtomicReference atomicReference = hr3.a;
                if (imageHeaderParser$ImageTypeB != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeB;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = hr3.a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static final void B(gwh gwhVar, c1j c1jVar, Function0 function0) {
        c1jVar.getClass();
        if (c1jVar instanceof a1j) {
            gwhVar.d(rr4.f(), new cpg((byte) 24), gi6.Loading, fos.c);
        } else if (c1jVar instanceof z0j) {
            gwhVar.d(rr4.f(), new cpg((byte) 25), gi6.Retry, new gh5(true, -1667235355, new kn(function0, (byte) 14)));
        } else {
            if (c1jVar instanceof b1j) {
                return;
            }
            k530.a();
        }
    }

    public static final void C(m0i m0iVar, c1j c1jVar, Function0 function0) {
        c1jVar.getClass();
        if (c1jVar instanceof a1j) {
            m0iVar.d(rr4.f(), gi6.Loading, fos.b);
        } else if (c1jVar instanceof z0j) {
            m0iVar.d(rr4.f(), gi6.Retry, new gh5(true, 832964085, new kn(function0, HttpConstants.CR)));
        } else {
            if (c1jVar instanceof b1j) {
                return;
            }
            k530.a();
        }
    }

    public static final boolean D(br7 br7Var) {
        br7Var.getClass();
        return br7Var.a.b.size() > 1;
    }

    public static final imk E(imk imkVar) {
        int i2 = imkVar.a;
        int i3 = imkVar.b;
        if (i2 != i3) {
            k530.l("Matrix.inverseMatrix: Only available for square matrices");
            return null;
        }
        int i4 = 0;
        if (imkVar.d == 1) {
            return new imk(1, 1, new double[]{1.0d / imkVar.b(0, 0)});
        }
        int i5 = 0;
        loop0: while (true) {
            if (i5 >= i2) {
                double[] dArr = imkVar.c;
                imk imkVar2 = new imk(i2, i3, Arrays.copyOf(dArr, dArr.length));
                int i6 = 0;
                while (i6 < i2) {
                    int i7 = 0;
                    while (i7 < i3) {
                        imkVar2.d(i6, i7, Double.valueOf(i6 == i7 ? 1.0d / imkVar2.b(i6, i7) : 0.0d));
                        i7++;
                    }
                    i6++;
                }
                return imkVar2;
            }
            int i8 = i4;
            while (i8 < i3) {
                if ((i5 == i8 && imkVar.b(i5, i8) == 0.0d) || (i5 != i8 && imkVar.b(i5, i8) != 0.0d)) {
                    break loop0;
                }
                i8++;
                i4 = 0;
            }
            i5++;
            i4 = 0;
        }
        double dE = k4q.E(imkVar);
        if (dE == 0.0d) {
            int i9 = i2 * i2;
            double[] dArr2 = new double[i9];
            while (i4 < i9) {
                dArr2[i4] = i4 / i2 == i4 % i2 ? 1.0d : 0.0d;
                i4++;
            }
            return new imk(i2, i2, dArr2);
        }
        if (i2 != i3) {
            k530.l("Matrix.adjointMatrix: Only available for square matrices");
            return null;
        }
        int i10 = i2 * i3;
        double[] dArr3 = new double[i10];
        int i11 = i4;
        while (i11 < i10) {
            int i12 = i11 / i3;
            int i13 = i11 % i3;
            double dPow = Math.pow(-1.0d, i12 + i13);
            if (i2 < 2 || i3 < 2 || i12 >= i2 || i13 >= i3) {
                k530.l("Matrix.minorMatrix: Index out of bounds");
                return null;
            }
            int i14 = i2 - 1;
            int i15 = i3 - 1;
            int i16 = i15 * i14;
            double[] dArr4 = new double[i16];
            double[] dArr5 = dArr3;
            int i17 = 0;
            while (i17 < i16) {
                int i18 = i16;
                int i19 = i17 / i15;
                int i20 = i17;
                int i21 = i20 % i15;
                if (i19 >= i12) {
                    i19++;
                }
                if (i21 >= i13) {
                    i21++;
                }
                dArr4[i20] = imkVar.b(i19, i21);
                i17 = i20 + 1;
                i16 = i18;
            }
            dArr5[i11] = k4q.E(new imk(i14, i15, dArr4)) * dPow;
            i11++;
            dArr3 = dArr5;
        }
        double[] dArr6 = dArr3;
        double[] dArr7 = new double[i10];
        for (int i22 = 0; i22 < i10; i22++) {
            int i23 = i22 / i2;
            int i24 = i22 % i2;
            if (i24 < 0 || i23 < 0 || i24 >= i2 || i23 >= i3) {
                k530.l("Matrix.get: Index out of bounds");
                return null;
            }
            dArr7[i22] = dArr6[(i24 * i3) + i23];
        }
        if (i3 * i2 != dArr7.length) {
            k530.l("Matrix.init: Invalid data length");
            return null;
        }
        double dPow2 = Math.pow(dE, -1.0d);
        int i25 = i3 * i2;
        double[] dArr8 = new double[i25];
        for (int i26 = 0; i26 < i25; i26++) {
            int i27 = i26 / i2;
            int i28 = i26 % i2;
            if (i27 < 0 || i28 < 0 || i27 >= i3 || i28 >= i2) {
                k530.l("Matrix.get: Index out of bounds");
                return null;
            }
            dArr8[i26] = dArr7[(i27 * i2) + i28] * dPow2;
        }
        return new imk(i3, i2, dArr8);
    }

    public static Object F(Class cls, Object obj, Method method, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = r;
        if (declaredConstructor == null) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            r = declaredConstructor;
        }
        return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    public static boolean G(ue3 ue3Var, e710 e710Var, Object obj) {
        ue3Var.getClass();
        d710 d710VarR = e710Var.r(ue3Var, obj);
        if (d710VarR instanceof b710) {
            return false;
        }
        if (d710VarR instanceof c710) {
            return true;
        }
        k530.a();
        return false;
    }

    public static final boolean H(y yVar, rk5 rk5Var) {
        yVar.getClass();
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(yVar);
        Object objO0 = wceVar.o0();
        byte b2 = 0;
        pk5 pk5Var = qk5.a;
        if (zH || objO0 == pk5Var) {
            objO0 = b.d(Boolean.valueOf(yVar.K() > 0), vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        boolean zH2 = wceVar.h(uhlVar) | wceVar.j(yVar);
        Object objO1 = wceVar.o0();
        if (zH2 || objO1 == pk5Var) {
            objO1 = new uxd(yVar, uhlVar, b2);
            wceVar.R0(objO1);
        }
        isg.f(yVar, (Function1) objO1, wceVar);
        return ((Boolean) uhlVar.getValue()).booleanValue();
    }

    public static final eg0 I(vv vvVar) {
        int i2 = zq7.a[vvVar.ordinal()];
        if (i2 == 1) {
            return eg0.MakeShorter;
        }
        if (i2 == 2) {
            return eg0.ReduceElevationGain;
        }
        if (i2 == 3) {
            return eg0.TakeTheScenicRoute;
        }
        k530.a();
        return null;
    }

    public static final void a(um umVar, o7l o7lVar, rk5 rk5Var, int i2) {
        umVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1424205986);
        byte b2 = 2;
        int i3 = (wceVar.h(umVar) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = km.b;
                wceVar.R0(objO0);
            }
            y3e y3eVar = (y3e) ((dfh) objO0);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new z9((byte) 7);
                wceVar.R0(objO1);
            }
            Function1 function1 = (Function1) objO1;
            boolean z = (i3 & 14) == 4;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new w1(umVar, (byte) 8);
                wceVar.R0(objO2);
            }
            uwm.d(y3eVar, o7lVarJ0, function1, null, (Function1) objO2, wceVar, 390);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(umVar, o7lVar, i2, b2);
        }
    }

    public static final void b(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-117715216);
        byte b2 = 2;
        int i3 = (wceVar.j(function0) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            jy9.r.A(new bpy(R.string.navigator_map_search_clear_results_button), new bpy(R.string.navigator_map_search_clear_results_button), function0, o7lVar, null, false, null, null, 0, 0, wceVar, (i3 << 6) & 8064, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i2, b2);
        }
    }

    public static final void c(cv1 cv1Var, Function0 function0, rk5 rk5Var, int i2) {
        cv1 cv1Var2;
        cv1Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(643608846);
        int i3 = (wceVar.j(cv1Var) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ojl ojlVar = (ojl) ut3.d0(cv1Var.d, wceVar, 0).getValue();
            boolean z = (i3 & 14) == 4 || wceVar.j(cv1Var);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                cv1Var2 = cv1Var;
                z0 z0Var = new z0(1, cv1Var2, cv1.class, "onEvent", "onEvent(Lcom/qazaqtour/infra/permissions/android/mvi/MviPermissionEvent;)V", 0, (byte) 10);
                wceVar.R0(z0Var);
                objO0 = z0Var;
            } else {
                cv1Var2 = cv1Var;
            }
            d(ojlVar, (Function1) ((dfh) objO0), function0, wceVar, (i3 << 3) & 896);
        } else {
            cv1Var2 = cv1Var;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(cv1Var2, function0, i2, (byte) 20);
        }
    }

    public static final void d(ojl ojlVar, Function1 function1, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1427208274);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(ojlVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (ojlVar instanceof hjl) {
            wceVar.F0(1452590723);
            nn1.b(null, wceVar, 0);
            wceVar.w(false);
        } else if (ojlVar instanceof mjl) {
            wceVar.F0(1452593343);
            nw4.c((mjl) ojlVar, function1, function0, wceVar, i3 & 1022);
            wceVar.w(false);
        } else if (ojlVar instanceof ljl) {
            wceVar.F0(1452599599);
            pjf.d((ljl) ojlVar, function1, function0, wceVar, i3 & 1022);
            wceVar.w(false);
        } else {
            if (!(ojlVar instanceof njl) && !Intrinsics.f(ojlVar, gjl.a)) {
                throw yjx.p(wceVar, 1452589218, false);
            }
            wceVar.F0(1452606262);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) ojlVar, (Object) function1, (Object) function0, i2, (byte) 9);
        }
    }

    public static final void e(float f2, owt owtVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1062072569);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.e(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        byte b2 = 16;
        int i4 = i3 | (wceVar.h(owtVar) ? 32 : 16) | 384;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            boolean z = (i4 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new w1(owtVar, b2);
                wceVar.R0(objO0);
            }
            o7lVar2 = l7l.b;
            o7l o7lVarX = isg.X(yg8.y(o7lVar2, (Function1) objO0), f2, owtVar, false, 28);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = xx.h;
                wceVar.R0(objO1);
            }
            mok mokVar = (mok) objO1;
            int iHashCode = Long.hashCode(wceVar.T);
            o7l o7lVarF = e78.F(wceVar, o7lVarX);
            q2q q2qVarP = wceVar.p();
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sy2(f2, (Object) owtVar, (Object) o7lVar2, i2, (byte) 0);
        }
    }

    public static final void f(boolean z, ufx ufxVar, float f2, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(982696609);
        int i3 = i2 | 400;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                mx8 mx8Var = zfx.a;
                ufxVar = py8.d;
                f2 = 24.0f;
            } else {
                wceVar.w0();
            }
            wceVar.x();
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(hzg.i(z ? phw.d(l7lVar, 1.0f) : phw.w(l7lVar, 3), pwt.b(f2)), ufxVar.a(wceVar, 0).a, bb20.k);
            mok mokVarC = rj3.c(jy9.g, false);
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
            hza.i(6, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        ufx ufxVar2 = ufxVar;
        float f3 = f2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xt4(z, ufxVar2, f3, gh5Var, i2);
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
    public static final void g(c9v c9vVar, rk5 rk5Var, int i2) {
        int i3;
        c9vVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1452787754);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(c9vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i2 & 48;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar.h(l7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarH0 = ut3.H0(ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, c9vVar.g, 0.0f, 0.0f, 13), c9vVar.f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jy9.r.E(dpy.f(c9vVar.a), null, c9vVar.b, phw.e(l7lVar, 1.0f), c9vVar.e, false, false, c9vVar.d, c9vVar.c, 0, 0, wceVar, 3120, 3680);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(c9vVar, i2);
        }
    }

    public static final void h(tg4 tg4Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-560689079);
        int i3 = i2 | (wceVar.h(tg4Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new kb((byte) 22);
                wceVar.R0(objO0);
            }
            o7l o7lVarR = yg8.R(o7lVarE, function0, (Function2) objO0);
            float f2 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarR, f2, f2, f2, 0.0f, 8);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            r(tg4Var, wceVar, i3 & 14);
            e78.d(wceVar, phw.r(l7lVar, y29.D));
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            vlfVar.I(tg4Var.getName(), null, null, null, uiy.Size200, 2, 1, null, null, null, wceVar, 1794048, 0, 910);
            cpy description = tg4Var.getDescription();
            if (description == null) {
                wceVar.F0(755365258);
                wceVar.w(false);
            } else {
                wceVar.F0(755365259);
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.I(description, null, null, o29.d, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
                wceVar.w(false);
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
            f6sVarE.d = new me((Object) tg4Var, (Object) function0, (Object) o7lVar2, i2, (byte) 19);
        }
    }

    public static final void i(bpy bpyVar, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1549751265);
        int i3 = i2 | (wceVar2.h(bpyVar) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | 3072;
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarE, f2, y29.H, f2, 0.0f, 8);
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
            wceVar = wceVar2;
            vlf.u.y(bpyVar, new uvh(1.0f, true), null, null, riy.Size200, null, null, 0, 0, null, wceVar, (i3 & 14) | 24576, 0, 1004);
            if (z) {
                wceVar.F0(-1629653127);
                egc.p.u(new bpy(R.string.show_all), null, null, null, function0, 0, 0, wceVar, (i3 << 6) & 57344, 110);
                wceVar.w(false);
            } else {
                wceVar.F0(-1629493601);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new og4(bpyVar, z, function0, o7lVar2, i2, (byte) 0);
        }
    }

    public static final void j(b2p b2pVar, j1r j1rVar, rci rciVar, String str, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(62657724);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(b2pVar) : wceVar.j(b2pVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(j1rVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(rciVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.h(str) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            long jM548getDpSizeMYxV2XQ = j1rVar.m548getDpSizeMYxV2XQ();
            eyc eycVar = phw.a;
            oo3.h(b2pVar, str, ut3.E0(yg8.m(phw.o(l7l.b, ip9.b(jM548getDpSizeMYxV2XQ), ip9.a(jM548getDpSizeMYxV2XQ)), rciVar, pwt.b(j1rVar.m547getCornerSizeD9Ej5fM()), 0.0f, 4), j1rVar.getPadding()), null, null, 0.0f, null, wceVar, (i3 & 14) | 8 | ((i3 >> 6) & SyslogConstants.LOG_ALERT), SyslogConstants.LOG_CLOCK);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) b2pVar, (Object) j1rVar, (Object) rciVar, (Object) str, i2, (byte) 29);
        }
    }

    public static final void k(m1r m1rVar, cpy cpyVar, rk5 rk5Var, int i2) {
        ufx ufxVar;
        cpyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2097249820);
        int i3 = (wceVar.h(m1rVar) ? 4 : 2) | i2 | (wceVar.h(cpyVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarG0 = ut3.G0(yg8.m(l7l.b, thj.I(m1rVar, wceVar), pwt.b(4.0f), 0.0f, 4), 8.0f, 4.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            viy viyVar = viy.Size50;
            if (m1rVar.equals(rjq.a)) {
                mx8 mx8Var = zfx.a;
                ufxVar = k29.d;
            } else if (!m1rVar.equals(cup.a)) {
                k530.a();
                return;
            } else {
                mx8 mx8Var2 = zfx.a;
                ufxVar = i29.d;
            }
            vlfVar.J(cpyVar, null, null, ufxVar, viyVar, 0, 0, null, null, null, wceVar, ((i3 >> 3) & 14) | 24576, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(m1rVar, cpyVar, i2, (byte) 20);
        }
    }

    public static final void l(int i2, dk2 dk2Var, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        function1.getClass();
        dk2Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1373036660);
        byte b2 = 2;
        int i3 = (wceVar.j(function1) ? 4 : 2) | i2 | (wceVar.h(dk2Var) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vmd();
                wceVar.R0(objO0);
            }
            vmd vmdVar = (vmd) objO0;
            Unit unit = Unit.a;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new j32(vmdVar, null, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            gw2 gw2Var = gw2.NewPassword;
            zfx.b.getClass();
            o7l o7lVarH = p45.H(ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.y, 7), vmdVar);
            boolean z = (i3 & 14) == 4;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new k5a(function1, b2);
                wceVar.R0(objO2);
            }
            lwi.l(dk2Var, gw2Var, (Function1) objO2, o7lVarH, wceVar, ((i3 >> 3) & 14) | 48);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q3a(function1, dk2Var, o7lVar, i2);
        }
    }

    public static final void m(int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2061033009);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        byte b2 = 1;
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            function1 = function0;
            nat.m(l7lVar, null, function1, si3.b, si3.c, wceVar, 27654 | ((i4 << 6) & 896));
            o7lVar = l7lVar;
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ru7(function1, o7lVar, i2, b2);
        }
    }

    public static final void n(Integer num, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2123153499);
        int i3 = (wceVar.h(num) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (!wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7lVar2 = o7lVar;
            wceVar.w0();
        } else if (num == null) {
            wceVar.F0(-1117279656);
            wceVar.w(false);
            o7lVar2 = o7lVar;
        } else {
            wceVar.F0(-1117279655);
            o7lVar2 = o7lVar;
            p45.c(Integer.valueOf(num.intValue()), null, o7lVar2, null, null, wceVar, ((i3 << 3) & 896) | 48, 4088);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(num, o7lVar2, i2, (byte) 8);
        }
    }

    public static final void o(q3c q3cVar, k7w k7wVar, e1i e1iVar, rk5 rk5Var, int i2) {
        Object obj;
        q3cVar.getClass();
        k7wVar.getClass();
        e1iVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(365325401);
        int i3 = (wceVar.h(q3cVar) ? 4 : 2) | i2 | (wceVar.h(k7wVar) ? 32 : 16) | (wceVar.h(e1iVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new sd1(e1iVar, (byte) 8));
                wceVar.R0(objO0);
            }
            dy2 dy2Var = (dy2) ut3.d0(q3cVar.K2, wceVar, 0).getValue();
            boolean zBooleanValue = ((Boolean) ((w5x) objO0).getValue()).booleanValue();
            boolean z = k7wVar.h;
            dy2Var.getClass();
            boolean z2 = dy2Var.a;
            g8b g8bVar = g8b.a;
            if (z2 && !z) {
                obj = e8b.a;
            } else if (dy2Var.b && !z) {
                obj = c8b.a;
            } else if (dy2Var.c && !z) {
                obj = d8b.a;
            } else if (dy2Var.d) {
                obj = f8b.a;
            } else if (!zBooleanValue) {
                obj = i8b.a;
            } else if (q3cVar.Y1) {
                obj = j8b.a;
            } else {
                HomepageState homepageState = dy2Var.e;
                if (homepageState instanceof HomepageState.InputMode) {
                    obj = k8b.a;
                } else {
                    obj = !Intrinsics.f(homepageState, HomepageState.Default.c) ? h8b.a : g8bVar;
                }
            }
            boolean z3 = !obj.equals(g8bVar);
            boolean zJ = wceVar.j(obj) | ((i3 & 14) == 4);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new y2e((Object) q3cVar, obj, (byte) 11);
                wceVar.R0(objO1);
            }
            yg8.b(0, 0, wceVar, (Function0) objO1, z3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(q3cVar, k7wVar, e1iVar, i2, (byte) 5);
        }
    }

    public static final long p(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = xgh.S;
        return j2;
    }

    public static final void q(l1r l1rVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-986175868);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(l1rVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7l o7lVarN = phw.n(o7lVar, l1rVar.m559getContainerSizeD9Ej5fM());
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarI, my8.d.d(wceVar), owtVar);
            mok mokVarC = rj3.c(jy9.g, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN2);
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
            hza.i(6, gh5Var, wceVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(l1rVar, o7lVar, gh5Var, i2, (byte) 6);
        }
    }

    public static final void r(final tg4 tg4Var, rk5 rk5Var, final int i2) {
        int i3;
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1516460232);
        final byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(tg4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final byte b3 = 1;
        final byte b4 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            tfg tfgVarA = tg4Var.a();
            if (tfgVarA.b.isEmpty() && tg4Var.b() == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: pg4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b5 = b4;
                            int i4 = i2;
                            tg4 tg4Var2 = tg4Var;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b5) {
                                case 0:
                                    cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                                    break;
                                case 1:
                                    cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                                    break;
                                default:
                                    cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                o7l o7lVarI = hzg.i(phw.n(l7l.b, y29.J), pwt.b(y29.C));
                boolean zH = wceVar.h(tfgVarA);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = b.b(0);
                    wceVar.R0(objO0);
                }
                hqw hqwVar = (hqw) objO0;
                byte b5 = 5;
                String str = (String) CollectionsKt.W(hqwVar.g(), CollectionsKt.F0(5, tfgVarA));
                if (str == null) {
                    wceVar.F0(1894632436);
                    n(tg4Var.b(), o7lVarI, wceVar, 0);
                    wceVar.w(false);
                    f6sVarE = wceVar.E();
                    if (f6sVarE == null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: pg4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                byte b6 = b3;
                                int i4 = i2;
                                tg4 tg4Var2 = tg4Var;
                                rk5 rk5Var2 = (rk5) obj;
                                ((Integer) obj2).getClass();
                                switch (b6) {
                                    case 0:
                                        cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                                        break;
                                    case 1:
                                        cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                                        break;
                                    default:
                                        cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    }
                } else {
                    wceVar.F0(1894715082);
                    wceVar.w(false);
                    yh6 yh6Var = ofj.g;
                    boolean zH2 = wceVar.h(hqwVar);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new g32(hqwVar, b5);
                        wceVar.R0(objO1);
                    }
                    p45.b(str, null, o7lVarI, null, null, null, (Function1) objO1, yh6Var, wceVar, 48, 6, 64248);
                }
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2() { // from class: pg4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b6 = b2;
                    int i4 = i2;
                    tg4 tg4Var2 = tg4Var;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b6) {
                        case 0:
                            cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                            break;
                        case 1:
                            cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                            break;
                        default:
                            cd2.r(tg4Var2, rk5Var2, p45.i0(i4 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final w6t s(w6t w6tVar, mv3 mv3Var) {
        lv3 lv3Var = lv3.b;
        lv3 lv3Var2 = lv3.c;
        w6tVar.getClass();
        boolean z = mv3Var instanceof lv3;
        boolean z2 = false;
        kh9 kh9Var = kh9.e;
        if (!z) {
            if (!(mv3Var instanceof rdr)) {
                k530.a();
                return null;
            }
            rdr rdrVar = (rdr) mv3Var;
            unm unmVar = rdrVar.a;
            if (!((hm2) unmVar.c).k.r(rdrVar.b)) {
                return s(w6tVar, lv3Var2);
            }
            w6t w6tVar2 = (w6t) ((w6t) w6tVar.d(kh9Var)).o(false);
            mhv mhvVar = (mhv) unmVar.d;
            String str = (String) mhvVar.a.getValue(mhvVar, mhv.b[0]);
            String str2 = StringsKt.T(str) ? null : str;
            if (str2 == null) {
                str2 = "";
            }
            h63 h63VarN = w6tVar2.n(new jgn(str2));
            h63VarN.getClass();
            return (w6t) h63VarN;
        }
        lv3 lv3Var3 = (lv3) mv3Var;
        lv3 lv3Var4 = lv3.a;
        if (!lv3Var3.equals(lv3Var4)) {
            if (!lv3Var3.equals(lv3Var) && !lv3Var3.equals(lv3Var2)) {
                k530.a();
                return null;
            }
            kh9Var = kh9.c;
        }
        w6t w6tVar3 = (w6t) w6tVar.d(kh9Var);
        if (lv3Var3.equals(lv3Var4) || lv3Var3.equals(lv3Var)) {
            z2 = true;
        } else if (!lv3Var3.equals(lv3Var2)) {
            k530.a();
            return null;
        }
        h63 h63VarO = w6tVar3.o(!z2);
        h63VarO.getClass();
        return (w6t) h63VarO;
    }

    public static ww3 t(et8 et8Var) {
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            et8Var.m(new d81(tw3Var, et8Var, (byte) 6));
            tw3Var.a = "Deferred.asListenableFuture";
        } catch (Exception e2) {
            ww3Var.a(e2);
        }
        return ww3Var;
    }

    public static synchronized AudioManager u(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                a = null;
            }
            AudioManager audioManager = a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                wo5 wo5Var = new wo5(0);
                oy2.F().execute(new s41(applicationContext, wo5Var, (byte) 8));
                wo5Var.a();
                AudioManager audioManager2 = a;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService(ContentType.Audio.TYPE);
            a = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final CommunityFeedConfiguration v(c6x c6xVar) {
        c6xVar.getClass();
        Object value = c6xVar.getValue();
        ajc ajcVar = value instanceof ajc ? (ajc) value : null;
        if (ajcVar != null) {
            return ajcVar.a;
        }
        return null;
    }

    public static File w(jt5 jt5Var) {
        return jt5Var.a();
    }

    public static final int x(long j2) {
        return (int) (j2 >> 32);
    }

    public static int y(ArrayList arrayList, InputStream inputStream, lwh lwhVar) throws IOException {
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                inputStream = new ijs(inputStream, lwhVar);
            }
            inputStream.mark(5242880);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                try {
                    int iA = ((qbg) arrayList.get(i2)).a(inputStream, lwhVar);
                    inputStream.reset();
                    if (iA != -1) {
                        return iA;
                    }
                } catch (Throwable th) {
                    inputStream.reset();
                    throw th;
                }
            }
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType z(ArrayList arrayList, InputStream inputStream, lwh lwhVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new ijs(inputStream, lwhVar);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = ((qbg) arrayList.get(i2)).c(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeC;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }
}
