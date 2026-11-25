package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.apiclient.IAllTrailsMapCreationService;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.community.service.privacy.a;
import com.alltrails.model.rpc.response.MapCollectionResponse;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntPredicate;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sfk extends jal implements rle, yme, ebk, b23 {
    public final qlf A;
    public final pui B;
    public final to6 C;
    public final io6 D;
    public final p8b E;
    public final tfj F;
    public final yuf G;
    public final mpd H;
    public final qf4 I;
    public final lc10 J;
    public final p2h K;
    public final b5i s;
    public final wng t;
    public final IAllTrailsService u;
    public final IAllTrailsMapCreationService v;
    public final fkk w;
    public final ti00 x;
    public final meu y;
    public final s5k z;

    public sfk(b5i b5iVar, wng wngVar, IAllTrailsService iAllTrailsService, IAllTrailsMapCreationService iAllTrailsMapCreationService, fkk fkkVar, ti00 ti00Var, meu meuVar, s5k s5kVar, qlf qlfVar, pui puiVar, to6 to6Var, io6 io6Var, p8b p8bVar, tfj tfjVar, yuf yufVar, mpd mpdVar, qf4 qf4Var, lc10 lc10Var, p2h p2hVar) {
        b5iVar.getClass();
        wngVar.getClass();
        iAllTrailsService.getClass();
        iAllTrailsMapCreationService.getClass();
        fkkVar.getClass();
        ti00Var.getClass();
        meuVar.getClass();
        s5kVar.getClass();
        qlfVar.getClass();
        to6Var.getClass();
        io6Var.getClass();
        tfjVar.getClass();
        lc10Var.getClass();
        p2hVar.getClass();
        this.s = b5iVar;
        this.t = wngVar;
        this.u = iAllTrailsService;
        this.v = iAllTrailsMapCreationService;
        this.w = fkkVar;
        this.x = ti00Var;
        this.y = meuVar;
        this.z = s5kVar;
        this.A = qlfVar;
        this.B = puiVar;
        this.C = to6Var;
        this.D = io6Var;
        this.E = p8bVar;
        this.F = tfjVar;
        this.G = yufVar;
        this.H = mpdVar;
        this.I = qf4Var;
        this.J = lc10Var;
        this.K = p2hVar;
    }

    public static qhn a0(sfk sfkVar, long j) {
        sfkVar.getClass();
        return new vf3(new xek(j, sfkVar, false, false), (byte) 2).E(tvu.a);
    }

    public static void j0(k8j k8jVar) {
        if (k8jVar == null) {
            return;
        }
        k8jVar.setLat(Math.min(90.0d, k8jVar.getLat()));
        k8jVar.setLat(Math.max(-90.0d, k8jVar.getLat()));
        k8jVar.setLng(Math.min(180.0d, k8jVar.getLng()));
        k8jVar.setLng(Math.max(-180.0d, k8jVar.getLng()));
    }

    public static vf3 m0(final sfk sfkVar, final long j, final String str, Integer num, String str2, int i) {
        final boolean z = (i & 4) == 0;
        final Integer num2 = (i & 8) != 0 ? null : num;
        final String str3 = (i & 16) != 0 ? null : str2;
        sfkVar.getClass();
        return new vf3(new uin() { // from class: ffk
            @Override // defpackage.uin
            public final void f(ihn ihnVar) {
                long j2 = j;
                String str4 = str;
                hvp hvpVar = new hvp("MapWorker", cy3.i(j2, "retrieveMapsForUserRemoteId - ", "- ", str4));
                sfk sfkVar2 = sfkVar;
                IAllTrailsService iAllTrailsService = sfkVar2.u;
                boolean z2 = z;
                iAllTrailsService.getMapsByUserRemoteId(j2, str4, z2 ? "deep" : "shallow", num2, str3).E(tvu.b).w(tvu.c).b(new vnh(new moi(new u81((Object) sfkVar2, z2, (Object) hvpVar, (Object) ihnVar, (byte) 4), (byte) 22), new moi(new jfk(sfkVar2, ihnVar, (byte) 1), (byte) 23), cn1.e));
            }
        }, (byte) 2);
    }

    public static String p0(String str) {
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        StringBuilder sb = new StringBuilder(strNormalize.length());
        strNormalize.codePoints().filter(new IntPredicate() { // from class: hfk
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return Character.isBmpCodePoint(i);
            }
        }).forEach(new j2b(sb, (byte) 1));
        return sb.toString();
    }

    public static vf3 r0(sfk sfkVar, b40 b40Var) {
        sfkVar.getClass();
        b40Var.getClass();
        byte b = 2;
        return new vf3(new n8k(b40Var, sfkVar, false, b), b);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b0(String str, yk6 yk6Var) {
        mfk mfkVar;
        if (yk6Var instanceof mfk) {
            mfkVar = (mfk) yk6Var;
            int i = mfkVar.j;
            if ((i & Level.ALL_INT) != 0) {
                mfkVar.j = i - Level.ALL_INT;
            } else {
                mfkVar = new mfk(this, yk6Var);
            }
        } else {
            mfkVar = new mfk(this, yk6Var);
        }
        mfk mfkVar2 = mfkVar;
        Object objP = mfkVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mfkVar2.j;
        try {
            if (i2 == 0) {
                hzg.W(objP);
                xmk xmkVarG0 = g0(str);
                mfkVar2.j = 1;
                objP = p45.p(xmkVarG0, mfkVar2);
                if (objP == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objP);
            }
            objP.getClass();
            return hbk.a((b40) objP);
        } catch (Exception e) {
            cn3.K(mfkVar2.getContext());
            tfj.k(this.F, "MapWorker", "Error fetching map by slug", e, null, null, 24);
            return ((e instanceof HttpException) && ((HttpException) e).b == 404) ? gbk.a : fbk.a;
        }
    }

    public final vf3 c0(long j) {
        return new vf3(new n63(j, (Object) this, (byte) 2), (byte) 2);
    }

    public final Object d0(long j, yk6 yk6Var) {
        return ln1.K0(this.D, new nfk(this, j, null, (byte) 1), yk6Var);
    }

    public final Object e0(long j, yk6 yk6Var) {
        return ln1.K0(this.D, new ofk(this, j, null), yk6Var);
    }

    public final vf3 f0(long j) {
        return new vf3(new wek(this, j, (byte) 0), (byte) 2);
    }

    public final xmk g0(String str) {
        str.getClass();
        hvp hvpVar = new hvp("MapWorker", "getMapBySlug");
        return new xmk(oo3.S(h.b, new pfk(this, null, (byte) 0)), new api(new voi((Object) this, (Object) str, (Object) hvpVar, (byte) 8), (byte) 28), (byte) 1);
    }

    public final bfw h0(ArrayList arrayList, boolean z) {
        els elsVar = new els();
        return new bfw(new rew(new ifk(elsVar, arrayList, this, z), (byte) 1), new api(new v5k((Object) elsVar, (Object) this, (byte) 10), (byte) 25), (byte) 0);
    }

    public final de5 i0(long j) {
        return new de5(new zek(this, j, (byte) 1), (byte) 2);
    }

    public final void k0(long j, long j2) {
        Y(new kfk(j, 0L, j2));
    }

    public final dfw l0(List list, boolean z) {
        list.getClass();
        hvp hvpVar = new hvp("MapWorker", "retrieveMapsByRemoteId");
        return new dfw(oo3.S(h.b, new pfk(this, null, (byte) 2)), new api(new u81((Object) list, z, (Object) this, (Object) hvpVar, (byte) 3), (byte) 23));
    }

    public final vf3 n0(b40 b40Var) {
        b40Var.getClass();
        byte b = 2;
        return new vf3(new afk(b40Var, this, b), b);
    }

    public final ne5 o0(long j, a aVar) {
        aVar.getClass();
        byte b = 0;
        ank ankVar = new ank(new vmk(new bnk(new yek(this, j, b)), new zek(this, j, b), (byte) 2), new api(new qyj((Object) aVar, (byte) 4), (byte) 21), (byte) 1);
        q0b q0bVar = tvu.a;
        return new ymk(ankVar.e(q0bVar), new api(new bfk(this, b), (byte) 22)).g(q0bVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x0078, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x0098, please report this as an issue */
    public final Object q0(long j, boolean z, yk6 yk6Var) {
        qfk qfkVar;
        sfk sfkVar;
        Throwable th;
        Object fctVar;
        if (yk6Var instanceof qfk) {
            qfkVar = (qfk) yk6Var;
            int i = qfkVar.l;
            if ((i & Level.ALL_INT) != 0) {
                qfkVar.l = i - Level.ALL_INT;
            } else {
                qfkVar = new qfk(this, yk6Var);
            }
        } else {
            qfkVar = new qfk(this, yk6Var);
        }
        Object objK0 = qfkVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qfkVar.l;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = qfkVar.i;
            j = qfkVar.h;
            try {
                hzg.W(objK0);
                sfkVar = this;
                try {
                    fctVar = (b40) objK0;
                    ect ectVar = gct.c;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
            } catch (Throwable th3) {
                th = th3;
                sfkVar = this;
                ect ectVar3 = gct.c;
                fctVar = new fct(th);
            }
            if (gct.b(fctVar) == null) {
                tfj.b(sfkVar.F, "MapWorker", "Updated map local id " + j + " do not delete " + z, null, 12);
            } else {
                tfj.k(sfkVar.F, "MapWorker", "Failed to update map local id " + j + " do not delete " + z, null, null, null, 28);
            }
            return Unit.a;
        }
        hzg.W(objK0);
        try {
            ect ectVar4 = gct.c;
            io6 io6Var = this.D;
            sfkVar = this;
            try {
                rfk rfkVar = new rfk(sfkVar, j, z, null);
                qfkVar.h = j;
                qfkVar.i = z;
                qfkVar.l = 1;
                objK0 = ln1.K0(io6Var, rfkVar, qfkVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                j = j;
                z = z;
                fctVar = (b40) objK0;
                ect ectVar5 = gct.c;
                if (gct.b(fctVar) == null) {
                    tfj.b(sfkVar.F, "MapWorker", "Updated map local id " + j + " do not delete " + z, null, 12);
                } else {
                    tfj.k(sfkVar.F, "MapWorker", "Failed to update map local id " + j + " do not delete " + z, null, null, null, 28);
                }
                return Unit.a;
            } catch (Throwable th4) {
                th = th4;
                j = j;
                z = z;
                ect ectVar6 = gct.c;
                fctVar = new fct(th);
            }
        } catch (Throwable th5) {
            th = th5;
            sfkVar = this;
            th = th;
            ect ectVar7 = gct.c;
            fctVar = new fct(th);
            if (gct.b(fctVar) == null) {
                tfj.b(sfkVar.F, "MapWorker", "Updated map local id " + j + " do not delete " + z, null, 12);
            } else {
                tfj.k(sfkVar.F, "MapWorker", "Failed to update map local id " + j + " do not delete " + z, null, null, null, 28);
            }
            return Unit.a;
        }
        ect ectVar8 = gct.c;
        fctVar = new fct(th);
        if (gct.b(fctVar) == null) {
            tfj.b(sfkVar.F, "MapWorker", "Updated map local id " + j + " do not delete " + z, null, 12);
        } else {
            tfj.k(sfkVar.F, "MapWorker", "Failed to update map local id " + j + " do not delete " + z, null, null, null, 28);
        }
        return Unit.a;
    }

    public final ArrayList s0(Function1 function1, MapCollectionResponse mapCollectionResponse, boolean z, int i) {
        Object fctVar;
        long jB;
        long remoteId;
        ArrayList arrayList = new ArrayList();
        List<b40> maps = mapCollectionResponse.getMaps();
        maps.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (b40 b40Var : maps) {
            List listC = kotlin.collections.a.c(Long.valueOf(b40Var.getTrailId()));
            List<xwt> routes = b40Var.getRoutes();
            ArrayList arrayList3 = new ArrayList(jz4.q(10, routes));
            Iterator<T> it = routes.iterator();
            while (it.hasNext()) {
                arrayList3.add(Long.valueOf(((xwt) it.next()).getTrailRemoteId()));
            }
            oz4.w(arrayList2, CollectionsKt.s0(listC, arrayList3));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList2) {
            if (((Number) obj).longValue() > 0) {
                arrayList4.add(obj);
            }
        }
        List listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayList4));
        ArrayList arrayList5 = new ArrayList(jz4.q(10, listM0));
        Iterator it2 = listM0.iterator();
        while (it2.hasNext()) {
            arrayList5.add(v30.a(((Number) it2.next()).longValue()));
        }
        Continuation continuation = null;
        try {
            ect ectVar = gct.c;
            fctVar = (List) gn1.V(new v3k((Object) this, (Object) arrayList5, continuation, (byte) 22));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) != null) {
            tfj.k(this.F, "MapWorker", "Error retrieving trail remote ids " + arrayList5, null, null, null, 28);
        }
        for (b40 b40Var2 : mapCollectionResponse.getMaps()) {
            tfj.i(this.F, "MapWorker", d6e.i(b40Var2.getRemoteId(), "Processing map remote Id: "), null, 12);
            b40Var2.setDetailLevel(i);
            b40Var2.setObstacles(b40Var2.getObstacles());
            List<ggz> obstacles = b40Var2.getObstacles();
            if (obstacles != null) {
                List<ggz> list = obstacles;
                ArrayList arrayList6 = new ArrayList(jz4.q(10, list));
                for (ggz ggzVar : list) {
                    if (ggzVar != null) {
                        ggzVar.setAttributeType(ggz.b.Obstacle);
                    }
                    arrayList6.add(Unit.a);
                }
            }
            b40Var2.setMarkedForSync(false);
            wng wngVar = this.t;
            if (z) {
                jB = wngVar.b(b40Var2);
            } else {
                long localId = b40Var2.getLocalId();
                wngVar.a(b40Var2);
                jB = localId;
            }
            b40Var2.setLocalId(jB);
            if (b40Var2.getUser() != null) {
                wq10 user = b40Var2.getUser();
                user.getClass();
                remoteId = user.getRemoteId();
            } else {
                remoteId = 0;
            }
            long localId2 = b40Var2.getLocalId();
            long remoteId2 = b40Var2.getRemoteId();
            b40Var2.getTrailId();
            Y(new kfk(localId2, remoteId2, remoteId));
            if (function1 != null) {
                function1.invoke(b40Var2);
            }
            arrayList.add(b40Var2);
        }
        return arrayList;
    }
}
