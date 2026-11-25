package defpackage;

import androidx.compose.runtime.b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cl10 {
    public static final float a;
    public static final float b;

    static {
        mx8 mx8Var = zfx.a;
        y29 y29Var = zfx.b;
        y29Var.getClass();
        float f = y29.G;
        a = f;
        y29Var.getClass();
        b = f;
    }

    public static final void a(tfg tfgVar, o7l o7lVar, Function1 function1, Function2 function2, rk5 rk5Var, int i) {
        int i2;
        Object lhyVar;
        List list;
        boolean z;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1811865870);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(24.0f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z2 = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = CollectionsKt.R0(tfgVar, 3, 3, true);
                wceVar.R0(objO0);
            }
            List list2 = (List) objO0;
            boolean zJ = wceVar.j(list2);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new xp8(list2, (byte) 4);
                wceVar.R0(objO1);
            }
            yp8 yp8VarB = k0p.b(0, 0, 3, wceVar, (Function0) objO1);
            Integer numValueOf = Integer.valueOf(list2.size());
            boolean zH = wceVar.h(yp8VarB) | ((57344 & i2) == 16384) | wceVar.j(list2);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                list = list2;
                z = true;
                lhyVar = new lhy(yp8VarB, function2, list, null, (byte) 21);
                wceVar.R0(lhyVar);
            } else {
                list = list2;
                z = true;
                lhyVar = objO2;
            }
            isg.m(yp8VarB, numValueOf, (Function2) lhyVar, wceVar);
            boolean zH2 = wceVar.h(list);
            Object objO3 = wceVar.o0();
            if (zH2 || objO3 == pk5Var) {
                objO3 = b.b(r11);
                wceVar.R0(objO3);
            }
            hqw hqwVar = (hqw) objO3;
            float fP0 = ((j39) wceVar.n(lm5.h)).p0(hqwVar.g());
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            boolean zJ2 = wceVar.j(list) | ((i2 & 7168) == 2048 ? z : false);
            Object objO4 = wceVar.o0();
            if (zJ2 || objO4 == pk5Var) {
                objO4 = new hny(function1, list, (byte) 27);
                wceVar.R0(objO4);
            }
            o7l o7lVarC = oy2.C(o7lVarE, tfgVar, (Function0) objO4);
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, z, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
            e250.c(null, null, false, szr.K(-1759690534, wceVar, new td1((byte) 3, fP0, list, yp8VarB, hqwVar)), wceVar, 3072, 7);
            ofj.v.k(yp8VarB, null, 0, null, null, 0.0f, 0.0f, wceVar, 0, 126);
            wceVar = wceVar;
            wceVar.w(z);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) tfgVar, o7lVar, (Object) function1, (Object) function2, i, (byte) 23);
        }
    }
}
