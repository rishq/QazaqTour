package defpackage;

import android.content.res.Configuration;
import android.graphics.Color;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class tho {
    static {
        List listJ = iz4.j(new l3f("#FFFF0000", 0.0f), new l3f("#FF00FF00", 0.25f), new l3f("#FF0000FF", 1.0f));
        List listJ2 = iz4.j(new o3f("Rain", 0.0f), new o3f("Cats", 0.5f), new o3f("Dogs", 1.0f));
        qlo qloVar = qlo.PrecipitationOverlay;
        listJ.getClass();
        listJ2.getClass();
        qloVar.getClass();
        List listJ3 = iz4.j(new hc20("Stone", "#FF0000FF"), new hc20("Brick", "#FFFF0000"), new hc20("Rubble", "#FFFFFF00"), new hc20("Concrete", "#FF888888"), new hc20("Marble", "#FFFF00FF"));
        qlo qloVar2 = qlo.SurfaceTypeOverlay;
        listJ3.getClass();
        qloVar2.getClass();
    }

    public static final void a(int i, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        int i2;
        byte b;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(231965795);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function1) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(phw.g(phw.e(l7lVar, 1.0f), 20.0f), y29.A, 0.0f, 2);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 54);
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
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.I;
            m8g m8gVar = m8g.ExtraSmall;
            mx8 mx8Var2 = zfx.a;
            f29 f29Var = f29.d;
            ofjVar.h(bx8Var, "Error Icon", null, m8gVar, f29Var, wceVar, 3120, 4);
            vlf.u.I(new bpy(R.string.trail_conditions_legend_error_text), phd.b(1.0f, ut3.J0(l7lVar, y29.C, 0.0f, 0.0f, 0.0f, 14), true), null, f29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 996);
            egc egcVar = egc.p;
            bpy bpyVar = new bpy(R.string.retry);
            siy siyVar = siy.Size100;
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hxn(function1, (byte) 3);
                wceVar.R0(objO0);
            }
            egcVar.k(bpyVar, siyVar, l7lVar, null, f29Var, null, null, null, false, (Function0) objO0, 0, 0, wceVar, 432, 0, 3560);
            wceVar = wceVar;
            b = 1;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            b = 1;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a8o(function1, o7lVar2, i, b);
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
    public static final void b(ArrayList arrayList, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        ArrayList arrayList2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2090041893);
        int i2 = (wceVar.h(arrayList) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            final lny lnyVarZ = f9j.z(wceVar);
            mx8 mx8Var = zfx.a;
            final long jD = f29.d.d(wceVar);
            final ioy ioyVar = ((i39) wceVar.n(b39.c)).o;
            wceVar.F0(-2036706305);
            boolean z = ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp < 380;
            wceVar.w(false);
            wceVar.F0(-617330458);
            boolean z2 = ((j39) wceVar.n(lm5.h)).u0() >= 1.6f;
            wceVar.w(false);
            boolean zI = ((i2 & 14) == 4) | wceVar.i(z) | wceVar.i(z2);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zI || objO0 == pk5Var) {
                if (z && z2) {
                    arrayList2 = w52.v(new o3f[]{CollectionsKt.firstOrNull(arrayList), CollectionsKt.W(arrayList.size() / 2, arrayList), CollectionsKt.f0(arrayList)});
                } else {
                    if (arrayList.size() < 5 || !(z || z2)) {
                        objO0 = arrayList;
                    } else {
                        arrayList2 = new ArrayList();
                        int i3 = 0;
                        for (Object obj : arrayList) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                iz4.p();
                                throw null;
                            }
                            if (i3 % 2 == 0) {
                                arrayList2.add(obj);
                            }
                            i3 = i4;
                        }
                    }
                    wceVar.R0(objO0);
                }
                objO0 = arrayList2;
                wceVar.R0(objO0);
            }
            final List list = (List) objO0;
            final int i5 = (int) (lny.a(f9j.z(wceVar), ((o3f) CollectionsKt.U(arrayList)).a, ioyVar, 0, 0L, 1020).c >> 32);
            final int i6 = (int) (lny.a(f9j.z(wceVar), ((o3f) CollectionsKt.d0(arrayList)).a, ioyVar, 0, 0L, 1020).c >> 32);
            o7lVar2 = l7l.b;
            o7l o7lVarG = phw.g(phw.e(o7lVar2, 1.0f), ((j39) wceVar.n(lm5.h)).t(roy.g(10)));
            boolean zJ = wceVar.j(list) | wceVar.f(i5) | wceVar.f(i6) | wceVar.h(lnyVarZ) | wceVar.h(ioyVar) | wceVar.g(jD);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                Function1 function1 = new Function1() { // from class: sho
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        yr9 yr9Var = (yr9) obj2;
                        yr9Var.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() >> 32));
                        float f = (i5 / fIntBitsToFloat) / 2.0f;
                        float f2 = ((1.0f - ((i6 / fIntBitsToFloat) / 2.0f)) - f) / 1.0f;
                        List<o3f> list2 = list;
                        ArrayList<o3f> arrayList3 = new ArrayList(jz4.q(10, list2));
                        for (o3f o3fVar : list2) {
                            float fA = u.a(o3fVar.b, 0.0f, f2, f);
                            String str = o3fVar.a;
                            str.getClass();
                            arrayList3.add(new o3f(str, fA));
                        }
                        float fIntBitsToFloat2 = arrayList3.size() > 1 ? Float.intBitsToFloat((int) (yr9Var.e() >> 32)) / arrayList3.size() : Float.intBitsToFloat((int) (yr9Var.e() >> 32));
                        for (o3f o3fVar2 : arrayList3) {
                            eny enyVarA = lny.a(lnyVarZ, o3fVar2.a, ioyVar, 1, e96.b(0, (int) fIntBitsToFloat2, 0, 0, 13), 960);
                            int i7 = (int) (enyVarA.c >> 32);
                            float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (yr9Var.e() >> 32)) * o3fVar2.b) - (i7 / 2);
                            if (fIntBitsToFloat3 < 0.0f) {
                                fIntBitsToFloat3 = 0.0f;
                            }
                            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (yr9Var.e() >> 32)) - i7;
                            if (fIntBitsToFloat3 > fIntBitsToFloat4) {
                                fIntBitsToFloat3 = fIntBitsToFloat4;
                            }
                            r9j.I(yr9Var, enyVarA, jD, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), 248);
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(function1);
                objO1 = function1;
            }
            o41.a(0, wceVar, o7lVarG, (Function1) objO1);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(arrayList, o7lVar2, i, (byte) 27);
        }
    }

    public static final void c(vho vhoVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-406760903);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(vhoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            d(vhoVar.a, vhoVar.c, null, wceVar, 0);
            b(vhoVar.b, null, wceVar, 0);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(vhoVar, o7lVar, i, (byte) 29);
        }
    }

    public static final void d(ArrayList arrayList, int i, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(356182781);
        int i3 = i2 | (wceVar.h(arrayList) ? 4 : 2) | (wceVar.f(i) ? 32 : 16) | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                l3f l3fVar = (l3f) it.next();
                arrayList2.add(new Pair(Float.valueOf(l3fVar.b), new vz4(uq50.b(Color.parseColor(l3fVar.a)))));
            }
            Pair[] pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
            rci rciVarH = ofj.H((Pair[]) Arrays.copyOf(pairArr, pairArr.length), 0L, 0L, 14);
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(new Pair(Float.valueOf(((l3f) it2.next()).b), new vz4(uq50.b(i))));
            }
            Pair[] pairArr2 = (Pair[]) arrayList3.toArray(new Pair[0]);
            rci rciVarH2 = ofj.H((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length), 0L, 0L, 14);
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 6.0f);
            boolean zH = wceVar.h(rciVarH2) | wceVar.h(rciVarH);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new agm(rciVarH2, rciVarH, (byte) 10);
                wceVar.R0(objO0);
            }
            o41.a(0, wceVar, o7lVarG, (Function1) objO0);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f((byte) 28, i, i2, arrayList, o7lVar2);
        }
    }

    public static final void e(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(373383236);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 20.0f);
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG);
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
            hct hctVar = hct.k;
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 2, wceVar, null, f29.d);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar, i, (byte) 3);
        }
    }

    public static final void f(yho yhoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        yhoVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(720099990);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(yhoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(yg8.n(hzg.i(o7lVar, pwt.b(y29.l)), w19.d.d(wceVar), bb20.k), y29.D, y29.C);
            mok mokVarC = rj3.c(jy9.c, false);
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
            g(yhoVar, function1, wceVar, i2 & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lmf(yhoVar, function1, o7lVar, i, (byte) 1);
        }
    }

    public static final void g(yho yhoVar, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        yhoVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-476675461);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(yhoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (yhoVar instanceof vho) {
            wceVar.F0(1476389428);
            c((vho) yhoVar, null, wceVar, i2 & 14);
            wceVar.w(false);
        } else if (yhoVar instanceof xho) {
            wceVar.F0(1476392134);
            h((xho) yhoVar, function1, null, wceVar, i2 & 126);
            wceVar.w(false);
        } else if (yhoVar instanceof uho) {
            wceVar.F0(1476394909);
            a((i2 >> 3) & 14, wceVar, null, function1);
            wceVar.w(false);
        } else {
            if (!(yhoVar instanceof who)) {
                throw yjx.p(wceVar, 1476387194, false);
            }
            wceVar.F0(1476397449);
            e(null, wceVar, 0);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(yhoVar, function1, i, (byte) 27);
        }
    }

    public static final void h(xho xhoVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1454660732);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(xhoVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 20.0f);
            put putVar = new put(0);
            boolean z = ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new o0o(function1, xhoVar, (byte) 6);
                wceVar.R0(objO0);
            }
            e250.c(b.c(o7lVarG, false, null, putVar, (Function0) objO0, 11), null, false, szr.K(456158830, wceVar, new pqg((Object) xhoVar, (byte) 17)), wceVar, 3072, 6);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) xhoVar, (Object) function1, (Object) o7lVar2, i, (byte) 7);
        }
    }

    public static final void i(hc20 hc20Var, String str, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(875621332);
        int i2 = i | (wceVar.h(hc20Var) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            o7l o7lVarN = phw.n(l7lVar, 14.0f);
            zfx.b.getClass();
            float f = y29.k;
            o7l o7lVarI = hzg.i(o7lVarN, pwt.b(f));
            f29 f29Var = f29.d;
            rj3.a(yg8.n(ut3.F0(uq50.m(o7lVarI, 0.5f, f29Var.d(wceVar), pwt.b(f)), 0.5f), uq50.b(Color.parseColor(hc20Var.b)), bb20.k), wceVar, 0);
            vlf.u.I(dpy.f(str), ut3.J0(l7lVar, y29.A, 0.0f, 0.0f, 0.0f, 14), null, f29Var, uiy.Size50, 1, 1, null, null, null, wceVar, 1794048, 0, 900);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) hc20Var, (Object) str, (Object) o7lVar2, i, (byte) 3);
        }
    }
}
