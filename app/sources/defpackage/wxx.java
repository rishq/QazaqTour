package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wxx {
    public static final float a = 14.0f;
    public static final j210 b = new j210(100, (ux9) null, 6);
    public static final float c = 1.0f;
    public static final float d = 6.0f;
    public static final float e = 125.0f;

    public static final void a(boolean z, Function1 function1, o7l o7lVar, boolean z2, hr8 hr8Var, rk5 rk5Var, int i) {
        int i2;
        boolean z3;
        wce wceVar;
        boolean z4;
        lgl lglVar;
        o7l o7lVarR;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(25866825);
        if ((i & 6) == 0) {
            i2 = (wceVar2.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        int i3 = i2 | 27648;
        if ((196608 & i) == 0) {
            i3 |= wceVar2.h(hr8Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            wceVar2.y0();
            if ((i & 1) == 0 || wceVar2.R()) {
                z4 = true;
            } else {
                wceVar2.w0();
                z4 = z2;
            }
            wceVar2.x();
            wceVar2.F0(1799771122);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar2);
            }
            lgl lglVar2 = (lgl) objO0;
            wceVar2.w(false);
            bx9 bx9Var = lm5.h;
            float fX0 = ((j39) wceVar2.n(bx9Var)).x0(14.0f);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            float fX1 = ((j39) wceVar2.n(bx9Var)).x0(e);
            boolean zE = wceVar2.e(fX0) | wceVar2.e(fX1);
            Object objO2 = wceVar2.o0();
            Object obj = objO2;
            if (zE || objO2 == pk5Var) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(Boolean.FALSE, Float.valueOf(0.0f));
                linkedHashMap.put(Boolean.TRUE, Float.valueOf(fX0));
                Unit unit = Unit.a;
                dzj dzjVar = new dzj(linkedHashMap);
                Boolean boolValueOf = Boolean.valueOf(z);
                d21 d21Var = new d21(boolValueOf, new o0x((byte) 29), new fm9(fX1, (byte) 3), b, new z9((byte) 23));
                ((nqw) d21Var.l).setValue(dzjVar);
                d21Var.j(boolValueOf);
                wceVar2.R0(d21Var);
                obj = d21Var;
            }
            d21 d21Var2 = (d21) obj;
            int i5 = i4 >> 3;
            uhl uhlVarN0 = al6.N0(function1, wceVar2);
            int i6 = i4 & 14;
            uhl uhlVarN1 = al6.N0(Boolean.valueOf(z), wceVar2);
            boolean zH = wceVar2.h(d21Var2) | wceVar2.h(uhlVarN1) | wceVar2.h(uhlVarN0);
            Object objO3 = wceVar2.o0();
            if (zH || objO3 == pk5Var) {
                objO3 = new djq((Object) d21Var2, (Object) uhlVarN1, (Object) uhlVarN0, (Object) uhlVar, (Continuation) null, (byte) 24);
                wceVar2.R0(objO3);
            }
            isg.k(wceVar2, d21Var2, (Function2) objO3);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            Boolean bool = (Boolean) uhlVar.getValue();
            bool.getClass();
            boolean zH2 = (i6 == 4) | wceVar2.h(d21Var2);
            Object objO4 = wceVar2.o0();
            Continuation continuation = null;
            if (zH2 || objO4 == pk5Var) {
                objO4 = new a10(z, (Object) d21Var2, continuation, (byte) 17);
                wceVar2.R0(objO4);
            }
            isg.m(boolValueOf2, bool, (Function2) objO4, wceVar2);
            boolean z5 = wceVar2.n(lm5.n) == huh.Rtl;
            o7l o7lVar2 = l7l.b;
            if (function1 != null) {
                lglVar = lglVar2;
                o7lVarR = mwr.R(o7lVar2, z, lglVar, null, z4, new put(2), function1);
            } else {
                lglVar = lglVar2;
                o7lVarR = o7lVar2;
            }
            boolean z6 = z4;
            if (function1 != null) {
                bx9 bx9Var2 = lvg.a;
                o7lVar2 = q4l.c;
            }
            o7l o7lVarL = phw.l(ut3.F0(phw.w(or9.a(o7lVar.d(o7lVar2).d(o7lVarR), d21Var2.f, lbo.Horizontal, z6 && function1 != null, lglVar, false, null, new z01(d21Var2, null), z5, 32), 2), 2.0f), 34.0f, 20.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iQ0 = al6.q0(wceVar2);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarL);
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
            wa1 wa1Var = ik5.j;
            if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar2, iQ0, wa1Var);
            }
            h7z.f(wceVar2, o7lVarF, ik5.d);
            boolean zBooleanValue = ((Boolean) d21Var2.h.getValue()).booleanValue();
            boolean zH3 = wceVar2.h(d21Var2);
            Object objO5 = wceVar2.o0();
            if (zH3 || objO5 == pk5Var) {
                objO5 = new u11(d21Var2, (byte) 2);
                wceVar2.R0(objO5);
            }
            wce wceVar3 = wceVar2;
            b(zBooleanValue, z6, hr8Var, (Function0) objO5, lglVar, wceVar3, (i5 & 896) | 6 | ((i4 >> 6) & 7168));
            wceVar3.w(true);
            z3 = z6;
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            z3 = z2;
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(z, function1, o7lVar, z3, hr8Var, i);
        }
    }

    public static final void b(boolean z, boolean z2, hr8 hr8Var, Function0 function0, lgl lglVar, rk5 rk5Var, int i) {
        int i2;
        long j;
        long j2;
        boolean z3;
        long jA;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(70908914);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(hr8Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(lglVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new SnapshotStateList();
                wceVar.R0(objO0);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objO0;
            boolean z4 = (458752 & i2) == 131072;
            Object objO1 = wceVar.o0();
            if (z4 || objO1 == pk5Var) {
                objO1 = new mtv((Object) lglVar, (Object) snapshotStateList, (Continuation) null, (byte) 26);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, lglVar, (Function2) objO1);
            float f = !snapshotStateList.isEmpty() ? d : c;
            wceVar.F0(-1176343362);
            if (z2) {
                j = z ? hr8Var.b : hr8Var.d;
            } else {
                j = z ? hr8Var.f : hr8Var.h;
            }
            uhl uhlVarN0 = al6.N0(new vz4(j), wceVar);
            wceVar.w(false);
            ka3 ka3Var = jy9.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(fk3Var.a(l7lVar, ka3Var), 1.0f);
            boolean zH = wceVar.h(uhlVarN0);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new kbx(uhlVarN0, (byte) 4);
                wceVar.R0(objO2);
            }
            o41.a(0, wceVar, o7lVarD, (Function1) objO2);
            wceVar.F0(-66424183);
            if (z2) {
                j2 = z ? hr8Var.a : hr8Var.c;
            } else {
                j2 = z ? hr8Var.e : hr8Var.g;
            }
            uhl uhlVarN1 = al6.N0(new vz4(j2), wceVar);
            wceVar.w(false);
            mm8 mm8Var = (mm8) wceVar.n(n2a.a);
            float f2 = ((fp9) wceVar.n(n2a.b)).b + f;
            int i4 = i2;
            if (!l610.a(((vz4) uhlVarN1.getValue()).a, ((t05) wceVar.n(u05.a)).f()) || mm8Var == null) {
                z3 = false;
                wceVar.F0(-674751066);
                wceVar.w(false);
                jA = ((vz4) uhlVarN1.getValue()).a;
            } else {
                wceVar.F0(-674840005);
                z3 = false;
                jA = mm8Var.a(((vz4) uhlVarN1.getValue()).a, f2, wceVar, 0);
                wceVar.w(false);
            }
            w5x w5xVarA = qgw.a(jA, null, null, wceVar, 0, 14);
            o7l o7lVarA = fk3Var.a(l7lVar, jy9.f);
            boolean z5 = (i4 & 57344) != 16384 ? z3 : true;
            Object objO3 = wceVar.o0();
            if (z5 || objO3 == pk5Var) {
                objO3 = new zik(function0, (byte) 22);
                wceVar.R0(objO3);
            }
            o7l o7lVarK = phw.k(tig.a(ln1.o0(o7lVarA, (Function1) objO3), lglVar, kut.a(4, 0L, z3)), 20.0f);
            owt owtVar = pwt.a;
            e78.d(wceVar, yg8.n(isg.X(o7lVarK, f, owtVar, z3, 24), ((vz4) w5xVarA.getValue()).a, owtVar));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(z, z2, hr8Var, function0, lglVar, i);
        }
    }
}
