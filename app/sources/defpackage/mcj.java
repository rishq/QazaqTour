package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class mcj {
    public static final void A(skt sktVar, cot cotVar, cr0 cr0Var, boolean z, Function0 function0, rk5 rk5Var, int i) {
        sktVar.getClass();
        cotVar.getClass();
        cr0Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1496505854);
        int i2 = (wceVar.h(sktVar) ? 4 : 2) | i | (wceVar.j(cotVar) ? 32 : 16) | (wceVar.i(z) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zkt zktVar = new zkt(isg.G(ont.c), z);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new eaw(function0, (byte) 7);
                wceVar.R0(objO0);
            }
            Function0 function1 = (Function0) objO0;
            boolean zJ = wceVar.j(cotVar) | ((i2 & 14) == 4);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new qks(cotVar, sktVar, cr0Var, (byte) 28);
                wceVar.R0(objO1);
            }
            wgj.r(zktVar, function1, (Function1) objO1, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) sktVar, cotVar, (Enum) cr0Var, z, function0, i, (byte) 19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f A[PHI: r0 r5
  0x009f: PHI (r0v44 int) = (r0v9 int), (r0v9 int), (r0v45 int) binds: [B:55:0x00a9, B:49:0x009c, B:50:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x009f: PHI (r5v23 boolean) = (r5v4 boolean), (r5v1 boolean), (r5v1 boolean) binds: [B:55:0x00a9, B:49:0x009c, B:50:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x0159  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0194  */
    /* JADX WARN: Code duplicated, block: B:75:0x0198  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:79:0x0207  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x0325  */
    /* JADX WARN: Code duplicated, block: B:87:0x035f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0363  */
    /* JADX WARN: Code duplicated, block: B:90:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:92:0x03db  */
    /* JADX WARN: Code duplicated, block: B:95:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:96:0x03f8 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void B(final ifv ifvVar, final Function0 function0, final Function0 function1, boolean z, cpy cpyVar, rk5 rk5Var, final int i, final int i2) {
        final Function0 function2;
        final Function0 function3;
        boolean z2;
        int i3;
        cpy cpyVar2;
        int i4;
        boolean z3;
        final boolean z4;
        final cpy cpyVar3;
        f6s f6sVarE;
        Function2 function4;
        final cpy bpyVar;
        final boolean z5;
        int i5;
        boolean z6;
        cpy cpyVar4;
        l7l l7lVar;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        wa1 wa1Var4;
        ja3 ja3Var;
        float f;
        qa0 qa0Var2;
        wa1 wa1Var5;
        wa1 wa1Var6;
        vuh vuhVar2;
        wa1 wa1Var7;
        wa1 wa1Var8;
        l7l l7lVar2;
        vuh vuhVar3;
        wa1 wa1Var9;
        Object objO0;
        l7l l7lVar3;
        cpy cpyVar5;
        int i6;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1978428939);
        int i7 = (wceVar.h(ifvVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            function2 = function0;
            i7 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i7 |= wceVar.j(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 = i7 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i7 | (wceVar.i(z2) ? 2048 : 1024);
        }
        if ((i2 & 16) == 0) {
            cpyVar2 = cpyVar;
            int i9 = wceVar.h(cpyVar2) ? 16384 : 8192;
            i4 = i3 | i9;
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                wceVar.y0();
                if ((i & 1) != 0 || wceVar.R()) {
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 16) != 0) {
                        boolean z7 = z2;
                        bpyVar = new bpy(R.string.button_clear);
                        z5 = z7;
                        i5 = i4 & (-57345);
                    }
                    wceVar.x();
                    if (ifvVar == null) {
                        f6sVarE = wceVar.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        final byte b = 0;
                        function4 = new Function2() { // from class: ua00
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                switch (b) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        mcj.B(ifvVar, function2, function3, z5, bpyVar, (rk5) obj, p45.i0(i | 1), i2);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        mcj.B(ifvVar, function2, function3, z5, bpyVar, (rk5) obj, p45.i0(i | 1), i2);
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    } else {
                        z6 = z5;
                        cpyVar4 = bpyVar;
                        l7lVar = l7l.b;
                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                        g42 g42Var = al6.d;
                        ia3 ia3Var = jy9.o;
                        x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVarE);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        wa1Var = ik5.g;
                        h7z.f(wceVar, x05VarA, wa1Var);
                        wa1Var2 = ik5.f;
                        h7z.f(wceVar, q2qVarP, wa1Var2);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        wa1Var3 = ik5.j;
                        h7z.b(wceVar, numValueOf, wa1Var3);
                        qa0Var = ik5.k;
                        h7z.e(wceVar, qa0Var);
                        wa1Var4 = ik5.d;
                        h7z.f(wceVar, o7lVarF, wa1Var4);
                        o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                        ja3Var = jy9.l;
                        f = y29.D;
                        idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
                        o7l o7lVarD = sh5.c(wceVar, o7lVarF2, wa1Var4, 1.0f, true).d(new tf20(jy9.m));
                        x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
                        int iHashCode3 = Long.hashCode(wceVar.T);
                        q2q q2qVarP3 = wceVar.p();
                        o7l o7lVarF3 = e78.F(wceVar, o7lVarD);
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
                        if (ifvVar.c()) {
                            wceVar.F0(-1451532827);
                            y8x y8xVar = y8x.a;
                            bpy bpyVar2 = new bpy(R.string.trail_details_cell_service_warning);
                            j8x j8xVar = j8x.Strong;
                            m8x m8xVar = m8x.Sm;
                            zfx.a.getClass();
                            mx8 mx8Var = mx8.a;
                            qa0Var2 = qa0Var;
                            wa1Var5 = wa1Var4;
                            wa1Var7 = wa1Var;
                            wa1Var8 = wa1Var2;
                            wa1Var6 = wa1Var3;
                            l7lVar2 = l7lVar;
                            vuhVar2 = vuhVar;
                            y8xVar.a(bpyVar2, p8x.a, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.C, 7), j8xVar, m8xVar, ax8.A, false, wceVar, 27696, 192);
                            wceVar.w(false);
                        } else {
                            qa0Var2 = qa0Var;
                            wa1Var5 = wa1Var4;
                            wa1Var6 = wa1Var3;
                            vuhVar2 = vuhVar;
                            wa1Var7 = wa1Var;
                            wa1Var8 = wa1Var2;
                            l7lVar2 = l7lVar;
                            wceVar.F0(-1451061379);
                            wceVar.w(false);
                        }
                        tf1 tf1Var = new tf1();
                        tf1Var.e(ifvVar.a());
                        sf1 sf1Var = new sf1(new zcx("chevron"), tf1Var.b.length(), 0, 4);
                        ArrayList arrayList = tf1Var.c;
                        arrayList.add(sf1Var);
                        tf1Var.d.add(sf1Var);
                        arrayList.size();
                        tf1Var.e("�");
                        tf1Var.f();
                        vf1 vf1VarI = tf1Var.i();
                        riy riyVar = riy.Size300;
                        long jK0 = al6.k0(wceVar, riyVar.getSize());
                        Map mapB = rjk.b(new Pair("chevron", new pmg(new ndq(roy.l(8589934592L, 1.0f), roy.l(8589934592L, 1.0f)))));
                        vuhVar3 = vuhVar2;
                        wa1Var9 = wa1Var7;
                        o7l o7lVarC = b.c(phw.x(l7lVar2, 3), false, null, null, function0, 15);
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new j900((byte) 5);
                            wceVar.R0(objO0);
                        }
                        o7l o7lVarC2 = yhv.c(o7lVarC, true, (Function1) objO0);
                        mx8 mx8Var2 = zfx.a;
                        long jD = l29.d.d(wceVar);
                        ((uat) riyVar.getFontStyle().getFont()).getClass();
                        l7lVar3 = l7lVar2;
                        bb20.a(vf1VarI, o7lVarC2, new ioy(jD, jK0, ((uat) riyVar.getFontStyle().getFont()).b, new crd(0), hzg.Z(riyVar.getFontStyle().getFont()), 0L, null, 0, 0L, null, null, 0, 16777168), null, 2, false, 2, 0, mapB, wceVar, 1597440, 1704);
                        wceVar = wceVar;
                        wceVar.w(true);
                        if (z6) {
                            wceVar.F0(-1012502821);
                            o7l o7lVarJ0 = ut3.J0(l7lVar3, f, 0.0f, 0.0f, 0.0f, 14);
                            idu iduVarA2 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
                            int iHashCode4 = Long.hashCode(wceVar.T);
                            q2q q2qVarP4 = wceVar.p();
                            o7l o7lVarF4 = e78.F(wceVar, o7lVarJ0);
                            wceVar.J0();
                            if (wceVar.S) {
                                wceVar.o(vuhVar3);
                            } else {
                                wceVar.U0();
                            }
                            h7z.f(wceVar, iduVarA2, wa1Var9);
                            h7z.f(wceVar, q2qVarP4, wa1Var8);
                            u.A(iHashCode4, wceVar, wa1Var6, wceVar, qa0Var2);
                            h7z.f(wceVar, o7lVarF4, wa1Var5);
                            cpyVar5 = cpyVar4;
                            String strC = cpyVar5.c(wceVar, (i5 >> 12) & 14);
                            vlf vlfVar = vlf.j;
                            a8g a8gVar = a8g.SMALL;
                            zfx.a.getClass();
                            mx8 mx8Var3 = mx8.a;
                            vlfVar.r(bx8.D, strC, strC, null, false, a8gVar, null, null, function1, wceVar, ((i5 << 18) & 234881024) | 196608, 216);
                            wceVar = wceVar;
                            wceVar.w(true);
                            i6 = 0;
                            wceVar.w(false);
                        } else {
                            cpyVar5 = cpyVar4;
                            i6 = 0;
                            wceVar.F0(-1011814745);
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                        u(i6, wceVar, ut3.J0(l7lVar3, 0.0f, y29.A, 0.0f, 0.0f, 13), ifvVar.b());
                        wceVar.w(true);
                        cpyVar3 = cpyVar5;
                        z4 = z6;
                    }
                    f6sVarE.d = function4;
                }
                wceVar.w0();
                if ((i2 & 16) != 0) {
                    i4 &= -57345;
                }
                i5 = i4;
                z5 = z2;
                bpyVar = cpyVar2;
                wceVar.x();
                if (ifvVar == null) {
                    f6sVarE = wceVar.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    final byte b2 = 0;
                    function4 = new Function2() { // from class: ua00
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (b2) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    mcj.B(ifvVar, function2, function3, z5, bpyVar, (rk5) obj, p45.i0(i | 1), i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    mcj.B(ifvVar, function2, function3, z5, bpyVar, (rk5) obj, p45.i0(i | 1), i2);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                } else {
                    z6 = z5;
                    cpyVar4 = bpyVar;
                    l7lVar = l7l.b;
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    g42 g42Var2 = al6.d;
                    ia3 ia3Var2 = jy9.o;
                    x05 x05VarA3 = v05.a(g42Var2, ia3Var2, wceVar, 0);
                    int iHashCode5 = Long.hashCode(wceVar.T);
                    q2q q2qVarP5 = wceVar.p();
                    o7l o7lVarF5 = e78.F(wceVar, o7lVarE3);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    wa1Var = ik5.g;
                    h7z.f(wceVar, x05VarA3, wa1Var);
                    wa1Var2 = ik5.f;
                    h7z.f(wceVar, q2qVarP5, wa1Var2);
                    Integer numValueOf2 = Integer.valueOf(iHashCode5);
                    wa1Var3 = ik5.j;
                    h7z.b(wceVar, numValueOf2, wa1Var3);
                    qa0Var = ik5.k;
                    h7z.e(wceVar, qa0Var);
                    wa1Var4 = ik5.d;
                    h7z.f(wceVar, o7lVarF5, wa1Var4);
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    ja3Var = jy9.l;
                    f = y29.D;
                    idu iduVarA3 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
                    int iHashCode6 = Long.hashCode(wceVar.T);
                    q2q q2qVarP6 = wceVar.p();
                    o7l o7lVarF6 = e78.F(wceVar, o7lVarE4);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA3, wa1Var);
                    h7z.f(wceVar, q2qVarP6, wa1Var2);
                    u.A(iHashCode6, wceVar, wa1Var3, wceVar, qa0Var);
                    o7l o7lVarD2 = sh5.c(wceVar, o7lVarF6, wa1Var4, 1.0f, true).d(new tf20(jy9.m));
                    x05 x05VarA4 = v05.a(g42Var2, ia3Var2, wceVar, 48);
                    int iHashCode7 = Long.hashCode(wceVar.T);
                    q2q q2qVarP7 = wceVar.p();
                    o7l o7lVarF7 = e78.F(wceVar, o7lVarD2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA4, wa1Var);
                    h7z.f(wceVar, q2qVarP7, wa1Var2);
                    u.A(iHashCode7, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF7, wa1Var4);
                    if (ifvVar.c()) {
                        wceVar.F0(-1451532827);
                        y8x y8xVar2 = y8x.a;
                        bpy bpyVar3 = new bpy(R.string.trail_details_cell_service_warning);
                        j8x j8xVar2 = j8x.Strong;
                        m8x m8xVar2 = m8x.Sm;
                        zfx.a.getClass();
                        mx8 mx8Var4 = mx8.a;
                        qa0Var2 = qa0Var;
                        wa1Var5 = wa1Var4;
                        wa1Var7 = wa1Var;
                        wa1Var8 = wa1Var2;
                        wa1Var6 = wa1Var3;
                        l7lVar2 = l7lVar;
                        vuhVar2 = vuhVar;
                        y8xVar2.a(bpyVar3, p8x.a, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.C, 7), j8xVar2, m8xVar2, ax8.A, false, wceVar, 27696, 192);
                        wceVar.w(false);
                    } else {
                        qa0Var2 = qa0Var;
                        wa1Var5 = wa1Var4;
                        wa1Var6 = wa1Var3;
                        vuhVar2 = vuhVar;
                        wa1Var7 = wa1Var;
                        wa1Var8 = wa1Var2;
                        l7lVar2 = l7lVar;
                        wceVar.F0(-1451061379);
                        wceVar.w(false);
                    }
                    tf1 tf1Var2 = new tf1();
                    tf1Var2.e(ifvVar.a());
                    sf1 sf1Var2 = new sf1(new zcx("chevron"), tf1Var2.b.length(), 0, 4);
                    ArrayList arrayList2 = tf1Var2.c;
                    arrayList2.add(sf1Var2);
                    tf1Var2.d.add(sf1Var2);
                    arrayList2.size();
                    tf1Var2.e("�");
                    tf1Var2.f();
                    vf1 vf1VarI2 = tf1Var2.i();
                    riy riyVar2 = riy.Size300;
                    long jK1 = al6.k0(wceVar, riyVar2.getSize());
                    Map mapB2 = rjk.b(new Pair("chevron", new pmg(new ndq(roy.l(8589934592L, 1.0f), roy.l(8589934592L, 1.0f)))));
                    vuhVar3 = vuhVar2;
                    wa1Var9 = wa1Var7;
                    o7l o7lVarC3 = b.c(phw.x(l7lVar2, 3), false, null, null, function0, 15);
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new j900((byte) 5);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarC4 = yhv.c(o7lVarC3, true, (Function1) objO0);
                    mx8 mx8Var5 = zfx.a;
                    long jD2 = l29.d.d(wceVar);
                    ((uat) riyVar2.getFontStyle().getFont()).getClass();
                    l7lVar3 = l7lVar2;
                    bb20.a(vf1VarI2, o7lVarC4, new ioy(jD2, jK1, ((uat) riyVar2.getFontStyle().getFont()).b, new crd(0), hzg.Z(riyVar2.getFontStyle().getFont()), 0L, null, 0, 0L, null, null, 0, 16777168), null, 2, false, 2, 0, mapB2, wceVar, 1597440, 1704);
                    wceVar = wceVar;
                    wceVar.w(true);
                    if (z6) {
                        wceVar.F0(-1012502821);
                        o7l o7lVarJ1 = ut3.J0(l7lVar3, f, 0.0f, 0.0f, 0.0f, 14);
                        idu iduVarA4 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
                        int iHashCode8 = Long.hashCode(wceVar.T);
                        q2q q2qVarP8 = wceVar.p();
                        o7l o7lVarF8 = e78.F(wceVar, o7lVarJ1);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar3);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA4, wa1Var9);
                        h7z.f(wceVar, q2qVarP8, wa1Var8);
                        u.A(iHashCode8, wceVar, wa1Var6, wceVar, qa0Var2);
                        h7z.f(wceVar, o7lVarF8, wa1Var5);
                        cpyVar5 = cpyVar4;
                        String strC2 = cpyVar5.c(wceVar, (i5 >> 12) & 14);
                        vlf vlfVar2 = vlf.j;
                        a8g a8gVar2 = a8g.SMALL;
                        zfx.a.getClass();
                        mx8 mx8Var6 = mx8.a;
                        vlfVar2.r(bx8.D, strC2, strC2, null, false, a8gVar2, null, null, function1, wceVar, ((i5 << 18) & 234881024) | 196608, 216);
                        wceVar = wceVar;
                        wceVar.w(true);
                        i6 = 0;
                        wceVar.w(false);
                    } else {
                        cpyVar5 = cpyVar4;
                        i6 = 0;
                        wceVar.F0(-1011814745);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                    u(i6, wceVar, ut3.J0(l7lVar3, 0.0f, y29.A, 0.0f, 0.0f, 13), ifvVar.b());
                    wceVar.w(true);
                    cpyVar3 = cpyVar5;
                    z4 = z6;
                }
                f6sVarE.d = function4;
            }
            wceVar.w0();
            z4 = z2;
            cpyVar3 = cpyVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final byte b3 = 1;
                function4 = new Function2() { // from class: ua00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                mcj.B(ifvVar, function0, function1, z4, cpyVar3, (rk5) obj, p45.i0(i | 1), i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                mcj.B(ifvVar, function0, function1, z4, cpyVar3, (rk5) obj, p45.i0(i | 1), i2);
                                break;
                        }
                        return Unit.a;
                    }
                };
                f6sVarE.d = function4;
            }
        }
        cpyVar2 = cpyVar;
        i4 = i3 | i9;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i2 & 16) != 0) {
                    boolean z8 = z2;
                    bpyVar = new bpy(R.string.button_clear);
                    z5 = z8;
                    i5 = i4 & (-57345);
                } else {
                    i5 = i4;
                    z5 = z2;
                    bpyVar = cpyVar2;
                }
            } else {
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i2 & 16) != 0) {
                    boolean z9 = z2;
                    bpyVar = new bpy(R.string.button_clear);
                    z5 = z9;
                    i5 = i4 & (-57345);
                } else {
                    i5 = i4;
                    z5 = z2;
                    bpyVar = cpyVar2;
                }
            }
            wceVar.x();
            if (ifvVar == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b4 = 0;
                function4 = new Function2() { // from class: ua00
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (b4) {
                            case 0:
                                ((Integer) obj2).getClass();
                                mcj.B(ifvVar, function2, function3, z5, bpyVar, (rk5) obj, p45.i0(i | 1), i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                mcj.B(ifvVar, function2, function3, z5, bpyVar, (rk5) obj, p45.i0(i | 1), i2);
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                z6 = z5;
                cpyVar4 = bpyVar;
                l7lVar = l7l.b;
                o7l o7lVarE5 = phw.e(l7lVar, 1.0f);
                g42 g42Var3 = al6.d;
                ia3 ia3Var3 = jy9.o;
                x05 x05VarA5 = v05.a(g42Var3, ia3Var3, wceVar, 0);
                int iHashCode9 = Long.hashCode(wceVar.T);
                q2q q2qVarP9 = wceVar.p();
                o7l o7lVarF9 = e78.F(wceVar, o7lVarE5);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, x05VarA5, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP9, wa1Var2);
                Integer numValueOf3 = Integer.valueOf(iHashCode9);
                wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf3, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF9, wa1Var4);
                o7l o7lVarE6 = phw.e(l7lVar, 1.0f);
                ja3Var = jy9.l;
                f = y29.D;
                idu iduVarA5 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
                int iHashCode10 = Long.hashCode(wceVar.T);
                q2q q2qVarP10 = wceVar.p();
                o7l o7lVarF10 = e78.F(wceVar, o7lVarE6);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA5, wa1Var);
                h7z.f(wceVar, q2qVarP10, wa1Var2);
                u.A(iHashCode10, wceVar, wa1Var3, wceVar, qa0Var);
                o7l o7lVarD3 = sh5.c(wceVar, o7lVarF10, wa1Var4, 1.0f, true).d(new tf20(jy9.m));
                x05 x05VarA6 = v05.a(g42Var3, ia3Var3, wceVar, 48);
                int iHashCode11 = Long.hashCode(wceVar.T);
                q2q q2qVarP11 = wceVar.p();
                o7l o7lVarF11 = e78.F(wceVar, o7lVarD3);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA6, wa1Var);
                h7z.f(wceVar, q2qVarP11, wa1Var2);
                u.A(iHashCode11, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF11, wa1Var4);
                if (ifvVar.c()) {
                    wceVar.F0(-1451532827);
                    y8x y8xVar3 = y8x.a;
                    bpy bpyVar4 = new bpy(R.string.trail_details_cell_service_warning);
                    j8x j8xVar3 = j8x.Strong;
                    m8x m8xVar3 = m8x.Sm;
                    zfx.a.getClass();
                    mx8 mx8Var7 = mx8.a;
                    qa0Var2 = qa0Var;
                    wa1Var5 = wa1Var4;
                    wa1Var7 = wa1Var;
                    wa1Var8 = wa1Var2;
                    wa1Var6 = wa1Var3;
                    l7lVar2 = l7lVar;
                    vuhVar2 = vuhVar;
                    y8xVar3.a(bpyVar4, p8x.a, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.C, 7), j8xVar3, m8xVar3, ax8.A, false, wceVar, 27696, 192);
                    wceVar.w(false);
                } else {
                    qa0Var2 = qa0Var;
                    wa1Var5 = wa1Var4;
                    wa1Var6 = wa1Var3;
                    vuhVar2 = vuhVar;
                    wa1Var7 = wa1Var;
                    wa1Var8 = wa1Var2;
                    l7lVar2 = l7lVar;
                    wceVar.F0(-1451061379);
                    wceVar.w(false);
                }
                tf1 tf1Var3 = new tf1();
                tf1Var3.e(ifvVar.a());
                sf1 sf1Var3 = new sf1(new zcx("chevron"), tf1Var3.b.length(), 0, 4);
                ArrayList arrayList3 = tf1Var3.c;
                arrayList3.add(sf1Var3);
                tf1Var3.d.add(sf1Var3);
                arrayList3.size();
                tf1Var3.e("�");
                tf1Var3.f();
                vf1 vf1VarI3 = tf1Var3.i();
                riy riyVar3 = riy.Size300;
                long jK2 = al6.k0(wceVar, riyVar3.getSize());
                Map mapB3 = rjk.b(new Pair("chevron", new pmg(new ndq(roy.l(8589934592L, 1.0f), roy.l(8589934592L, 1.0f)))));
                vuhVar3 = vuhVar2;
                wa1Var9 = wa1Var7;
                o7l o7lVarC5 = b.c(phw.x(l7lVar2, 3), false, null, null, function0, 15);
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new j900((byte) 5);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC6 = yhv.c(o7lVarC5, true, (Function1) objO0);
                mx8 mx8Var8 = zfx.a;
                long jD3 = l29.d.d(wceVar);
                ((uat) riyVar3.getFontStyle().getFont()).getClass();
                l7lVar3 = l7lVar2;
                bb20.a(vf1VarI3, o7lVarC6, new ioy(jD3, jK2, ((uat) riyVar3.getFontStyle().getFont()).b, new crd(0), hzg.Z(riyVar3.getFontStyle().getFont()), 0L, null, 0, 0L, null, null, 0, 16777168), null, 2, false, 2, 0, mapB3, wceVar, 1597440, 1704);
                wceVar = wceVar;
                wceVar.w(true);
                if (z6) {
                    wceVar.F0(-1012502821);
                    o7l o7lVarJ2 = ut3.J0(l7lVar3, f, 0.0f, 0.0f, 0.0f, 14);
                    idu iduVarA6 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
                    int iHashCode12 = Long.hashCode(wceVar.T);
                    q2q q2qVarP12 = wceVar.p();
                    o7l o7lVarF12 = e78.F(wceVar, o7lVarJ2);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar3);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, iduVarA6, wa1Var9);
                    h7z.f(wceVar, q2qVarP12, wa1Var8);
                    u.A(iHashCode12, wceVar, wa1Var6, wceVar, qa0Var2);
                    h7z.f(wceVar, o7lVarF12, wa1Var5);
                    cpyVar5 = cpyVar4;
                    String strC3 = cpyVar5.c(wceVar, (i5 >> 12) & 14);
                    vlf vlfVar3 = vlf.j;
                    a8g a8gVar3 = a8g.SMALL;
                    zfx.a.getClass();
                    mx8 mx8Var9 = mx8.a;
                    vlfVar3.r(bx8.D, strC3, strC3, null, false, a8gVar3, null, null, function1, wceVar, ((i5 << 18) & 234881024) | 196608, 216);
                    wceVar = wceVar;
                    wceVar.w(true);
                    i6 = 0;
                    wceVar.w(false);
                } else {
                    cpyVar5 = cpyVar4;
                    i6 = 0;
                    wceVar.F0(-1011814745);
                    wceVar.w(false);
                }
                wceVar.w(true);
                u(i6, wceVar, ut3.J0(l7lVar3, 0.0f, y29.A, 0.0f, 0.0f, 13), ifvVar.b());
                wceVar.w(true);
                cpyVar3 = cpyVar5;
                z4 = z6;
            }
            f6sVarE.d = function4;
        }
        wceVar.w0();
        z4 = z2;
        cpyVar3 = cpyVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b5 = 1;
            function4 = new Function2() { // from class: ua00
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (b5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            mcj.B(ifvVar, function0, function1, z4, cpyVar3, (rk5) obj, p45.i0(i | 1), i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            mcj.B(ifvVar, function0, function1, z4, cpyVar3, (rk5) obj, p45.i0(i | 1), i2);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function4;
        }
    }

    public static final void C(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2061015306);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarO = phw.o(ut3.E0(l7l.b, new cso(16.0f, 4.0f, 16.0f, 4.0f)), 1.0f, 16.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarO, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, (byte) 9);
        }
    }

    public static final void D(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(579631533);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ia3 ia3Var = jy9.p;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 24.0f, 7);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            oo3.h(cn3.o0(R.drawable.illustration_denali_dandelion, wceVar, 0), null, ut3.J0(l7lVar, 0.0f, 65.0f, 0.0f, 0.0f, 13), null, null, 0.0f, null, wceVar, 440, SyslogConstants.LOG_CLOCK);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.want_more_title), ut3.J0(l7lVar, 0.0f, 16.0f, 0.0f, 0.0f, 13), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            vlfVar.I(new bpy(R.string.want_more_subtitle), ut3.J0(l7lVar, 48.0f, 8.0f, 48.0f, 0.0f, 8), new uhy(3), null, null, 0, 0, null, null, null, wceVar, 0, 0, 1016);
            jy9.r.E(new bpy(R.string.want_more_cta), null, function0, phw.e(ut3.I0(l7lVar, 28.0f, 56.0f, 28.0f, 42.0f), 1.0f), null, false, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 48, 4080);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i, (byte) 16);
        }
    }

    public static final xy4 E(pur purVar) {
        purVar.getClass();
        return new xy4(purVar, (byte) 1);
    }

    public static void F(View view, View view2, String str) {
        HashSet hashSet;
        Field declaredField;
        Field declaredField2;
        Object obj;
        view.getClass();
        str.getClass();
        int iHashCode = view.hashCode();
        HashSet hashSet2 = tl20.f;
        HashSet hashSet3 = null;
        if (qp6.a.contains(tl20.class)) {
            hashSet = null;
        } else {
            try {
                hashSet = tl20.f;
            } catch (Throwable th) {
                qp6.a(tl20.class, th);
                hashSet = null;
            }
        }
        if (hashSet.contains(Integer.valueOf(iHashCode))) {
            return;
        }
        nk20 nk20Var = nk20.a;
        tl20 tl20Var = new tl20(view, view2, str);
        if (!qp6.a.contains(nk20.class)) {
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                    }
                } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                    declaredField = null;
                }
                if (declaredField == null || declaredField2 == null) {
                    view.setOnClickListener(tl20Var);
                } else {
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    try {
                        declaredField.setAccessible(true);
                        obj = declaredField.get(view);
                    } catch (IllegalAccessException unused3) {
                        obj = null;
                    }
                    if (obj == null) {
                        view.setOnClickListener(tl20Var);
                    } else {
                        declaredField2.set(obj, tl20Var);
                    }
                }
            } catch (Exception unused4) {
            } catch (Throwable th2) {
                qp6.a(nk20.class, th2);
            }
        }
        if (!qp6.a.contains(tl20.class)) {
            try {
                hashSet3 = tl20.f;
            } catch (Throwable th3) {
                qp6.a(tl20.class, th3);
            }
        }
        hashSet3.add(Integer.valueOf(iHashCode));
    }

    public static void G(String str, boolean z) {
        if (z) {
            return;
        }
        k530.l(str);
    }

    public static void H(Object obj) {
        I(obj, "Argument must not be null");
    }

    public static void I(Object obj, String str) {
        if (obj != null) {
            return;
        }
        k530.j(str);
    }

    public static final String J(k60 k60Var, Context context) {
        Resources resources;
        i70 i70Var;
        i70 i70Var2;
        i70 i70Var3;
        String str;
        String string = null;
        if (k60Var != null && (str = k60Var.e) != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        if (context == null || (resources = context.getResources()) == null) {
            string = context != null ? context.getString(R.string.trail_location_unknown) : null;
            return string == null ? "" : string;
        }
        String str2 = (k60Var == null || (i70Var3 = k60Var.c) == null) ? null : i70Var3.a.b;
        String str3 = (k60Var == null || (i70Var2 = k60Var.c) == null) ? null : i70Var2.a.f;
        if (k60Var != null && (i70Var = k60Var.c) != null) {
            string = i70Var.a.d;
        }
        return bb20.K(resources, str2, str3, string);
    }

    public static dvk K(String str, String str2) {
        str.getClass();
        str2.getClass();
        return new dvk(d6e.e('#', str, str2));
    }

    public static dvk L(u8o u8oVar) {
        if (!(u8oVar instanceof kch)) {
            if (u8oVar instanceof jch) {
                jch jchVar = (jch) u8oVar;
                return K(jchVar.w, jchVar.x);
            }
            k530.a();
            return null;
        }
        kch kchVar = (kch) u8oVar;
        String str = kchVar.w;
        String str2 = kchVar.x;
        str.getClass();
        str2.getClass();
        return new dvk(str.concat(str2));
    }

    public static dvk M(dkl dklVar, fdh fdhVar) {
        dklVar.getClass();
        fdhVar.getClass();
        String string = dklVar.getString(fdhVar.d);
        String string2 = dklVar.getString(fdhVar.e);
        string.getClass();
        string2.getClass();
        return new dvk(string.concat(string2));
    }

    public static dvk N(dvk dvkVar, int i) {
        return new dvk(dvkVar.a + '@' + i);
    }

    public static final String P(q4e q4eVar) {
        fw3 fw3VarJ;
        ckl cklVar;
        q4eVar.getClass();
        fw3 fw3VarS = zkh.A(q4eVar) ? S(q4eVar) : null;
        if (fw3VarS != null && (fw3VarJ = y69.j(fw3VarS)) != null) {
            if (fw3VarJ instanceof ekr) {
                zkh.A(fw3VarJ);
                fw3 fw3VarB = y69.b(y69.j(fw3VarJ), f6.s);
                if (fw3VarB != null && (cklVar = (ckl) ep3.a.get(y69.g(fw3VarB))) != null) {
                    return cklVar.b();
                }
            } else if (fw3VarJ instanceof gcw) {
                int i = cp3.l;
                LinkedHashMap linkedHashMap = tww.i;
                String strG = rzi.G((gcw) fw3VarJ);
                ckl cklVar2 = strG == null ? null : (ckl) linkedHashMap.get(strG);
                if (cklVar2 != null) {
                    return cklVar2.b();
                }
            }
        }
        return null;
    }

    public static final fw3 S(fw3 fw3Var) {
        fw3Var.getClass();
        if (!tww.j.contains(fw3Var.getName()) && !ep3.d.contains(y69.j(fw3Var).getName())) {
            return null;
        }
        if ((fw3Var instanceof ekr) || (fw3Var instanceof akr)) {
            return y69.b(fw3Var, hbw.f);
        }
        if (fw3Var instanceof gcw) {
            return y69.b(fw3Var, hbw.g);
        }
        return null;
    }

    public static final fw3 T(fw3 fw3Var) {
        fw3Var.getClass();
        fw3 fw3VarS = S(fw3Var);
        if (fw3VarS != null) {
            return fw3VarS;
        }
        int i = dp3.l;
        ckl name = fw3Var.getName();
        name.getClass();
        if (tww.e.contains(name)) {
            return y69.b(fw3Var, hbw.h);
        }
        return null;
    }

    public static final int U(qlo qloVar) {
        qloVar.getClass();
        switch (rlo.a[qloVar.ordinal()]) {
            case 1:
            case 2:
                return R.string.map_layer_menu_option_extra_community_heatmap_title;
            case 3:
                return R.string.map_layer_menu_option_extra_waypoints_title;
            case 4:
                return R.string.map_layer_menu_option_extra_your_waypoints_title;
            case 5:
                return R.string.map_layer_menu_option_extra_community_waypoints_title;
            case 6:
                return R.string.map_layer_menu_option_extra_community_waypoints_overnight_spots_title;
            case 7:
                return R.string.map_layer_menu_option_extra_community_waypoints_water_sources_title;
            case 8:
                return R.string.map_layer_menu_option_extra_community_waypoints_landmarks_title;
            case 9:
                return R.string.map_layer_menu_option_extra_photos_along_trail_title;
            case 10:
                return R.string.map_detail_nearby_trails_name;
            case 11:
                return R.string.map_detail_tile_temperature_name;
            case 12:
                return R.string.map_detail_tile_snow_depth_name;
            case 13:
                return R.string.map_detail_tile_precipitation_name;
            case 14:
                return R.string.map_detail_tile_ground_conditions_name;
            case 15:
                return R.string.map_layer_menu_option_extra_surface_type_title;
            case 16:
                return R.string.map_layer_menu_option_extra_points_of_interest_title;
            case 17:
                return R.string.map_layer_menu_option_land_boundaries_title;
            case 18:
                return R.string.map_layer_menu_option_private_lands_title;
            case 19:
                return R.string.map_layer_menu_option_slope_angle_title;
            case 20:
                return R.string.map_layer_menu_option_lidar_hillshade_title;
            case 21:
                return R.string.map_layer_menu_option_extra_last_saved_route_title;
            case 22:
                return R.string.map_layer_menu_option_wildfire_title;
            case 23:
                return R.string.map_layer_menu_option_fall_foliage_title;
            case 24:
                return R.string.map_layer_menu_option_extra_condition_reports_title;
            default:
                k530.a();
                return 0;
        }
    }

    public static final boolean V(x9l x9lVar, fw3 fw3Var) {
        x9lVar.getClass();
        fw3Var.getClass();
        eh8 eh8VarH = fw3Var.h();
        eh8VarH.getClass();
        vcw vcwVarH = ((x9l) eh8VarH).H();
        vcwVarH.getClass();
        x9l x9lVarJ = w69.j(x9lVar);
        while (true) {
            char c = 0;
            if (x9lVarJ == null) {
                return false;
            }
            if (!(x9lVarJ instanceof kxh)) {
                vcw vcwVarH2 = x9lVarJ.H();
                if (vcwVarH2 == null) {
                    Object[] objArr = new Object[3];
                    switch (c) {
                        case 1:
                        case 3:
                        case 18:
                        case 20:
                            objArr[0] = "supertype";
                            break;
                        case 2:
                        case 17:
                        case 19:
                        default:
                            objArr[0] = "subtype";
                            break;
                        case 4:
                            objArr[0] = "typeCheckingProcedureCallbacks";
                            break;
                        case 5:
                        case '\b':
                        case 23:
                            objArr[0] = "parameter";
                            break;
                        case 6:
                        case '\t':
                            objArr[0] = "argument";
                            break;
                        case 7:
                        case '\n':
                            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                            break;
                        case 11:
                            objArr[0] = "type1";
                            break;
                        case '\f':
                            objArr[0] = "type2";
                            break;
                        case '\r':
                            objArr[0] = "typeParameter";
                            break;
                        case 14:
                            objArr[0] = "typeArgument";
                            break;
                        case 15:
                            objArr[0] = "typeParameterVariance";
                            break;
                        case 16:
                            objArr[0] = "typeArgumentVariance";
                            break;
                        case 21:
                            objArr[0] = "subtypeArgumentProjection";
                            break;
                        case 22:
                            objArr[0] = "supertypeArgumentProjection";
                            break;
                    }
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                    switch (c) {
                        case 5:
                        case 6:
                            objArr[2] = "getOutType";
                            break;
                        case 7:
                        case '\n':
                            break;
                        case '\b':
                        case '\t':
                            objArr[2] = "getInType";
                            break;
                        case 11:
                        case '\f':
                            objArr[2] = "equalTypes";
                            break;
                        case '\r':
                        case 14:
                        case 15:
                        case 16:
                            objArr[2] = "getEffectiveProjectionKind";
                            break;
                        case 17:
                        case 18:
                            objArr[2] = "isSubtypeOf";
                            break;
                        case 19:
                        case 20:
                            objArr[2] = "checkSubtypeForTheSameConstructor";
                            break;
                        case 21:
                        case 22:
                        case 23:
                            objArr[2] = "capture";
                            break;
                        default:
                            objArr[2] = "findCorrespondingSupertype";
                            break;
                    }
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                od10 od10VarH = null;
                arrayDeque.add(new oox(vcwVarH2, null));
                y210 y210VarC0 = vcwVarH.c0();
                while (!arrayDeque.isEmpty()) {
                    oox ooxVar = (oox) arrayDeque.poll();
                    vmh vmhVarF = ooxVar.a;
                    y210 y210VarC1 = vmhVarF.c0();
                    if (y210VarC1 == null) {
                        s2j.a(3);
                        throw null;
                    }
                    if (y210VarC0 == null) {
                        s2j.a(4);
                        throw null;
                    }
                    if (y210VarC1.equals(y210VarC0)) {
                        boolean zD0 = vmhVarF.d0();
                        for (oox ooxVar2 = ooxVar.b; ooxVar2 != null; ooxVar2 = ooxVar2.b) {
                            vmh vmhVar = ooxVar2.a;
                            List listR = vmhVar.R();
                            boolean z = listR instanceof Collection;
                            s7x s7xVar = a310.b;
                            if (!z || !listR.isEmpty()) {
                                Iterator it = listR.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        vmhVarF = new m410(s7xVar.b(vmhVar.c0(), vmhVar.R())).f(vmhVarF, sc20.INVARIANT);
                                        break;
                                    }
                                    sc20 sc20VarA = ((c410) it.next()).a();
                                    sc20 sc20Var = sc20.INVARIANT;
                                    if (sc20VarA != sc20Var) {
                                        vmhVarF = (vmh) mwr.z(new m410(ln1.L0(s7xVar.b(vmhVar.c0(), vmhVar.R()))).f(vmhVarF, sc20Var)).b;
                                        break;
                                    }
                                }
                            } else {
                                vmhVarF = new m410(s7xVar.b(vmhVar.c0(), vmhVar.R())).f(vmhVarF, sc20.INVARIANT);
                                break;
                            }
                            zD0 = zD0 || vmhVar.d0();
                        }
                        y210 y210VarC2 = vmhVarF.c0();
                        if (y210VarC2 == null) {
                            s2j.a(3);
                            throw null;
                        }
                        if (y210VarC2.equals(y210VarC0)) {
                            od10VarH = t410.h(vmhVarF, zD0);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + isi.Q(y210VarC2) + ", \n\nsupertype: " + isi.Q(y210VarC0) + " \n" + y210VarC2.equals(y210VarC0));
                    }
                    for (vmh vmhVar2 : y210VarC1.c()) {
                        vmhVar2.getClass();
                        arrayDeque.add(new oox(vmhVar2, ooxVar));
                    }
                }
                if (od10VarH != null) {
                    return !zkh.A(x9lVarJ);
                }
            }
            x9lVarJ = w69.j(x9lVarJ);
        }
    }

    public static boolean W(int i, Context context) {
        if (i0(context, i, "com.google.android.gms")) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                a2f a2fVarA = a2f.a(context);
                if (packageInfo != null) {
                    if (!a2f.c(packageInfo, false)) {
                        if (a2f.c(packageInfo, true)) {
                            if (!p1f.a(a2fVarA.a)) {
                                Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                                return false;
                            }
                        }
                    }
                    return true;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
        }
        return false;
    }

    public static final int X(yw00 yw00Var) {
        yw00Var.getClass();
        int i = ju00.a[yw00Var.ordinal()];
        if (i == 1) {
            return R.string.trail_difficulty_easy;
        }
        if (i == 2) {
            return R.string.trail_difficulty_medium;
        }
        if (i == 3) {
            return R.string.trail_difficulty_hard;
        }
        k530.a();
        return 0;
    }

    public static final int Y(zw00 zw00Var) {
        zw00Var.getClass();
        int i = ju00.b[zw00Var.ordinal()];
        if (i == 1) {
            return R.string.trip_assistant_feature_dog_friendly;
        }
        if (i == 2) {
            return R.string.trip_assistant_feature_kid_friendly;
        }
        if (i == 3) {
            return R.string.trip_assistant_feature_popular_trails;
        }
        if (i == 4) {
            return R.string.trip_assistant_feature_hidden_gems;
        }
        if (i == 5) {
            return R.string.trip_assistant_feature_epic_views;
        }
        k530.a();
        return 0;
    }

    public static String Z(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    StringBuilder sbU = u.u("<", str2, " threw ");
                    sbU.append(e.getClass().getName());
                    sbU.append(">");
                    string = sbU.toString();
                }
            }
            objArr[i2] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) strValueOf, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) strValueOf, i3, strValueOf.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x0046  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080 A[PHI: r0 r2
  0x0080: PHI (r0v14 int) = (r0v10 int), (r0v8 int), (r0v16 int) binds: [B:43:0x008d, B:37:0x007c, B:38:0x007e] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r2v11 e1i) = (r2v8 e1i), (r2v6 e1i), (r2v6 e1i) binds: [B:43:0x008d, B:37:0x007c, B:38:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x00db  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void a(tfg tfgVar, Function1 function1, e1i e1iVar, cso csoVar, Function1 function2, rk5 rk5Var, int i, int i2) {
        e1i e1iVarA;
        int i3;
        int i4;
        Function1 function3;
        int i5;
        int i6;
        boolean z;
        e1i e1iVar2;
        f6s f6sVarE;
        int i7;
        pk5 pk5Var;
        Object objO0;
        int i8;
        Function1 function4;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objO1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(25205985);
        int i9 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if ((i2 & 4) == 0) {
            e1iVarA = e1iVar;
            int i10 = wceVar.h(e1iVarA) ? 256 : 128;
            i3 = i9 | i10;
            i4 = i2 & 16;
            if (i4 != 0) {
                i6 = i3 | 24576;
                function3 = function2;
            } else {
                function3 = function2;
                if (wceVar.j(function3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i6 = i3 | i5;
            }
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i6 & 1, z)) {
                wceVar.y0();
                i7 = i & 1;
                pk5Var = qk5.a;
                if (i7 != 0 || wceVar.R()) {
                    if ((i2 & 4) != 0) {
                        e1iVarA = h1i.a(0, 0, wceVar, 3);
                        i6 &= -897;
                    }
                    if (i4 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new pu10((byte) 9);
                            wceVar.R0(objO0);
                        }
                        Function1 function5 = (Function1) objO0;
                        i8 = i6;
                        function4 = function5;
                    }
                    wceVar.x();
                    ia3 ia3Var = jy9.p;
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 24.0f, 0.0f, 24.0f, 64.0f, 2);
                    if ((57344 & i8) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i8 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2 | ((i8 & SyslogConstants.LOG_ALERT) == 32);
                    objO1 = wceVar.o0();
                    if (z4 || objO1 == pk5Var) {
                        objO1 = new z4s(function4, tfgVar, function1);
                        wceVar.R0(objO1);
                    }
                    e1i e1iVar3 = e1iVarA;
                    p45.d(o7lVarJ0, e1iVar3, csoVar, null, ia3Var, null, false, null, (Function1) objO1, wceVar, ((i8 >> 3) & SyslogConstants.LOG_ALERT) | 196998, 472);
                    function3 = function4;
                    e1iVar2 = e1iVar3;
                } else {
                    wceVar.w0();
                    if ((i2 & 4) != 0) {
                        i6 &= -897;
                    }
                }
                i8 = i6;
                function4 = function3;
                wceVar.x();
                ia3 ia3Var2 = jy9.p;
                o7l o7lVarJ1 = ut3.J0(l7l.b, 24.0f, 0.0f, 24.0f, 64.0f, 2);
                if ((57344 & i8) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i8 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2 | ((i8 & SyslogConstants.LOG_ALERT) == 32);
                objO1 = wceVar.o0();
                if (z4) {
                    objO1 = new z4s(function4, tfgVar, function1);
                    wceVar.R0(objO1);
                } else {
                    objO1 = new z4s(function4, tfgVar, function1);
                    wceVar.R0(objO1);
                }
                e1i e1iVar4 = e1iVarA;
                p45.d(o7lVarJ1, e1iVar4, csoVar, null, ia3Var2, null, false, null, (Function1) objO1, wceVar, ((i8 >> 3) & SyslogConstants.LOG_ALERT) | 196998, 472);
                function3 = function4;
                e1iVar2 = e1iVar4;
            } else {
                wceVar.w0();
                e1iVar2 = e1iVarA;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new uy4((byte) 2, i, i2, tfgVar, function1, e1iVar2, csoVar, function3);
            }
        }
        e1iVarA = e1iVar;
        i3 = i9 | i10;
        i4 = i2 & 16;
        if (i4 != 0) {
            i6 = i3 | 24576;
            function3 = function2;
        } else {
            function3 = function2;
            if (wceVar.j(function3)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 = i3 | i5;
        }
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i6 & 1, z)) {
            wceVar.y0();
            i7 = i & 1;
            pk5Var = qk5.a;
            if (i7 != 0) {
                if ((i2 & 4) != 0) {
                    e1iVarA = h1i.a(0, 0, wceVar, 3);
                    i6 &= -897;
                }
                if (i4 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new pu10((byte) 9);
                        wceVar.R0(objO0);
                    }
                    Function1 function6 = (Function1) objO0;
                    i8 = i6;
                    function4 = function6;
                } else {
                    i8 = i6;
                    function4 = function3;
                }
            } else {
                if ((i2 & 4) != 0) {
                    e1iVarA = h1i.a(0, 0, wceVar, 3);
                    i6 &= -897;
                }
                if (i4 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new pu10((byte) 9);
                        wceVar.R0(objO0);
                    }
                    Function1 function7 = (Function1) objO0;
                    i8 = i6;
                    function4 = function7;
                } else {
                    i8 = i6;
                    function4 = function3;
                }
            }
            wceVar.x();
            ia3 ia3Var3 = jy9.p;
            o7l o7lVarJ2 = ut3.J0(l7l.b, 24.0f, 0.0f, 24.0f, 64.0f, 2);
            if ((57344 & i8) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i8 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z2 | ((i8 & SyslogConstants.LOG_ALERT) == 32);
            objO1 = wceVar.o0();
            if (z4) {
                objO1 = new z4s(function4, tfgVar, function1);
                wceVar.R0(objO1);
            } else {
                objO1 = new z4s(function4, tfgVar, function1);
                wceVar.R0(objO1);
            }
            e1i e1iVar5 = e1iVarA;
            p45.d(o7lVarJ2, e1iVar5, csoVar, null, ia3Var3, null, false, null, (Function1) objO1, wceVar, ((i8 >> 3) & SyslogConstants.LOG_ALERT) | 196998, 472);
            function3 = function4;
            e1iVar2 = e1iVar5;
        } else {
            wceVar.w0();
            e1iVar2 = e1iVarA;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uy4((byte) 2, i, i2, tfgVar, function1, e1iVar2, csoVar, function3);
        }
    }

    public static final lvp a0(y60 y60Var, d4y d4yVar) {
        y60Var.getClass();
        d4yVar.getClass();
        return d4yVar.b(y60Var);
    }

    public static final void b(apy apyVar, int i, riy riyVar, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1415424313);
        int i5 = i2 | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.f(i) ? 32 : 16);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar.h(o7lVar2) ? 2048 : 1024);
        }
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            o7l o7lVar3 = i6 != 0 ? l7l.b : o7lVar2;
            vlf.u.y(apyVar, phw.e(o7lVar3, 1.0f), new uhy(i), null, riyVar, null, null, 0, 0, null, wceVar, ((i4 << 3) & 896) | (i4 & 14) | 24576, 0, 1000);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xyc(apyVar, i, riyVar, o7lVar2, i2, i3);
        }
    }

    public static void b0(String str, String str2, float[] fArr) throws Throwable {
        boolean zContains;
        boolean zContains2;
        apx apxVar = apx.a;
        int i = 0;
        if (qp6.a.contains(apx.class)) {
            zContains = false;
        } else {
            try {
                str.getClass();
                zContains = apx.c.contains(str);
            } catch (Throwable th) {
                qp6.a(apx.class, th);
                zContains = false;
            }
        }
        if (zContains) {
            ao1 ao1Var = new ao1(y8c.a(), (String) null);
            if (qp6.a.contains(ao1Var)) {
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putString("_is_suggested_event", "1");
                bundle.putString("_button_text", str2);
                ao1Var.d(bundle, str);
                return;
            } catch (Throwable th2) {
                qp6.a(ao1Var, th2);
                return;
            }
        }
        apx apxVar2 = apx.a;
        if (qp6.a.contains(apx.class)) {
            zContains2 = false;
        } else {
            try {
                str.getClass();
                zContains2 = apx.d.contains(str);
            } catch (Throwable th3) {
                qp6.a(apx.class, th3);
                zContains2 = false;
            }
        }
        if (zContains2) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder();
                int length = fArr.length;
                while (i < length) {
                    float f = fArr[i];
                    i++;
                    sb.append(f);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle2.putString("metadata", jSONObject.toString());
                String str3 = e4f.j;
                e4f e4fVarO = jq6.O(null, String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{y8c.b()}, 1)), null, null);
                e4fVarO.d = bundle2;
                e4fVarO.c();
            } catch (JSONException unused) {
            }
        }
    }

    public static final void c(w820 w820Var, Function1 function1, Function0 function0, Function0 function2, rk5 rk5Var, int i) {
        Function1 function3;
        w820Var.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(719339885);
        int i2 = (wceVar.h(w820Var) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            jb jbVar = w820Var.i;
            if (jbVar instanceof eb) {
                wceVar.F0(-204093850);
                function3 = function1;
                a(((eb) jbVar).a, function3, null, ut3.M(1, 0.0f, 24.0f), null, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 3072, 20);
                wceVar.w(false);
            } else {
                function3 = function1;
                if (jbVar instanceof hb) {
                    wceVar.F0(-204084352);
                    l((hb) jbVar, function3, wceVar, i2 & SyslogConstants.LOG_ALERT);
                    wceVar.w(false);
                } else if (jbVar instanceof ib) {
                    wceVar.F0(-2031442022);
                    D(function0, wceVar, (i2 >> 6) & 14);
                    wceVar.w(false);
                } else if (jbVar instanceof gb) {
                    wceVar.F0(-2031321897);
                    k(function2, wceVar, (i2 >> 9) & 14);
                    wceVar.w(false);
                } else {
                    if (!(jbVar instanceof fb)) {
                        throw yjx.p(wceVar, -204097713, false);
                    }
                    wceVar.F0(-204070191);
                    wceVar.w(false);
                }
            }
        } else {
            function3 = function1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(w820Var, function3, function0, function2, i);
        }
    }

    public static boolean c0(String str, String str2) {
        wyq wyqVar = wyq.a;
        String str3 = null;
        if (!qp6.a.contains(wyq.class)) {
            try {
                LinkedHashMap linkedHashMap = wyq.b;
                if (linkedHashMap.containsKey(str)) {
                    str3 = (String) linkedHashMap.get(str);
                }
            } catch (Throwable th) {
                qp6.a(wyq.class, th);
            }
        }
        if (str3 == null) {
            return false;
        }
        if (str3.equals("other")) {
            return true;
        }
        try {
            y8c.c().execute(new w0v(str3, str2, (byte) 19));
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public static final void d(tfg tfgVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2090948088);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            h42 h42Var = al6.b;
            ja3 ja3Var = jy9.m;
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(szr.Q(phw.e(l7lVar, 1.0f), szr.L(wceVar), true, false), 0.0f, 8.0f, 0.0f, 40.0f, 5);
            idu iduVarA = hdu.a(h42Var, ja3Var, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(1582274521);
            int i3 = 0;
            for (Object obj : tfgVar.b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                riy riyVar = riy.Size400;
                viy viyVar = viy.Size100;
                mx8 mx8Var = zfx.a;
                pjf.l((k5x) obj, riyVar, viyVar, o29.d, l7lVar, wceVar, 25008, 0);
                if (i3 < tfgVar.size() - 1) {
                    wceVar.F0(1800201303);
                    C(wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1800248392);
                    wceVar.w(false);
                }
                i3 = i4;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, (byte) 17);
        }
    }

    public static final o7l d0(pur purVar) {
        return vbh.S(hzg.j(l7l.b), new pqg((Object) purVar, (byte) 23));
    }

    public static final void e(adk adkVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        adkVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1062240243);
        byte b = 2;
        int i2 = (wceVar.h(adkVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            els elsVar = new els();
            rck rckVar = new rck(elsVar, (byte) 0);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new fsf(function1, (byte) 21);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            o7lVar.getClass();
            function0.getClass();
            o7l o7lVarP = e78.p(o7lVar, new uli(rckVar, function0, b));
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = uck.b;
                wceVar.R0(objO1);
            }
            y3e y3eVar = (y3e) ((dfh) objO1);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new r3j((byte) 29);
                wceVar.R0(objO2);
            }
            uwm.d(y3eVar, o7lVarP, (Function1) objO2, null, new voi((Object) adkVar, (Object) elsVar, (Object) function1, (byte) 5), wceVar, 390);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) adkVar, (Object) function1, (Object) o7lVar, i, (byte) 4);
        }
    }

    public static final pur e0(rk5 rk5Var) {
        Object[] objArr = new Object[0];
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new ryp((byte) 29);
            wceVar.R0(objO0);
        }
        return (pur) al6.L0(objArr, pur.d, (Function0) objO0, wceVar, 384);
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
    public static final void f(hom homVar, o7l o7lVar, boolean z, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        homVar.getClass();
        cpy cpyVar = homVar.b;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1218844468);
        int i2 = i | (wceVar2.h(homVar) ? 4 : 2) | 48 | (wceVar2.i(z) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024);
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            String strC = cpyVar.c(wceVar2, 0);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            boolean zH = wceVar2.h(strC);
            Object objO0 = wceVar2.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new v94(strC, HttpConstants.CR);
                wceVar2.R0(objO0);
            }
            o7l o7lVarH0 = ut3.H0(yg8.R(o7lVarE, function0, (Function2) objO0), 0.0f, y29.E, 1);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            rj3.a(yg8.n(phw.n(l7lVar, 36.0f), ((tfx) homVar.c).a(wceVar2, 0).a, pwt.a), wceVar2, 0);
            uvh uvhVar = new uvh(1.0f, true);
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, uvhVar);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.I(cpyVar, null, null, null, uiy.Size200, 2, 2, null, null, null, wceVar2, 1794048, 0, 910);
            wceVar = wceVar2;
            y(homVar, null, wceVar, i2 & 14);
            wceVar.w(true);
            if (z) {
                wceVar.F0(-1982928358);
                uoy uoyVar = homVar.g;
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.I(uoyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                wceVar.w(false);
            } else {
                wceVar.F0(-1982733926);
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
            f6sVarE.d = new bj(homVar, o7lVar2, z, function0, i);
        }
    }

    public static final String f0(fvd fvdVar) {
        fvdVar.getClass();
        List<ckl> listF = fvd.f(fvdVar);
        StringBuilder sb = new StringBuilder();
        for (ckl cklVar : listF) {
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(g0(cklVar));
        }
        return sb.toString();
    }

    public static final void g(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-715147730);
        if (wceVar.t0(i & 1, i != 0)) {
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(l7lVar, f);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.E;
            o7l o7lVarI = hzg.i(o7lVarE, pwt.b(f2));
            mx8 mx8Var = zfx.a;
            o7l o7lVarG0 = ut3.G0(yg8.n(o7lVarI, ey8.d.d(wceVar), bb20.k), f, f2);
            x05 x05VarA = v05.a(al6.f, jy9.p, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG0);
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
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            hx8 hx8Var = hx8.g;
            l29 l29Var = l29.d;
            String strD0 = uq50.d0(wceVar, R.string.observation_image_unavailable_content_description);
            zfx.b.getClass();
            ofjVar.o(hx8Var, strD0, phw.n(ut3.J0(l7lVar, 0.0f, y29.J, 0.0f, 0.0f, 13), 96.0f), null, l29Var, wceVar, 0, 8);
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.custom_routes_route_card_preview_offline_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            vlfVar.C(new bpy(R.string.custom_routes_route_card_preview_offline_description), tiy.Size200, ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, f, 5), null, new uhy(3), null, 0, 0, null, wceVar, 48, 0, 1000);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsj(i, (byte) 27);
        }
    }

    public static String g0(ckl cklVar) {
        cklVar.getClass();
        String strB = cklVar.b();
        strB.getClass();
        if (!qih.a.contains(strB)) {
            for (int i = 0; i < strB.length(); i++) {
                char cCharAt = strB.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strB.length() != 0 && Character.isJavaIdentifierStart(strB.codePointAt(0))) {
                return strB;
            }
        }
        return "`".concat(strB).concat("`");
    }

    public static final void h(String str, String str2, String str3, int i, Function0 function0, rk5 rk5Var, int i2) {
        Object obj;
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(924297135);
        int i3 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(str3) ? 256 : 128) | (wceVar.f(i) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            boolean zD = szr.D(wceVar);
            boolean zI = wceVar.i(zD);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zI || objO0 == pk5Var) {
                if (zD) {
                    mx8 mx8Var = zfx.a;
                    obj = ry8.d;
                } else {
                    mx8 mx8Var2 = zfx.a;
                    obj = py8.d;
                }
                objO0 = obj;
                wceVar.R0(objO0);
            }
            owt owtVarB = pwt.b(32.0f);
            o7l o7lVarO = phw.o(l7l.b, 302.0f, 368.0f);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar);
            }
            mx8 mx8Var3 = zfx.a;
            eo1.b(b.b(o7lVarO, (lgl) objO1, kut.a(3, o29.d.d(wceVar), false), false, null, null, function0, 28), owtVarB, ((ufx) objO0).a(wceVar, 0).a, 0L, null, 4.0f, szr.K(180977516, wceVar, new j0m((Object) str, (Object) str2, (Object) str3, i, (byte) 9)), wceVar, 1769472, 24);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg(str, str2, str3, i, function0, i2);
        }
    }

    public static final pvs h0(wrs wrsVar, Map map) {
        wrsVar.getClass();
        map.getClass();
        e20 e20Var = (e20) map.get(wrsVar.b());
        if (e20Var != null) {
            return new pvs(wrsVar, dpy.f(e20Var.c.c), dpy.f(e20Var.b.b.c), dpy.f(mri.J(e20Var, true)));
        }
        nnx nnxVarA = wrsVar.a();
        if (Intrinsics.f(nnxVarA, mnx.INSTANCE)) {
            return new pvs(wrsVar, new apy("$24.99"), new apy("$35.99"), new apy("30"));
        }
        if (Intrinsics.f(nnxVarA, lnx.INSTANCE)) {
            return new pvs(wrsVar, new apy("$49.99"), new apy("$79.99"), new apy("37"));
        }
        k530.a();
        return null;
    }

    public static final void i(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1527867848);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            bpy bpyVar = new bpy(R.string.permit_lottery_unavailable_okay);
            ss4 ss4Var = ss4.i;
            bpy bpyVar2 = new bpy(R.string.permit_lottery_unavailable_title);
            bpy bpyVar3 = new bpy(R.string.permit_lottery_unavailable_body);
            gh5 gh5VarK = szr.K(1393666294, wceVar, new s9b(bpyVar, function0));
            int i4 = (i3 & SyslogConstants.LOG_ALERT) | 24576 | ((i3 << 21) & 29360128);
            o7lVar2 = l7l.b;
            ss4Var.e(bpyVar2, o7lVar2, bpyVar3, null, gh5VarK, null, null, function0, null, null, wceVar, i4, 0, 872);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i, (byte) 16);
        }
    }

    public static boolean i0(Context context, int i, String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) va30.a(context).a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void j(o7l o7lVar, wjq wjqVar, rk5 rk5Var, int i) {
        vlf vlfVar = vlf.u;
        o7lVar.getClass();
        wjqVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1664593255);
        int i2 = i | (wceVar.h(o7lVar) ? 4 : 2) | (wceVar.f(wjqVar.ordinal()) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            Function0 function0 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(function0);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i3 = 0;
            vlfVar.y(new bpy(wjqVar.getTitleRes()), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.F0(1976776187);
            int i4 = 0;
            for (Object obj : wjqVar.getStepsResIds()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                int iIntValue = ((Number) obj).intValue();
                l7l l7lVar = l7l.b;
                e78.d(wceVar, phw.n(l7lVar, 12.0f));
                o7l o7lVarV = phw.v(phw.e(l7lVar, 1.0f), 3);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, i3);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarV);
                jk5.j0.getClass();
                Function0 function1 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(function1);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                vlfVar.J(dpy.f(String.valueOf(i5)), phw.b(l7lVar, 16.0f, 0.0f, 2), null, null, null, 0, 0, null, null, null, wceVar, 48, 1020);
                e78.d(wceVar, phw.n(l7lVar, 8.0f));
                vlfVar.I(new bpy(iIntValue), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                wceVar.w(true);
                i4 = i5;
                i3 = 0;
            }
            wceVar.w(i3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(o7lVar, wjqVar, i, (byte) 15);
        }
    }

    public static long j0(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException e) {
            if ("0".equals(str) || "-1".equals(str)) {
                s040.c("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            Log.e("Volley", s040.d("Unable to parse dateStr: %s, falling back to 0", str), e);
            return 0L;
        }
    }

    public static final void k(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1277333971);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            oo3.h(cn3.o0(R.drawable.illustration_denali_leaf, wceVar, 0), null, ut3.J0(l7lVar, 0.0f, 43.0f, 0.0f, 0.0f, 13), null, null, 0.0f, null, wceVar, 440, SyslogConstants.LOG_CLOCK);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.private_achievement_title), ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 0.0f, 13), null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            vlfVar.I(new bpy(R.string.private_achievement_subtitle), ut3.J0(l7lVar, 40.0f, 8.0f, 40.0f, 0.0f, 8), new uhy(3), null, null, 0, 0, null, null, null, wceVar, 0, 0, 1016);
            jy9.r.E(new bpy(R.string.private_achievement_cta), null, function0, ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 64.0f, 5), null, false, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 3120, 4080);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function0, i, (byte) 17);
        }
    }

    public static a040 k0(j040 j040Var) {
        long j;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = j040Var.c;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long jJ0 = str != null ? j0(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z = false;
            j2 = 0;
            j3 = 0;
            while (i < strArrSplit.length) {
                String strTrim = strArrSplit[i].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j3 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j2 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z = true;
                }
                i++;
            }
            j = 0;
            i = 1;
        } else {
            j = 0;
            z = false;
            j2 = 0;
            j3 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jJ1 = str3 != null ? j0(str3) : j;
        String str4 = (String) map.get("Last-Modified");
        long jJ2 = str4 != null ? j0(str4) : j;
        String str5 = (String) map.get(HttpHeaders.Names.ETAG);
        if (i != 0) {
            long j6 = (j3 * 1000) + jCurrentTimeMillis;
            j5 = z ? j6 : (j2 * 1000) + j6;
            j4 = j6;
        } else {
            j4 = (jJ0 <= j || jJ1 < jJ0) ? j : (jJ1 - jJ0) + jCurrentTimeMillis;
            j5 = j4;
        }
        a040 a040Var = new a040();
        a040Var.a = j040Var.b;
        a040Var.b = str5;
        a040Var.f = j4;
        a040Var.e = j5;
        a040Var.c = jJ0;
        a040Var.d = jJ2;
        a040Var.g = map;
        a040Var.h = j040Var.d;
        return a040Var;
    }

    public static final void l(hb hbVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(745479957);
        int i2 = (wceVar.h(hbVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            e1i e1iVarA = h1i.a(0, 0, wceVar, 3);
            boolean zH = wceVar.h(e1iVarA);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            w5x w5xVarB = ub1.b(((Boolean) uhlVar.getValue()).booleanValue() ? 1.0f : 0.0f, null, null, wceVar, 0, 30);
            boolean zH2 = wceVar.h(e1iVarA) | wceVar.h(uhlVar);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new j6v(e1iVarA, uhlVar, null, b);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, e1iVarA, (Function2) objO1);
            e250.c(null, null, false, szr.K(449107455, wceVar, new o5w(hbVar, function1, e1iVarA, w5xVarB, (byte) 6)), wceVar, 3072, 7);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(hbVar, function1, i, (byte) 22);
        }
    }

    public static final void m(final b1u b1uVar, final b1u b1uVar2, final int i, final boolean z, final boolean z2, final lf7 lf7Var, final Function0 function0, rk5 rk5Var, final int i2) {
        int i3;
        wce wceVar;
        tfg tfgVarH;
        uhl uhlVar;
        uhl uhlVar2;
        boolean z3;
        vlf vlfVar = vlf.t;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1545304820);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(b1uVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(b1uVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.f(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.i(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.i(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (i2 & 262144) == 0 ? wceVar2.h(lf7Var) : wceVar2.j(lf7Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 599187) != 599186)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.TRUE, vlfVar);
                wceVar2.R0(objO0);
            }
            uhl uhlVar3 = (uhl) objO0;
            boolean zI = ((i3 & 7168) == 2048) | wceVar2.i(((Boolean) uhlVar3.getValue()).booleanValue());
            Object objO1 = wceVar2.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = Boolean.valueOf(z && ((Boolean) uhlVar3.getValue()).booleanValue());
                wceVar2.R0(objO1);
            }
            boolean zBooleanValue = ((Boolean) objO1).booleanValue();
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(objO2);
            }
            uhl uhlVar4 = (uhl) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = androidx.compose.runtime.b.d(b1uVar.c(), vlfVar);
                wceVar2.R0(objO3);
            }
            uhl uhlVar5 = (uhl) objO3;
            vie vieVarC = b1uVar.c();
            int i4 = i3 & 14;
            boolean z4 = i4 == 4;
            Object objO4 = wceVar2.o0();
            if (z4 || objO4 == pk5Var) {
                objO4 = new jit(b1uVar, uhlVar5, null, (byte) 7);
                wceVar2.R0(objO4);
            }
            isg.k(wceVar2, vieVarC, (Function2) objO4);
            a0t.c.F((vie) uhlVar5.getValue(), zBooleanValue, wceVar2, 0);
            e0t e0tVar = e0t.d;
            vie vieVarC2 = b1uVar.c();
            int i5 = i4 | ((i3 >> 6) & SyslogConstants.LOG_ALERT);
            byte b = 6;
            boolean z5 = ((((i5 & 14) ^ 6) > 4 && wceVar2.h(b1uVar)) || (i5 & 6) == 4) | ((((i5 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar2.i(z)) || (i5 & 48) == 32);
            Object objO5 = wceVar2.o0();
            if (z5 || objO5 == pk5Var) {
                String strConcat = b1uVar.a().concat(z ? "_selected" : "");
                int iD = z ? b1uVar.d() : b1uVar.b();
                s7g s7gVar = s7g.CENTER;
                Double dValueOf = Double.valueOf(1.0d);
                Double dValueOf2 = Double.valueOf(0.0d);
                if (b1uVar instanceof w0u) {
                    tfgVarH = isg.H(dValueOf2, Double.valueOf(1.75d));
                } else if ((b1uVar instanceof y0u) || (b1uVar instanceof a1u) || (b1uVar instanceof z0u)) {
                    tfgVarH = isg.H(dValueOf2, dValueOf);
                } else {
                    if (!(b1uVar instanceof x0u)) {
                        k530.a();
                        return;
                    }
                    tfgVarH = isg.H(Double.valueOf(5.0d), dValueOf);
                }
                objO5 = new x6d(strConcat, iD, s7gVar, null, tfgVarH, null, 472);
                wceVar2.R0(objO5);
            }
            x6d x6dVar = (x6d) objO5;
            int i6 = 458752 & i3;
            int i7 = i3 & 896;
            boolean z6 = ((i3 & SyslogConstants.LOG_ALERT) == 32) | (i6 == 131072 || ((i3 & 262144) != 0 && wceVar2.j(lf7Var))) | (i7 == 256);
            Object objO6 = wceVar2.o0();
            if (z6 || objO6 == pk5Var) {
                objO6 = new mbf(lf7Var, b1uVar2, i, b);
                wceVar2.R0(objO6);
            }
            Function1 function1 = (Function1) objO6;
            boolean zI2 = (i6 == 131072 || ((i3 & 262144) != 0 && wceVar2.j(lf7Var))) | wceVar2.i(zBooleanValue);
            Object objO7 = wceVar2.o0();
            if (zI2 || objO7 == pk5Var) {
                uhlVar = uhlVar3;
                uhlVar2 = uhlVar4;
                z3 = false;
                u81 u81Var = new u81(zBooleanValue, (Object) lf7Var, (Object) uhlVar, uhlVar2, (byte) 7);
                wceVar2.R0(u81Var);
                objO7 = u81Var;
            } else {
                uhlVar = uhlVar3;
                uhlVar2 = uhlVar4;
                z3 = false;
            }
            Function1 function2 = (Function1) objO7;
            boolean z7 = ((i6 == 131072 || ((i3 & 262144) != 0 && wceVar2.j(lf7Var))) ? true : z3) | (i7 != 256 ? z3 : true);
            Object objO8 = wceVar2.o0();
            if (z7 || objO8 == pk5Var) {
                wr wrVar = new wr(lf7Var, i, uhlVar2, uhlVar, uhlVar5);
                wceVar2.R0(wrVar);
                objO8 = wrVar;
            }
            wceVar = wceVar2;
            e0tVar.o(vieVarC2, x6dVar, function1, function2, (Function1) objO8, null, function0, z2, wceVar, (i3 & 3670016) | ((i3 << 12) & 234881024), SyslogConstants.LOG_LOCAL4);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: f1u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    mcj.m(b1uVar, b1uVar2, i, z, z2, lf7Var, function0, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void n(j4y j4yVar, ywh ywhVar, rk5 rk5Var, int i) {
        j4yVar.getClass();
        ywhVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(744679522);
        byte b = 2;
        int i2 = (wceVar.h(j4yVar) ? 4 : 2) | i | (wceVar.h(ywhVar) ? 32 : 16);
        byte b2 = 0;
        byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object objO0 = wceVar.o0();
            Continuation continuation = null;
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new n4y(ywhVar, j4yVar, continuation, b2);
                wceVar.R0(objO0);
            }
            isg.m(j4yVar, ywhVar, (Function2) objO0, wceVar);
            boolean z2 = (i3 == 32) | (i4 == 4);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new n4y(ywhVar, j4yVar, continuation, b3);
                wceVar.R0(objO1);
            }
            isg.m(j4yVar, ywhVar, (Function2) objO1, wceVar);
            int i5 = (i3 == 32 ? (byte) 1 : (byte) 0) | (i4 == 4 ? (byte) 1 : (byte) 0);
            Object objO2 = wceVar.o0();
            if (i5 != 0 || objO2 == pk5Var) {
                objO2 = new n4y(ywhVar, j4yVar, continuation, b);
                wceVar.R0(objO2);
            }
            isg.m(j4yVar, ywhVar, (Function2) objO2, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(j4yVar, ywhVar, i, (byte) 20);
        }
    }

    public static final void o(j4y j4yVar, e1i e1iVar, rk5 rk5Var, int i) {
        int i2;
        j4yVar.getClass();
        e1iVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-987192822);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(j4yVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(e1iVar) ? 32 : 16;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object objO0 = wceVar.o0();
            Continuation continuation = null;
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new l4y(e1iVar, j4yVar, continuation, b2);
                wceVar.R0(objO0);
            }
            isg.m(j4yVar, e1iVar, (Function2) objO0, wceVar);
            boolean z2 = (i3 == 32) | (i4 == 4);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new l4y(e1iVar, j4yVar, continuation, b3);
                wceVar.R0(objO1);
            }
            isg.m(j4yVar, e1iVar, (Function2) objO1, wceVar);
            int i5 = (i3 == 32 ? (byte) 1 : (byte) 0) | (i4 == 4 ? (byte) 1 : (byte) 0);
            Object objO2 = wceVar.o0();
            if (i5 != 0 || objO2 == pk5Var) {
                objO2 = new l4y(e1iVar, j4yVar, continuation, b);
                wceVar.R0(objO2);
            }
            isg.m(j4yVar, e1iVar, (Function2) objO2, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(j4yVar, e1iVar, i, b);
        }
    }

    public static final void p(pur purVar, boolean z, boolean z2, rk5 rk5Var, int i) {
        purVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1443737672);
        int i2 = (wceVar.h(purVar) ? 4 : 2) | i | (wceVar.i(z) ? 32 : 16) | (wceVar.i(z2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            boolean z3 = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new tad(z, z2, purVar, (Continuation) null);
                wceVar.R0(objO0);
            }
            isg.m(boolValueOf, boolValueOf2, (Function2) objO0, wceVar);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new v3a((byte) 2, i, purVar, z, z2);
        }
    }

    public static final void q(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        Function0 function1 = function0;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-923420540);
        int i2 = i | (wceVar.j(function1) ? 4 : 2) | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            owt owtVar = ujt.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(isg.X(l7lVar, 8.0f, owtVar, false, 28), ujt.a(wceVar), owtVar);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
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
            float f = y29.J;
            e78.d(wceVar, phw.g(l7lVar, f));
            o7l o7lVarN2 = phw.n(l7lVar, 150.0f);
            b2p b2pVarO0 = cn3.o0(R.drawable.illustration_denali_tent, wceVar, 0);
            l29 l29Var = l29.d;
            oo3.h(b2pVarO0, null, o7lVarN2, null, null, 0.0f, new ee3(l29Var.d(wceVar), 5), wceVar, 440, 56);
            float f2 = y29.H;
            o7l o7lVarE = jwo.e(l7lVar, f2, wceVar, l7lVar, 1.0f);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarE);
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
            vlf.u.y(new bpy(R.string.explore_error_null_state_title), null, new uhy(3), l29Var, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, f2));
            function1 = function0;
            jy9.r.E(new bpy(R.string.explore_error_null_state_cta), null, function1, null, null, false, false, null, null, 0, 0, wceVar, ((i2 << 6) & 896) | 48, 4088);
            wceVar = wceVar;
            o7lVar2 = l7lVar;
            e78.d(wceVar, phw.g(o7lVar2, f));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function1, o7lVar2, i, (byte) 25);
        }
    }

    public static final void r(br7 br7Var, lf7 lf7Var, Function0 function0, rk5 rk5Var, int i) {
        br7Var.getClass();
        lf7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(87637687);
        int i2 = (wceVar.h(br7Var) ? 4 : 2) | i | (wceVar.h(lf7Var) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (br7Var.a.b.isEmpty()) {
            wceVar.F0(1537477561);
            wceVar.w(false);
        } else {
            wceVar.F0(1537303620);
            s(br7Var, lf7Var, function0, wceVar, i2 & 1008);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) br7Var, (Object) lf7Var, (Object) function0, i, (byte) 26);
        }
    }

    public static final void s(br7 br7Var, lf7 lf7Var, Function0 function0, rk5 rk5Var, int i) {
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(362023834);
        byte b = 4;
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? wceVar.h(br7Var) : wceVar.j(br7Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(lf7Var) : wceVar.j(lf7Var) ? 32 : 16;
        }
        Function0 function1 = function0;
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            tfg tfgVar = br7Var.a;
            boolean zH = wceVar.h(tfgVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                tfgVar.getClass();
                objO0 = Boolean.valueOf(tfgVar.size() > 1 && (CollectionsKt.d0(tfgVar) instanceof z0u));
                wceVar.R0(objO0);
            }
            boolean zBooleanValue = ((Boolean) objO0).booleanValue();
            int i4 = 0;
            for (Object obj : tfgVar.b) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    iz4.p();
                    throw null;
                }
                b1u b1uVar = (b1u) obj;
                boolean zF = wceVar.f(br7Var.b) | wceVar.f(i4) | wceVar.h(b1uVar);
                Object objO1 = wceVar.o0();
                if (zF || objO1 == pk5Var) {
                    objO1 = pqw.b(new ura(br7Var, i4, b1uVar, b));
                    wceVar.R0(objO1);
                }
                w5x w5xVar = (w5x) objO1;
                boolean zI = wceVar.i(zBooleanValue) | wceVar.f(i4);
                Object objO2 = wceVar.o0();
                if (zI || objO2 == pk5Var) {
                    objO2 = Boolean.valueOf(i4 == 0 && zBooleanValue);
                    wceVar.R0(objO2);
                }
                if (((Boolean) objO2).booleanValue()) {
                    z = zBooleanValue;
                    wceVar.F0(-23540802);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-23924241);
                    z = zBooleanValue;
                    m(b1uVar, b1uVar, i4, ((Boolean) w5xVar.getValue()).booleanValue(), br7Var.d, lf7Var, function1, wceVar, 4128768 & (i3 << 12));
                    wceVar.w(false);
                }
                function1 = function0;
                i4 = i5;
                zBooleanValue = z;
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) br7Var, (Object) lf7Var, (Object) function0, i, (byte) 4);
        }
    }

    public static final void t(y5u y5uVar, rk5 rk5Var, int i) {
        String strC;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1632158220);
        int i2 = (wceVar.h(y5uVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            ofj ofjVar = ofj.p;
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new lqw((Object) y5uVar, (byte) 29);
                wceVar.R0(objO0);
            }
            o7l o7lVarZ = ln1.Z(l7lVar, (Function1) objO0);
            x8g x8gVar = y5uVar.a;
            cpy cpyVar = y5uVar.d;
            if (cpyVar == null) {
                wceVar.F0(-1596818168);
                wceVar.w(false);
                strC = null;
            } else {
                wceVar.F0(502679065);
                strC = cpyVar.c(wceVar, 0);
                wceVar.w(false);
            }
            m8g m8gVar = m8g.ExtraSmall;
            mx8 mx8Var = zfx.a;
            ofjVar.o(x8gVar, strC, o7lVarZ, m8gVar, r29.d, wceVar, 3072, 0);
            vlf.u.I(dpy.f(y5uVar.b.a(wceVar)), null, null, o29.d, uiy.Size150, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(y5uVar, i, (byte) 28);
        }
    }

    public static final void u(int i, rk5 rk5Var, o7l o7lVar, List list) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1721316926);
        int i2 = (wceVar.h(list) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = xx.m;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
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
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-192964925);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                t((y5u) it.next(), wceVar, 0);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fge(list, o7lVar, i, b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [gsv] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r12v0, types: [elv] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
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
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r4v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public static final void v(defpackage.dru r35, defpackage.jru r36, kotlin.jvm.functions.Function0 r37, defpackage.rk5 r38, int r39) {
        /*
            Method dump skipped, instruction units count: 1743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mcj.v(dru, jru, kotlin.jvm.functions.Function0, rk5, int):void");
    }

    public static final void w(tfg tfgVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1460743788);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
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
            vlf.u.J(new bpy(R.string.custom_route_segments_header), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 1022);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7l.b, y29.A));
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new gru((byte) 22);
                wceVar.R0(objO0);
            }
            mbj.E(tfgVar, (Function1) objO0, null, null, wceVar, (i2 & 14) | 48, 12);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vep(tfgVar, o7lVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void x(x8g x8gVar, String str, cpy cpyVar, float f, rk5 rk5Var, int i, int i2) {
        float f2;
        boolean z;
        float f3;
        f6s f6sVarE;
        vuh vuhVar;
        boolean z2;
        Object objO0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2144633180);
        int i3 = (wceVar.h(x8gVar) ? 4 : 2) | i | (wceVar.h(str) ? 32 : 16) | (wceVar.h(cpyVar) ? 256 : 128);
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                i3 |= wceVar.e(f2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i4 != 0) {
                    f3 = 0.0f;
                } else {
                    f3 = f2;
                }
                idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                l7l l7lVar = l7l.b;
                o7l o7lVarF = e78.F(wceVar, l7lVar);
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
                ofj ofjVar = ofj.p;
                m8g m8gVar = m8g.ExtraSmall;
                mx8 mx8Var = zfx.a;
                o29 o29Var = o29.d;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO0 = wceVar.o0();
                if (z2 || objO0 == qk5.a) {
                    objO0 = new x48(f3, (byte) 3);
                    wceVar.R0(objO0);
                }
                ofjVar.o(x8gVar, str, ln1.Z(l7lVar, (Function1) objO0), m8gVar, o29Var, wceVar, (i3 & 14) | 3072 | (i3 & SyslogConstants.LOG_ALERT), 0);
                vlf.u.I(cpyVar, null, null, o29Var, uiy.Size100, 0, 0, null, null, null, wceVar, ((i3 >> 6) & 14) | 24576, 0, 998);
                wceVar = wceVar;
                wceVar.w(true);
            } else {
                wceVar.w0();
                f3 = f2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk9(x8gVar, str, cpyVar, f3, i, i2, (byte) 1);
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i4 != 0) {
                f3 = 0.0f;
            } else {
                f3 = f2;
            }
            idu iduVarA2 = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar2);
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
            ofj ofjVar2 = ofj.p;
            m8g m8gVar2 = m8g.ExtraSmall;
            mx8 mx8Var2 = zfx.a;
            o29 o29Var2 = o29.d;
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO0 = wceVar.o0();
            if (z2) {
                objO0 = new x48(f3, (byte) 3);
                wceVar.R0(objO0);
            } else {
                objO0 = new x48(f3, (byte) 3);
                wceVar.R0(objO0);
            }
            ofjVar2.o(x8gVar, str, ln1.Z(l7lVar2, (Function1) objO0), m8gVar2, o29Var2, wceVar, (i3 & 14) | 3072 | (i3 & SyslogConstants.LOG_ALERT), 0);
            vlf.u.I(cpyVar, null, null, o29Var2, uiy.Size100, 0, 0, null, null, null, wceVar, ((i3 >> 6) & 14) | 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
            f3 = f2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk9(x8gVar, str, cpyVar, f3, i, i2, (byte) 1);
        }
    }

    public static final void y(hom homVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(582895156);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(homVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        byte b = 25;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            c5q.g(l7lVar, new j42(y29.C, true, new b31(b)), new j42(y29.A, true, new b31(b)), null, 0, 0, szr.K(-298667345, wceVar, new pqg((Object) homVar, (byte) 11)), wceVar, ((i3 >> 3) & 14) | 1572864, 56);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(homVar, o7lVar, i, b);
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
    public static final void z(ArrayList arrayList, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-962028147);
        byte b = 4;
        int i2 = i | (wceVar.h(arrayList) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            String strResolve = l8.BottomSheetDragHandle.resolve(wceVar, 6);
            o7l o7lVarB = b.b(o7lVar, (lgl) objO0, null, false, null, null, function0, 28);
            boolean zH = ((i2 & 14) == 4) | wceVar.h(strResolve);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new ej5(strResolve, arrayList, b);
                wceVar.R0(objO1);
            }
            o7l o7lVarC = yhv.c(o7lVarB, true, (Function1) objO1);
            float f = v6w.a;
            o7l o7lVarL = phw.l(o7lVarC, 40.0f, 4.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarL, vy8.d.d(wceVar), pwt.b(2.0f)), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu(arrayList, function0, o7lVar, i, HttpConstants.CR);
        }
    }

    public zb30 O() {
        return new zb30(0, 100);
    }

    public uoy Q() {
        return dpy.e(R.string.weather_overview_precipitation_label, new apy("100"));
    }

    public uoy R() {
        return dpy.e(R.string.weather_overview_precipitation_label, new apy("0"));
    }
}
