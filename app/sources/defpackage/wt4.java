package defpackage;

import android.R;
import androidx.compose.runtime.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class wt4 {
    public static final float a = qw2.Small.m634getImageSizeD9Ej5fM();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void a(c6x c6xVar, oy5 oy5Var, float f, rk5 rk5Var, int i) {
        float f2;
        Iterable iterable;
        int size;
        Collection collection;
        c6xVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-15001433);
        int i2 = i | (wceVar.h(c6xVar) ? 4 : 2) | (wceVar.j(oy5Var) ? 32 : 16) | 384;
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            uhl uhlVarD0 = ut3.d0(c6xVar, wceVar, i2 & 14);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new zhl(Boolean.valueOf(((eu4) uhlVarD0.getValue()) instanceof cu4));
                wceVar.R0(objO0);
            }
            zhl zhlVar = (zhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.valueOf(((eu4) uhlVarD0.getValue()) instanceof cu4), vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            wceVar.F0(-1531458325);
            eu4 eu4Var = (eu4) uhlVarD0.getValue();
            if (eu4Var != null) {
                if (eu4Var instanceof cu4) {
                    iterable = y9a.b;
                } else if (eu4Var instanceof du4) {
                    iterable = ((du4) eu4Var).a;
                }
                Iterable iterable2 = iterable;
                ArrayList arrayList = new ArrayList(jz4.q(10, iterable2));
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(p9q.F(((ex4) it.next()).d, wceVar));
                }
                wceVar.w(false);
                tfg tfgVarC0 = isg.c0(arrayList);
                Object objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new k9(uhlVar, (byte) 16);
                    wceVar.R0(objO2);
                }
                wgj.o(tfgVarC0, (Function0) objO2, wceVar, 384);
                eu4 eu4Var2 = (eu4) uhlVarD0.getValue();
                if (eu4Var2 != null) {
                    if (!(eu4Var2 instanceof cu4)) {
                        size = eu4Var2 instanceof du4 ? ((du4) eu4Var2).a.b.size() : 5;
                    }
                    eu4 eu4Var3 = (eu4) uhlVarD0.getValue();
                    du4 du4Var = eu4Var3 instanceof du4 ? (du4) eu4Var3 : null;
                    ?? r2 = size + (du4Var != null ? du4Var.b : 0);
                    float f3 = a;
                    w5x w5xVarA = ub1.a((((float) r2) * f3) - ((0.125f * f3) * (r2 - 1)), uq50.o0(yg8.I(wceVar, R.integer.config_mediumAnimTime), 0, null, 6), "", wceVar, 384, 8);
                    o7l o7lVarH0 = ut3.H0(l7l.b, 0.0f, 16.0f, 1);
                    mok mokVarC = rj3.c(jy9.c, false);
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
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    eu4 eu4Var4 = (eu4) uhlVarD0.getValue();
                    if (eu4Var4 != null) {
                        if (eu4Var4 instanceof cu4) {
                            collection = y9a.b;
                        } else if (eu4Var4 instanceof du4) {
                            collection = ((du4) eu4Var4).a;
                        }
                        tfg tfgVarC1 = isg.c0(collection);
                        eu4 eu4Var5 = (eu4) uhlVarD0.getValue();
                        du4 du4Var2 = eu4Var5 instanceof du4 ? (du4) eu4Var5 : null;
                        k4q.d(tfgVarC1, du4Var2 != null ? du4Var2.b : false, oy5Var, f3, wceVar, (i2 << 3) & 8064);
                        eu4 eu4Var6 = (eu4) uhlVarD0.getValue();
                        boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                        if ((eu4Var6 instanceof du4) && zBooleanValue) {
                            zhlVar.q0(Boolean.FALSE);
                        }
                        j740.d(zhlVar, null, bpa.f(uq50.o0(yg8.I(wceVar, R.integer.config_mediumAnimTime), 0, null, 6), 2), bpa.g(uq50.o0(yg8.I(wceVar, R.integer.config_mediumAnimTime), 0, null, 6), 2), null, szr.K(1598794121, wceVar, new vt4(b, f3, w5xVarA)), wceVar, 196608, 18);
                        wceVar = wceVar;
                        wceVar.w(true);
                        f2 = f3;
                    }
                    k530.a();
                    return;
                }
                k530.a();
                return;
            }
            k530.a();
            return;
        }
        wceVar.w0();
        f2 = f;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3(c6xVar, oy5Var, f2, i, (byte) 1);
        }
    }
}
