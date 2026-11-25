package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import com.google.android.gms.tasks.Task;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class oie {
    public static final gh5 a = new gh5(false, -563282967, new xx4((byte) 3));
    public static final gh5 b = new gh5(false, -2124228490, new kh5(7));
    public static final gh5 c = new gh5(false, 1952632704, new kh5(8));
    public static final gh5 d = new gh5(false, -2003187131, new kh5(22));
    public static final gh5 e = new gh5(false, -51699941, new hi5(28));
    public static final lz1 f = new lz1((byte) 1);
    public static final v540 g = new v540((byte) 14);
    public static final /* synthetic */ int h = 0;

    public static final Map A(LinkedHashMap linkedHashMap) {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    public static w470 B(Task task, Task task2) {
        ox50 ox50Var = new ox50((byte) 12);
        hey heyVar = new hey((s740) ox50Var.c);
        v90 v90Var = new v90(heyVar, new AtomicBoolean(false), ox50Var, (byte) 4);
        lz1 lz1Var = f;
        task.continueWithTask(lz1Var, v90Var);
        task2.continueWithTask(lz1Var, v90Var);
        return heyVar.a;
    }

    public static final ByteBuffer C(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteBuffer byteBufferD = D(fileInputStream);
            fileInputStream.close();
            return byteBufferD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static final ByteBuffer D(InputStream inputStream) {
        inputStream.getClass();
        inputStream.getClass();
        try {
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            vbh.o(inputStream, null);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.getClass();
            return byteBufferWrap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(inputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static final int E(kdv kdvVar, int i) {
        int i2;
        int[] iArr = kdvVar.g;
        int i3 = i + 1;
        int length = kdvVar.f.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            i2 = (i4 + length) >>> 1;
            int i5 = iArr[i2];
            if (i5 < i3) {
                i4 = i2 + 1;
            } else {
                if (i5 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                length = i2 - 1;
            }
        }
        i2 = (-i4) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    public static final o7l F(o7l o7lVar, boolean z, lgl lglVar, lut lutVar, boolean z2, put putVar, Function0 function0) {
        o7l o7lVarD;
        if (lutVar != null) {
            o7lVarD = new aev(z, lglVar, lutVar, false, z2, putVar, function0);
        } else if (lutVar == null) {
            o7lVarD = new aev(z, lglVar, null, false, z2, putVar, function0);
        } else {
            l7l l7lVar = l7l.b;
            o7lVarD = lglVar != null ? tig.a(l7lVar, lglVar, lutVar).d(new aev(z, lglVar, null, false, z2, putVar, function0)) : e78.p(l7lVar, new fev(lutVar, z, z2, putVar, function0, (byte) 0));
        }
        return o7lVar.d(o7lVarD);
    }

    public static o7l G(o7l o7lVar, boolean z, boolean z2, put putVar, Function0 function0, int i) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i & 4) != 0) {
            putVar = null;
        }
        return o7lVar.d(new aev(z, null, null, true, z3, putVar, function0));
    }

    public static final String H(String str) {
        str.getClass();
        return c.q(str, "/", "_", false);
    }

    public static z6h I(q410 q410Var, boolean z, fyh fyhVar, int i) {
        boolean z2 = (i & 1) != 0 ? false : z;
        boolean z3 = (i & 2) == 0;
        if ((i & 4) != 0) {
            fyhVar = null;
        }
        q410Var.getClass();
        return new z6h(q410Var, z3, z2, fyhVar != null ? luv.b(fyhVar) : null, 34);
    }

    public static final l6i J(yob yobVar) {
        yobVar.getClass();
        ysb ysbVar = yobVar.d;
        if (ysbVar != null) {
            return new l6i(ysbVar, yobVar.r, yobVar.s);
        }
        return null;
    }

    public static String K(int i) {
        return d6e.h(i, "CropIndex(value=", ")");
    }

    public static jn4 L(evd evdVar) {
        evdVar.getClass();
        return new jn4(evdVar.b(), evdVar.a.g());
    }

    public static final void a(x8g x8gVar, lge lgeVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1441674600);
        int i2 = i | (wceVar.h(x8gVar) ? 4 : 2) | (wceVar.h(lgeVar) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            mx8 mx8Var = zfx.a;
            zvz.l(lgeVar, ut3.F0(phw.n(l7lVar, 32.0f), 2.0f), vz4.c(b19.d.d(wceVar), 0.1f), 3.0f, wceVar, ((i2 >> 3) & 14) | 3120);
            b(x8gVar, phw.n(l7lVar, 12.0f), wceVar, (i2 & 14) | 48, 0);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) x8gVar, (Object) lgeVar, (Object) o7lVar2, i, (byte) 21);
        }
    }

    public static final void b(x8g x8gVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-678355643);
        if ((i & 6) == 0) {
            i3 = i | (wceVar.h(x8gVar) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVar3 = i4 != 0 ? l7l.b : o7lVar;
            int i5 = i3;
            ofj.p.o(x8gVar, null, o7lVar3, m8g.Small, null, wceVar, (i5 & 14) | 3120 | ((i5 << 3) & 896), 16);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i32((byte) 1, i, i2, (Object) x8gVar, (Object) o7lVar2);
        }
    }

    public static final void c(File file, Integer num, boolean z, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        long j;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-946298632);
        int i2 = i | (wceVar2.j(file) ? 4 : 2) | (wceVar2.h(num) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.h(o7lVar) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            if (z) {
                wceVar2.F0(983029531);
                wceVar2.w(false);
                j = 0;
            } else {
                wceVar2.F0(983084587);
                j = (((long) (-((int) ln1.G0(y29.C, wceVar2)))) << 32) | (((long) (-((int) ln1.G0(y29.J, wceVar2)))) & 4294967295L);
                wceVar2.w(false);
            }
            long j2 = j;
            j210 j210VarO0 = uq50.o0(0, 250, null, 5);
            boolean z2 = (i2 & 7168) == 2048;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new qk(function0, (byte) 4);
                wceVar2.R0(objO0);
            }
            w5x w5xVarC = ub1.c(j2, j210VarO0, (Function1) objO0, wceVar2, 48, 4);
            w5x w5xVarA = ub1.a(z ? a8g.MEDIUM.m10getAccessibleSizeD9Ej5fM() : y29.J, uq50.o0(0, 250, null, 5), null, wceVar2, 48, 12);
            wceVar = wceVar2;
            if (z) {
                wceVar.F0(983521036);
                boolean zH = wceVar.h(w5xVarC);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new u03(w5xVarC, (byte) 1);
                    wceVar.R0(objO1);
                }
                h(file, num, phw.n(ln1.o0(o7lVar, (Function1) objO1), ((fp9) w5xVarA.getValue()).b), wceVar, i2 & 126);
                wceVar.w(false);
            } else {
                wceVar.F0(983734378);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) file, (Object) num, z, (b4e) function0, (Object) o7lVar, i, (byte) 2);
        }
    }

    public static final void d(qz1 qz1Var, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        qz1Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1881269714);
        int i2 = i | (wceVar.h(qz1Var) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarN = jq6.n(1.0f, phw.e(o7lVar, 1.0f), false);
            float f2 = y29.E;
            o7l o7lVarC = b.c(hzg.i(o7lVarN, pwt.b(f2)), false, null, null, function0, 15);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN2 = yg8.n(o7lVarC, ry8.d.d(wceVar), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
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
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = qz1Var.c;
            rcg rcgVarA = pcgVar.a();
            l7l l7lVar = l7l.b;
            p45.c(rcgVarA, null, phw.d(l7lVar, 1.0f), null, ofj.g, wceVar, 1573296, 4024);
            f(wceVar, 0);
            pm9 pm9Var = qz1Var.e;
            py8 py8Var = py8.d;
            a8g a8gVar = a8g.SMALL;
            ka3 ka3Var = jy9.e;
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            zfx.b.getClass();
            yg8.f(pm9Var, py8Var, a8gVar, function1, ut3.F0(o7lVarA, f2), false, wceVar, ((i2 << 3) & 7168) | 384, 32);
            wceVar = wceVar;
            e(qz1Var, fk3Var.a(l7lVar, jy9.i), wceVar, i2 & 14);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) qz1Var, function0, (b4e) function1, (Object) o7lVar, i, (byte) 3);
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
    public static final void e(qz1 qz1Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1104374201);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(qz1Var) : wceVar.j(qz1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean zH = wceVar.h(qz1Var.b);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarM = ga20.m(ut3.H0(o7lVar, f2, 0.0f, 2), 2.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(qz1Var.b);
            f29 f29Var = f29.d;
            riy riyVar = ((Boolean) uhlVar.getValue()).booleanValue() ? riy.Size300 : riy.Size400;
            boolean zH2 = wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new vf(uhlVar, (byte) 7);
                wceVar.R0(objO1);
            }
            vlfVar.y(apyVarF, null, null, f29Var, riyVar, (Function1) objO1, null, 2, 3, null, wceVar, 113246208, 0, 582);
            float f3 = y29.A;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13));
            int i3 = qz1Var.d;
            vlfVar.I(dpy.f(uq50.V(R.plurals.area_card_trails_text, i3, new Object[]{Integer.valueOf(i3)}, wceVar)), null, null, f29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(qz1Var, o7lVar, i, (byte) 5);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1280621743);
        if (wceVar.t0(i & 1, i != 0)) {
            Float fValueOf = Float.valueOf(0.5f);
            long j = vz4.b;
            rj3.a(ga20.m(yg8.m(phw.d(l7l.b, 1.0f), ofj.N(new Pair[]{new Pair(fValueOf, new vz4(vz4.c(j, 0.0f))), new Pair(Float.valueOf(1.0f), new vz4(vz4.c(j, 0.8f)))}, 0.0f, 0.0f, 14), null, 0.0f, 6), 1.0f), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kb(i, (byte) 5);
        }
    }

    public static final void g(File file, boolean z, gaw gawVar, o7l o7lVar, Integer num, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        int i2;
        gawVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-686878123);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(file) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.f(gawVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(num) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(455195019, wceVar, new n14(file, z, o7lVar, gawVar, function2, function0, num, function1)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(file, z, gawVar, o7lVar, num, function0, function1, function2, i);
        }
    }

    public static final void h(File file, Integer num, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-152397630);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(file) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(num) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            si3.e(szr.K(1705739590, wceVar, new l14(num, b2)), szr.K(1064653447, wceVar, new m14(file)), o7lVar, 0.0f, wceVar, (i2 & 896) | 54);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe(file, num, o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void i(ln5 ln5Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        ln5Var.getClass();
        lge lgeVar = ln5Var.c;
        x8g x8gVar = ln5Var.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1596911064);
        int i2 = (wceVar.h(ln5Var) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            float f2 = y29.D;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            mx8 mx8Var = zfx.a;
            long jD = ry8.d.d(wceVar);
            owt owtVarB = pwt.b(y29.m);
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(yg8.n(l7lVar, jD, owtVarB), f2);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (x8gVar != null) {
                wceVar.F0(-613627247);
                if (lgeVar == null) {
                    wceVar.F0(-613586513);
                    b(x8gVar, null, wceVar, 0, 2);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-613476680);
                    a(x8gVar, lgeVar, null, wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(false);
            } else {
                wceVar.F0(-613314922);
                wceVar.w(false);
            }
            o7lVar2 = l7lVar;
            vlf.u.z(ln5Var.a, uiy.Size100, new uvh(1.0f, true), null, null, 0, 0, null, null, null, wceVar, 48, 2040);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(ln5Var, o7lVar2, i, (byte) 14);
        }
    }

    public static final void j(oy5 oy5Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2081772018);
        int i2 = i | (wceVar.j(oy5Var) ? 4 : 2) | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(l7lVar, jD, ejsVar);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarE = phw.e(ut3.J0(ut3.H0(o7lVarN, f2, 0.0f, 2), 0.0f, 84.0f, 0.0f, 0.0f, 13), 1.0f);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            e78.d(wceVar, phw.g(l7lVar, y29.J));
            elv elvVar = elv.i;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            elvVar.D(dx8.i, null, null, null, null, wceVar, 48, 28);
            wceVar = wceVar;
            vlf vlfVar = vlf.u;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13);
            float f3 = y29.C;
            vlfVar.y(new bpy(R.string.custom_routes_list_null_title), ut3.H0(o7lVarJ0, f3, 0.0f, 2), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1000);
            vlfVar.C(new bpy(R.string.custom_routes_list_null_message), tiy.Size200, ut3.H0(ut3.J0(l7lVar, 0.0f, f3, 0.0f, 0.0f, 13), f3, 0.0f, 2), null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 0, 968);
            jy9.r.E(new bpy(R.string.custom_routes_list_null_cta), null, oy5Var, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), null, false, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 48, 4080);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(oy5Var, o7lVar2, i, (byte) 2);
        }
    }

    public static final void k(ExploreHeaderViewState exploreHeaderViewState, eeb eebVar, tfg tfgVar, tfg tfgVar2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1223080299);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(exploreHeaderViewState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(eebVar) : wceVar.j(eebVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(tfgVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(tfgVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            r(exploreHeaderViewState, eebVar, tfgVar, tfgVar2, o7lVar, wceVar, i2 & 65534);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmb(exploreHeaderViewState, eebVar, tfgVar, tfgVar2, o7lVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2 */
    public static final void l(eeb eebVar, g1s g1sVar, ycd ycdVar, ycd ycdVar2, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        cpy bpyVar;
        cpy cpyVarE;
        u8g s8gVar;
        int i2;
        uoy uoyVarE;
        eebVar.getClass();
        ycdVar.getClass();
        ycdVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(925683575);
        byte b2 = 2;
        int i3 = i | (wceVar.h(eebVar) ? 4 : 2) | (wceVar.h(g1sVar) ? 32 : 16) | (wceVar.h(ycdVar) ? 256 : 128) | (wceVar.h(ycdVar2) ? 2048 : 1024) | 24576;
        int i4 = 1;
        byte b3 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            uhl uhlVarU = hvo.u(g1sVar, wceVar, (i3 >> 3) & 14);
            uhl uhlVarT = hvo.t(ycdVar, isg.H(new dzc[0]), null, null, null, wceVar, (i3 >> 6) & 14, 14);
            tfg tfgVar = (tfg) hvo.t(ycdVar2, isg.H(new uq1[0]), null, null, null, wceVar, (i3 >> 9) & 14, 14).getValue();
            Resources resources = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
            boolean zH = wceVar.h(tfgVar) | wceVar.h(resources);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                tfgVar.getClass();
                resources.getClass();
                int i5 = 10;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (uq1 uq1Var : tfgVar.b) {
                    vzc vzcVar = uq1Var.b;
                    kw2 kw2Var = uq1Var.a;
                    vzcVar.getClass();
                    if (kw2Var instanceof rj9) {
                        rj9 rj9Var = (rj9) kw2Var;
                        Object objU = CollectionsKt.U(rj9Var.e());
                        objU.getClass();
                        boolean z = rj9Var.g;
                        int i6 = ((sj9) objU).d;
                        if (z) {
                            apy apyVarF = dpy.f(String.valueOf(i6 != 0 ? i6 != i4 ? (i6 - 1) * 20 : i5 : b3));
                            cpy[] cpyVarArr = new cpy[i4];
                            cpyVarArr[b3] = apyVarF;
                            uoyVarE = dpy.e(R.string.distance_kilometers_label, cpyVarArr);
                        } else {
                            if (i6 == 0) {
                                i2 = b3;
                            } else if (i6 != i4) {
                                i2 = i6 != b2 ? (i6 - 2) * 20 : i5;
                            } else {
                                i2 = 5;
                            }
                            apy apyVarF2 = dpy.f(String.valueOf(i2));
                            cpy[] cpyVarArr2 = new cpy[i4];
                            cpyVarArr2[b3] = apyVarF2;
                            uoyVarE = dpy.e(R.string.distance_miles_label, cpyVarArr2);
                        }
                        cpy[] cpyVarArr3 = new cpy[i4];
                        cpyVarArr3[b3] = uoyVarE;
                        cpyVarE = dpy.e(R.string.applied_filter_chip_distance_away, cpyVarArr3);
                    } else {
                        if (kw2Var instanceof w6i) {
                            k0a k0aVar = new k0a(resources, ((w6i) kw2Var).g, b2);
                            gxr gxrVar = (gxr) kw2Var;
                            bpyVar = new apy((!gxrVar.w() || gxrVar.u() <= 0) ? k0aVar.g(gxrVar) : k0aVar.f(gmk.a(gxrVar.s()), i4));
                        } else if (kw2Var instanceof h0a) {
                            k0a k0aVar2 = new k0a(resources, ((h0a) kw2Var).g, b3);
                            gxr gxrVar2 = (gxr) kw2Var;
                            apy apyVar = new apy((!gxrVar2.w() || gxrVar2.u() <= 0) ? k0aVar2.g(gxrVar2) : k0aVar2.d(gmk.a(gxrVar2.s()), i4));
                            cpy[] cpyVarArr4 = new cpy[i4];
                            cpyVarArr4[b3] = apyVar;
                            cpyVarE = dpy.e(R.string.applied_filter_chip_elevation_gain, cpyVarArr4);
                        } else if (kw2Var instanceof zpf) {
                            k0a k0aVar3 = new k0a(resources, ((zpf) kw2Var).g, i4);
                            gxr gxrVar3 = (gxr) kw2Var;
                            apy apyVar2 = new apy((!gxrVar3.w() || gxrVar3.u() <= 0) ? k0aVar3.g(gxrVar3) : k0aVar3.e(gmk.a(gxrVar3.s()), i4));
                            cpy[] cpyVarArr5 = new cpy[i4];
                            cpyVarArr5[b3] = apyVar2;
                            cpyVarE = dpy.e(R.string.applied_filter_chip_highest_point, cpyVarArr5);
                        } else if (vzcVar instanceof fyr) {
                            fyr fyrVar = (fyr) vzcVar;
                            bpyVar = dpy.f(fyrVar.c.toString());
                            if (fyrVar.c != hyr.Five) {
                                cpy[] cpyVarArr6 = new cpy[i4];
                                cpyVarArr6[b3] = bpyVar;
                                cpyVarE = dpy.e(R.string.applied_filter_chip_rating, cpyVarArr6);
                            }
                        } else {
                            bpyVar = new bpy(vzcVar.a());
                        }
                        cpyVarE = bpyVar;
                    }
                    String strB = vzcVar.b();
                    uoy uoyVarE2 = dpy.e(R.string.applied_filter_chip_clear_a11y, cpyVarE);
                    if (vzcVar instanceof fyr) {
                        zfx.a.getClass();
                        mx8 mx8Var = mx8.a;
                        s8gVar = new s8g(ex8.w, new bpy(R.string.rating), a9g.b);
                    } else {
                        s8gVar = t8g.a;
                    }
                    arrayList.add(new sq1(strB, cpyVarE, uoyVarE2, s8gVar));
                    i5 = 10;
                    b2 = 2;
                    i4 = 1;
                    b3 = 0;
                }
                objO0 = isg.c0(arrayList);
                wceVar.R0(objO0);
            }
            ExploreHeaderViewState exploreHeaderViewState = (ExploreHeaderViewState) uhlVarU.getValue();
            tfg tfgVar2 = (tfg) uhlVarT.getValue();
            int i7 = ((i3 << 3) & SyslogConstants.LOG_ALERT) | 24576;
            l7l l7lVar = l7l.b;
            k(exploreHeaderViewState, eebVar, tfgVar2, (tfg) objO0, l7lVar, wceVar, i7);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mb(eebVar, g1sVar, ycdVar, ycdVar2, o7lVar2, i, (byte) 16);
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
    public static final void m(jm10 jm10Var, rk5 rk5Var, int i) {
        jm10 jm10Var2 = jm10Var;
        vlf vlfVar = vlf.u;
        jm10Var2.getClass();
        cpy cpyVar = jm10Var2.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(524630830);
        int i2 = i | (wceVar.h(jm10Var2) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            n(jm10Var2.a, wceVar, 0);
            o7l o7lVarU0 = ut3.u0(phw.e(l7lVar, 1.0f), czg.Min);
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(o7lVarU0, ry8.d.d(wceVar), pwt.c(0.0f, 16.0f, 16.0f, 16.0f)), 12.0f);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF0);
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
            if (cpyVar.c(wceVar, 0).length() > 0) {
                wceVar.F0(-864288561);
                vlfVar.y(cpyVar, null, null, l29.d, riy.Size600, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                jy9.t.H(ut3.H0(phw.c(l7lVar, 1.0f), 16.0f, 0.0f, 2), null, 0.0f, wceVar, 3078, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(-863858994);
                wceVar.w(false);
            }
            jm10Var2 = jm10Var;
            vlfVar.C(jm10Var2.c, tiy.Size200, null, null, null, null, 0, 0, null, wceVar, 48, 0, 1020);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(jm10Var2, i, (byte) 25);
        }
    }

    public static final void n(cpy cpyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(533746791);
        int i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ka3 ka3Var = jy9.g;
            mx8 mx8Var = zfx.a;
            o7l o7lVarG0 = ut3.G0(yg8.n(l7l.b, vy8.d.d(wceVar), pwt.c(8.0f, 8.0f, 0.0f, 0.0f)), 12.0f, 4.0f);
            mok mokVarC = rj3.c(ka3Var, false);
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
            vlf.u.J(cpyVar, null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 1006);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yyc(cpyVar, i, b2);
        }
    }

    public static final k61 o(a41 a41Var) {
        return new k61(a41Var);
    }

    public static final void p(File file, o7l o7lVar, rk5 rk5Var, int i) {
        File file2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(848681049);
        int i2 = (wceVar.j(file) ? 4 : 2) | i | 48;
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            yh6 yh6Var = ofj.g;
            float f2 = y29.l;
            owt owtVarB = pwt.b(f2);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(l7lVar, owtVarB);
            mx8 mx8Var = zfx.a;
            file2 = file;
            p45.c(file2, null, uq50.m(o7lVarI, 1.5f, m29.d.d(wceVar), pwt.b(f2)), null, yh6Var, wceVar, (i2 & 14) | 1572912, 4024);
            o7lVar = l7lVar;
        } else {
            file2 = file;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hk3(file2, o7lVar, i, b2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:47:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x011d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:83:0x024d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0251  */
    /* JADX WARN: Code duplicated, block: B:86:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:92:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void q(inq inqVar, o7l o7lVar, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        Function0 function3;
        boolean z;
        wce wceVar;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        String str;
        int i4;
        float f2;
        viy viyVar;
        o7l o7lVar5;
        boolean z2;
        String str2;
        vuh vuhVar;
        vlf vlfVar;
        boolean z3;
        boolean zH;
        Object objO0;
        int i5;
        vuh vuhVar2;
        int i6;
        int i7;
        int i8;
        vlf vlfVar2 = vlf.u;
        ja3 ja3Var = jy9.l;
        h42 h42Var = al6.b;
        inqVar.getClass();
        mmq mmqVar = inqVar.c;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(161452541);
        if ((i & 6) == 0) {
            i3 = (wceVar2.h(inqVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar2.h(o7lVar2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                function3 = function0;
                if (wceVar2.j(function3)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i3 |= i8;
            } else {
                function3 = function0;
            }
            if ((i & 3072) != 0) {
                if (wceVar2.j(function1)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (wceVar2.j(function2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i3 & 1, z)) {
                l7lVar = l7l.b;
                if (i9 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (mmqVar != null) {
                    str = mmqVar.a;
                } else {
                    str = null;
                }
                if (str == null) {
                    wceVar2.F0(-530376225);
                    wceVar2.w(false);
                    wceVar = wceVar2;
                    o7lVar5 = o7lVar4;
                } else {
                    jwo.q(wceVar2, -530376224, l7lVar, 16.0f, wceVar2);
                    i4 = i3;
                    gjk gjkVar = gjk.g;
                    f2 = y29.G;
                    o7l o7lVarH0 = ut3.H0(o7lVar4, f2, 0.0f, 2);
                    apy apyVar = new apy(str);
                    o7l o7lVar6 = o7lVar4;
                    bpy bpyVar = new bpy(R.string.expandable_text_more_2);
                    boolean z4 = inqVar.d;
                    tiy tiyVar = tiy.Size200;
                    viyVar = viy.Size200;
                    o7lVar5 = o7lVar6;
                    gjkVar.T0(apyVar, bpyVar, z4, function3, tiyVar, viyVar, o7lVarH0, null, null, null, 2, null, wceVar2, ((i4 << 3) & 7168) | 221184, 2944);
                    wceVar = wceVar2;
                    e78.d(wceVar, phw.g(l7lVar, 16.0f));
                    if (inqVar.d) {
                        wceVar.F0(944939497);
                        str2 = mmqVar.b;
                        if (str2 == null) {
                            wceVar.F0(944965846);
                            i5 = 0;
                            wceVar.w(false);
                            vlfVar = vlfVar2;
                        } else {
                            wceVar.F0(944965847);
                            o7l o7lVarH1 = ut3.H0(o7lVar5, f2, 0.0f, 2);
                            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 0);
                            int iHashCode = Long.hashCode(wceVar.T);
                            q2q q2qVarP = wceVar.p();
                            o7l o7lVarF = e78.F(wceVar, o7lVarH1);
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
                            bpy bpyVarF = cy3.f(wceVar, o7lVarF, ik5.d, R.string.poi_page_description_attribution);
                            riy riyVar = riy.Size200;
                            mx8 mx8Var = zfx.a;
                            o29 o29Var = o29.d;
                            vlfVar = vlfVar2;
                            vlfVar.y(bpyVarF, null, null, o29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                            egc egcVar = egc.p;
                            bpy bpyVar2 = new bpy(R.string.poi_page_attribution_wikipedia);
                            siy siyVar = siy.Size200;
                            o7l o7lVarH2 = ut3.H0(o7lVar5, 4.0f, 0.0f, 2);
                            if ((i4 & 57344) == 16384) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            zH = z3 | wceVar.h(str2);
                            objO0 = wceVar.o0();
                            if (zH || objO0 == qk5.a) {
                                objO0 = new o49((byte) 0, str2, function2);
                                wceVar.R0(objO0);
                            }
                            egcVar.k(bpyVar2, siyVar, o7lVarH2, null, o29Var, null, null, null, false, (Function0) objO0, 0, 0, wceVar, 48, 0, 3560);
                            wceVar = wceVar;
                            wceVar.w(true);
                            Unit unit = Unit.a;
                            i5 = 0;
                            wceVar.w(false);
                        }
                        e78.d(wceVar, phw.g(l7lVar, 16.0f));
                        o7l o7lVarC = b.c(l7lVar, false, null, null, function1, 15);
                        idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar, i5);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, o7lVarC);
                        jk5.j0.getClass();
                        vuhVar2 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar2);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA2, ik5.g);
                        h7z.f(wceVar, q2qVarP2, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        bpy bpyVarF2 = cy3.f(wceVar, o7lVarF2, ik5.d, R.string.expandable_text_less_2);
                        o7l o7lVarH3 = ut3.H0(o7lVar5, f2, 0.0f, 2);
                        mx8 mx8Var2 = zfx.a;
                        wce wceVar3 = wceVar;
                        vlfVar.t(bpyVarF2, viyVar, o7lVarH3, false, null, null, null, l29.d, null, null, 0, 1, ujy.c, 0, wceVar3, 48, 3456, 20216);
                        wceVar = wceVar3;
                        wceVar.w(true);
                        z2 = false;
                        wceVar.w(false);
                    } else {
                        z2 = false;
                        wceVar.F0(946502083);
                        wceVar.w(false);
                    }
                    Unit unit2 = Unit.a;
                    wceVar.w(z2);
                }
                o7lVar3 = o7lVar5;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(inqVar, o7lVar3, function0, function1, function2, i, i2, (byte) 6, false);
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        if ((i & 384) == 0) {
            function3 = function0;
            if (wceVar2.j(function3)) {
                i8 = 256;
            } else {
                i8 = 128;
            }
            i3 |= i8;
        } else {
            function3 = function0;
        }
        if ((i & 3072) != 0) {
            if (wceVar2.j(function1)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i & 24576) == 0) {
            if (wceVar2.j(function2)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i3 & 1, z)) {
            l7lVar = l7l.b;
            if (i9 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (mmqVar != null) {
                str = mmqVar.a;
            } else {
                str = null;
            }
            if (str == null) {
                wceVar2.F0(-530376225);
                wceVar2.w(false);
                wceVar = wceVar2;
                o7lVar5 = o7lVar4;
            } else {
                jwo.q(wceVar2, -530376224, l7lVar, 16.0f, wceVar2);
                i4 = i3;
                gjk gjkVar2 = gjk.g;
                f2 = y29.G;
                o7l o7lVarH4 = ut3.H0(o7lVar4, f2, 0.0f, 2);
                apy apyVar2 = new apy(str);
                o7l o7lVar7 = o7lVar4;
                bpy bpyVar3 = new bpy(R.string.expandable_text_more_2);
                boolean z5 = inqVar.d;
                tiy tiyVar2 = tiy.Size200;
                viyVar = viy.Size200;
                o7lVar5 = o7lVar7;
                gjkVar2.T0(apyVar2, bpyVar3, z5, function3, tiyVar2, viyVar, o7lVarH4, null, null, null, 2, null, wceVar2, ((i4 << 3) & 7168) | 221184, 2944);
                wceVar = wceVar2;
                e78.d(wceVar, phw.g(l7lVar, 16.0f));
                if (inqVar.d) {
                    wceVar.F0(944939497);
                    str2 = mmqVar.b;
                    if (str2 == null) {
                        wceVar.F0(944965846);
                        i5 = 0;
                        wceVar.w(false);
                        vlfVar = vlfVar2;
                    } else {
                        wceVar.F0(944965847);
                        o7l o7lVarH5 = ut3.H0(o7lVar5, f2, 0.0f, 2);
                        idu iduVarA3 = hdu.a(h42Var, ja3Var, wceVar, 0);
                        int iHashCode3 = Long.hashCode(wceVar.T);
                        q2q q2qVarP3 = wceVar.p();
                        o7l o7lVarF3 = e78.F(wceVar, o7lVarH5);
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
                        bpy bpyVarF3 = cy3.f(wceVar, o7lVarF3, ik5.d, R.string.poi_page_description_attribution);
                        riy riyVar2 = riy.Size200;
                        mx8 mx8Var3 = zfx.a;
                        o29 o29Var2 = o29.d;
                        vlfVar = vlfVar2;
                        vlfVar.y(bpyVarF3, null, null, o29Var2, riyVar2, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                        egc egcVar2 = egc.p;
                        bpy bpyVar4 = new bpy(R.string.poi_page_attribution_wikipedia);
                        siy siyVar2 = siy.Size200;
                        o7l o7lVarH6 = ut3.H0(o7lVar5, 4.0f, 0.0f, 2);
                        if ((i4 & 57344) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zH = z3 | wceVar.h(str2);
                        objO0 = wceVar.o0();
                        if (zH) {
                            objO0 = new o49((byte) 0, str2, function2);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new o49((byte) 0, str2, function2);
                            wceVar.R0(objO0);
                        }
                        egcVar2.k(bpyVar4, siyVar2, o7lVarH6, null, o29Var2, null, null, null, false, (Function0) objO0, 0, 0, wceVar, 48, 0, 3560);
                        wceVar = wceVar;
                        wceVar.w(true);
                        Unit unit3 = Unit.a;
                        i5 = 0;
                        wceVar.w(false);
                    }
                    e78.d(wceVar, phw.g(l7lVar, 16.0f));
                    o7l o7lVarC2 = b.c(l7lVar, false, null, null, function1, 15);
                    idu iduVarA4 = hdu.a(h42Var, ja3Var, wceVar, i5);
                    int iHashCode4 = Long.hashCode(wceVar.T);
                    q2q q2qVarP4 = wceVar.p();
                    o7l o7lVarF4 = e78.F(wceVar, o7lVarC2);
                    jk5.j0.getClass();
                    vuhVar2 = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar2);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA4, ik5.g);
                    h7z.f(wceVar, q2qVarP4, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    bpy bpyVarF4 = cy3.f(wceVar, o7lVarF4, ik5.d, R.string.expandable_text_less_2);
                    o7l o7lVarH7 = ut3.H0(o7lVar5, f2, 0.0f, 2);
                    mx8 mx8Var4 = zfx.a;
                    wce wceVar4 = wceVar;
                    vlfVar.t(bpyVarF4, viyVar, o7lVarH7, false, null, null, null, l29.d, null, null, 0, 1, ujy.c, 0, wceVar4, 48, 3456, 20216);
                    wceVar = wceVar4;
                    wceVar.w(true);
                    z2 = false;
                    wceVar.w(false);
                } else {
                    z2 = false;
                    wceVar.F0(946502083);
                    wceVar.w(false);
                }
                Unit unit4 = Unit.a;
                wceVar.w(z2);
            }
            o7lVar3 = o7lVar5;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi(inqVar, o7lVar3, function0, function1, function2, i, i2, (byte) 6, false);
        }
    }

    public static final void r(ExploreHeaderViewState exploreHeaderViewState, eeb eebVar, tfg tfgVar, tfg tfgVar2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        tfg tfgVar3;
        tfg tfgVar4;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-692796401);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(exploreHeaderViewState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(eebVar) : wceVar.j(eebVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            tfgVar3 = tfgVar;
            i2 |= wceVar.h(tfgVar3) ? 256 : 128;
        } else {
            tfgVar3 = tfgVar;
        }
        if ((i & 3072) == 0) {
            tfgVar4 = tfgVar2;
            i2 |= wceVar.h(tfgVar4) ? 2048 : 1024;
        } else {
            tfgVar4 = tfgVar2;
        }
        if ((i & 24576) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar.h(o7lVar2) ? 16384 : 8192;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new z2v(new bpy(R.string.search_hint_part_one), isg.H(new bpy(R.string.search_hint_part_two_parks), new bpy(R.string.search_hint_part_two_cities), new bpy(R.string.search_hint_part_two_trails)));
                wceVar.R0(objO0);
            }
            z2v z2vVar = (z2v) objO0;
            o7l o7lVarO = a930.o(o7lVar2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            String str = exploreHeaderViewState.b;
            boolean z = exploreHeaderViewState.c;
            int i3 = exploreHeaderViewState.d;
            Function1 function1F = eebVar.f();
            Function0 function0H = eebVar.h();
            Function0 function0G = eebVar.g();
            Function0 function0B = eebVar.b();
            Function0 function0E = eebVar.e();
            Function1 function1C = eebVar.c();
            zfx.b.getClass();
            int i4 = i2;
            al6.K(z2vVar, str, z, i3, function1F, function0H, function0G, function0B, function0E, function1C, eebVar.i(), exploreHeaderViewState.h && !exploreHeaderViewState.c, ut3.F0(l7l.b, y29.E), false, wceVar, 6);
            int i5 = i4 >> 6;
            wceVar = wceVar;
            ozc.c(tfgVar3, tfgVar4, eebVar.a(), eebVar.d(), exploreHeaderViewState.e, null, wceVar, (i5 & 14) | 196608 | (i5 & SyslogConstants.LOG_ALERT));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmb(exploreHeaderViewState, eebVar, tfgVar, tfgVar2, o7lVar2, i, (byte) 1);
        }
    }

    public static final void s(eeb eebVar, g1s g1sVar, ycd ycdVar, rk5 rk5Var, int i) {
        eebVar.getClass();
        ycdVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1043627103);
        int i2 = i | (wceVar.h(eebVar) ? 4 : 2) | (wceVar.h(g1sVar) ? 32 : 16) | (wceVar.h(ycdVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            uhl uhlVarU = hvo.u(g1sVar, wceVar, (i2 >> 3) & 14);
            uhl uhlVarT = hvo.t(ycdVar, isg.H(new dzc[0]), null, null, null, wceVar, (i2 >> 6) & 14, 14);
            WeakHashMap weakHashMap = p530.x;
            k((ExploreHeaderViewState) uhlVarU.getValue(), eebVar, (tfg) uhlVarT.getValue(), isg.H(new sq1[0]), ut3.J0(l7l.b, 0.0f, uq50.j(wsy.a(wceVar).f, wceVar).d() + 11.0f, 0.0f, 0.0f, 13), wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x87(eebVar, g1sVar, ycdVar, i, (byte) 23);
        }
    }

    public static final void t(StringBuilder sb, Class cls) {
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            sb.append("V");
            return;
        }
        if (cls.equals(Integer.TYPE)) {
            sb.append("I");
            return;
        }
        if (cls.equals(Long.TYPE)) {
            sb.append("J");
            return;
        }
        if (cls.equals(Short.TYPE)) {
            sb.append("S");
            return;
        }
        if (cls.equals(Byte.TYPE)) {
            sb.append("B");
            return;
        }
        if (cls.equals(Boolean.TYPE)) {
            sb.append("Z");
            return;
        }
        if (cls.equals(Character.TYPE)) {
            sb.append("C");
            return;
        }
        if (cls.equals(Float.TYPE)) {
            sb.append("F");
            return;
        }
        if (cls.equals(Double.TYPE)) {
            sb.append("D");
            return;
        }
        sb.append("L");
        String strReplace = cls.getName().replace(CoreConstants.DOT, '/');
        strReplace.getClass();
        sb.append((CharSequence) strReplace);
        sb.append(";");
    }

    public static Shader u(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        float f2;
        float f3;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        int i;
        TypedArray typedArrayObtainStyledAttributes;
        String name = xmlResourceParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        int[] iArr = fwr.e;
        TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        float f4 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayObtainAttributes.getFloat(8, 0.0f) : 0.0f;
        float f5 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayObtainAttributes.getFloat(9, 0.0f) : 0.0f;
        float f6 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayObtainAttributes.getFloat(10, 0.0f) : 0.0f;
        float f7 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayObtainAttributes.getFloat(11, 0.0f) : 0.0f;
        float f8 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayObtainAttributes.getFloat(3, 0.0f) : 0.0f;
        float f9 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayObtainAttributes.getFloat(4, 0.0f) : 0.0f;
        int i2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", LinkHeader.Parameters.Type) != null ? typedArrayObtainAttributes.getInt(2, 0) : 0;
        int color = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayObtainAttributes.getColor(0, 0) : 0;
        boolean z = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayObtainAttributes.getColor(7, 0) : 0;
        int color3 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayObtainAttributes.getColor(1, 0) : 0;
        int i3 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayObtainAttributes.getInt(6, 0) : 0;
        float f10 = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayObtainAttributes.getFloat(5, 0.0f) : 0.0f;
        typedArrayObtainAttributes.recycle();
        int depth = xmlResourceParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f11 = f10;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlResourceParser.next();
            f2 = f6;
            if (next == 1) {
                f3 = f7;
                break;
            }
            int depth2 = xmlResourceParser.getDepth();
            f3 = f7;
            if (depth2 < depth && next == 3) {
                break;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                int[] iArr2 = fwr.f;
                if (theme == null) {
                    typedArrayObtainStyledAttributes = resources.obtainAttributes(attributeSet, iArr2);
                    i = 0;
                } else {
                    i = 0;
                    typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr2, 0, 0);
                }
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i);
                boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayObtainStyledAttributes.getColor(0, 0);
                float f12 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f12));
            }
            f6 = f2;
            f7 = f3;
        }
        anc ancVar = arrayList2.size() > 0 ? new anc(arrayList2, arrayList) : null;
        if (ancVar == null) {
            ancVar = z ? new anc(color, color2, color3) : new anc(color, color3);
        }
        if (i2 != 1) {
            if (i2 == 2) {
                return new SweepGradient(f8, f9, (int[]) ancVar.c, (float[]) ancVar.d);
            }
            int[] iArr3 = (int[]) ancVar.c;
            float[] fArr = (float[]) ancVar.d;
            if (i3 != 1) {
                tileMode2 = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            return new LinearGradient(f4, f5, f2, f3, iArr3, fArr, tileMode2);
        }
        if (f11 <= 0.0f) {
            throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
        }
        int[] iArr4 = (int[]) ancVar.c;
        float[] fArr2 = (float[]) ancVar.d;
        if (i3 != 1) {
            tileMode = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        } else {
            tileMode = Shader.TileMode.REPEAT;
        }
        return new RadialGradient(f8, f9, f11, iArr4, fArr2, tileMode);
    }

    public static final Method v(afh afhVar, String str) {
        str.getClass();
        if (!(afhVar instanceof ym4)) {
            return null;
        }
        String strM0 = StringsKt.m0(CoreConstants.LEFT_PARENTHESIS_CHAR, str, str);
        if (strM0.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + afhVar + '/' + str);
        }
        Method[] declaredMethods = ((ym4) afhVar).s().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (Intrinsics.f(method.getName(), strM0)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    t(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                t(sb, returnType);
                if (sb.toString().equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    public static String w(String str, long j, boolean z, k92 k92Var, boolean z2, int i) {
        boolean z3 = (i & 4) != 0 ? false : z;
        k92 k92Var2 = (i & 8) != 0 ? meg.b : k92Var;
        boolean z4 = (i & 16) != 0 ? false : z2;
        k92Var2.getClass();
        return new oeg(str, d6e.j(j, "v4/trails/", "/static_map"), new ydg(342, 342), new sdg(2), null, z3, k92Var2, false, z4, null, null, null, null, null, null, 65168).p;
    }

    public static jn4 x(String str, boolean z) {
        String strQ;
        str.getClass();
        int iQ = StringsKt.Q(str, '`', 0, 6);
        if (iQ == -1) {
            iQ = str.length();
        }
        int iV = StringsKt.V(str, "/", iQ, 4);
        String str2 = "";
        if (iV == -1) {
            strQ = c.q(str, "`", "", false);
        } else {
            String strReplace = str.substring(0, iV).replace('/', CoreConstants.DOT);
            strReplace.getClass();
            strQ = c.q(str.substring(iV + 1), "`", "", false);
            str2 = strReplace;
        }
        return new jn4(new evd(str2), new evd(strQ), z);
    }

    public static final xtw y(isa isaVar) {
        isaVar.getClass();
        List list = ((vsv) isaVar.e).a;
        boolean z = false;
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            boolean z2 = false;
            Object obj2 = null;
            while (true) {
                if (!it.hasNext()) {
                    if (!z2) {
                        break;
                    }
                    break;
                }
                Object next = it.next();
                if (e9j.I((xtw) next, z4a.c)) {
                    if (!z2) {
                        z2 = true;
                        obj2 = next;
                    }
                }
                obj2 = null;
                break;
            }
            xtw xtwVar = (xtw) obj2;
            if (xtwVar != null) {
                return xtwVar;
            }
        }
        List list2 = ((vsv) isaVar.e).b;
        if (list2 == null) {
            return null;
        }
        Object obj3 = null;
        for (Object obj4 : list2) {
            if (e9j.I((xtw) obj4, z4a.c)) {
                if (z) {
                    return (xtw) obj;
                }
                z = true;
                obj3 = obj4;
            }
        }
        if (z) {
            obj = obj3;
        }
        return (xtw) obj;
    }

    public static final Set z(Set set) {
        Set setUnmodifiableSet = Collections.unmodifiableSet(CollectionsKt.Q0(set));
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }
}
