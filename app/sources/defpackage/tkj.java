package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tkj extends unh implements Function1 {
    public final /* synthetic */ Function0 A;
    public final /* synthetic */ uhl B;
    public final /* synthetic */ Rect h;
    public final /* synthetic */ zh6 i;
    public final /* synthetic */ zy j;
    public final /* synthetic */ Matrix k;
    public final /* synthetic */ ylj l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ s1t o;
    public final /* synthetic */ h82 p;
    public final /* synthetic */ elj q;
    public final /* synthetic */ Map r;
    public final /* synthetic */ zlj s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Context z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkj(Rect rect, zh6 zh6Var, zy zyVar, Matrix matrix, ylj yljVar, boolean z, boolean z2, s1t s1tVar, h82 h82Var, elj eljVar, Map map, zlj zljVar, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Context context, Function0 function0, uhl uhlVar) {
        super(1);
        this.h = rect;
        this.i = zh6Var;
        this.j = zyVar;
        this.k = matrix;
        this.l = yljVar;
        this.m = z;
        this.n = z2;
        this.o = s1tVar;
        this.p = h82Var;
        this.q = eljVar;
        this.r = map;
        this.s = zljVar;
        this.t = z3;
        this.u = z4;
        this.v = z5;
        this.w = z6;
        this.x = z7;
        this.y = z8;
        this.z = context;
        this.A = function0;
        this.B = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        yr9 yr9Var = (yr9) obj;
        yr9Var.getClass();
        k74 k74VarK = yr9Var.B0().k();
        Rect rect = this.h;
        long jB = o41.b(rect.width(), rect.height());
        long jC = bb20.c(gmk.b(bhw.e(yr9Var.e())), gmk.b(bhw.c(yr9Var.e())));
        long jA = this.i.a(jB, yr9Var.e());
        long jA2 = this.j.a(bb20.c((int) (fuu.a(jA) * bhw.e(jB)), (int) (fuu.b(jA) * bhw.c(jB))), jC, yr9Var.getLayoutDirection());
        Matrix matrix = this.k;
        matrix.reset();
        matrix.preTranslate((int) (jA2 >> 32), (int) (jA2 & 4294967295L));
        matrix.preScale(fuu.a(jA), fuu.b(jA));
        cmj cmjVar = cmj.MergePathsApi19;
        ylj yljVar = this.l;
        boolean zO = yljVar.n.o(cmjVar, this.m);
        if (yljVar.b != null && zO) {
            yljVar.c();
        }
        yljVar.f = this.n;
        yljVar.x = this.o;
        yljVar.e();
        yljVar.N = this.p;
        yljVar.p(this.q);
        Map map = yljVar.l;
        Map map2 = this.r;
        if (map2 != map) {
            yljVar.l = map2;
            yljVar.invalidateSelf();
        }
        uhl uhlVar = this.B;
        zlj zljVar = (zlj) uhlVar.getValue();
        zlj zljVar2 = this.s;
        if (zljVar2 != zljVar) {
            zlj zljVar3 = (zlj) uhlVar.getValue();
            if (zljVar3 != null) {
                for (bmj bmjVar : zljVar3.a) {
                    yljVar.a(bmjVar.b, bmjVar.a, null);
                }
                for (bmj bmjVar2 : zljVar3.b) {
                    yljVar.a(bmjVar2.b, bmjVar2.a, null);
                }
                for (bmj bmjVar3 : zljVar3.c) {
                    yljVar.a(bmjVar3.b, bmjVar3.a, null);
                }
                for (bmj bmjVar4 : zljVar3.d) {
                    yljVar.a(bmjVar4.b, bmjVar4.a, null);
                }
                for (bmj bmjVar5 : zljVar3.e) {
                    yljVar.a(bmjVar5.b, bmjVar5.a, null);
                }
                for (bmj bmjVar6 : zljVar3.f) {
                    yljVar.a(bmjVar6.b, bmjVar6.a, null);
                }
                for (bmj bmjVar7 : zljVar3.g) {
                    yljVar.a(bmjVar7.b, bmjVar7.a, null);
                }
                for (bmj bmjVar8 : zljVar3.h) {
                    yljVar.a(bmjVar8.b, bmjVar8.a, null);
                }
                for (bmj bmjVar9 : zljVar3.i) {
                    yljVar.a(bmjVar9.b, bmjVar9.a, null);
                }
                for (bmj bmjVar10 : zljVar3.j) {
                    yljVar.a(bmjVar10.b, bmjVar10.a, null);
                }
            }
            if (zljVar2 != null) {
                for (bmj bmjVar11 : zljVar2.a) {
                    yljVar.a(bmjVar11.b, bmjVar11.a, new amj(bmjVar11.c));
                }
                for (bmj bmjVar12 : zljVar2.b) {
                    yljVar.a(bmjVar12.b, bmjVar12.a, new amj(bmjVar12.c));
                }
                for (bmj bmjVar13 : zljVar2.c) {
                    yljVar.a(bmjVar13.b, bmjVar13.a, new amj(bmjVar13.c));
                }
                for (bmj bmjVar14 : zljVar2.d) {
                    yljVar.a(bmjVar14.b, bmjVar14.a, new amj(bmjVar14.c));
                }
                for (bmj bmjVar15 : zljVar2.e) {
                    yljVar.a(bmjVar15.b, bmjVar15.a, new amj(bmjVar15.c));
                }
                for (bmj bmjVar16 : zljVar2.f) {
                    yljVar.a(bmjVar16.b, bmjVar16.a, new amj(bmjVar16.c));
                }
                for (bmj bmjVar17 : zljVar2.g) {
                    yljVar.a(bmjVar17.b, bmjVar17.a, new amj(bmjVar17.c));
                }
                for (bmj bmjVar18 : zljVar2.h) {
                    yljVar.a(bmjVar18.b, bmjVar18.a, new amj(bmjVar18.c));
                }
                for (bmj bmjVar19 : zljVar2.i) {
                    yljVar.a(bmjVar19.b, bmjVar19.a, new amj(bmjVar19.c));
                }
                for (bmj bmjVar20 : zljVar2.j) {
                    yljVar.a(bmjVar20.b, bmjVar20.a, new amj(bmjVar20.c));
                }
            }
            uhlVar.setValue(zljVar2);
        }
        boolean z = yljVar.t;
        boolean z2 = this.t;
        if (z != z2) {
            yljVar.t = z2;
            em5 em5Var = yljVar.q;
            if (em5Var != null) {
                em5Var.o(z2);
            }
        }
        yljVar.u = this.u;
        yljVar.v = this.v;
        yljVar.o = this.w;
        boolean z3 = yljVar.p;
        boolean z4 = this.x;
        if (z4 != z3) {
            yljVar.p = z4;
            em5 em5Var2 = yljVar.q;
            if (em5Var2 != null) {
                em5Var2.L = z4;
            }
            yljVar.invalidateSelf();
        }
        boolean z5 = yljVar.w;
        boolean z6 = this.y;
        if (z6 != z5) {
            yljVar.w = z6;
            yljVar.invalidateSelf();
        }
        Iterator it = ylj.R.iterator();
        nkk nkkVarD = null;
        while (it.hasNext()) {
            nkkVarD = yljVar.b.d((String) it.next());
            if (nkkVarD != null) {
                break;
            }
        }
        if (yljVar.b(this.z) || nkkVarD == null) {
            yljVar.w(((Number) this.A.invoke()).floatValue());
        } else {
            yljVar.w(nkkVarD.b);
        }
        yljVar.setBounds(0, 0, rect.width(), rect.height());
        Canvas canvasB = e31.b(k74VarK);
        z1 z1Var = yljVar.P;
        ThreadPoolExecutor threadPoolExecutor = ylj.S;
        lmj lmjVar = yljVar.c;
        Semaphore semaphore = yljVar.O;
        em5 em5Var3 = yljVar.q;
        elj eljVar = yljVar.b;
        if (em5Var3 != null && eljVar != null) {
            h82 h82Var = yljVar.N;
            if (h82Var == null) {
                h82Var = fnh.a;
            }
            boolean z7 = h82Var == h82.ENABLED;
            if (z7) {
                try {
                    semaphore.acquire();
                    if (yljVar.x()) {
                        yljVar.w(lmjVar.a());
                    }
                } catch (InterruptedException unused) {
                    if (z7) {
                        semaphore.release();
                        if (em5Var3.K != lmjVar.a()) {
                        }
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    if (!z7) {
                        throw th;
                    }
                    semaphore.release();
                    if (em5Var3.K == lmjVar.a()) {
                        throw th;
                    }
                    threadPoolExecutor.execute(z1Var);
                    throw th;
                }
            }
            boolean z8 = yljVar.f;
            int i = yljVar.r;
            boolean z9 = yljVar.y;
            if (z8) {
                try {
                    if (z9) {
                        canvasB.save();
                        canvasB.concat(matrix);
                        yljVar.n(canvasB, em5Var3);
                        canvasB.restore();
                    } else {
                        em5Var3.g(canvasB, matrix, i, null);
                    }
                } catch (Throwable unused2) {
                    ygj.a.getClass();
                    h82 h82Var2 = fnh.a;
                }
            } else if (z9) {
                canvasB.save();
                canvasB.concat(matrix);
                yljVar.n(canvasB, em5Var3);
                canvasB.restore();
            } else {
                em5Var3.g(canvasB, matrix, i, null);
            }
            yljVar.M = false;
            if (z7) {
                semaphore.release();
                if (em5Var3.K != lmjVar.a()) {
                    threadPoolExecutor.execute(z1Var);
                }
            }
        }
        return Unit.a;
    }
}
