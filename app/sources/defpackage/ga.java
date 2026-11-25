package defpackage;

import android.content.Context;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.custom.route.gallery.ui.a;
import io.ktor.server.application.Application;
import io.ktor.server.engine.EmbeddedServer;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ga implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ga(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        rb6 rb6Var;
        zis zisVar;
        boolean zE1;
        byte b = this.b;
        byte b2 = 4;
        int i2 = 0;
        z = false;
        z = false;
        z = false;
        boolean z = false;
        Continuation continuation = null;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ka kaVar = (ka) obj2;
                ln1.f0((to6) obj3, kaVar.e, null, new e0(kaVar, (u9) obj, continuation, b2), 2);
                return Unit.a;
            case 1:
                Function0 function0 = (Function0) obj2;
                uhl uhlVar = (uhl) obj;
                if (((p90) obj3).f instanceof o2m) {
                    function0.invoke();
                } else {
                    uhlVar.setValue(Boolean.valueOf(!((Boolean) uhlVar.getValue()).booleanValue()));
                }
                return Unit.a;
            case 2:
                Function0 function1 = (Function0) obj3;
                mur murVar = (mur) obj2;
                rkj rkjVar = (rkj) obj;
                if (((Number) rkjVar.getValue()).floatValue() == 1.0f) {
                    function1.invoke();
                }
                return Float.valueOf(murVar instanceof jur ? 1.0f - ((Number) rkjVar.getValue()).floatValue() : ((Number) rkjVar.getValue()).floatValue());
            case 3:
                ljl ljlVar = (ljl) obj3;
                Context context = (Context) obj2;
                Function1 function2 = (Function1) obj;
                int i3 = ps1.a[ljlVar.a().ordinal()];
                if (i3 == 1) {
                    p0n.k(context);
                } else {
                    if (i3 != 2) {
                        k530.a();
                        return null;
                    }
                    function2.invoke(new cjl(ljlVar.b()));
                }
                return Unit.a;
            case 4:
                ub2 ub2Var = (ub2) obj3;
                String str = (String) obj2;
                byte[] bArrCopyOf = (byte[]) obj;
                Map map = ub2Var.c;
                int length = bArrCopyOf.length;
                int i4 = ub2Var.b;
                if (length > i4) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i4);
                }
                map.put(str, bArrCopyOf);
                return Unit.a;
            case 5:
                ub2 ub2Var2 = (ub2) obj3;
                ub2Var2.c.put((String) obj2, ub2Var2.f((kh1) obj));
                return Unit.a;
            case 6:
                ub2 ub2Var3 = (ub2) obj3;
                ub2Var3.c.put((String) obj2, sdx.J(ub2Var3.b, (String) obj));
                return Unit.a;
            case 7:
                ub2 ub2Var4 = (ub2) obj3;
                String str2 = (String) obj2;
                Map map2 = ub2Var4.c;
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(sdx.J(ub2Var4.b, (String) it.next()));
                }
                map2.put(str2, arrayList);
                return Unit.a;
            case 8:
                ((lx2) obj3).a();
                a92 a92Var = (a92) ((xs4) obj2).f;
                int i5 = ((cls) obj).b;
                do {
                    i = a92Var.get();
                } while (!a92Var.compareAndSet(i, ((i >>> 27) & 15) == i5 ? i - 1 : i));
                return Unit.a;
            case 9:
                ((Function0) obj3).invoke();
                ((uhl) obj2).setValue(Boolean.FALSE);
                ((uhl) obj).setValue(Boolean.TRUE);
                return Unit.a;
            case 10:
                ((Function2) obj3).invoke(((ca10) obj2).a, Boolean.TRUE);
                ((uhl) obj).setValue(null);
                return Unit.a;
            case 11:
                ol3 ol3Var = (ol3) obj3;
                zis zisVarC1 = ol3.c1(ol3Var, (w4n) obj2, (ge) obj);
                if (zisVarC1 == null) {
                    return null;
                }
                rb6 rb6Var2 = ol3Var.p;
                if (uug.a(rb6Var2.w, -1L)) {
                    jmg.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return zisVarC1.j(rb6Var2.g1(zisVarC1, rb6Var2.d1(), 0L) ^ (-9223372034707292160L));
            case 12:
                ((uhl) obj2).setValue((File) obj3);
                ((uhl) obj).setValue(Boolean.FALSE);
                return Unit.a;
            case 13:
                ((Function2) obj3).invoke((np4) obj2, ((rd4) obj).j);
                return Unit.a;
            case 14:
                ((Function2) obj3).invoke(((sg4) ((tg4) obj2)).d, ((wg4) obj).a);
                return Unit.a;
            case 15:
                xmc xmcVar = (xmc) obj3;
                q15 q15Var = (q15) obj2;
                la5 la5Var = (la5) obj;
                if (xmcVar != null) {
                    if (xmcVar instanceof wmc) {
                        return new aa5(((wmc) xmcVar).a, q15Var);
                    }
                    if (xmcVar instanceof vmc) {
                        e6x e6xVar = la5Var.o;
                        e6xVar.l(nuv.f((Set) e6xVar.getValue(), luv.b(jys.m551boximpl(q15Var.m626getIdDKY8Xjw()))));
                        return z95.a;
                    }
                }
                k530.a();
                return null;
            case 16:
                Object obj4 = (bi3) obj3;
                xi50 xi50Var = (xi50) obj2;
                Function1 function3 = (Function1) obj;
                List listJ = iz4.j(bi3.Collapse, bi3.HalfExpand, bi3.Expand);
                bi3 bi3Var = (bi3) listJ.get(obj4 == null ? 0 : listJ.indexOf(obj4));
                int size = listJ.size();
                do {
                    bi3Var = (bi3) listJ.get((listJ.indexOf(bi3Var) + 1) % listJ.size());
                    i2++;
                    if (!jq6.L(xi50Var, bi3Var)) {
                    }
                    function3.invoke(bi3Var);
                    return Unit.a;
                } while (i2 < size);
                function3.invoke(bi3Var);
                return Unit.a;
            case 17:
                b56 b56Var = (b56) obj3;
                wz5 wz5Var = (wz5) obj2;
                cdo cdoVar = b56Var.c;
                long j = wz5Var.a;
                sdi sdiVar = wz5Var.b;
                cdo.c(cdoVar, j, sdiVar);
                b56Var.g.a(new xz5(sdiVar.getRel(), (oe0) obj, null, Integer.valueOf(wz5Var.d), wz5Var.a, wz5Var.e, 4));
                return Unit.a;
            case 18:
                rb6 rb6Var3 = (rb6) obj3;
                ge10 ge10Var = (ge10) obj2;
                rl3 rl3Var = (rl3) obj;
                il3 il3Var = rb6Var3.u;
                while (true) {
                    cil cilVar = il3Var.a;
                    int i6 = cilVar.d;
                    if (i6 == 0) {
                        rb6Var = rb6Var3;
                    } else {
                        if (i6 == 0) {
                            wg3.r("MutableVector is empty.");
                            return null;
                        }
                        zis zisVar2 = (zis) ((nb6) cilVar.b[i6 - 1]).a.invoke();
                        if (zisVar2 == null) {
                            rb6Var = rb6Var3;
                            zE1 = true;
                        } else {
                            rb6Var = rb6Var3;
                            zE1 = rb6.e1(rb6Var, zisVar2, 0L, 0L, 3);
                        }
                        if (zE1) {
                            cil cilVar2 = il3Var.a;
                            d74 d74Var = ((nb6) cilVar2.n(cilVar2.d - 1)).b;
                            Unit unit = Unit.a;
                            ect ectVar = gct.c;
                            d74Var.resumeWith(unit);
                            rb6Var3 = rb6Var;
                        }
                    }
                }
                if (rb6Var.v && (zisVar = (zis) rb6Var.t.invoke()) != null && rb6.e1(rb6Var, zisVar, 0L, 0L, 3)) {
                    rb6Var.v = false;
                }
                ge10Var.e = rb6Var.c1(rl3Var, 0L);
                return Unit.a;
            case 19:
                ((Function1) obj3).invoke(new v37((String) obj2, (String) obj));
                return Unit.a;
            case 20:
                ln1.f0((to6) obj3, null, null, new gj7((zyu) obj, continuation, b3), 3);
                ((lf7) obj2).Z1();
                return Unit.a;
            case 21:
                yq7 yq7Var = (yq7) obj3;
                Long lB7 = yq7Var.b7();
                String str3 = ((se7) yq7Var.d.g).a;
                double d = ((rj7) obj2).f;
                int i7 = ((zh7) obj).d;
                tfg tfgVar = ((puq) yq7Var.N1.b.getValue()).a;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar));
                Iterator it2 = tfgVar.b.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(vzd.m((cuq) it2.next()));
                }
                return new zl7(new CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs(lB7, str3, d, arrayList2, i7, a.List));
            case 22:
                ((s6w) obj3).a(f7w.Hidden);
                ((lf7) obj2).p1(((nh7) obj).c);
                return Unit.a;
            case 23:
                return EmbeddedServer.launchModuleByName$lambda$32((ClassLoader) obj3, (String) obj2, (Application) obj);
            case 24:
                return EmbeddedServer.instantiateAndConfigureApplication$lambda$25((EmbeddedServer) obj3, (Application) obj2, (ClassLoader) obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ExploreFragment exploreFragment = (ExploreFragment) obj3;
                w5x w5xVar = (w5x) obj2;
                uhl uhlVar2 = (uhl) obj;
                dgh[] dghVarArr = ExploreFragment.O;
                f7w f7wVar = ((s5w) w5xVar.getValue()).f;
                f7w f7wVar2 = f7w.Collapsed;
                if (f7wVar == f7wVar2 && ((s5w) w5xVar.getValue()).a.b == f7wVar2 && ((Boolean) uhlVar2.getValue()).booleanValue() && ((gtj) exploreFragment.X().f.c.getValue()).e) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dol dolVar = (dol) obj2;
                gjb gjbVar = (gjb) obj;
                if (((zm9) obj3).c) {
                    dolVar.b(cjb.INSTANCE, new oq9((Object) gjbVar, (byte) 16));
                } else {
                    dolVar.e();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                mlb mlbVar = (mlb) obj;
                ((dfq) ((kif) obj3)).a(9);
                ygz.E((ygz) obj2, mlbVar.b, Integer.valueOf(mlbVar.a), 4);
                return Unit.a;
            default:
                ((uy2) obj3).j((ebx) obj2);
                ((Function0) obj).invoke();
                return Unit.a;
        }
    }
}
