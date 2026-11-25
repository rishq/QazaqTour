package defpackage;

import android.content.Context;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.qazaqtour.memories.ui.interop.ShareMemoriesFragment;
import com.qazaqtour.saved.area.ui.SavedAreasFragment;
import com.qazaqtour.saved.parks.ui.SavedParksFragment;
import com.qazaqtour.saved.parks.ui.sort.SavedParksSortFragment;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class sau implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sau(e1x e1xVar) {
        this.b = (byte) 25;
        this.c = e1xVar;
    }

    /* JADX WARN: Code duplicated, block: B:205:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0280 A[Catch: all -> 0x023c, LOOP:0: B:74:0x0247->B:86:0x0280, LOOP_END, TryCatch #0 {all -> 0x023c, blocks: (B:64:0x022b, B:66:0x022f, B:68:0x0239, B:87:0x0283, B:71:0x023e, B:74:0x0247, B:76:0x0257, B:78:0x0261, B:80:0x026a, B:82:0x0275, B:83:0x0278, B:86:0x0280), top: B:201:0x022b }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j;
        long jFloatToRawIntBits;
        long jW;
        long jFloatToRawIntBits2;
        int size;
        yivVar = null;
        yivVar = null;
        yivVar = null;
        yiv yivVar = null;
        boolean z = false;
        switch (this.b) {
            case 0:
                bbu bbuVar = (bbu) this.c;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    o7l o7lVarH0 = ut3.H0(l7l.b, 0.0f, y29.D, 1);
                    bpy bpyVar = new bpy(bbuVar.a.getLabel());
                    mx8 mx8Var = zfx.a;
                    vlfVar.I(bpyVar, o7lVarH0, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 996);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                ((SaveToListBottomSheetFragment) this.c).c0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                dl5.v((bju) this.c, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                ((SavedAreasFragment) this.c).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                ((SavedParksFragment) this.c).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                ((SavedParksSortFragment) this.c).c0((rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                xmu xmuVar = (xmu) this.c;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vlf.u.I(xmuVar.b, new uvh(1.0f, true), null, null, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 1004);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 7:
                nzu nzuVar = (nzu) this.c;
                ln1.f0(nzuVar.Q0(), null, null, new mzu(nzuVar, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 8:
                rp9 rp9Var = (rp9) this.c;
                ssq ssqVar = (ssq) obj;
                ssqVar.getClass();
                ssqVar.a();
                rp9Var.b.invoke(Float.valueOf(Float.intBitsToFloat((int) (((z1o) obj2).a & 4294967295L))));
                return Unit.a;
            case 9:
                idv idvVar = (idv) this.c;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    scj.k(idvVar.c, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                scj.k((ufx) this.c, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                dls dlsVar = (dls) this.c;
                ((ssq) obj).a();
                dlsVar.b = ((z1o) obj2).a;
                return Unit.a;
            case 12:
                rgv rgvVar = (rgv) this.c;
                bjy bjyVar = (bjy) obj;
                Context context = (Context) obj2;
                Pair pairE = rgvVar.e();
                qfq.a(bjyVar, context, false, pairE != null ? (vf1) pairE.b : null, pairE != null ? (tny) pairE.c : null, rgvVar.w, new suu((Object) rgvVar, (Object) context, (byte) 14));
                return Unit.a;
            case 13:
                guh guhVar = (guh) this.c;
                guh guhVarE = ((sfl) obj).e();
                guh guhVarE2 = ((sfl) obj2).e();
                long jW2 = 0;
                if (guhVarE != null) {
                    jW = guhVar.w(guhVarE, 0L);
                    j = 4294967295L;
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW >> 32)) + ((int) (guhVarE.g() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW & 4294967295L)) + ((int) (guhVarE.g() & 4294967295L)))) & 4294967295L);
                } else {
                    j = 4294967295L;
                    jFloatToRawIntBits = 0;
                    jW = 0;
                }
                if (guhVarE2 != null) {
                    jW2 = guhVar.w(guhVarE2, 0L);
                    jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW2 & j)) + ((int) (guhVarE2.g() & j)))) & j) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jW2 >> 32)) + ((int) (guhVarE2.g() >> 32)))) << 32);
                } else {
                    jFloatToRawIntBits2 = 0;
                }
                int i = (int) (jFloatToRawIntBits & j);
                int i2 = (int) (jW & j);
                float fIntBitsToFloat = Float.intBitsToFloat(i) - Float.intBitsToFloat(i2);
                int i3 = (int) (jFloatToRawIntBits >> 32);
                int i4 = (int) (jW >> 32);
                float fIntBitsToFloat2 = Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4);
                int i5 = (int) (jFloatToRawIntBits2 & j);
                int i6 = (int) (jW2 & j);
                float fIntBitsToFloat3 = Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6);
                int i7 = (int) (jFloatToRawIntBits2 >> 32);
                int i8 = (int) (jW2 >> 32);
                float fIntBitsToFloat4 = Float.intBitsToFloat(i7) - Float.intBitsToFloat(i8);
                float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i5)) - Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6)));
                float fMax2 = Math.max(0.0f, Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i7)) - Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i8)));
                Object[] objArr = fMax >= fIntBitsToFloat * 0.5f || fMax >= fIntBitsToFloat3 * 0.5f;
                if (fMax2 < fIntBitsToFloat2 * 0.5f && fMax2 < fIntBitsToFloat4 * 0.5f) {
                    z = true;
                }
                return Integer.valueOf((objArr == true && z) ? Float.valueOf(Float.intBitsToFloat(i4)).compareTo(Float.valueOf(Float.intBitsToFloat(i8))) : Float.valueOf(Float.intBitsToFloat(i2)).compareTo(Float.valueOf(Float.intBitsToFloat(i6))));
            case 14:
                blv blvVar = (blv) this.c;
                String str = (String) obj;
                hfn hfnVar = (hfn) obj2;
                str.getClass();
                hfnVar.getClass();
                blvVar.k.b(new wkv(hfnVar, str));
                return Unit.a;
            case 15:
                de30 de30Var = (de30) this.c;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    shj.L(de30Var, null, null, wceVar4, 0, 6);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                ((ShareMemoriesFragment) this.c).Content((rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                d3j.o((p1w) this.c, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                f9j.b((u3w) this.c, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 19:
                kfw kfwVar = (kfw) this.c;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    kfwVar.b.a(wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 20:
                mgw mgwVar = (mgw) this.c;
                Set set = (Set) obj;
                synchronized (mgwVar.a) {
                    try {
                        ohl ohlVar = mgwVar.e;
                        if (ohlVar == null) {
                            if (CollectionsKt.O(mgwVar.c, set)) {
                                yivVar = mgwVar.g;
                            }
                        } else {
                            Object[] objArr2 = ohlVar.b;
                            long[] jArr = ohlVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i9 = 0;
                                while (true) {
                                    long j2 = jArr[i9];
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i10 = 8 - ((~(i9 - length)) >>> 31);
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 < i10) {
                                                if ((255 & j2) >= 128 || !set.contains(objArr2[(i9 << 3) + i11])) {
                                                    j2 >>= 8;
                                                    i11++;
                                                } else {
                                                    yivVar = mgwVar.g;
                                                }
                                            } else if (i10 == 8) {
                                                if (i9 != length) {
                                                    i9++;
                                                }
                                            }
                                        }
                                    } else if (i9 != length) {
                                        i9++;
                                    }
                                }
                            }
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (yivVar != null) {
                    yivVar.mo44trySendJP2dKIU(Unit.a);
                }
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ((uiw) this.c).a((rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                how howVar = (how) this.c;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    wmy.b(((now) howVar).a, null, 0L, 0L, null, null, 0L, 0L, 0, false, 0, 0, null, null, wceVar6, 0, 0, 131070);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                gfj.M((gyw) this.c, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                gfj.N((fyw) this.c, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                l7l l7lVar = l7l.b;
                e1x e1xVar = (e1x) this.c;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarI = hzg.i(o7lVarD, pwt.b(y29.m));
                    q1x q1xVar = e1xVar.a;
                    v1x v1xVar = e1xVar.b;
                    o7l o7lVarQ = yg8.Q(o7lVarI, !q1xVar.a(), new o1r((byte) 20), wceVar7, 0);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar7, 0);
                    int iHashCode = Long.hashCode(wceVar7.T);
                    q2q q2qVarP = wceVar7.p();
                    o7l o7lVarF = e78.F(wceVar7, o7lVarQ);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, x05VarA, ik5.g);
                    h7z.f(wceVar7, q2qVarP, ik5.f);
                    h7z.b(wceVar7, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar7, ik5.k);
                    h7z.f(wceVar7, o7lVarF, ik5.d);
                    if (q1xVar instanceof n1x) {
                        wceVar7.F0(192338805);
                        thj.r((n1x) q1xVar, wceVar7, 0);
                        wceVar7.w(false);
                    } else if (q1xVar instanceof p1x) {
                        wceVar7.F0(1667665303);
                        uhj.n((p1x) q1xVar, v1xVar, null, wceVar7, 8);
                        wceVar7.w(false);
                    } else if (q1xVar instanceof m1x) {
                        wceVar7.F0(1667886922);
                        m1x m1xVar = (m1x) q1xVar;
                        shj.A(m1xVar, wceVar7, 0);
                        if (m1xVar instanceof l1x) {
                            size = 1;
                        } else {
                            if (!(m1xVar instanceof k1x)) {
                                k530.a();
                                return null;
                            }
                            size = ((k1x) q1xVar).b().size();
                        }
                        shj.x(size, v1xVar, wceVar7, 6);
                        wceVar7.w(false);
                    } else {
                        if (!(q1xVar instanceof o1x)) {
                            throw yjx.p(wceVar7, 192337326, false);
                        }
                        wceVar7.F0(192366053);
                        wceVar7.w(false);
                    }
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                shj.A((m1x) this.c, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                thj.r((n1x) this.c, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                aij.k((f1x) this.c, (rk5) obj, p45.i0(9));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                mri.q((g1x) this.c, (rk5) obj, p45.i0(9));
                return Unit.a;
        }
    }

    public /* synthetic */ sau(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ sau(Object obj, int i, byte b) {
        this.b = b;
        this.c = obj;
    }
}
