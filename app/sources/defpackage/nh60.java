package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.graphics.drawable.IconCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.android.installreferrer.api.InstallReferrerClient;
import com.google.android.gms.internal.ads.zzaz;
import com.mapbox.geojson.Point;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.interactions.FeaturesetFeature;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nh60 {
    public static final gh5 a = new gh5(false, -1584581891, new qh5(5));
    public static final gh5 b = new gh5(false, 1654253303, new zh5(7));
    public static final gh5 c = new gh5(false, 1727862953, new gi5(19));
    public static final gh5 d = new gh5(false, 1020519423, new qi5((byte) 10));
    public static final int[] e = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    public static final lq50 f = new lq50(3);

    public static final void A(fb20 fb20Var) {
        if (y8c.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
            return;
        }
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(y8c.a()).build();
        try {
            installReferrerClientBuild.startConnection(new pxm(installReferrerClientBuild, fb20Var));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    public static t6 B(xb4 xb4Var) {
        int i;
        int i2;
        int iV = xb4Var.v(16);
        int iV2 = xb4Var.v(16);
        if (iV2 == 65535) {
            iV2 = xb4Var.v(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iV2 + i;
        if (iV == 44097) {
            i3 += 2;
        }
        if (xb4Var.v(2) == 3) {
            do {
                xb4Var.v(2);
            } while (xb4Var.M());
        }
        int iV3 = xb4Var.v(10);
        if (xb4Var.M() && xb4Var.v(3) > 0) {
            xb4Var.K(2);
        }
        int i4 = true != xb4Var.M() ? 44100 : 48000;
        int iV4 = xb4Var.v(4);
        int[] iArr = e;
        if (i4 == 44100 && iV4 == 13) {
            i2 = iArr[13];
        } else if (i4 != 48000 || iV4 >= 14) {
            i2 = 0;
        } else {
            int i5 = iArr[iV4];
            int i6 = iV3 % 5;
            if (i6 == 1) {
                if (iV4 != 3 || iV4 == 8) {
                    i2 = i5 + 1;
                } else {
                    i2 = i5;
                }
            } else if (i6 != 2) {
                if (i6 == 3) {
                    if (iV4 != 3) {
                    }
                    i2 = i5 + 1;
                } else if (i6 == 4 && (iV4 == 3 || iV4 == 8 || iV4 == 11)) {
                    i2 = i5 + 1;
                } else {
                    i2 = i5;
                }
            } else if (iV4 == 8 || iV4 == 11) {
                i2 = i5 + 1;
            } else {
                i2 = i5;
            }
        }
        return new t6(i4, i3, i2);
    }

    public static jh60 C() {
        String strJ;
        ClassLoader classLoader = nh60.class.getClassLoader();
        if (jh60.class.equals(jh60.class)) {
            strJ = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!jh60.class.getPackage().equals(nh60.class.getPackage())) {
                k530.l(jh60.class.getName());
                return null;
            }
            strJ = fbu.j(jh60.class.getPackage().getName(), ".BlazeGenerated", jh60.class.getSimpleName(), "Loader");
        }
        try {
            try {
                try {
                    fbu.u(Class.forName(strJ, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e2) {
                    throw new IllegalStateException(e2);
                } catch (InstantiationException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (NoSuchMethodException e4) {
                throw new IllegalStateException(e4);
            } catch (InvocationTargetException e5) {
                throw new IllegalStateException(e5);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new nh60[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e6) {
                        Logger.getLogger(hh60.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(jh60.class.getSimpleName()), (Throwable) e6);
                    }
                }
                if (arrayList.size() == 1) {
                    return (jh60) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (jh60) jh60.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e7) {
                    bwm.r(e7);
                    return null;
                } catch (NoSuchMethodException e8) {
                    bwm.r(e8);
                    return null;
                } catch (InvocationTargetException e9) {
                    bwm.r(e9);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    public static void D(int i, rd50 rd50Var) {
        rd50Var.g(7);
        byte[] bArr = rd50Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    public static void E(xb4 xb4Var, xd2 xd2Var) throws zzaz {
        int iV = xb4Var.v(5);
        xb4Var.K(2);
        if (xb4Var.M()) {
            xb4Var.K(5);
        }
        if (iV >= 7 && iV <= 10) {
            xb4Var.J();
        }
        if (xb4Var.M()) {
            int iV2 = xb4Var.v(3);
            if (xd2Var.b == -1 && iV >= 0 && iV <= 15 && (iV2 == 0 || iV2 == 1)) {
                xd2Var.b = iV;
            }
            if (xb4Var.M()) {
                G(xb4Var);
            }
        }
    }

    public static void F(xb4 xb4Var, xd2 xd2Var) throws zzaz {
        xb4Var.K(2);
        boolean zM = xb4Var.M();
        int iV = xb4Var.v(8);
        for (int i = 0; i < iV; i++) {
            xb4Var.K(2);
            if (xb4Var.M()) {
                xb4Var.K(5);
            }
            if (zM) {
                xb4Var.K(24);
            } else {
                if (xb4Var.M()) {
                    if (!xb4Var.M()) {
                        xb4Var.K(4);
                    }
                    xd2Var.c = xb4Var.v(6) + 1;
                }
                xb4Var.K(4);
            }
        }
        if (xb4Var.M()) {
            xb4Var.K(3);
            if (xb4Var.M()) {
                G(xb4Var);
            }
        }
    }

    public static void G(xb4 xb4Var) throws zzaz {
        int iV = xb4Var.v(6);
        if (iV < 2 || iV > 42) {
            throw zzaz.b(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iV)));
        }
        xb4Var.K(iV * 8);
    }

    public static final void a(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1456083948);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            mok mokVarC = rj3.c(jy9.g, false);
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
            ofj.p.g(new k8g(new w8g(R.drawable.ic_denali_profile_filled_subtle)), "Avatar Bubble Error", phw.d(l7l.b, 0.5f), null, null, wceVar, 432, 24);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i, (byte) 9);
        }
    }

    public static final void b(wd4 wd4Var, Function1 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i) {
        wd4Var.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1294698623);
        int i2 = i | (wceVar.h(wd4Var) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.m);
            o7l o7lVarE = phw.e(yg8.n(hzg.i(ut3.u0(o7lVar, czg.Min), owtVarB), ry8.d.d(wceVar), owtVarB), 1.0f);
            int i3 = i2 & 14;
            boolean z = (i3 == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new pb(function1, wd4Var, (byte) 23);
                wceVar.R0(objO0);
            }
            o7l o7lVarF0 = ut3.F0(b.c(o7lVarE, false, null, null, (Function0) objO0, 15), y29.E);
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (wd4Var instanceof vd4) {
                wceVar.F0(-1645965876);
                cm60.c((vd4) wd4Var, function2, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 8 | i3);
                wceVar.w(false);
            } else {
                if (!(wd4Var instanceof ud4)) {
                    throw yjx.p(wceVar, -1645973630, false);
                }
                wceVar.F0(-1645960713);
                kf60.b((ud4) wd4Var, wceVar, i3);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) wd4Var, (Object) function1, (Object) function2, (Object) o7lVar, i, (byte) 9);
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
    public static final void c(x8g x8gVar, rk5 rk5Var, int i) {
        int i2;
        x8g x8gVar2;
        ofj ofjVar = ofj.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1345438303);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(x8gVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ka3 ka3Var = jy9.g;
            mx8 mx8Var = zfx.a;
            long jD = m09.d.d(wceVar);
            gp9 gp9Var = new gp9(8.0f);
            o7l o7lVarN = phw.n(yg8.n(l7l.b, jD, new w0(gp9Var, gp9Var, gp9Var, gp9Var)), 48.0f);
            mok mokVarC = rj3.c(ka3Var, false);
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
            if (x8gVar instanceof w8g) {
                wceVar.F0(-1042220284);
                ofjVar.g(new k8g(x8gVar), null, null, null, null, wceVar, 48, 28);
                wceVar.w(false);
                x8gVar2 = x8gVar;
            } else {
                wceVar.F0(-1042031897);
                x8gVar2 = x8gVar;
                ofjVar.o(x8gVar2, null, null, null, null, wceVar, (i2 & 14) | 48, 28);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            x8gVar2 = x8gVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(x8gVar2, i, (byte) 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(int i, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1726561396);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2;
        byte b2 = 0;
        Object[] objArr = 0;
        byte b3 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, szr.K(-82413527, wceVar, new x25(b2, i, (boolean) (objArr == true ? 1 : 0))), wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x25(i, i2, b3);
        }
    }

    public static final void e(std stdVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1065417164);
        int i2 = (wceVar.h(stdVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            chg.y.C(new apy("For You Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(176515977, wceVar, new vr(stdVar, function1, (byte) 27)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(stdVar, function1, i, (byte) 7);
        }
    }

    public static final void f(x8g x8gVar, bpy bpyVar, bpy bpyVar2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-914796638);
        int i2 = i | (wceVar.h(x8gVar) ? 4 : 2) | (wceVar.h(bpyVar) ? 32 : 16) | (wceVar.h(bpyVar2) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            ja3 ja3Var = jy9.m;
            o7l o7lVarH0 = ut3.H0(b.c(phw.e(o7lVar, 1.0f), true, null, null, function0, 14), 0.0f, 12.0f, 1);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 12.0f, 0.0f, 11);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            c(x8gVar, wceVar, i2 & 14);
            wceVar.w(true);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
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
            vlf vlfVar = vlf.u;
            vlfVar.I(bpyVar, null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar, ((i2 >> 3) & 14) | 24576, 0, 1006);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar2, null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, ((i2 >> 6) & 14) | 24576, 0, 998);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(x8gVar, bpyVar, bpyVar2, function0, o7lVar, i, (byte) 8);
        }
    }

    public static final void g(int i, rk5 rk5Var, Function0 function0, Function0 function1, boolean z) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1855246362);
        int i2 = i | (wceVar.i(z) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ss4.i.e(new bpy(R.string.rei_status_disconnect_dialog_title), null, new bpy(R.string.rei_status_disconnect_dialog_description), null, szr.K(-1827645848, wceVar, new gh9(new bpy(R.string.rei_status_disconnect_cta), function0, z)), szr.K(2059297833, wceVar, new gh9(z, new bpy(R.string.cancel), function1)), null, function1, null, null, wceVar, ((i2 << 15) & 29360128) | 221184, 0, 842);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dh8(z, function0, function1, i, (byte) 1);
        }
    }

    public static final void h(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(382441924);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            oy2.q(new yib(new bpy(R.string.explore_error_null_state_title), new bpy(R.string.explore_error_null_state_body), new bpy(R.string.explore_error_null_state_cta), function0), o7lVar, wceVar, i2 & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 7);
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1553067680);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            o7lVar2 = l7l.b;
            o7l o7lVarI0 = ut3.I0(o7lVar2, 24.0f, 48.0f, 24.0f, 32.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            k(R.string.guides_landing_value_props_trails_we_love_heading, R.string.guides_landing_value_props_trails_we_love_content, wceVar, 0);
            jy9 jy9Var = jy9.t;
            jy9Var.D(ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, 32.0f, 7), null, 0.0f, wceVar, 6, 6);
            k(R.string.guides_landing_value_props_insider_tips_heading, R.string.guides_landing_value_props_insider_tips_content, wceVar, 0);
            jy9Var.D(ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, 32.0f, 7), null, 0.0f, wceVar, 6, 6);
            k(R.string.guides_landing_value_props_all_details_heading, R.string.guides_landing_value_props_all_details_content, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar2, i, (byte) 10);
        }
    }

    public static final zl3 j(Shader shader) {
        return new zl3(shader);
    }

    public static final void k(int i, int i2, rk5 rk5Var, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1944503914);
        int i4 = (wceVar.f(i) ? 4 : 2) | i3 | (wceVar.f(i2) ? 32 : 16);
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            l7l l7lVar = l7l.b;
            vlfVar.y(new bpy(i), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 8.0f, 7), null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            wceVar = wceVar;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            bpy bpyVar = new bpy(i2);
            mx8 mx8Var = zfx.a;
            vlfVar.C(bpyVar, tiy.Size200, o7lVarJ0, null, null, o29.d, 0, 0, null, wceVar, 432, 0, 984);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sdf(i, i2, (byte) 0, i3);
        }
    }

    public static void l(ep1 ep1Var) {
        ip1 ip1Var = (ip1) ep1Var;
        ip1Var.q = Long.valueOf(ip1Var.b.d());
    }

    public static final imk m(int i, double d2, id20 id20Var) {
        imk imkVar;
        int i2;
        imk imkVar2;
        int i3;
        int i4;
        int i5 = id20Var.d;
        if (i5 <= 0) {
            wg3.l(d6e.h(i5, "Matrix.continuousWhiteNoiseQ: Illegal dimensions ", " - must be greater than 0"));
            return null;
        }
        if (i != 0) {
            if (i != 1) {
                imkVar = null;
                i2 = 0;
                i4 = 1;
                if (i == 2) {
                    imkVar2 = new imk(3, 3, new double[]{Math.pow(d2, 5.0d) / 20.0d, Math.pow(d2, 4.0d) / 8.0d, Math.pow(d2, 3.0d) / 6.0d, Math.pow(d2, 4.0d) / 8.0d, Math.pow(d2, 3.0d) / 3.0d, Math.pow(d2, 2.0d) / 2.0d, Math.pow(d2, 3.0d) / 6.0d, Math.pow(d2, 2.0d) / 2.0d, d2});
                } else {
                    if (i != 3) {
                        k530.l(d6e.h(i, "Matrix.continuousWhiteNoiseQ: Illegal order ", ". Must be 0-3"));
                        return null;
                    }
                    imkVar2 = new imk(4, 4, new double[]{Math.pow(d2, 7.0d) / 252.0d, Math.pow(d2, 6.0d) / 72.0d, Math.pow(d2, 5.0d) / 30.0d, Math.pow(d2, 4.0d) / 24.0d, Math.pow(d2, 6.0d) / 72.0d, Math.pow(d2, 5.0d) / 20.0d, Math.pow(d2, 4.0d) / 8.0d, Math.pow(d2, 3.0d) / 6.0d, Math.pow(d2, 5.0d) / 30.0d, Math.pow(d2, 4.0d) / 8.0d, Math.pow(d2, 3.0d) / 3.0d, Math.pow(d2, 2.0d) / 2.0d, Math.pow(d2, 4.0d) / 24.0d, Math.pow(d2, 3.0d) / 6.0d, Math.pow(d2, 2.0d) / 2.0d, d2});
                }
            } else {
                i4 = 1;
                imkVar = null;
                i2 = 0;
                imkVar2 = new imk(2, 2, new double[]{Math.pow(d2, 3.0d) / 3.0d, Math.pow(d2, 2.0d) / 2.0d, Math.pow(d2, 2.0d) / 2.0d, d2});
            }
            i3 = i4;
        } else {
            imkVar = null;
            i2 = 0;
            i3 = 1;
            imkVar2 = new imk(1, 1, new double[]{d2});
        }
        int i6 = imkVar2.a;
        int i7 = i6 * i5;
        if (i7 < i3 || i7 < i3) {
            k530.l("Matrix.zeros: n, m must be positive integers");
            return imkVar;
        }
        int i8 = i7 * i7;
        double[] dArr = new double[i8];
        for (int i9 = i2; i9 < i8; i9++) {
            dArr[i9] = 0.0d;
        }
        imk imkVar3 = new imk(i7, i7, dArr);
        for (int i10 = i2; i10 < i5; i10++) {
            int i11 = i10 * i6;
            int i12 = i11 + i6;
            imkVar3.e(i11, i12, i11, i12, imkVar2.r(Double.valueOf(id20Var.l(i10))));
        }
        return imkVar3;
    }

    public static cgc n(FeaturesetFeature featuresetFeature, InteractionContext interactionContext, String str) {
        Object next;
        str.getClass();
        String strOptString = featuresetFeature.getProperties().optString("name");
        strOptString.getClass();
        if (StringsKt.T(strOptString) || strOptString.equals("null")) {
            strOptString = null;
        }
        if (strOptString == null) {
            strOptString = null;
        }
        List listJ = iz4.j("type_".concat(str), LinkHeader.Parameters.Type, Action.CLASS_ATTRIBUTE);
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(featuresetFeature.getProperties().optString((String) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            String str2 = (String) next;
            str2.getClass();
            if (!StringsKt.T(str2) && !str2.equals("null")) {
                break;
            }
        }
        String str3 = (String) next;
        String str4 = str3 != null ? str3 : null;
        Point coordinate = interactionContext.getCoordinateInfo().getCoordinate();
        coordinate.getClass();
        return new cgc(new vie(coordinate.latitude(), coordinate.longitude(), (n3l) null), strOptString, str4);
    }

    public static final boolean p(Context context) {
        context.getClass();
        return Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    public static final id20 q(id20 id20Var) {
        return new id20(id20Var.l(0), id20Var.l(1), 0.0d);
    }

    public static final o7l r(o7l o7lVar, Function1 function1) {
        return o7lVar.d(new d6o(function1));
    }

    public static final xar s(zih zihVar) {
        zihVar.getClass();
        return new xar(zihVar.a.getValue());
    }

    public static final foj t(vj vjVar, Function1 function1, rk5 rk5Var, int i) {
        Object gkVar;
        vj vjVar2;
        al6.N0(vjVar, rk5Var);
        uhl uhlVarN0 = al6.N0(function1, rk5Var);
        Object[] objArr = new Object[0];
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = new u6((byte) 3);
            wceVar.R0(objO0);
        }
        String str = (String) al6.M0(objArr, (Function0) objO0, wceVar, 48);
        jk jkVar = (jk) wceVar.n(t3j.a);
        if (jkVar == null) {
            wceVar.F0(1213380307);
            Object baseContext = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof jk) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            jkVar = (jk) baseContext;
        } else {
            wceVar.F0(1213379439);
        }
        wceVar.w(false);
        if (jkVar == null) {
            k530.f("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        fk activityResultRegistry = jkVar.getActivityResultRegistry();
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = new zj();
            wceVar.R0(objO1);
        }
        zj zjVar = (zj) objO1;
        Object objO2 = wceVar.o0();
        if (objO2 == pk5Var) {
            objO2 = new foj(zjVar);
            wceVar.R0(objO2);
        }
        foj fojVar = (foj) objO2;
        boolean zJ = wceVar.j(zjVar) | wceVar.j(activityResultRegistry) | wceVar.h(str) | wceVar.j(vjVar) | wceVar.h(uhlVarN0);
        Object objO3 = wceVar.o0();
        if (zJ || objO3 == pk5Var) {
            vjVar2 = vjVar;
            gkVar = new gk(zjVar, activityResultRegistry, str, vjVar2, uhlVarN0, (byte) 0);
            wceVar.R0(gkVar);
        } else {
            gkVar = objO3;
            vjVar2 = vjVar;
        }
        isg.d(activityResultRegistry, str, vjVar2, (Function1) gkVar, wceVar);
        return fojVar;
    }

    public static final int u(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    public static Icon v(IconCompat iconCompat, Context context) {
        Icon iconCreateWithBitmap;
        String resPackage;
        InputStream inputStreamOpenInputStream;
        int i = iconCompat.a;
        switch (i) {
            case -1:
                return (Icon) iconCompat.b;
            case 0:
            default:
                k530.l("Unknown type");
                return null;
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.b);
                break;
            case 2:
                if (i == -1) {
                    resPackage = ((Icon) iconCompat.b).getResPackage();
                } else {
                    if (i != 2) {
                        qfu.h(iconCompat, "called getResPackage() on ");
                        return null;
                    }
                    String str = iconCompat.j;
                    resPackage = (str == null || TextUtils.isEmpty(str)) ? ((String) iconCompat.b).split(ServerSentEventKt.COLON, -1)[0] : iconCompat.j;
                }
                iconCreateWithBitmap = Icon.createWithResource(resPackage, iconCompat.e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.b, iconCompat.e, iconCompat.f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.b);
                break;
            case 5:
                iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.b);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = k.b(iconCompat.d());
                } else {
                    if (context == null) {
                        k530.i(iconCompat.d(), "Context is required to resolve the file uri of the icon: ");
                        return null;
                    }
                    Uri uriD = iconCompat.d();
                    String scheme = uriD.getScheme();
                    if ("content".equals(scheme) || Action.FILE_ATTRIBUTE.equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriD);
                        } catch (Exception e2) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriD, e2);
                            inputStreamOpenInputStream = null;
                        }
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) iconCompat.b));
                        } catch (FileNotFoundException e3) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriD, e3);
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        bwm.w(iconCompat.d(), "Cannot load adaptive icon from uri: ");
                        return null;
                    }
                    iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.h;
        if (mode != IconCompat.k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public static final fri w(l8i l8iVar, mgl mglVar) {
        l8iVar.getClass();
        return new fri(l8iVar, mglVar);
    }

    public static String x(String str) {
        return d6e.B("UID(value=", str, ")");
    }

    public static final ef00 y(b40 b40Var) {
        Double distanceTotal;
        long remoteId = b40Var.getRemoteId();
        k8j location = b40Var.getLocation();
        double dDoubleValue = 0.0d;
        double lat = location != null ? location.getLat() : 0.0d;
        k8j location2 = b40Var.getLocation();
        vie vieVar = new vie(lat, location2 != null ? location2.getLng() : 0.0d, (n3l) null);
        ff00 ff00Var = ff00.Completed;
        cck mapSummaryStats = b40Var.getMapSummaryStats();
        if (mapSummaryStats != null && (distanceTotal = mapSummaryStats.getDistanceTotal()) != null) {
            dDoubleValue = distanceTotal.doubleValue();
        }
        return new ef00(remoteId, vieVar, 0.0d, ff00Var, true, dDoubleValue, 44);
    }

    public static final ef00 z(t60 t60Var, ArrayList arrayList, ArrayList arrayList2) {
        ff00 ff00Var;
        t60Var.getClass();
        y60 y60Var = t60Var.f;
        long j = y60Var.b;
        long j2 = y60Var.b;
        double d2 = t60Var.l.a.e;
        vie vieVar = t60Var.g.b;
        if (arrayList2.contains(new v30(j2))) {
            ff00Var = ff00.Saved;
        } else {
            ff00Var = arrayList.contains(new v30(j)) ? ff00.Completed : ff00.Default;
        }
        return new ef00(j2, vieVar, d2, ff00Var, arrayList.contains(new v30(j)), 0.0d, 40);
    }

    public abstract long o();
}
