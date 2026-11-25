package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareActivity;
import com.mapbox.geojson.Point;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t2j {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static final void A(final float f, final boolean z, final long j, o7l o7lVar, rk5 rk5Var, final int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-950150698);
        int i2 = i | (wceVar.e(f) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.g(j) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            final float fG0 = ln1.G0(22.0f, wceVar) / 2.0f;
            final float fG1 = ln1.G0(3.0f, wceVar);
            final w5x w5xVarB = ub1.b((ixr.c(f, 0.0f, 1.0f) * 180.0f) + 90.0f, xww.a, "animatedAngleInDegrees", wceVar, 3072, 20);
            o7lVar2 = o7lVar;
            o7l o7lVarN = jq6.n(2.0f, ut3.F0(o7lVar2, y29.C), false);
            boolean zH = ((i2 & 896) == 256) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(w5xVarB) | wceVar.e(fG0) | wceVar.e(fG1);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new Function1() { // from class: prx
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        vwx vwxVar;
                        yr9 yr9Var = (yr9) obj;
                        Float fValueOf = Float.valueOf(1.0f);
                        Float fValueOf2 = Float.valueOf(0.5f);
                        Float fValueOf3 = Float.valueOf(0.0f);
                        yr9Var.getClass();
                        long j2 = nrx.b;
                        yr9.g0(yr9Var, j2, 180.0f, 180.0f, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) * 2.0f)) & 4294967295L), 0.0f, new tdx(yr9Var.x0(8.0f), 0.0f, 1, 0, null, 26), 848);
                        boolean z2 = z;
                        int i3 = 0;
                        if (z2) {
                            long j3 = nrx.a;
                            Pair[] pairArr = {new Pair(fValueOf3, new vz4(j3)), new Pair(fValueOf2, new vz4(j3)), new Pair(Float.valueOf(0.625f), new vz4(vz4.c(j3, 0.66f))), new Pair(Float.valueOf(0.875f), new vz4(vz4.c(j3, 0.66f))), new Pair(fValueOf, new vz4(j3))};
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L);
                            ArrayList arrayList = new ArrayList(5);
                            for (int i4 = 0; i4 < 5; i4++) {
                                vz4 vz4Var = (vz4) pairArr[i4].c;
                                long j4 = vz4Var.a;
                                arrayList.add(vz4Var);
                            }
                            ArrayList arrayList2 = new ArrayList(5);
                            while (i3 < 5) {
                                arrayList2.add(Float.valueOf(((Number) pairArr[i3].b).floatValue()));
                                i3++;
                            }
                            vwxVar = new vwx(jFloatToRawIntBits, arrayList, arrayList2);
                        } else {
                            long j5 = nrx.a;
                            Pair[] pairArr2 = {new Pair(fValueOf3, new vz4(j5)), new Pair(fValueOf2, new vz4(j5)), new Pair(Float.valueOf(0.55f), new vz4(j2)), new Pair(Float.valueOf(0.95f), new vz4(j2)), new Pair(fValueOf, new vz4(j5))};
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L);
                            ArrayList arrayList3 = new ArrayList(5);
                            for (int i5 = 0; i5 < 5; i5++) {
                                vz4 vz4Var2 = (vz4) pairArr2[i5].c;
                                long j6 = vz4Var2.a;
                                arrayList3.add(vz4Var2);
                            }
                            ArrayList arrayList4 = new ArrayList(5);
                            while (i3 < 5) {
                                arrayList4.add(Float.valueOf(((Number) pairArr2[i3].b).floatValue()));
                                i3++;
                            }
                            vwxVar = new vwx(jFloatToRawIntBits2, arrayList3, arrayList4);
                        }
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) * 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32);
                        int i6 = nrx.c;
                        yr9Var.c0(vwxVar, jFloatToRawIntBits3, new tdx(yr9Var.x0(8.0f), 0.0f, 1, 0, null, 26));
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32)) / 2.0f;
                        double d = fIntBitsToFloat;
                        w5x w5xVar = w5xVarB;
                        long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits((-((float) (Math.sin(Math.toRadians(((Number) w5xVar.getValue()).floatValue())) * d))) + fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)) + ((float) (Math.cos(Math.toRadians(((Number) w5xVar.getValue()).floatValue())) * d)))) & 4294967295L);
                        float f2 = fG0;
                        yr9.J0(yr9Var, j, f2 + fG1, jFloatToRawIntBits4, 0.0f, null, SyslogConstants.LOG_CLOCK);
                        yr9.J0(yr9Var, z2 ? nrx.a : nrx.b, f2, jFloatToRawIntBits4, 0.0f, null, SyslogConstants.LOG_CLOCK);
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            o41.a(0, wceVar, o7lVarN, (Function1) objO0);
        } else {
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final o7l o7lVar3 = o7lVar2;
            f6sVarE.d = new Function2(f, z, j, o7lVar3, i) { // from class: qrx
                public final /* synthetic */ float b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ long d;
                public final /* synthetic */ o7l e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(3073);
                    t2j.A(this.b, this.c, this.d, this.e, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void B(vrx vrxVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1562800467);
        int i2 = (wceVar.h(vrxVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            C(vrxVar.b, vrxVar.a, wceVar, 0);
            C(vrxVar.d, vrxVar.c, wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xj00(vrxVar, i, (byte) 14);
        }
    }

    public static final void C(x8g x8gVar, apy apyVar, rk5 rk5Var, int i) {
        apy apyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(685103636);
        int i2 = i | (wceVar.h(x8gVar) ? 4 : 2) | (wceVar.h(apyVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            m8g m8gVar = m8g.ExtraSmall;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            ofjVar.o(x8gVar, null, null, m8gVar, o29Var, wceVar, (i2 & 14) | 3120, 4);
            apyVar2 = apyVar;
            vlf.u.I(apyVar2, null, null, o29Var, uiy.Size100, 0, 1, null, null, null, wceVar, ((i2 >> 3) & 14) | 1597440, 0, 934);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            apyVar2 = apyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kz20(x8gVar, apyVar2, i, (byte) 0);
        }
    }

    public static final void D(apy apyVar, apy apyVar2, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(715907259);
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(apyVar2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            idu iduVarA = hdu.a(al6.h, jy9.l, wceVar, 6);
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
            float f = y29.C;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            ja3 ja3Var = jy9.m;
            idu iduVarA2 = hdu.a(j42Var, ja3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            ex8 ex8Var = ex8.x;
            m8g m8gVar = m8g.Small;
            mx8 mx8Var2 = zfx.a;
            l29 l29Var = l29.d;
            ofjVar.o(ex8Var, "Sunrise Icon", null, m8gVar, l29Var, wceVar, 3120, 4);
            vlf vlfVar = vlf.u;
            wceVar = wceVar;
            vlfVar.J(apyVar, null, null, null, null, 0, 0, null, null, null, wceVar, i2 & 14, 1022);
            wceVar.w(true);
            idu iduVarA3 = hdu.a(new j42(f, true, new b31((byte) 25)), ja3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            vlfVar.J(apyVar2, null, null, null, null, 0, 0, null, null, null, wceVar, (i2 >> 3) & 14, 1022);
            ofjVar.o(ex8.y, "Sunset Icon", null, m8gVar, l29Var, wceVar, 3120, 4);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wep(apyVar, apyVar2, o7lVar, i, (byte) 1);
        }
    }

    public static final void E(zfy zfyVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1481248520);
        int i2 = i | (wceVar.h(zfyVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            cpy cpyVar = zfyVar.a;
            riy riyVar = riy.Size600;
            Boolean bool = Boolean.FALSE;
            vlfVar.y(cpyVar, null, null, null, riyVar, null, null, 0, 0, bool, wceVar, 805330944, 0, 494);
            cpy cpyVar2 = zfyVar.b;
            if (cpyVar2 == null) {
                wceVar.F0(344672088);
                wceVar.w(false);
            } else {
                wceVar.F0(344672089);
                o7l o7lVarK = a930.k(l7lVar, 0.45f);
                mx8 mx8Var = zfx.a;
                vlfVar.y(cpyVar2, o7lVarK, null, l29.d, riyVar, null, null, 0, 0, bool, wceVar, 805330992, 0, 484);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xj00(zfyVar, i, HttpConstants.CR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r15v3, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r15v5, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r15v6, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v17, types: [vlf] */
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
    public static final void F(ihy ihyVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        ?? r15;
        ?? r10;
        Object obj;
        pk5 pk5Var;
        ?? r3;
        int i2;
        ?? r16;
        pk5 pk5Var2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1909144427);
        int i3 = i | (wceVar.h(ihyVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        l7l l7lVar = l7l.b;
        int i4 = i3 | (wceVar.h(l7lVar) ? 2048 : 1024);
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ?? r5 = vlf.u;
            bpy bpyVar = new bpy(R.string.surface_type_title);
            riy riyVar = riy.Size200;
            zfx.b.getClass();
            float f = y29.G;
            ?? r17 = wceVar;
            r5.y(bpyVar, ut3.H0(ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), f, 0.0f, 2), null, null, riyVar, null, null, 0, 0, null, r17, 24576, 0, 1004);
            o7l o7lVarH0 = ut3.H0(ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), f, 0.0f, 2);
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z = i5 == 32;
            Object objO0 = r17.o0();
            pk5 pk5Var3 = qk5.a;
            if (z || objO0 == pk5Var3) {
                r10 = 0;
                chy chyVar = new chy(function1, false ? 1 : 0);
                r17.R0(chyVar);
                obj = chyVar;
            } else {
                r10 = 0;
                obj = objO0;
            }
            b3j.j(new rux(ihyVar.c.a, r10), oy2.L(o7lVarH0, true, 100, (Function1) obj), r17, r10, r10);
            e(r17, r10);
            vws vwsVar = ihyVar.e;
            if (vwsVar == null) {
                r17.F0(-1828222406);
                r17.w(r10);
                i2 = i5;
                pk5Var = pk5Var3;
                r3 = r10;
                r16 = r17;
            } else {
                r17.F0(-1828222405);
                o7l o7lVarF2 = eo1.F(l7lVar, function2);
                int i6 = (r17.h(vwsVar) ? 1 : 0) | (i5 == 32 ? 1 : r10);
                Object objO1 = r17.o0();
                Object obj2 = objO1;
                if (i6 != 0 || objO1 == pk5Var3) {
                    dhy dhyVar = new dhy(vwsVar, function1, r10);
                    r17.R0(dhyVar);
                    obj2 = dhyVar;
                }
                Function0 function0 = (Function0) obj2;
                ?? r13 = i5 == 32 ? 1 : r10;
                Object objO2 = r17.o0();
                Object obj3 = objO2;
                if (r13 != 0 || objO2 == pk5Var3) {
                    chy chyVar2 = new chy(function1, (byte) 1);
                    r17.R0(chyVar2);
                    obj3 = chyVar2;
                }
                Function1 function3 = (Function1) obj3;
                boolean z2 = i5 == 32;
                Object objO3 = r17.o0();
                Object obj4 = objO3;
                if (z2 || objO3 == pk5Var3) {
                    dep depVar = new dep(function1, (byte) 28);
                    r17.R0(depVar);
                    obj4 = depVar;
                }
                Function1 function4 = (Function1) obj4;
                boolean z3 = i5 == 32;
                Object objO4 = r17.o0();
                Object obj5 = objO4;
                if (z3 || objO4 == pk5Var3) {
                    vlx vlxVar = new vlx(function1, HttpConstants.CR);
                    r17.R0(vlxVar);
                    obj5 = vlxVar;
                }
                Function0 function5 = (Function0) obj5;
                boolean z4 = i5 == 32;
                Object objO5 = r17.o0();
                Object obj6 = objO5;
                if (z4 || objO5 == pk5Var3) {
                    dep depVar2 = new dep(function1, (byte) 29);
                    r17.R0(depVar2);
                    obj6 = depVar2;
                }
                pk5Var = pk5Var3;
                r3 = 0;
                i2 = i5;
                gfj.w(vwsVar, function0, o7lVarF2, null, function3, function4, function5, null, (Function1) obj6, r17, 0, SyslogConstants.LOG_LOCAL1);
                ?? r18 = r17;
                e(r18, 0);
                Unit unit = Unit.a;
                r18.w(false);
                r16 = r18;
            }
            r16.F0(-751658162);
            for (v48 v48Var : ihyVar.d.b) {
                zfx.b.getClass();
                o7l o7lVarH1 = ut3.H0(ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, 0.0f, 13), y29.G, 0.0f, 2);
                int i7 = (r16.h(v48Var) ? 1 : 0) | (i2 == 32 ? 1 : r3);
                Object objO6 = r16.o0();
                if (i7 == 0) {
                    pk5Var2 = pk5Var;
                    if (objO6 == pk5Var2) {
                    }
                    coj.e(v48Var, oy2.L(o7lVarH1, true, 100, (Function1) objO6), r16, r3);
                    pk5Var = pk5Var2;
                } else {
                    pk5Var2 = pk5Var;
                }
                objO6 = new bhy(function1, v48Var, r3);
                r16.R0(objO6);
                coj.e(v48Var, oy2.L(o7lVarH1, true, 100, (Function1) objO6), r16, r3);
                pk5Var = pk5Var2;
            }
            r16.w(r3);
            o7l o7lVarO = o41.O(r5);
            zfx.b.getClass();
            e78.d(r16, ut3.J0(o7lVarO, 0.0f, 0.0f, 0.0f, y29.K, 7));
            r16.w(true);
            r15 = r16;
        } else {
            wce wceVar2 = wceVar;
            wceVar2.w0();
            r15 = wceVar2;
        }
        f6s f6sVarE = r15.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(ihyVar, function1, function2, i, (byte) 1);
        }
    }

    public static final void G(ihy ihyVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(261270373);
        byte b2 = 4;
        int i2 = (wceVar.h(ihyVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            uws uwsVar = ihyVar.f;
            if (uwsVar == null) {
                wceVar.F0(1025122236);
                wceVar.w(false);
            } else {
                wceVar.F0(1025122237);
                int i3 = i2 & SyslogConstants.LOG_ALERT;
                boolean zH = (i3 == 32) | wceVar.h(uwsVar);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = new jws(function1, uwsVar, (byte) 3);
                    wceVar.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                boolean zH2 = (i3 == 32) | wceVar.h(uwsVar);
                Object objO1 = wceVar.o0();
                if (zH2 || objO1 == pk5Var) {
                    objO1 = new jws(function1, uwsVar, b2);
                    wceVar.R0(objO1);
                }
                Function0 function2 = (Function0) objO1;
                boolean z = i3 == 32;
                Object objO2 = wceVar.o0();
                if (z || objO2 == pk5Var) {
                    objO2 = new vlx(function1, (byte) 14);
                    wceVar.R0(objO2);
                }
                thj.n(uwsVar, function0, function2, (Function0) objO2, wceVar, 0);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(ihyVar, function1, i, (byte) 29);
        }
    }

    public static final void H(jhy jhyVar, Function1 function1, o7l o7lVar, Function1 function2, rk5 rk5Var, int i) {
        jhyVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(788115014);
        int i2 = (wceVar.h(jhyVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            if (jhyVar instanceof ihy) {
                wceVar.F0(1464295017);
                bx9 bx9Var = biw.a;
                vlf.c.s(false, szr.K(828869113, wceVar, new zgy(jhyVar, function1, function2)), wceVar, 48, 1);
                wceVar.w(false);
            } else if (jhyVar instanceof ghy) {
                wceVar.F0(1464303580);
                s2j.C(wceVar, 6);
                wceVar.w(false);
            } else {
                if (!(jhyVar instanceof fhy) && !(jhyVar instanceof hhy)) {
                    throw yjx.p(wceVar, 1464291955, false);
                }
                wceVar.F0(1464307914);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1(jhyVar, function1, o7lVar, function2, i, HttpConstants.CR);
        }
    }

    public static final void I(ngy ngyVar, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1947652961);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ngyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 16;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).g, wceVar).a();
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(ut3.H0(o7lVarE, y29.G, 0.0f, 2), 0.0f, 0.0f, 0.0f, fA, 7);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            rvp rvpVar = ngyVar != null ? ngyVar.a : null;
            pk5 pk5Var = qk5.a;
            if (rvpVar == null) {
                wceVar.F0(1970061205);
                wceVar.w(false);
                z = false;
            } else {
                wceVar.F0(1970061206);
                int i3 = i2 & SyslogConstants.LOG_ALERT;
                boolean z2 = i3 == 32;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new lp5(function1, (byte) 8);
                    wceVar.R0(objO0);
                }
                Function1 function3 = (Function1) objO0;
                boolean z3 = i3 == 32;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new vlx(function1, (byte) 15);
                    wceVar.R0(objO1);
                }
                Function0 function4 = (Function0) objO1;
                boolean z4 = i3 == 32;
                Object objO2 = wceVar.o0();
                if (z4 || objO2 == pk5Var) {
                    objO2 = new vlx(function1, b2);
                    wceVar.R0(objO2);
                }
                rvp rvpVar2 = rvp.d;
                z = false;
                q2j.e(rvpVar, function2, function3, function4, (Function0) objO2, null, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT);
                wceVar = wceVar;
                wceVar.w(false);
            }
            boolean z5 = (i2 & SyslogConstants.LOG_ALERT) == 32 ? true : z;
            Object objO3 = wceVar.o0();
            if (z5 || objO3 == pk5Var) {
                objO3 = new vlx(function1, (byte) 17);
                wceVar.R0(objO3);
            }
            s9j.d((Function0) objO3, function0, (ngyVar != null ? ngyVar.a : null) == null ? true : z, null, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT, 8);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) ngyVar, (Object) function1, (Object) function0, (Object) o7lVar, i, (byte) 19);
        }
    }

    public static final void J(jhy jhyVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        jhyVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2065598745);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(jhyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            if (jhyVar instanceof ihy) {
                wceVar.F0(-765494297);
                bx9 bx9Var = biw.a;
                vlf.c.s(false, szr.K(-1207105766, wceVar, new e4w(jhyVar, function1)), wceVar, 48, 1);
                wceVar.w(false);
            } else if (jhyVar instanceof ghy) {
                wceVar.F0(-765481861);
                s2j.D(wceVar, (i3 >> 6) & 14);
                wceVar.w(false);
            } else {
                if (!(jhyVar instanceof fhy) && !(jhyVar instanceof hhy)) {
                    throw yjx.p(wceVar, -765497361, false);
                }
                wceVar.F0(-765477589);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 22, i, o7lVar, (Object) jhyVar, (Object) function1);
        }
    }

    public static final void K(jhy jhyVar, Function0 function0, Function0 function1, Function1 function2, o7l o7lVar, rk5 rk5Var, int i) {
        jhy jhyVar2;
        wce wceVar;
        o7l o7lVar2;
        o7l o7lVarL;
        jhyVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1710792752);
        int i2 = (wceVar2.h(jhyVar) ? 4 : 2) | i | (wceVar2.j(function0) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        int i3 = i2 | (wceVar2.j(function2) ? 2048 : 1024) | 24576;
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z = ((i3 & 7168) == 2048) | ((i3 & 896) == 256);
            Object objO0 = wceVar2.o0();
            byte b2 = 11;
            if (z || objO0 == qk5.a) {
                objO0 = new p07(function2, function1, b2);
                wceVar2.R0(objO0);
            }
            Function0 function3 = (Function0) objO0;
            boolean z2 = jhyVar instanceof ihy;
            l7l l7lVar = l7l.b;
            if (z2) {
                o7lVarL = oy2.L(l7lVar, true, 100, new g5m(function2, (byte) 28));
            } else if (jhyVar instanceof fhy) {
                o7lVarL = oy2.L(l7lVar, true, 100, new agm(b2, jhyVar, function2));
            } else {
                if (!(jhyVar instanceof hhy) && !(jhyVar instanceof ghy)) {
                    k530.a();
                    return;
                }
                o7lVarL = l7lVar;
            }
            if (z2) {
                wceVar2.F0(-900621223);
                bx9 bx9Var = biw.a;
                vlf vlfVar = vlf.c;
                wlx wlxVar = new wlx(jhyVar, function3, function2, function0, o7lVarL, (byte) 3);
                jhyVar2 = jhyVar;
                vlfVar.s(false, szr.K(1900756445, wceVar2, wlxVar), wceVar2, 48, 1);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                o7l o7lVar3 = o7lVarL;
                wceVar = wceVar2;
                jhyVar2 = jhyVar;
                if (jhyVar2 instanceof ghy) {
                    wceVar.F0(-900605355);
                    s2j.E(((ghy) jhyVar2).a, function3, function2, o7lVar3, wceVar, (i3 >> 3) & 896);
                    wceVar.w(false);
                } else if (jhyVar2 instanceof fhy) {
                    wceVar.F0(-900596594);
                    qgy qgyVar = ((fhy) jhyVar2).a;
                    I(qgyVar instanceof ngy ? (ngy) qgyVar : null, function2, function3, o7lVar3, wceVar, (i3 >> 6) & SyslogConstants.LOG_ALERT);
                    wceVar.w(false);
                } else {
                    if (!(jhyVar2 instanceof hhy)) {
                        throw yjx.p(wceVar, -900623852, false);
                    }
                    wceVar.F0(-900587340);
                    wceVar.w(false);
                }
            }
            o7lVar2 = l7lVar;
        } else {
            jhyVar2 = jhyVar;
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mr7(jhyVar2, function0, function1, function2, o7lVar2, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0130  */
    public static final void L(l200 l200Var, jrq jrqVar, goz gozVar, oxz oxzVar, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        k200 k200VarT;
        int i2;
        h99 h99Var;
        pk5 pk5Var;
        float f;
        float f2;
        l7l l7lVar;
        Object obj;
        Object zwzVar;
        goz gozVar2;
        Object obj2;
        pk5 pk5Var2;
        final byte b2;
        boolean z2;
        final goz gozVar3 = gozVar;
        l200Var.getClass();
        jrqVar.getClass();
        gozVar3.getClass();
        oxzVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-805611885);
        int i3 = i | (wceVar2.h(l200Var) ? 4 : 2) | (wceVar2.h(jrqVar) ? 32 : 16) | (wceVar2.h(gozVar3) ? 256 : 128) | (wceVar2.e(24.0f) ? 2048 : 1024) | (wceVar2.h(oxzVar) ? 16384 : 8192) | (wceVar2.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            h99 h99Var2 = l200Var.a;
            dx8 dx8Var = dx8.n;
            boolean zEquals = oxzVar.equals(hxz.a);
            h200 h200Var = h200.a;
            g200 g200Var = g200.a;
            if (zEquals) {
                k200VarT = u2j.T(g200Var);
            } else if (oxzVar.equals(ixz.a) || (oxzVar instanceof jxz)) {
                mx8 mx8Var = mx8.a;
                k200VarT = u2j.T(new i200(dx8Var));
            } else if (oxzVar.equals(kxz.a)) {
                mx8 mx8Var2 = mx8.a;
                k200VarT = u2j.T(new i200(fx8.v, a9g.b));
            } else if (oxzVar.equals(lxz.a) || oxzVar.equals(mxz.a)) {
                k200VarT = u2j.T(h200Var);
            } else {
                if (!oxzVar.equals(gxz.a)) {
                    k530.a();
                    return;
                }
                zfx.b.getClass();
                float f3 = y29.E;
                cso csoVarM = ut3.M(2, f3, 0.0f);
                float f4 = y29.D;
                k200VarT = new k200(1.0f, csoVarM, new cso(f3, f4, f3, f4), new i200(null));
            }
            k200 k200Var = k200VarT;
            j200 j200Var = k200Var.d;
            boolean z3 = l200Var.b;
            if (j200Var instanceof i200) {
                if (!z3) {
                    j200Var = null;
                }
            } else if (j200Var.equals(g200Var)) {
                if (z) {
                    j200Var = null;
                }
            } else if (!j200Var.equals(h200Var)) {
                k530.a();
                return;
            }
            j200 j200Var2 = j200Var == null ? h200Var : j200Var;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            int i4 = i3 & 896;
            boolean z4 = i4 == 256;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var3 = qk5.a;
            if (z4 || objO0 == pk5Var3) {
                i2 = i3;
                h99Var = h99Var2;
                pk5Var = pk5Var3;
                f = 24.0f;
                f2 = 0.0f;
                zwz zwzVar2 = new zwz(0, gozVar3, goz.class, "onRetryClick", "onRetryClick()V", 0, (byte) 12);
                wceVar2.R0(zwzVar2);
                objO0 = zwzVar2;
            } else {
                i2 = i3;
                h99Var = h99Var2;
                pk5Var = pk5Var3;
                f = 24.0f;
                f2 = 0.0f;
            }
            dfh dfhVar = (dfh) objO0;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar2, f, f2, 2);
            if (h99Var instanceof g99) {
                l7lVar = l7lVar2;
                obj = null;
                o7lVarH0 = oy2.C(o7lVarH0, null, new zwz(0, gozVar, goz.class, "onRouteCardViewed", "onRouteCardViewed()V", 0, HttpConstants.CR));
            } else {
                l7lVar = l7lVar2;
                obj = null;
            }
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            boolean z5 = i4 == 256;
            Object objO1 = wceVar2.o0();
            pk5 pk5Var4 = pk5Var;
            if (z5 || objO1 == pk5Var4) {
                gozVar2 = gozVar;
                obj2 = obj;
                pk5Var2 = pk5Var4;
                zwzVar = new zwz(0, gozVar2, goz.class, "onRouteCardNullDisplayed", "onRouteCardNullDisplayed()V", 0, (byte) 14);
                wceVar2.R0(zwzVar);
            } else {
                zwzVar = objO1;
                pk5Var2 = pk5Var4;
                gozVar2 = gozVar;
                obj2 = obj;
            }
            o7l o7lVarC = oy2.C(o7lVarE, obj2, (Function0) ((dfh) zwzVar));
            float f5 = k200Var.a;
            boolean z6 = (i4 == 256) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO2 = wceVar2.o0();
            if (z6 || objO2 == pk5Var2) {
                objO2 = new e200(gozVar2, jrqVar, (byte) 0);
                wceVar2.R0(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Function0 function1 = (Function0) dfhVar;
            goz gozVar4 = gozVar2;
            gozVar3 = gozVar4;
            gh5 gh5VarK = szr.K(1331960606, wceVar2, new o5w(jrqVar, gozVar4, j200Var2, k200Var, (byte) 4));
            boolean z7 = i4 == 256;
            Object objO3 = wceVar2.o0();
            if (z7 || objO3 == pk5Var2) {
                b2 = 0;
                objO3 = new Function1() { // from class: f200
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        byte b3 = b2;
                        goz gozVar5 = gozVar3;
                        g99 g99Var = (g99) obj3;
                        switch (b3) {
                            case 0:
                                g99Var.getClass();
                                gozVar5.a.invoke(new qsz(g99Var.d));
                                break;
                            default:
                                g99Var.getClass();
                                gozVar5.a.invoke(new msz(g99Var.d));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO3);
            } else {
                b2 = 0;
            }
            Function1 function2 = (Function1) objO3;
            if (i4 == 256) {
                b2 = 1;
            }
            Object objO4 = wceVar2.o0();
            if (b2 != 0 || objO4 == pk5Var2) {
                z2 = true;
                final char c = 1 == true ? 1 : 0;
                objO4 = new Function1() { // from class: f200
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        byte b3 = c;
                        goz gozVar5 = gozVar3;
                        g99 g99Var = (g99) obj3;
                        switch (b3) {
                            case 0:
                                g99Var.getClass();
                                gozVar5.a.invoke(new qsz(g99Var.d));
                                break;
                            default:
                                g99Var.getClass();
                                gozVar5.a.invoke(new msz(g99Var.d));
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar2.R0(objO4);
            } else {
                z2 = true;
            }
            u8o.f(h99Var, function0, function1, o7lVarH0, o7lVarC, gh5VarK, function2, (Function1) objO4, null, null, f5, wceVar2, 196608, 768);
            wceVar = wceVar2;
            wceVar.w(z2);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0((Object) l200Var, (Object) jrqVar, (Object) gozVar3, (Object) oxzVar, z, o7lVar, i, (byte) 9);
        }
    }

    public static final void M(qg20 qg20Var, rk5 rk5Var, int i) {
        pk5 pk5Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-366904152);
        byte b2 = 2;
        int i2 = (wceVar.h(qg20Var) ? 4 : 2) | i;
        byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) wceVar.n(bx9Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = isg.y(h.b, wceVar);
                wceVar.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            boolean zH = wceVar.h((Context) wceVar.n(bx9Var));
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var2) {
                HashMap map = new HashMap();
                map.put(tiq.c.a, 144179200);
                ln1.F(!false);
                qo8.a("bufferForPlaybackMs", 0, 0, "0");
                qo8.a("bufferForPlaybackAfterRebufferMs", 0, 0, "0");
                qo8.a("minBufferMs", 0, 0, "bufferForPlaybackMs");
                qo8.a("minBufferMs", 0, 0, "bufferForPlaybackAfterRebufferMs");
                qo8.a("maxBufferMs", Level.TRACE_INT, 0, "minBufferMs");
                ln1.F(!false);
                pk5Var = pk5Var2;
                qo8 qo8Var = new qo8(new m13(), 0, 0, Level.TRACE_INT, Level.TRACE_INT, 0, 0, 0, 0, false, map);
                Uri uri = Uri.parse("https://assets.mostpaths.com/mediaconvert-test/2024-07-26-2_0-flyover-test-3dflyover-test-2_0.m3u8");
                x1b x1bVar = new x1b(context);
                ln1.F(!x1bVar.m);
                x1bVar.e = new mp8(qo8Var, b2);
                m2b m2bVarA = x1bVar.a();
                s5d s5dVar = new s5d((byte) 1);
                ofg ofgVar = sfg.c;
                cqs cqsVar = cqs.f;
                List list = Collections.EMPTY_LIST;
                ofg ofgVar2 = sfg.c;
                m2bVarA.J(new hqk("", new bqk(s5dVar), uri != null ? new eqk(uri, null, null, list, cqs.f, -9223372036854775807L) : null, new dqk(new cqk()), pqk.C, fqk.a));
                ii20 ii20Var = qg20Var.b;
                ii20Var.getClass();
                int i3 = pg20.a[ii20Var.ordinal()];
                if (i3 == 1) {
                    b2 = 0;
                } else if (i3 == 2) {
                    b2 = 1;
                } else if (i3 != 3) {
                    k530.a();
                    return;
                }
                m2bVarA.N(b2);
                m2bVarA.M(true);
                m2bVarA.R(0.0f);
                m2bVarA.C();
                m2bVarA.m.a(new og20());
                objO1 = new q3j(m2bVarA, to6Var);
                wceVar.R0(objO1);
            } else {
                pk5Var = pk5Var2;
            }
            q3j q3jVar = (q3j) objO1;
            boolean zH2 = wceVar.h(q3jVar);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                objO2 = new nsi(q3jVar, b3);
                wceVar.R0(objO2);
            }
            szr.b((Function1) objO2, null, null, wceVar, 0, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xj00(qg20Var, i, (byte) 11);
        }
    }

    public static final void N(lz20 lz20Var, o7l o7lVar, rk5 rk5Var, int i) {
        lz20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1032046485);
        int i2 = (wceVar.h(lz20Var) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
            b(lz20Var, wceVar, i2 & 14);
            E(lz20Var.c, wceVar, 0);
            a(lz20Var.d, lz20Var.e, lz20Var.f, wceVar, 0);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(lz20Var, o7lVar, i, (byte) 28);
        }
    }

    public static final void O(long j, zsq zsqVar) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(0);
        zsqVar.invoke(motionEventObtain);
        motionEventObtain.recycle();
    }

    public static final Object P(hvq hvqVar, String str, yk6 yk6Var) {
        Object objB = hvqVar.b(str, new gl00((byte) 3), yk6Var);
        return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
    }

    public static int[] Q(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i = iIndexOf5 + 2;
        if (i < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static boolean R(double d, String str) {
        int i;
        int iRotateLeft;
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        int length = bytes.length;
        if (length >= 16) {
            e610 e610Var = f610.c;
            int iM0 = 606290984;
            int iM1 = 1640531535;
            i = 0;
            int iM2 = 0;
            int iM3 = -2048144777;
            while (i <= length - 16) {
                iM0 = mbj.m0(iM0, mbj.k0(i, bytes));
                iM3 = mbj.m0(iM3, mbj.k0(i + 4, bytes));
                iM2 = mbj.m0(iM2, mbj.k0(i + 8, bytes));
                iM1 = mbj.m0(iM1, mbj.k0(i + 12, bytes));
                i += 16;
            }
            iRotateLeft = Integer.rotateLeft(iM1, 18) + Integer.rotateLeft(iM2, 12) + Integer.rotateLeft(iM3, 7) + Integer.rotateLeft(iM0, 1);
        } else {
            e610 e610Var2 = f610.c;
            i = 0;
            iRotateLeft = 374761393;
        }
        e610 e610Var3 = f610.c;
        int iRotateLeft2 = iRotateLeft + length;
        while (i <= length - 4) {
            iRotateLeft2 = 668265263 * Integer.rotateLeft((mbj.k0(i, bytes) * (-1028477379)) + iRotateLeft2, 17);
            i += 4;
        }
        while (i < length) {
            iRotateLeft2 = (-1640531535) * Integer.rotateLeft(((bytes[i] & 255) * 374761393) + iRotateLeft2, 11);
            i++;
        }
        int i2 = ((iRotateLeft2 >>> 15) ^ iRotateLeft2) * (-2048144777);
        int i3 = (i2 ^ (i2 >>> 13)) * (-1028477379);
        long j = ((long) (i3 ^ (i3 >>> 16))) & 4294967295L;
        k610 k610Var = l610.c;
        return bty.d(Long.remainderUnsigned(j * 31, 1000000L)) / 1000000.0d < d;
    }

    public static final al0 S(String str) {
        al0 al0VarD0;
        k50 k50Var = y50.Companion;
        if (str == null) {
            str = "";
        }
        k50Var.getClass();
        y50 y50VarB = k50.b(str);
        return (y50VarB == null || (al0VarD0 = d0(y50VarB)) == null) ? al0.Unknown : al0VarD0;
    }

    public static final void T(Fragment fragment) {
        Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").addFlags(268435456).putExtra("android.provider.extra.APP_PACKAGE", fragment.requireActivity().getPackageName());
        intentPutExtra.getClass();
        fragment.startActivity(intentPutExtra);
    }

    public static Intent U(Context context, long j, long j2, long j3) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) RecordingShareActivity.class);
        intent.putExtra("this is the remote id key", j);
        intent.putExtra("this is the local id key", j2);
        intent.putExtra("this is the preselected photo id key", j3);
        intent.putExtra("this is the new recording key", false);
        return intent;
    }

    public static Point V(ArrayList arrayList, double d) {
        Object objPrevious;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((f9m) objPrevious).c > d);
        f9m f9mVar = (f9m) objPrevious;
        if (f9mVar == null) {
            f9m f9mVar2 = (f9m) CollectionsKt.firstOrNull(arrayList);
            if (f9mVar2 != null) {
                return tsi.R(f9mVar2.a);
            }
            return null;
        }
        double dB = ixr.b((d - f9mVar.c) / f9mVar.d, 0.0d, 1.0d);
        vie vieVar = f9mVar.a;
        double d2 = vieVar.c;
        vie vieVar2 = f9mVar.b;
        double dA = phd.a(vieVar2.c, d2, dB, d2);
        double d3 = vieVar.b;
        return Point.fromLngLat(dA, phd.a(vieVar2.b, d3, dB, d3));
    }

    public static final void W(ekw ekwVar, dr1 dr1Var, int i) {
        while (true) {
            int i2 = ekwVar.v;
            if (i > i2 && i < ekwVar.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            ekwVar.T();
            if (ekwVar.C(ekwVar.v)) {
                dr1Var.q();
            }
            ekwVar.i();
        }
    }

    public static final String X(v710 v710Var) {
        if (v710Var == null) {
            return "";
        }
        if ((v710Var instanceof q710) || (v710Var instanceof t710)) {
            return "created_at DESC";
        }
        if (v710Var instanceof u710) {
            return "created_at ASC";
        }
        if (v710Var instanceof r710) {
            return "rating DESC,  created_at DESC";
        }
        return v710Var instanceof s710 ? "rating ASC, created_at DESC" : "";
    }

    public static String Y(StringBuilder sb, int i, int i2) {
        int i3;
        int iLastIndexOf;
        if (i >= i2) {
            return sb.toString();
        }
        if (sb.charAt(i) == '/') {
            i++;
        }
        int i4 = i;
        int i5 = i4;
        while (i4 <= i2) {
            if (i4 == i2) {
                i3 = i4;
            } else if (sb.charAt(i4) == '/') {
                i3 = i4 + 1;
            } else {
                i4++;
            }
            int i6 = i5 + 1;
            if (i4 == i6 && sb.charAt(i5) == '.') {
                sb.delete(i5, i3);
                i2 -= i3 - i5;
            } else {
                if (i4 == i5 + 2 && sb.charAt(i5) == '.' && sb.charAt(i6) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i5 - 2) + 1;
                    int i7 = iLastIndexOf > i ? iLastIndexOf : i;
                    sb.delete(i7, i3);
                    i2 -= i3 - i7;
                } else {
                    iLastIndexOf = i4 + 1;
                }
                i5 = iLastIndexOf;
            }
            i4 = i5;
        }
        return sb.toString();
    }

    public static String Z(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrQ = Q(str2);
        if (iArrQ[0] != -1) {
            sb.append(str2);
            Y(sb, iArrQ[1], iArrQ[2]);
            return sb.toString();
        }
        int[] iArrQ2 = Q(str);
        if (iArrQ[3] == 0) {
            sb.append((CharSequence) str, 0, iArrQ2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrQ[2] == 0) {
            sb.append((CharSequence) str, 0, iArrQ2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i = iArrQ[1];
        if (i != 0) {
            int i2 = iArrQ2[0] + 1;
            sb.append((CharSequence) str, 0, i2);
            sb.append(str2);
            return Y(sb, iArrQ[1] + i2, i2 + iArrQ[2]);
        }
        if (str2.charAt(i) == '/') {
            sb.append((CharSequence) str, 0, iArrQ2[1]);
            sb.append(str2);
            int i3 = iArrQ2[1];
            return Y(sb, i3, iArrQ[2] + i3);
        }
        int i4 = iArrQ2[0] + 2;
        int i5 = iArrQ2[1];
        if (i4 >= i5 || i5 != iArrQ2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrQ2[2] - 1);
            int i6 = iLastIndexOf == -1 ? iArrQ2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i6);
            sb.append(str2);
            return Y(sb, iArrQ2[1], i6 + iArrQ[2]);
        }
        sb.append((CharSequence) str, 0, i5);
        sb.append('/');
        sb.append(str2);
        int i7 = iArrQ2[1];
        return Y(sb, i7, iArrQ[2] + i7 + 1);
    }

    public static final void a(bgy bgyVar, xxq xxqVar, vrx vrxVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1282875972);
        int i2 = (wceVar.h(bgyVar) ? 4 : 2) | i | (wceVar.h(xxqVar) ? 32 : 16) | (wceVar.h(vrxVar) ? 256 : 128);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            c5q.g(null, new j42(y29.E, true, new e42(jy9.p, b2)), al6.f, null, 0, 0, szr.K(-281581641, wceVar, new htz(bgyVar, xxqVar, vrxVar, (byte) 8)), wceVar, 1573248, 57);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iu20(bgyVar, xxqVar, vrxVar, i, (byte) 3);
        }
    }

    public static Uri a0(String str, String str2) {
        return Uri.parse(Z(str, str2));
    }

    public static final void b(lz20 lz20Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(200741338);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lz20Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            x8g x8gVar = lz20Var.b;
            m8g m8gVar = m8g.Small;
            mx8 mx8Var = zfx.a;
            ofjVar.o(x8gVar, null, null, m8gVar, l29.d, wceVar, 3120, 4);
            vlf.u.y(lz20Var.a, null, null, null, riy.Size200, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(lz20Var, i, (byte) 7);
        }
    }

    public static final void b0(msq msqVar, long j, zsq zsqVar) {
        f0(msqVar, j, zsqVar, true);
    }

    public static final void c(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1103948711);
        if (wceVar.t0(i & 1, i != 0)) {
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            zfx.b.getClass();
            jy9Var.F(phw.o(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.D, 7), 88.0f, 22.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.o(l7lVar, 48.0f, 12.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 7);
        }
    }

    public static ArrayList c0(List list) {
        list.getClass();
        List<Pair> listV0 = CollectionsKt.V0(list);
        ArrayList arrayList = new ArrayList(jz4.q(10, listV0));
        double d = 0.0d;
        for (Pair pair : listV0) {
            vie vieVar = (vie) pair.b;
            vie vieVar2 = (vie) pair.c;
            double dB = vieVar.b(vieVar2) / 0.001d;
            n3l n3lVar = vieVar.d;
            n3l n3lVar2 = vieVar2.d;
            n3l n3lVar3 = (n3lVar == null || n3lVar2 == null) ? null : new n3l(n3lVar2.a - n3lVar.a);
            double dSqrt = Math.sqrt(Math.pow(n3lVar3 != null ? n3lVar3.a : 0.0d, 2.0d) + Math.pow(dB, 2.0d));
            f9m f9mVar = new f9m(vieVar, vieVar2, d, dSqrt);
            d += dSqrt;
            arrayList.add(f9mVar);
        }
        return arrayList;
    }

    public static final void d(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-48033744);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarH0 = ut3.H0(l7l.b, 0.0f, y29.G, 1);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            c(wceVar, 0);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
            c(wceVar, 0);
            if (0.5f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar, new uvh(0.5f <= Float.MAX_VALUE ? 0.5f : Float.MAX_VALUE, true));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 6);
        }
    }

    public static final al0 d0(y50 y50Var) {
        y50Var.getClass();
        switch (opj.a[y50Var.ordinal()]) {
            case 1:
                return al0.QazaqTourv2;
            case 2:
                return al0.Satellite;
            case 3:
                return al0.Terrain;
            case 4:
                return al0.Road;
            case 5:
                return al0.Worldtopo;
            case 6:
                return al0.Topo;
            case 7:
                return al0.Osm;
            case 8:
                return al0.Ocm;
            case 9:
                return al0.IgnPlan;
            case 10:
                return al0.IgnScan25;
            case 11:
                return al0.BritishOs;
            default:
                k530.a();
                return null;
        }
    }

    public static final void e(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1156709481);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            zfx.b.getClass();
            rj3.a(phw.g(yg8.n(ut3.J0(o7lVarE, 0.0f, y29.I, 0.0f, 0.0f, 13), hz8.d.d(wceVar), bb20.k), 1.0f), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 15);
        }
    }

    public static final void e0(msq msqVar, long j, d81 d81Var) {
        f0(msqVar, j, d81Var, false);
    }

    public static final void f(jrq jrqVar, goz gozVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(566533192);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(jrqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(gozVar) : wceVar.j(gozVar) ? 32 : 16;
        }
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2;
            vlf vlfVar = vlf.j;
            o7l o7lVarT = e78.T(l7l.b, "trail_details_expand_map_button");
            mx8 mx8Var = mx8.a;
            dx8 dx8Var = dx8.z;
            y7g y7gVar = y7g.b;
            a8g a8gVar = a8g.SMALL;
            String strD0 = uq50.d0(wceVar, R.string.trail_details_expand_static_map_label);
            String strD1 = uq50.d0(wceVar, R.string.trail_details_expand_static_map_label);
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32 || ((i3 & 64) != 0 && wceVar.j(gozVar)));
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new e200(gozVar, jrqVar, b2);
                wceVar.R0(objO0);
            }
            vlfVar.x(dx8Var, strD0, strD1, o7lVarT, false, a8gVar, null, y7gVar, (Function0) objO0, wceVar, 12782592, 80);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lux(jrqVar, gozVar, i, (byte) 9);
        }
    }

    public static final void f0(msq msqVar, long j, Function1 function1, boolean z) {
        MotionEvent motionEventA = msqVar.a();
        if (motionEventA == null) {
            k530.l("The PointerEvent receiver cannot have a null MotionEvent.");
            return;
        }
        int action = motionEventA.getAction();
        if (z) {
            motionEventA.setAction(3);
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        motionEventA.offsetLocation(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
        function1.invoke(motionEventA);
        motionEventA.offsetLocation(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        motionEventA.setAction(action);
    }

    public static final void g(final bgy bgyVar, o7l o7lVar, rk5 rk5Var, final int i) {
        final byte b2;
        final o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1498756091);
        int i2 = (wceVar.h(bgyVar) ? 4 : 2) | i | 48;
        final byte b3 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            final l7l l7lVar = l7l.b;
            if (bgyVar == null) {
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2(bgyVar, l7lVar, i, b3) { // from class: jz20
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ bgy c;
                        public final /* synthetic */ o7l d;

                        {
                            this.b = b3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b4 = this.b;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    t2j.g(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                                default:
                                    t2j.g(this.c, this.d, rk5Var2, p45.i0(1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            hx8 hx8Var = hx8.i;
            m8g m8gVar = m8g.ExtraSmall;
            o29 o29Var = o29.d;
            ofjVar.o(hx8Var, "", null, m8gVar, o29Var, wceVar, 3120, 4);
            vlf vlfVar = vlf.u;
            cpy cpyVar = bgyVar.a;
            uiy uiyVar = uiy.Size100;
            b2 = 1;
            vlfVar.I(cpyVar, null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            vlfVar.I(new apy(" / "), null, null, r29.d, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            vlfVar.I(bgyVar.b, null, null, o29Var, uiyVar, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            b2 = 1;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new Function2(bgyVar, o7lVar2, i, b2) { // from class: jz20
                public final /* synthetic */ byte b;
                public final /* synthetic */ bgy c;
                public final /* synthetic */ o7l d;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = this.b;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            t2j.g(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                        default:
                            t2j.g(this.c, this.d, rk5Var2, p45.i0(1));
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-315260342);
        if (wceVar.t0(i & 1, i != 0)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), 0.0f, 80.0f, 1);
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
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
            o7l o7lVarG = phw.g(phw.r(l7lVar, 60.0f), 44.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarG);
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
            l3j.h(k2j.NEUTRAL_400, wceVar, 6);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hpg(i, (byte) 25);
        }
    }

    public static int h0(int i, rd50 rd50Var) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return rd50Var.t() + 1;
            case 7:
                return rd50Var.x() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    public static final void i(rrx rrxVar, apy apyVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1520659974);
        int i2 = i | (wceVar.f(rrxVar.ordinal()) ? 4 : 2) | (wceVar.h(apyVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            x8g icon$overlays_ui = rrxVar.getIcon$overlays_ui();
            mx8 mx8Var = zfx.a;
            ofjVar.o(icon$overlays_ui, "Moon Phase Icon", null, null, l29.d, wceVar, 48, 12);
            vlf.u.I(apyVar, null, null, o29.d, null, 0, 0, null, null, null, wceVar, (i2 >> 3) & 14, 0, 1014);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) rrxVar, (Object) apyVar, (Object) o7lVar, i, (byte) 22);
        }
    }

    public static boolean i0(rd50 rd50Var, u5d u5dVar, int i, s5d s5dVar) {
        long jB = rd50Var.B();
        long j = jB >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        long j2 = jB >> 12;
        long j3 = jB >> 8;
        long j4 = jB >> 4;
        long j5 = jB >> 1;
        long j6 = jB & 1;
        int i2 = (int) (j4 & 15);
        if (i2 <= 7) {
            if (i2 != u5dVar.g - 1) {
                return false;
            }
        } else if (i2 > 10 || u5dVar.g != 2) {
            return false;
        }
        int i3 = (int) (j5 & 7);
        if (!(i3 == 0 || i3 == u5dVar.i) || j6 == 1) {
            return false;
        }
        try {
            long jD = rd50Var.D();
            if (!z) {
                jD *= (long) u5dVar.b;
            }
            s5dVar.b = jD;
            int iH0 = h0((int) (j2 & 15), rd50Var);
            if (iH0 == -1 || iH0 > u5dVar.b) {
                return false;
            }
            int i4 = u5dVar.e;
            int i5 = (int) (j3 & 15);
            if (i5 != 0) {
                if (i5 <= 11) {
                    if (i5 != u5dVar.f) {
                        return false;
                    }
                } else if (i5 != 12) {
                    if (i5 > 14) {
                        return false;
                    }
                    int iX = rd50Var.x();
                    if (i5 == 14) {
                        iX *= 10;
                    }
                    if (iX != i4) {
                        return false;
                    }
                } else if (rd50Var.t() * 1000 != i4) {
                    return false;
                }
            }
            int iT = rd50Var.t();
            int i6 = rd50Var.b;
            byte[] bArr = rd50Var.a;
            int i7 = i6 - 1;
            int i8 = 0;
            for (int i9 = rd50Var.b; i9 < i7; i9++) {
                i8 = vi50.m[i8 ^ (bArr[i9] & 255)];
            }
            int i10 = vi50.a;
            return iT == i8;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static final void j(bpy bpyVar, x8g x8gVar, Function0 function0, jrq jrqVar, goz gozVar, k200 k200Var, o7l o7lVar, e9g e9gVar, rk5 rk5Var, int i, int i2) {
        int i3;
        x8g x8gVar2;
        e9g e9gVar2 = e9gVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2053560612);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            x8gVar2 = x8gVar;
            i3 |= wceVar.h(x8gVar2) ? 32 : 16;
        } else {
            x8gVar2 = x8gVar;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(jrqVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? wceVar.h(gozVar) : wceVar.j(gozVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= (262144 & i) == 0 ? wceVar.h(k200Var) : wceVar.j(k200Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i3 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i2 & 128;
        int i5 = 12582912;
        if (i4 != 0) {
            i3 |= i5;
        } else if ((12582912 & i) == 0) {
            i5 = (16777216 & i) == 0 ? wceVar.h(e9gVar2) : wceVar.j(e9gVar2) ? 8388608 : 4194304;
            i3 |= i5;
        }
        if (wceVar.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            if (i4 != 0) {
                e9gVar2 = c9g.b;
            }
            e9g e9gVar3 = e9gVar2;
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.m;
            o7l o7lVarE0 = ut3.E0(phw.e(o7lVar, 1.0f), k200Var.b);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE0);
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
            jy9.r.A(bpyVar, bpyVar, function0, null, xp3.SMALL, false, e9gVar3, x8gVar2, 0, 0, wceVar, (i3 & 14) | 24576 | ((i3 << 3) & SyslogConstants.LOG_ALERT) | (i3 & 896) | (29360128 & i3) | ((i3 << 21) & 234881024), 3688);
            f(jrqVar, gozVar, wceVar, (i3 >> 9) & 126);
            wceVar.w(true);
            e9gVar2 = e9gVar3;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q94(bpyVar, x8gVar, function0, jrqVar, gozVar, k200Var, o7lVar, e9gVar2, i, i2);
        }
    }

    public static final void k(r3c r3cVar, Function0 function0, vi7 vi7Var, rk5 rk5Var, int i) {
        r3cVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1502029810);
        int i2 = i | (wceVar.j(r3cVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(vi7Var) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = !r3cVar.n.c();
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zI = ((i2 & 896) == 256) | wceVar.i(z) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zI || objO0 == qk5.a) {
                q93 q93Var = new q93(z, (Object) vi7Var, (Object) function0, (Continuation) null, (byte) 16);
                wceVar.R0(q93Var);
                objO0 = q93Var;
            }
            isg.k(wceVar, boolValueOf, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) r3cVar, (Object) function0, (Object) vi7Var, i, (byte) 26);
        }
    }

    public static final void l(fbq fbqVar, rdq rdqVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, Function1 function4, Function1 function5, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        fbq fbqVar2 = fbqVar;
        tfg tfgVar = fbqVar2.b;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2043527858);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(fbqVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(rdqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.j(function5) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            qbx qbxVarS = z7j.S(wceVar2, tfgVar.b.size());
            jaq jaqVar = (jaq) tfgVar.b.get(qbxVarS.a.p());
            Long lValueOf = Long.valueOf(jaqVar.a);
            boolean zH = ((i3 & 3670016) == 1048576) | wceVar2.h(jaqVar);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new cbq(function4, jaqVar, null, (byte) 0);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, lValueOf, (Function2) objO0);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            String strD0 = uq50.d0(wceVar2, R.string.photo_story_accessibility_previous_photo);
            String strD1 = uq50.d0(wceVar2, R.string.photo_story_accessibility_next_photo);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            kqf kqfVar = new kqf(function5, jaqVar, fbqVar2, qbxVarS, function0, uhlVar, function2, function3);
            fbqVar2 = fbqVar2;
            byte b2 = 6;
            vzd.j(qbxVarS, function0, strD0, strD1, o7lVarD, 0L, true, false, szr.K(-1111407736, wceVar2, kqfVar), szr.K(-2135441066, wceVar2, new nb((Object) fbqVar2, (Object) rdqVar, (Object) function1, (byte) 16)), wceVar2, ((i3 >> 6) & SyslogConstants.LOG_ALERT) | 806903808, 416);
            wceVar = wceVar2;
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar.F0(1874877711);
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new vyp(uhlVar, b2);
                    wceVar.R0(objO2);
                }
                s2j.r((Function0) objO2, wceVar, 6);
                wceVar.w(false);
            } else {
                wceVar.F0(1874970928);
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(fbqVar2, rdqVar, function1, function0, function2, function3, function4, function5, i);
        }
    }

    public static final void m(hbq hbqVar, rdq rdqVar, Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        boolean z;
        l7l l7lVar;
        hbqVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1155268726);
        int i2 = i | (wceVar2.h(hbqVar) ? 4 : 2) | (wceVar2.h(rdqVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | (wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function5) ? 8388608 : 4194304) | 100663296;
        if (wceVar2.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarN = yg8.n(phw.d(l7lVar2, 1.0f), vz4.b, bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarN);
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
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                z = false;
                wceVar2.F0(1315019870);
            } else {
                wceVar2.F0(319513203);
                if (rdqVar == null) {
                    wceVar2.F0(1314974702);
                    z = false;
                } else {
                    z = false;
                    wceVar2.F0(1314974703);
                    r2j.l(rdqVar, null, wceVar2, 0);
                }
                wceVar2.w(z);
            }
            wceVar2.w(z);
            if (hbqVar.equals(ebq.a) || hbqVar.equals(gbq.a)) {
                boolean z2 = z;
                l7lVar = l7lVar2;
                wceVar = wceVar2;
                wceVar.F0(319517832);
                wceVar.w(z2);
            } else if (hbqVar.equals(dbq.a)) {
                wceVar2.F0(319519395);
                boolean z3 = z;
                wceVar = wceVar2;
                l7lVar = l7lVar2;
                dl5.t(function1, phw.d(l7lVar2, 1.0f), null, null, null, null, 0L, null, wceVar, ((i2 >> 9) & 14) | 48, 252);
                wceVar.w(z3);
            } else {
                boolean z4 = z;
                l7lVar = l7lVar2;
                wceVar = wceVar2;
                if (!(hbqVar instanceof fbq)) {
                    throw yjx.p(wceVar, 319515728, z4);
                }
                wceVar.F0(319525173);
                fbq fbqVar = (fbq) hbqVar;
                boolean z5 = (i2 & SyslogConstants.LOG_ALERT) == 32 ? true : z4;
                Object objO1 = wceVar.o0();
                if (z5 || objO1 == pk5Var) {
                    objO1 = new agm((Object) rdqVar, (Object) uhlVar, (byte) 25);
                    wceVar.R0(objO1);
                }
                l(fbqVar, rdqVar, (Function1) objO1, function0, function2, function3, function4, function5, wceVar, (i2 & 126) | ((i2 << 3) & 7168) | (i2 & 57344) | (i2 & 458752) | (i2 & 3670016) | (i2 & 29360128));
                wceVar.w(z4);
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
            f6sVarE.d = new rq(hbqVar, rdqVar, function0, function1, function2, function3, function4, function5, o7lVar2, i);
        }
    }

    public static final void n(gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1677843913);
        int i2 = (wceVar.j(gh5Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            gh5Var.invoke(wceVar, Integer.valueOf(i2 & 14));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ux(gh5Var, i, (byte) 21);
        }
    }

    public static final void o(xxq xxqVar, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2085280827);
        int i2 = (wceVar.h(xxqVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), ja3Var, wceVar, 48);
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
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ix8 ix8Var = ix8.h;
            m8g m8gVar = m8g.ExtraSmall;
            o29 o29Var = o29.d;
            ofjVar.o(ix8Var, "", null, m8gVar, o29Var, wceVar, 3120, 4);
            vlf.u.I(xxqVar.a, null, null, o29Var, uiy.Size100, 0, 1, null, null, null, wceVar, 1597440, 0, 934);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(xxqVar, o7lVar2, i, (byte) 29);
        }
    }

    public static final void p(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(699340798);
        if (wceVar.t0(i & 1, i != 0)) {
            for (int i2 = 0; i2 < 4; i2++) {
                chg.v.p(rgr.a, wceVar, 0);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 19);
        }
    }

    public static final void q(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2127557005);
        if (wceVar.t0(i & 1, i != 0)) {
            chg.v.p(phw.g(phw.e(ut3.F0(l7l.b, 32.0f), 1.0f), 227.0f), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 16);
        }
    }

    public static final void r(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1245484034);
        if (wceVar.t0(i & 1, i != 0)) {
            chg.v.p(phw.g(phw.e(ut3.G0(l7l.b, 24.0f, 32.0f), 0.5f), 50.0f), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 18);
        }
    }

    public static final void s(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1575240012);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 0);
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
            t(wceVar, 0);
            r(wceVar, 0);
            o7l o7lVarV = szr.V(l7lVar, szr.L(wceVar), 14);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            o7lVar = l7lVar;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarV);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            q(wceVar, 0);
            a3j.m(ut3.M(2, 24.0f, 0.0f), new e0g(jy9.p), 0, null, hj30.e, wceVar, 196662, 24);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 22);
        }
    }

    public static final void t(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(547619872);
        if (wceVar.t0(i & 1, i != 0)) {
            chg.v.p(phw.g(phw.e(ut3.H0(l7l.b, 24.0f, 0.0f, 2), 1.0f), 50.0f), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 17);
        }
    }

    public static final void u(ztb ztbVar, s6w s6wVar, Function0 function0, w5x w5xVar, bfo bfoVar, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function1 function6, Function0 function7, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        w5x w5xVar2;
        Function1 function8;
        o7l o7lVar2;
        ffp ffpVarJ0;
        ztbVar.getClass();
        function0.getClass();
        w5xVar.getClass();
        bfoVar.getClass();
        function1.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1385752893);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ztbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(s6wVar) : wceVar.j(s6wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            w5xVar2 = w5xVar;
            i2 |= wceVar.h(w5xVar2) ? 2048 : 1024;
        } else {
            w5xVar2 = w5xVar;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? wceVar.h(bfoVar) : wceVar.j(bfoVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function8 = function1;
            i2 |= wceVar.j(function8) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function8 = function1;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.j(function3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar.j(function4) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar.j(function5) ? 536870912 : 268435456;
        }
        int i3 = (wceVar.j(function6) ? 4 : 2) | (wceVar.j(function7) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 147) == 146) ? false : true)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            int i4 = i2;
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
            if (ztbVar instanceof ytb) {
                wceVar.F0(-792754484);
                nh60.h((i4 >> 6) & 14, wceVar, fk3.a.a(l7lVar, jy9.g), function0);
                wceVar.w(false);
            } else {
                if (!(ztbVar instanceof xtb)) {
                    throw yjx.p(wceVar, -718310635, false);
                }
                wceVar.F0(-792459085);
                vrb vrbVar = (vrb) w5xVar2.getValue();
                if (vrbVar == null) {
                    wceVar.F0(-792269862);
                    wceVar.w(false);
                    ffpVarJ0 = null;
                } else {
                    wceVar.F0(-718293753);
                    ffpVarJ0 = lwi.j0(vrbVar, (Context) wceVar.n(AndroidCompositionLocals_androidKt.b), ma4.Subtle);
                    wceVar.w(false);
                }
                float fFloatValue = ((Number) function6.invoke(Float.valueOf(s6wVar.d()))).floatValue();
                boolean z = (i4 & SyslogConstants.LOG_ALERT) == 32 || ((i4 & 64) != 0 && wceVar.j(s6wVar));
                Object objO0 = wceVar.o0();
                if (z || objO0 == qk5.a) {
                    objO0 = new fc4(s6wVar, (byte) 10);
                    wceVar.R0(objO0);
                }
                bfo bfoVar2 = bfo.e;
                int i5 = i4 >> 9;
                fti.l(bfoVar, ffpVarJ0, function8, function2, function3, function4, function5, function7, fFloatValue, (Function0) objO0, null, wceVar, (i5 & 896) | ((i4 >> 12) & 14) | (i5 & 7168) | (57344 & i5) | (458752 & i5) | (i5 & 3670016) | ((i3 << 18) & 29360128));
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nct(ztbVar, s6wVar, function0, w5xVar, bfoVar, function1, function2, function3, function4, function5, function6, function7, o7lVar2, i);
        }
    }

    public static final void v(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1831537677);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            function1 = function0;
            syi.i(function1, null, v5g.f, v5g.g, wceVar, (i3 & 14) | 27696, 4);
            o7lVar = l7l.b;
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ru7(function1, o7lVar, i, (byte) 3);
        }
    }

    public static final void w(ce30 ce30Var, cpy cpyVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        ce30Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(181732341);
        int i2 = (wceVar.h(ce30Var) ? 4 : 2) | i | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            bx9 bx9Var = lm5.h;
            isg.b(bx9Var.a(new m39(((j39) wceVar.n(bx9Var)).b(), 1.0f)), szr.K(1471035189, wceVar, new kyv(ce30Var, cpyVar, o7lVar, gh5Var)), wceVar, 56);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kyv(ce30Var, cpyVar, o7lVar, gh5Var, i);
        }
    }

    public static final void x(apy apyVar, xow xowVar, i1r i1rVar, Function0 function0, o7l o7lVar, Function1 function1, rk5 rk5Var, int i) {
        xowVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-714296090);
        int i2 = i | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.f(xowVar.ordinal()) ? 32 : 16) | (wceVar.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            boolean z = xowVar == xow.Offline;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new kqv((byte) 25);
                wceVar.R0(objO0);
            }
            int i3 = i2 << 6;
            tsi.h(z, (Function0) objO0, o7lVar, false, i1rVar, null, null, function1, wceVar, (57344 & i3) | 432 | (i3 & 29360128), SyslogConstants.LOG_AUDIT);
            if (uow.a[xowVar.ordinal()] == 1) {
                wceVar.F0(1968702040);
                e3o e3oVar = e3o.u;
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                bx8 bx8Var = bx8.I;
                c39 c39Var = c39.LONG;
                bpy bpyVar = new bpy(R.string.localization_failed_retry_button);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new kqv((byte) 26);
                    wceVar.R0(objO1);
                }
                e3oVar.g(apyVar, (Function0) objO1, o7lVar, c39Var, bx8Var, a9g.b, bpyVar, null, null, function0, null, false, wceVar, (i2 & 14) | 200112 | ((i2 << 18) & 1879048192), 0, 3456);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(756254794);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new row(apyVar, xowVar, i1rVar, function0, o7lVar, function1, i, (byte) 0);
        }
    }

    public static final void y(jrq jrqVar, goz gozVar, j200 j200Var, k200 k200Var, o7l o7lVar, rk5 rk5Var, int i) {
        k200 k200Var2;
        o7l o7lVar2;
        wce wceVar;
        boolean z;
        e9g e9gVar;
        jrq jrqVar2 = jrqVar;
        goz gozVar2 = gozVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1767676554);
        int i2 = i | (wceVar2.h(jrqVar2) ? 4 : 2) | (wceVar2.h(gozVar2) ? 32 : 16) | (wceVar2.h(j200Var) ? 256 : 128) | (wceVar2.j(k200Var) ? 2048 : 1024) | (wceVar2.h(o7lVar) ? 16384 : 8192);
        byte b2 = 0;
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z2 = j200Var instanceof i200;
            pk5 pk5Var = qk5.a;
            if (z2) {
                bpy bpyVarH = yjx.h(-257906449, R.string.trail_details_on_trail_directions_cta, wceVar2);
                i200 i200Var = (i200) j200Var;
                x8g x8gVar = i200Var.a;
                e9g e9gVar2 = i200Var.b;
                z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar2.o0();
                if (z || objO0 == pk5Var) {
                    e9gVar = e9gVar2;
                    zwz zwzVar = new zwz(0, gozVar2, goz.class, "onOnTrailDirectionsClick", "onOnTrailDirectionsClick()V", 0, (byte) 10);
                    wceVar2.R0(zwzVar);
                    objO0 = zwzVar;
                } else {
                    e9gVar = e9gVar2;
                }
                int i3 = i2 << 6;
                wceVar = wceVar2;
                o7lVar2 = o7lVar;
                j(bpyVarH, x8gVar, (Function0) ((dfh) objO0), jrqVar2, gozVar, k200Var, o7lVar2, e9gVar, wceVar, ((i2 << 9) & 64512) | 262144 | (i3 & 458752) | (i3 & 3670016), 0);
                wceVar.w(false);
                jrqVar2 = jrqVar;
                gozVar2 = gozVar;
                k200Var2 = k200Var;
            } else {
                wceVar = wceVar2;
                if (j200Var.equals(g200.a)) {
                    bpy bpyVarH2 = yjx.h(2069904848, R.string.trail_details_button_text_customize_route, wceVar);
                    mx8 mx8Var = mx8.a;
                    dx8 dx8Var = dx8.s;
                    z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO1 = wceVar.o0();
                    if (z || objO1 == pk5Var) {
                        objO1 = new zwz(0, gozVar, goz.class, "onCustomizeRouteClick", "onCustomizeRouteClick()V", 0, (byte) 11);
                        wceVar.R0(objO1);
                    }
                    int i4 = i2 << 6;
                    jrqVar2 = jrqVar;
                    k200Var2 = k200Var;
                    o7lVar2 = o7lVar;
                    j(bpyVarH2, dx8Var, (Function0) ((dfh) objO1), jrqVar2, gozVar, k200Var2, o7lVar2, null, wceVar, ((i2 << 9) & 64512) | 262144 | (i4 & 458752) | (i4 & 3670016), 128);
                    gozVar2 = gozVar;
                    wceVar.w(false);
                } else {
                    jrqVar2 = jrqVar;
                    gozVar2 = gozVar;
                    k200Var2 = k200Var;
                    o7lVar2 = o7lVar;
                    if (!j200Var.equals(h200.a)) {
                        throw yjx.p(wceVar, 2069889360, false);
                    }
                    wceVar.F0(-257051500);
                    zfx.b.getClass();
                    j42 j42Var = new j42(y29.C, true, new e42(jy9.q, b2));
                    ja3 ja3Var = jy9.n;
                    o7l o7lVarE0 = ut3.E0(phw.e(o7lVar2, 1.0f), k200Var2.c);
                    idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE0);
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
                    f(jrqVar2, gozVar2, wceVar, i2 & 126);
                    wceVar.w(true);
                    wceVar.w(false);
                }
            }
        } else {
            k200Var2 = k200Var;
            o7lVar2 = o7lVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) jrqVar2, (Object) gozVar2, (Object) j200Var, (Object) k200Var2, (Object) o7lVar2, i, (byte) 7);
        }
    }

    public static final void z(srx srxVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        srxVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(845803437);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(srxVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        boolean zD = true;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            k8 k8VarZ = sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            float f = srxVar.a;
            if (f == 0.0f || f == 1.0f) {
                wceVar.F0(-1242705349);
            } else {
                wceVar.F0(1068291714);
                zD = szr.D(wceVar);
            }
            wceVar.w(false);
            b39.a(k8VarZ, zD, null, szr.K(1736028387, wceVar, new orx(srxVar, o7lVar)), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(srxVar, o7lVar, i, (byte) 29);
        }
    }

    public abstract cut g0(vz3 vz3Var, zmh zmhVar);
}
