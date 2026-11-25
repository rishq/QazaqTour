package defpackage;

import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class irm {
    public static final void a(final dpm dpmVar, final boolean z, huj hujVar, final gyi gyiVar, final Function2 function2, final boolean z2, final t6m t6mVar, final int i, final boolean z3, final Function1 function1, final npm npmVar, final t1m t1mVar, final z2f z2fVar, final boolean z4, final Function0 function0, final tfg tfgVar, final boolean z5, final boolean z6, final boolean z7, final Function0 function3, final Function1 function4, rk5 rk5Var, final int i2) {
        huj hujVar2;
        int i3;
        boolean z8;
        int i4;
        int i5;
        boolean z9;
        gyi gyiVar2;
        hujVar.getClass();
        gyiVar.getClass();
        function2.getClass();
        t6mVar.getClass();
        function1.getClass();
        npmVar.getClass();
        t1mVar.getClass();
        z2fVar.getClass();
        function0.getClass();
        tfgVar.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1435503501);
        int i6 = i2 | (wceVar.h(dpmVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.h(hujVar) ? 256 : 128) | (wceVar.j(gyiVar) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192);
        boolean zI = wceVar.i(z2);
        int i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i8 = i6 | (zI ? 131072 : 65536) | (wceVar.h(t6mVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.f(i) ? 8388608 : 4194304) | (wceVar.i(z3) ? 67108864 : 33554432) | (wceVar.j(function1) ? 536870912 : 268435456);
        int i9 = 805330944 | (wceVar.h(npmVar) ? 4 : 2) | (wceVar.f(t1mVar.ordinal()) ? 32 : 16) | (wceVar.h(z2fVar) ? 256 : 128) | (wceVar.i(z4) ? 2048 : 1024);
        if (wceVar.h(tfgVar)) {
            i7 = 131072;
        }
        int i10 = i9 | i7 | (wceVar.i(z5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.i(z6) ? 8388608 : 4194304) | (wceVar.i(z7) ? 67108864 : 33554432);
        int i11 = wceVar.j(function4) ? 4 : 2;
        if (wceVar.t0(i8 & 1, ((i8 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 3) == 2) ? false : true)) {
            uhl uhlVarD0 = ut3.d0(gyiVar.o, wceVar, 0);
            mok mokVarC = rj3.c(jy9.c, false);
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
            o7l o7lVarY = o41.Y(l7lVar);
            zfx.b.getClass();
            float f = y29.C;
            ml6.j(z2fVar, function0, ut3.J0(o7lVarY, 0.0f, f, 0.0f, 0.0f, 13), wceVar, ((i10 >> 6) & 14) | 48);
            float f2 = y29.E;
            j42 j42Var = new j42(f2, true, new b31((byte) 25));
            o7l o7lVarJ0 = ut3.J0(o41.Y(l7lVar), 0.0f, f, 0.0f, 0.0f, 13);
            x05 x05VarA = v05.a(j42Var, jy9.o, wceVar, 0);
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
            if (z4) {
                i3 = 2;
                z8 = false;
                wceVar.F0(319270155);
                wceVar.w(false);
            } else {
                wceVar.F0(319074111);
                i3 = 2;
                z8 = false;
                psg.i(npmVar.i, ut3.H0(l7lVar, f, 0.0f, 2), wceVar, 0);
                wceVar.w(false);
            }
            o7l o7lVarE = phw.e(ut3.H0(l7lVar, f2, 0.0f, i3), 1.0f);
            boolean z10 = ((i11 & 14) == 4 ? true : z8) | ((i8 & 3670016) != 1048576 ? z8 : true);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z10 || objO0 == pk5Var) {
                objO0 = new nam(function4, t6mVar, HttpConstants.CR);
                wceVar.R0(objO0);
            }
            iyi.b(((i10 >> 15) & 14) | 48 | ((i11 << 6) & 896), wceVar, tfgVar, o7lVarE, function3, (Function0) objO0, function4);
            o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), f2, 0.0f, i3);
            gti gtiVar = (gti) uhlVarD0.getValue();
            int i12 = i8 & 7168;
            boolean z11 = (i12 == 2048 || wceVar.j(gyiVar)) ? true : z8;
            Object objO1 = wceVar.o0();
            if (z11 || objO1 == pk5Var) {
                i4 = i12;
                i5 = 2048;
                z9 = true;
                gyiVar2 = gyiVar;
                tam tamVar = new tam(0, gyiVar2, gyi.class, "onCheerViewed", "onCheerViewed()V", 0, (byte) 27);
                wceVar.R0(tamVar);
                objO1 = tamVar;
            } else {
                i4 = i12;
                i5 = 2048;
                gyiVar2 = gyiVar;
                z9 = true;
            }
            dfh dfhVar = (dfh) objO1;
            boolean z12 = (i4 == i5 || wceVar.j(gyiVar2)) ? z9 : false;
            Object objO2 = wceVar.o0();
            if (z12 || objO2 == pk5Var) {
                objO2 = new tam(0, gyiVar2, gyi.class, "onAlertsCompleted", "onAlertsCompleted()V", 0, (byte) 28);
                wceVar.R0(objO2);
            }
            dfh dfhVar2 = (dfh) objO2;
            boolean z13 = (i4 == i5 || wceVar.j(gyiVar2)) ? z9 : false;
            Object objO3 = wceVar.o0();
            if (z13 || objO3 == pk5Var) {
                objO3 = new tam(0, gyiVar2, gyi.class, "onCheckInSnoozed", "onCheckInSnoozed()V", 0, (byte) 29);
                wceVar.R0(objO3);
            }
            dfh dfhVar3 = (dfh) objO3;
            boolean z14 = (i4 == i5 || wceVar.j(gyiVar2)) ? z9 : false;
            Object objO4 = wceVar.o0();
            if (z14 || objO4 == pk5Var) {
                objO4 = new hrm(0, gyiVar2, gyi.class, "onUpdateEndTimeFromCheckIn", "onUpdateEndTimeFromCheckIn()V", 0, (byte) 0);
                wceVar.R0(objO4);
            }
            dfh dfhVar4 = (dfh) objO4;
            boolean z15 = (i4 == i5 || wceVar.j(gyiVar2)) ? z9 : false;
            Object objO5 = wceVar.o0();
            if (z15 || objO5 == pk5Var) {
                ijm ijmVar = new ijm(1, gyiVar2, gyi.class, "onAlertViewed", "onAlertViewed(Lcom/alltrails/navigator/liveshare/ui/braze/LiveShareMessageType;)V", 0, (byte) 16);
                wceVar.R0(ijmVar);
                objO5 = ijmVar;
            }
            cm60.p(gtiVar, (Function0) dfhVar, (Function0) dfhVar2, (Function0) dfhVar3, (Function0) dfhVar4, (Function1) ((dfh) objO5), o7lVarH0, wceVar, 0);
            ja3 ja3Var = jy9.l;
            o7l o7lVarH1 = ut3.H0(phw.e(l7lVar, 1.0f), f2, 0.0f, 2);
            gh5 gh5VarK = szr.K(-730673840, wceVar, new mk7(npmVar, dpmVar, t1mVar, z6, z5, z7, t6mVar));
            hujVar2 = hujVar;
            gh5 gh5VarK2 = szr.K(1641423343, wceVar, new w5l(hujVar2, (byte) 10));
            boolean z16 = z9;
            gh5 gh5VarK3 = szr.K(-281446770, wceVar, new dgm(dpmVar, z, z5, npmVar, t1mVar, z3, function1, function2, z2, i));
            wceVar = wceVar;
            zi3.e(gh5VarK, gh5VarK2, gh5VarK3, o7lVarH1, ja3Var, 0.0f, false, wceVar, 25014, 96);
            wceVar.w(z16);
            wceVar.w(z16);
        } else {
            hujVar2 = hujVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final huj hujVar3 = hujVar2;
            f6sVarE.d = new Function2(z, hujVar3, gyiVar, function2, z2, t6mVar, i, z3, function1, npmVar, t1mVar, z2fVar, z4, function0, tfgVar, z5, z6, z7, function3, function4, i2) { // from class: erm
                public final /* synthetic */ boolean c;
                public final /* synthetic */ huj d;
                public final /* synthetic */ gyi e;
                public final /* synthetic */ Function2 f;
                public final /* synthetic */ boolean g;
                public final /* synthetic */ t6m h;
                public final /* synthetic */ int i;
                public final /* synthetic */ boolean j;
                public final /* synthetic */ Function1 k;
                public final /* synthetic */ npm l;
                public final /* synthetic */ t1m m;
                public final /* synthetic */ z2f n;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ Function0 p;
                public final /* synthetic */ tfg q;
                public final /* synthetic */ boolean r;
                public final /* synthetic */ boolean s;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ Function0 u;
                public final /* synthetic */ Function1 v;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(4097);
                    irm.a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final boolean b(npm npmVar, f7w f7wVar, t1m t1mVar, boolean z, boolean z2, boolean z3) {
        xom xomVar;
        npmVar.getClass();
        f7wVar.getClass();
        t1mVar.getClass();
        if (t1mVar != t1m.PreStart || (xomVar = npmVar.n) == xom.RouteDirectionsCueSheet || z2 || xomVar.isEditingWaypoint()) {
            return false;
        }
        return ((z && f7wVar == f7w.Expanded) || z3) ? false : true;
    }
}
