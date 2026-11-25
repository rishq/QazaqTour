package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j0x {
    public static final List a = iz4.j(Integer.valueOf(R.drawable.arches_full_color), Integer.valueOf(R.drawable.yosemite_full_color), Integer.valueOf(R.drawable.joshua_tree_full_color), Integer.valueOf(R.drawable.carlsbad_caverns_full_color));

    public static final void a(bpy bpyVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(706123785);
        int i2 = i | (wceVar2.h(bpyVar) ? 4 : 2);
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            o7l o7lVarE = phw.e(l7l.b, 1.0f);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar2, 48);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarE);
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
            vlf.u.y(bpyVar, new uvh(1.0f, true), null, null, riy.Size100, null, null, 2, 2, null, wceVar, (i2 & 14) | 113270784, 0, 620);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.r(bx8.z, null, null, m8g.Medium, wceVar, 3120, 20);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new an9(bpyVar, i, (byte) 4);
        }
    }

    public static final void b(int i, int i2, rk5 rk5Var, boolean z) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(169673228);
        int i3 = (wceVar.f(i) ? 32 : 16) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            tf20 tf20Var = new tf20(jy9.m);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            wgj.v(i, (i3 >> 3) & 126, wceVar, tf20Var.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bgc(i, i2, (byte) 2, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0 A[PHI: r1 r5
  0x00b0: PHI (r1v28 int) = (r1v10 int), (r1v8 int), (r1v30 int) binds: [B:67:0x00c0, B:61:0x00ac, B:62:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r5v12 int) = (r5v7 int), (r5v4 int), (r5v4 int) binds: [B:67:0x00c0, B:61:0x00ac, B:62:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x010c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0110  */
    /* JADX WARN: Code duplicated, block: B:75:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:79:0x0198  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:87:0x0219  */
    /* JADX WARN: Code duplicated, block: B:90:0x0224  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void c(Function0 function0, List list, o7l o7lVar, int i, Integer num, rk5 rk5Var, int i2, int i3) {
        int i4;
        int size;
        Integer num2;
        boolean z;
        int i5;
        Integer num3;
        f6s f6sVarE;
        int i6;
        Integer num4;
        vuh vuhVar;
        float f;
        l7l l7lVar;
        Integer num5;
        Integer num6;
        boolean z2;
        function0.getClass();
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1559034145);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar.h(list) : wceVar.j(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                size = i;
                int i7 = wceVar.f(size) ? 2048 : 1024;
                i4 |= i7;
            } else {
                size = i;
            }
            i4 |= i7;
        } else {
            size = i;
        }
        int i8 = i3 & 16;
        if (i8 == 0) {
            if ((i2 & 24576) == 0) {
                num2 = num;
                i4 |= wceVar.h(num2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                wceVar.y0();
                if ((i2 & 1) != 0 || wceVar.R()) {
                    if ((i3 & 8) != 0) {
                        size = a.size();
                        i4 &= -7169;
                    }
                    if (i8 != 0) {
                        i6 = i4;
                        num4 = null;
                    }
                    wceVar.x();
                    zfx.b.getClass();
                    owt owtVarB = pwt.b(y29.m);
                    o7l o7lVarC = b.c(yg8.n(hzg.i(o7lVar, owtVarB), ry8.d.d(wceVar), owtVarB), false, null, null, function0, 15);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarC);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    f = y29.D;
                    float f2 = y29.E;
                    float f3 = y29.G;
                    l7lVar = l7l.b;
                    o7l o7lVarI0 = ut3.I0(l7lVar, f2, f, f2, f3);
                    num5 = num4;
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarI0);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    a(cy3.f(wceVar, o7lVarF2, wa1Var4, R.string.parks_passport_park_stamps_stats_heading), wceVar, 48);
                    d(size, (i6 >> 3) & 910, wceVar, phd.b(1.0f, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), true), list);
                    if (num5 != null || num5.intValue() <= 0) {
                        num6 = null;
                    } else {
                        num6 = num5;
                    }
                    if (num6 == null) {
                        wceVar.F0(-821790732);
                        wceVar.w(false);
                        z2 = true;
                    } else {
                        wceVar.F0(-821790731);
                        z2 = true;
                        vlf.u.I(dpy.e(R.string.parks_passport_stamp_book_parks_visited_count, dpy.f(String.valueOf(list.size())), dpy.f(String.valueOf(num6.intValue()))), ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), null, o29.d, uiy.Size50, 2, 1, null, null, null, wceVar, 1794048, 0, 900);
                        Unit unit = Unit.a;
                        wceVar.w(false);
                    }
                    wceVar.w(z2);
                    wceVar.w(z2);
                    i5 = size;
                    num3 = num5;
                } else {
                    wceVar.w0();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                }
                i6 = i4;
                num4 = num2;
                wceVar.x();
                zfx.b.getClass();
                owt owtVarB2 = pwt.b(y29.m);
                o7l o7lVarC2 = b.c(yg8.n(hzg.i(o7lVar, owtVarB2), ry8.d.d(wceVar), owtVarB2), false, null, null, function0, 15);
                mok mokVarC2 = rj3.c(jy9.c, false);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarC2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar, mokVarC2, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar, q2qVarP3, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar, o7lVarF3, wa1Var8);
                f = y29.D;
                float f4 = y29.E;
                float f5 = y29.G;
                l7lVar = l7l.b;
                o7l o7lVarI1 = ut3.I0(l7lVar, f4, f, f4, f5);
                num5 = num4;
                x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarI1);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, wa1Var5);
                h7z.f(wceVar, q2qVarP4, wa1Var6);
                u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
                a(cy3.f(wceVar, o7lVarF4, wa1Var8, R.string.parks_passport_park_stamps_stats_heading), wceVar, 48);
                d(size, (i6 >> 3) & 910, wceVar, phd.b(1.0f, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), true), list);
                if (num5 != null) {
                    num6 = null;
                } else {
                    num6 = null;
                }
                if (num6 == null) {
                    wceVar.F0(-821790732);
                    wceVar.w(false);
                    z2 = true;
                } else {
                    wceVar.F0(-821790731);
                    z2 = true;
                    vlf.u.I(dpy.e(R.string.parks_passport_stamp_book_parks_visited_count, dpy.f(String.valueOf(list.size())), dpy.f(String.valueOf(num6.intValue()))), ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), null, o29.d, uiy.Size50, 2, 1, null, null, null, wceVar, 1794048, 0, 900);
                    Unit unit2 = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(z2);
                wceVar.w(z2);
                i5 = size;
                num3 = num5;
            } else {
                wceVar.w0();
                i5 = size;
                num3 = num2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new d07(function0, list, o7lVar, i5, num3, i2, i3, (byte) 2);
            }
        }
        i4 |= 24576;
        num2 = num;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            wceVar.y0();
            if ((i2 & 1) != 0) {
                if ((i3 & 8) != 0) {
                    size = a.size();
                    i4 &= -7169;
                }
                if (i8 != 0) {
                    i6 = i4;
                    num4 = null;
                } else {
                    i6 = i4;
                    num4 = num2;
                }
            } else {
                if ((i3 & 8) != 0) {
                    size = a.size();
                    i4 &= -7169;
                }
                if (i8 != 0) {
                    i6 = i4;
                    num4 = null;
                } else {
                    i6 = i4;
                    num4 = num2;
                }
            }
            wceVar.x();
            zfx.b.getClass();
            owt owtVarB3 = pwt.b(y29.m);
            o7l o7lVarC3 = b.c(yg8.n(hzg.i(o7lVar, owtVarB3), ry8.d.d(wceVar), owtVarB3), false, null, null, function0, 15);
            mok mokVarC3 = rj3.c(jy9.c, false);
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarC3);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var9 = ik5.g;
            h7z.f(wceVar, mokVarC3, wa1Var9);
            wa1 wa1Var10 = ik5.f;
            h7z.f(wceVar, q2qVarP5, wa1Var10);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            wa1 wa1Var11 = ik5.j;
            h7z.b(wceVar, numValueOf3, wa1Var11);
            qa0 qa0Var3 = ik5.k;
            h7z.e(wceVar, qa0Var3);
            wa1 wa1Var12 = ik5.d;
            h7z.f(wceVar, o7lVarF5, wa1Var12);
            f = y29.D;
            float f6 = y29.E;
            float f7 = y29.G;
            l7lVar = l7l.b;
            o7l o7lVarI2 = ut3.I0(l7lVar, f6, f, f6, f7);
            num5 = num4;
            x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode6 = Long.hashCode(wceVar.T);
            q2q q2qVarP6 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, o7lVarI2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA3, wa1Var9);
            h7z.f(wceVar, q2qVarP6, wa1Var10);
            u.A(iHashCode6, wceVar, wa1Var11, wceVar, qa0Var3);
            a(cy3.f(wceVar, o7lVarF6, wa1Var12, R.string.parks_passport_park_stamps_stats_heading), wceVar, 48);
            d(size, (i6 >> 3) & 910, wceVar, phd.b(1.0f, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), true), list);
            if (num5 != null) {
                num6 = null;
            } else {
                num6 = null;
            }
            if (num6 == null) {
                wceVar.F0(-821790732);
                wceVar.w(false);
                z2 = true;
            } else {
                wceVar.F0(-821790731);
                z2 = true;
                vlf.u.I(dpy.e(R.string.parks_passport_stamp_book_parks_visited_count, dpy.f(String.valueOf(list.size())), dpy.f(String.valueOf(num6.intValue()))), ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), null, o29.d, uiy.Size50, 2, 1, null, null, null, wceVar, 1794048, 0, 900);
                Unit unit3 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(z2);
            wceVar.w(z2);
            i5 = size;
            num3 = num5;
        } else {
            wceVar.w0();
            i5 = size;
            num3 = num2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d07(function0, list, o7lVar, i5, num3, i2, i3, (byte) 2);
        }
    }

    public static final void d(int i, int i2, rk5 rk5Var, o7l o7lVar, List list) {
        int i3;
        list.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-502254560);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.f(i) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            wceVar.F0(-1168726119);
            List listF0 = CollectionsKt.F0(i, list);
            ArrayList arrayList = new ArrayList();
            Iterator it = listF0.iterator();
            while (it.hasNext()) {
                Integer numR = p9q.R(((k0x) it.next()).c, (Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
                if (numR != null) {
                    arrayList.add(numR);
                }
            }
            wceVar.w(false);
            Set setQ0 = CollectionsKt.Q0(arrayList);
            wceVar.F0(-1168718720);
            Set set = setQ0;
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                b(((Number) it2.next()).intValue(), 390, wceVar, true);
            }
            wceVar.w(false);
            List listP0 = CollectionsKt.p0(a, set);
            wceVar.F0(-1168705623);
            Iterator it3 = CollectionsKt.G0(i - setQ0.size(), listP0).iterator();
            while (it3.hasNext()) {
                b(((Number) it3.next()).intValue(), 390, wceVar, false);
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ll(list, o7lVar, i, i2);
        }
    }
}
