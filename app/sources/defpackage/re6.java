package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.contentlist.collablists.CollabListSnackbarConfig;
import com.alltrails.alltrails.ui.contentlist.components.alertdialog.ListActionModalDialogConfig;
import com.alltrails.model.MapIdentifier;
import com.bumptech.glide.a;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class re6 extends bl20 implements zb6, mf7 {
    public final wvh A;
    public final x46 A1;
    public final wvh B;
    public final pw5 B1;
    public final tuc C;
    public final AtomicBoolean C1;
    public final a64 D;
    public final be5 D1;
    public final s9 E;
    public boolean E1;
    public final i77 F;
    public final xvh F1;
    public final g830 G;
    public final xvh G1;
    public final ene H;
    public final e6x H1;
    public final bf6 I;
    public final e6x I1;
    public final cd6 J;
    public final caz J1;
    public final ofy K;
    public final tfj L;
    public final bh10 M;
    public final ov9 N;
    public final tab O;
    public final ov9 P;
    public final zt9 Q;
    public final pl40 R;
    public final f2w S;
    public final e6x T;
    public final g1s U;
    public final al5 V;
    public final hpr W;
    public final nhn X;
    public final hpr Y;
    public final x93 Z;
    public final hz0 c;
    public final g0r d;
    public final j4i e;
    public final s0o f;
    public final sg6 g;
    public final qzi h;
    public final jpi i;
    public final hpr i1;
    public final n640 j;
    public final a k;
    public final vyx l;
    public final lsj m;
    public final wku n;
    public final q0b o;
    public final gif p;
    public final c06 q;
    public final ky10 r;
    public final hy10 s;
    public final j3h t;
    public final d4w u;
    public final k3l v;
    public final io6 w;
    public final qvy x;
    public final us00 y;
    public final x93 y1;
    public final com.alltrails.cmty.collab.lists.ui.a z;
    public final tnt z1;

    public re6(hz0 hz0Var, g0r g0rVar, j4i j4iVar, s0o s0oVar, sg6 sg6Var, qzi qziVar, jpi jpiVar, n640 n640Var, a aVar, vyx vyxVar, lsj lsjVar, wku wkuVar, jw5 jw5Var, q0b q0bVar, gif gifVar, io6 io6Var, c06 c06Var, ky10 ky10Var, hy10 hy10Var, j3h j3hVar, d4w d4wVar, k3l k3lVar, io6 io6Var2, qvy qvyVar, us00 us00Var, com.alltrails.cmty.collab.lists.ui.a aVar2, wvh wvhVar, wvh wvhVar2, tuc tucVar, a64 a64Var, ybp ybpVar, s9 s9Var, i77 i77Var, g830 g830Var, ene eneVar, bf6 bf6Var, cd6 cd6Var, ydk ydkVar, ofy ofyVar, tfj tfjVar, bh10 bh10Var, ov9 ov9Var, tab tabVar, ov9 ov9Var2, zt9 zt9Var, pl40 pl40Var, f2w f2wVar) {
        hz0Var.getClass();
        g0rVar.getClass();
        j4iVar.getClass();
        s0oVar.getClass();
        jpiVar.getClass();
        vyxVar.getClass();
        lsjVar.getClass();
        io6Var.getClass();
        ky10Var.getClass();
        hy10Var.getClass();
        io6Var2.getClass();
        us00Var.getClass();
        wvhVar.getClass();
        wvhVar2.getClass();
        ybpVar.getClass();
        s9Var.getClass();
        g830Var.getClass();
        eneVar.getClass();
        cd6Var.getClass();
        ydkVar.getClass();
        ofyVar.getClass();
        tfjVar.getClass();
        bh10Var.getClass();
        this.c = hz0Var;
        this.d = g0rVar;
        this.e = j4iVar;
        this.f = s0oVar;
        this.g = sg6Var;
        this.h = qziVar;
        this.i = jpiVar;
        this.j = n640Var;
        this.k = aVar;
        this.l = vyxVar;
        this.m = lsjVar;
        this.n = wkuVar;
        this.o = q0bVar;
        this.p = gifVar;
        this.q = c06Var;
        this.r = ky10Var;
        this.s = hy10Var;
        this.t = j3hVar;
        this.u = d4wVar;
        this.v = k3lVar;
        this.w = io6Var2;
        this.x = qvyVar;
        this.y = us00Var;
        this.z = aVar2;
        this.A = wvhVar;
        this.B = wvhVar2;
        this.C = tucVar;
        this.D = a64Var;
        this.E = s9Var;
        this.F = i77Var;
        this.G = g830Var;
        this.H = eneVar;
        this.I = bf6Var;
        this.J = cd6Var;
        this.K = ofyVar;
        this.L = tfjVar;
        this.M = bh10Var;
        this.N = ov9Var;
        this.O = tabVar;
        this.P = ov9Var2;
        this.Q = zt9Var;
        this.R = pl40Var;
        this.S = f2wVar;
        lxm lxmVarA = eneVar.a();
        y9a y9aVar = y9a.b;
        e6x e6xVarO = al6.O(new lg6(y9aVar, y9aVar, false, true, false, false, new CollabListSnackbarConfig.Empty(R.drawable.ic_denali_error, R.string.empty), null, lxmVarA, false));
        this.T = e6xVarO;
        this.U = oo3.s(e6xVarO);
        this.V = new al5();
        hpr hprVar = new hpr();
        this.W = hprVar;
        final byte b = 1;
        this.X = new nhn(hprVar, (byte) 1);
        hpr hprVar2 = new hpr();
        this.Y = hprVar2;
        this.Z = x93.J(ksw.RECENTLY_ADDED);
        this.i1 = new hpr();
        this.y1 = x93.J(Boolean.FALSE);
        final byte b2 = 0;
        this.z1 = qziVar instanceof nzi ? jw5Var.a(np1.SavedListsFetch, new jd6()) : qziVar instanceof kzi ? jw5Var.a(np1.RemoteListsFetch, new veu(this) { // from class: kd6
            public final /* synthetic */ re6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                byte b3 = b2;
                re6 re6Var = this.c;
                switch (b3) {
                    case 0:
                        z = !re6Var.h.b;
                        break;
                    default:
                        z = re6Var.h instanceof pzi;
                        break;
                }
                return Boolean.valueOf(z);
            }
        }) : jw5Var.a(np1.DownloadsFetch, new veu(this) { // from class: kd6
            public final /* synthetic */ re6 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                byte b3 = b;
                re6 re6Var = this.c;
                switch (b3) {
                    case 0:
                        z = !re6Var.h.b;
                        break;
                    default:
                        z = re6Var.h instanceof pzi;
                        break;
                }
                return Boolean.valueOf(z);
            }
        });
        x46 x46Var = new x46(g0rVar, jpiVar, io6Var);
        this.A1 = x46Var;
        this.B1 = new pw5();
        this.C1 = new AtomicBoolean(false);
        phn phnVar = new phn(new qin(ln1.I(hprVar2.w(q0bVar).s(new p36(new id6(this, (byte) 6), (byte) 23), Integer.MAX_VALUE), (vf3) x46Var.h), new p36(new id6(this, (byte) 7), (byte) 20), (byte) 0), new m00(new id6(this, b), (byte) 12), cn1.f, cn1.e);
        cn1.u0(1, "bufferSize");
        this.D1 = new be5(gjn.J(phnVar));
        bc6 bc6Var = new bc6(this, (byte) 2);
        f2i f2iVar = f2i.NONE;
        this.F1 = myh.a(f2iVar, bc6Var);
        this.G1 = myh.a(f2iVar, new bc6(this, (byte) 3));
        Continuation continuation = null;
        this.H1 = al6.O(null);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.I1 = al6.O(aaaVar);
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {s2l.u};
        dazVar.getClass();
        this.J1 = new caz("ContentListFragmentViewModel", nfyVarArr);
        boolean z = qziVar instanceof kzi;
        if (z && (sg6Var instanceof vji)) {
            ((vji) sg6Var).d = hy10Var;
            uq50.O(new ced(hy10Var.e, new pe6(this, continuation, b), (byte) 2), a930.G(this));
        }
        if (z) {
            uq50.O(new ced(ybpVar.f(), new pe6(this, continuation, b2), (byte) 2), a930.G(this));
        }
        if (qziVar instanceof yyi) {
            uq50.O(new ced(ydkVar.c, new qd6(this, continuation, (byte) 5), (byte) 2), a930.G(this));
            if (j740.H(qziVar)) {
                ln1.f0(a930.G(this), null, null, new xd6(this, continuation, b), 3);
            }
            if (j740.H(qziVar)) {
                pl40Var.j(a930.G(this));
            }
            if (j740.H(qziVar)) {
                zt9Var.K(a930.G(this));
            }
            if (j740.H(qziVar)) {
                f2wVar.p(a930.G(this));
            }
        }
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.V.d();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object B6(qzi qziVar, hy10 hy10Var, List list, yk6 yk6Var) {
        nd6 nd6Var;
        List list2;
        if (yk6Var instanceof nd6) {
            nd6Var = (nd6) yk6Var;
            int i = nd6Var.k;
            if ((i & Level.ALL_INT) != 0) {
                nd6Var.k = i - Level.ALL_INT;
            } else {
                nd6Var = new nd6(this, yk6Var);
            }
        } else {
            nd6Var = new nd6(this, yk6Var);
        }
        Object objU6 = nd6Var.i;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = nd6Var.k;
        boolean z = true;
        if (i2 == 0) {
            hzg.W(objU6);
            if (qziVar instanceof kzi) {
                nd6Var.h = list;
                nd6Var.k = 1;
                objU6 = U6(hy10Var, nd6Var);
                if (objU6 == obj) {
                    return obj;
                }
                list2 = list;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        list2 = nd6Var.h;
        hzg.W(objU6);
        f220 f220Var = (f220) objU6;
        if (f220Var != null) {
            fy10 fy10Var = f220Var.a.a;
            ws10 ws10Var = this.E.a.k;
            ws10Var.getClass();
            long jP = ws10Var.p();
            boolean z2 = jP == fy10Var.getOwnerId();
            boolean z3 = ((qx4) this.t.c).e(jP) != null;
            String description = fy10Var.getDescription();
            if (description == null) {
                description = "";
            }
            oy5 oy5Var = new oy5(0, this, re6.class, "editListFromListDescriptionTap", "editListFromListDescriptionTap()V", 0, HttpConstants.CR);
            if (!z2 && !z3 && description.length() <= 0) {
                z = false;
            }
            list2.add(new mf6(description, oy5Var, z));
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C6(yyi yyiVar, z620 z620Var, yk6 yk6Var) {
        od6 od6Var;
        if (yk6Var instanceof od6) {
            od6Var = (od6) yk6Var;
            int i = od6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                od6Var.j = i - Level.ALL_INT;
            } else {
                od6Var = new od6(this, yk6Var);
            }
        } else {
            od6Var = new od6(this, yk6Var);
        }
        Object objD6 = od6Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = od6Var.j;
        if (i2 == 0) {
            hzg.W(objD6);
            if (!yyiVar.f) {
                return kotlin.collections.a.c(E6());
            }
            od6Var.j = 1;
            objD6 = D6(z620Var, od6Var);
            if (objD6 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD6);
        }
        return CollectionsKt.t0((Collection) objD6, E6());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable D6(z620 z620Var, yk6 yk6Var) {
        pd6 pd6Var;
        vei veiVarB;
        vei veiVar;
        apy apyVarF;
        apy apyVar;
        vei veiVar2;
        yoy yoyVar;
        uoy uoyVar;
        bpy bpyVar;
        vei veiVar3;
        if (yk6Var instanceof pd6) {
            pd6Var = (pd6) yk6Var;
            int i = pd6Var.r;
            if ((i & Level.ALL_INT) != 0) {
                pd6Var.r = i - Level.ALL_INT;
            } else {
                pd6Var = new pd6(this, yk6Var);
            }
        } else {
            pd6Var = new pd6(this, yk6Var);
        }
        Object obj = pd6Var.p;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pd6Var.r;
        if (i2 == 0) {
            hzg.W(obj);
            veiVarB = kotlin.collections.a.b();
            veiVarB.add(jg6.b);
            if (z620Var != null) {
                long j = z620Var.a;
                apyVarF = dpy.f(String.valueOf(j));
                yoy yoyVar2 = new yoy(R.plurals.user_stats_activities_plural, (int) j);
                apyVar = new apy(z620Var.d);
                bpy bpyVar2 = new bpy(R.string.stats_distance);
                uoy uoyVarE = dpy.e(R.string.user_stats_year_title, dpy.f(String.valueOf(ZonedDateTime.now().getYear())));
                pd6Var.h = veiVarB;
                pd6Var.i = veiVarB;
                pd6Var.j = apyVarF;
                pd6Var.k = yoyVar2;
                pd6Var.l = apyVar;
                pd6Var.m = bpyVar2;
                pd6Var.n = uoyVarE;
                pd6Var.o = veiVarB;
                pd6Var.r = 1;
                Object objP = this.P.P(pd6Var);
                if (objP == vo6Var) {
                    return vo6Var;
                }
                veiVar2 = veiVarB;
                yoyVar = yoyVar2;
                uoyVar = uoyVarE;
                obj = objP;
                bpyVar = bpyVar2;
                veiVar3 = veiVar2;
                veiVar = veiVar3;
            } else {
                veiVar = veiVarB;
            }
            veiVarB.add(dg6.b);
            veiVarB.add(jf6.b);
            return kotlin.collections.a.a(veiVar);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        veiVar3 = pd6Var.o;
        uoy uoyVar2 = pd6Var.n;
        bpy bpyVar3 = pd6Var.m;
        apy apyVar2 = pd6Var.l;
        yoyVar = pd6Var.k;
        apy apyVar3 = pd6Var.j;
        vei veiVar4 = pd6Var.i;
        vei veiVar5 = pd6Var.h;
        hzg.W(obj);
        apyVar = apyVar2;
        apyVarF = apyVar3;
        veiVar2 = veiVar4;
        bpyVar = bpyVar3;
        uoyVar = uoyVar2;
        veiVar = veiVar5;
        veiVar3.add(new ig6(uoyVar, apyVarF, yoyVar, apyVar, bpyVar, (List) obj));
        veiVarB = veiVar2;
        veiVarB.add(dg6.b);
        veiVarB.add(jf6.b);
        return kotlin.collections.a.a(veiVar);
    }

    public final wf6 E6() {
        bf6 bf6Var = this.I;
        return new wf6(bf6Var.f, bf6Var, new oy5(0, this, re6.class, "onFilterSortButtonClicked", "onFilterSortButtonClicked()V", 0, (byte) 14));
    }

    @Override // defpackage.zb6
    public final void F() {
        this.j.getClass();
        this.W.g(new v4o((byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0270  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ea A[ADDED_TO_REGION] */
    public final Serializable F6(qzi qziVar, List list, boolean z, q4i q4iVar, boolean z2, boolean z3, z620 z620Var, yk6 yk6Var) {
        rd6 rd6Var;
        boolean z4;
        Object objC6;
        List list2;
        qzi qziVar2;
        boolean z5;
        q4i q4iVar2;
        List list3;
        boolean z6;
        List list4;
        Object objC;
        boolean z7;
        Collection collection;
        List list5;
        boolean z8;
        q4i q4iVar3;
        Object objS6;
        boolean z9;
        List list6;
        List list7;
        boolean z10;
        Collection collection2;
        boolean z11;
        List list8;
        qzi qziVar3;
        Object lf6Var;
        Collection collection3;
        List list9;
        qzi qziVar4;
        if (yk6Var instanceof rd6) {
            rd6Var = (rd6) yk6Var;
            int i = rd6Var.s;
            if ((i & Level.ALL_INT) != 0) {
                rd6Var.s = i - Level.ALL_INT;
            } else {
                rd6Var = new rd6(this, yk6Var);
            }
        } else {
            rd6Var = new rd6(this, yk6Var);
        }
        Object obj = rd6Var.q;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rd6Var.s;
        if (i2 == 0) {
            hzg.W(obj);
            List listB = kotlin.collections.a.b();
            rd6Var.h = qziVar;
            rd6Var.i = list;
            rd6Var.j = q4iVar;
            rd6Var.k = listB;
            rd6Var.l = listB;
            rd6Var.n = z;
            z4 = z2;
            rd6Var.o = z4;
            rd6Var.p = z3;
            rd6Var.s = 1;
            if (qziVar.b) {
                if (qziVar instanceof nzi) {
                    vei veiVarB = kotlin.collections.a.b();
                    veiVarB.add(of6.b);
                    veiVarB.add(if6.b);
                    objC = kotlin.collections.a.a(veiVarB);
                } else {
                    if (qziVar instanceof yyi) {
                        objC6 = C6((yyi) qziVar, z620Var, rd6Var);
                        if (objC6 != vo6Var) {
                            objC = (List) objC6;
                        }
                        return vo6Var;
                    }
                    if ((qziVar instanceof kzi) || (qziVar instanceof fzi) || (qziVar instanceof hzi)) {
                        objC = y9a.b;
                    } else {
                        if (!(qziVar instanceof czi) && !(qziVar instanceof gzi) && !(qziVar instanceof ozi) && !(qziVar instanceof pzi)) {
                            k530.a();
                            return null;
                        }
                        objC = kotlin.collections.a.c(E6());
                    }
                }
                objC6 = (Collection) objC;
            } else {
                objC6 = y9a.b;
            }
            if (objC6 != vo6Var) {
                list2 = list;
                qziVar2 = qziVar;
                z5 = z3;
                q4iVar2 = q4iVar;
                list3 = listB;
                obj = objC6;
                z6 = z;
                list4 = list3;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            z5 = rd6Var.p;
            boolean z12 = rd6Var.o;
            z6 = rd6Var.n;
            list4 = rd6Var.l;
            List list10 = rd6Var.k;
            q4iVar2 = rd6Var.j;
            list2 = rd6Var.i;
            qziVar2 = rd6Var.h;
            hzg.W(obj);
            z4 = z12;
            list3 = list10;
        } else {
            if (i2 == 2) {
                z5 = rd6Var.p;
                z8 = rd6Var.o;
                z7 = rd6Var.n;
                collection = rd6Var.m;
                list4 = rd6Var.l;
                List list11 = rd6Var.k;
                q4iVar2 = rd6Var.j;
                list2 = rd6Var.i;
                qziVar2 = rd6Var.h;
                hzg.W(obj);
                list5 = list11;
                q4iVar3 = q4iVar2;
                rd6Var.h = qziVar2;
                rd6Var.i = list2;
                rd6Var.j = q4iVar3;
                rd6Var.k = list5;
                rd6Var.l = list4;
                rd6Var.m = collection;
                rd6Var.n = z7;
                rd6Var.o = z8;
                rd6Var.p = z5;
                rd6Var.s = 3;
                objS6 = S6(z8, qziVar2, rd6Var);
                if (objS6 != vo6Var) {
                    List list12 = list5;
                    z9 = z5;
                    list6 = list4;
                    list7 = list12;
                    Collection collection4 = collection;
                    z10 = z7;
                    collection2 = collection4;
                    z11 = z8;
                    list8 = list2;
                    qziVar3 = qziVar2;
                    if (((Boolean) objS6).booleanValue()) {
                        list6.add(kf6.b);
                    }
                    if (qziVar3 instanceof fzi) {
                        list6.add(pf6.b);
                    }
                    if (!list8.isEmpty()) {
                        if (!list8.isEmpty()) {
                        }
                        list6.addAll(collection2);
                        list6.addAll(list8);
                    } else {
                        if (!list8.isEmpty()) {
                        }
                        list6.addAll(collection2);
                        list6.addAll(list8);
                    }
                    if (qziVar3 instanceof kzi) {
                        list6.add(nf6.b);
                    }
                    return kotlin.collections.a.a(list7);
                }
                return vo6Var;
            }
            if (i2 == 3) {
                boolean z13 = rd6Var.p;
                boolean z14 = rd6Var.o;
                boolean z15 = rd6Var.n;
                collection2 = rd6Var.m;
                List list13 = rd6Var.l;
                list7 = rd6Var.k;
                q4iVar3 = rd6Var.j;
                List list14 = rd6Var.i;
                qziVar3 = rd6Var.h;
                hzg.W(obj);
                objS6 = obj;
                z9 = z13;
                list6 = list13;
                z10 = z15;
                z11 = z14;
                list8 = list14;
                if (((Boolean) objS6).booleanValue()) {
                    list6.add(kf6.b);
                }
                if ((qziVar3 instanceof fzi) && qziVar3.b && !list8.isEmpty()) {
                    list6.add(pf6.b);
                }
                if (!list8.isEmpty() && z10) {
                    list6.addAll(collection2);
                    list6.add(vf6.b);
                } else {
                    if (!list8.isEmpty() && !z10) {
                        rd6Var.h = qziVar3;
                        rd6Var.i = list8;
                        rd6Var.j = null;
                        rd6Var.k = list7;
                        rd6Var.l = list6;
                        rd6Var.m = collection2;
                        rd6Var.n = z10;
                        rd6Var.o = z11;
                        rd6Var.p = z9;
                        rd6Var.s = 4;
                        if (qziVar3 != null) {
                            boolean z16 = qziVar3.b;
                            if (qziVar3 instanceof hzi) {
                                lf6Var = uf6.b;
                            } else if (qziVar3 instanceof fzi) {
                                lf6Var = qf6.b;
                            } else if (qziVar3 instanceof kzi) {
                                lf6Var = J6((kzi) qziVar3, z9, this.t, rd6Var);
                                if (lf6Var != vo6Var) {
                                    lf6Var = (kg6) lf6Var;
                                }
                            } else if (qziVar3 instanceof pzi) {
                                lf6Var = q4iVar3.a ? z11 ? sf6.b : tf6.b : new rf6(q4iVar3);
                            } else {
                                if (!(qziVar3 instanceof yyi)) {
                                    if (qziVar3 instanceof czi) {
                                        lf6Var = new lf6(z16);
                                    } else if ((qziVar3 instanceof nzi) || (qziVar3 instanceof ozi) || (qziVar3 instanceof gzi)) {
                                        obj = null;
                                    }
                                    if (obj != vo6Var) {
                                        collection3 = collection2;
                                        list9 = list7;
                                        qziVar4 = qziVar3;
                                    }
                                    return vo6Var;
                                }
                                lf6Var = new ff6(z16);
                            }
                            obj = lf6Var;
                            if (obj != vo6Var) {
                                collection3 = collection2;
                                list9 = list7;
                                qziVar4 = qziVar3;
                            }
                            return vo6Var;
                        }
                        k530.a();
                        return null;
                    }
                    list6.addAll(collection2);
                    list6.addAll(list8);
                }
                if ((qziVar3 instanceof kzi) && qziVar3.b && !list8.isEmpty()) {
                    list6.add(nf6.b);
                }
                return kotlin.collections.a.a(list7);
            }
            if (i2 != 4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            collection3 = rd6Var.m;
            list6 = rd6Var.l;
            list9 = rd6Var.k;
            list8 = rd6Var.i;
            qziVar4 = rd6Var.h;
            hzg.W(obj);
        }
        kg6 kg6Var = (kg6) obj;
        if (kg6Var != null) {
            if (qziVar4 instanceof yyi) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collection3) {
                    if (!(((kg6) obj2) instanceof wf6)) {
                        arrayList.add(obj2);
                    }
                }
                list6.addAll(arrayList);
            }
            list6.add(kg6Var);
        }
        Unit unit = Unit.a;
        qziVar3 = qziVar4;
        list7 = list9;
        if (qziVar3 instanceof kzi) {
            list6.add(nf6.b);
        }
        return kotlin.collections.a.a(list7);
        Collection collection5 = (Collection) obj;
        rd6Var.h = qziVar2;
        rd6Var.i = list2;
        rd6Var.j = q4iVar2;
        rd6Var.k = list3;
        rd6Var.l = list4;
        rd6Var.m = collection5;
        rd6Var.n = z6;
        rd6Var.o = z4;
        rd6Var.p = z5;
        rd6Var.s = 2;
        if (B6(qziVar2, this.s, list4, rd6Var) != vo6Var) {
            z7 = z6;
            collection = collection5;
            list5 = list3;
            z8 = z4;
            q4iVar3 = q4iVar2;
            rd6Var.h = qziVar2;
            rd6Var.i = list2;
            rd6Var.j = q4iVar3;
            rd6Var.k = list5;
            rd6Var.l = list4;
            rd6Var.m = collection;
            rd6Var.n = z7;
            rd6Var.o = z8;
            rd6Var.p = z5;
            rd6Var.s = 3;
            objS6 = S6(z8, qziVar2, rd6Var);
            if (objS6 != vo6Var) {
                List list15 = list5;
                z9 = z5;
                list6 = list4;
                list7 = list15;
                Collection collection6 = collection;
                z10 = z7;
                collection2 = collection6;
                z11 = z8;
                list8 = list2;
                qziVar3 = qziVar2;
                if (((Boolean) objS6).booleanValue()) {
                    list6.add(kf6.b);
                }
                if (qziVar3 instanceof fzi) {
                    list6.add(pf6.b);
                }
                if (!list8.isEmpty()) {
                    if (!list8.isEmpty()) {
                    }
                    list6.addAll(collection2);
                    list6.addAll(list8);
                } else {
                    if (!list8.isEmpty()) {
                    }
                    list6.addAll(collection2);
                    list6.addAll(list8);
                }
                if (qziVar3 instanceof kzi) {
                    list6.add(nf6.b);
                }
                return kotlin.collections.a.a(list7);
            }
        }
        return vo6Var;
    }

    public final void G6(fu6 fu6Var) {
        fu6Var.getClass();
        ln1.f0(a930.G(this), null, null, new sd6(this, fu6Var, null), 3);
    }

    public final ji6 H6(b40 b40Var, d4y d4yVar, Context context, qzi qziVar, lxm lxmVar) {
        wq10 user;
        boolean zF = Intrinsics.f(b40Var.getPresentationType(), "track");
        g0r g0rVar = this.d;
        if (!zF) {
            return new li6(this.m.a(b40Var, context, g0rVar.e(), d4yVar.a(b40Var), qziVar instanceof fzi));
        }
        lvp lvpVarA = d4yVar.a(b40Var);
        boolean zE = g0rVar.e();
        ws10 ws10Var = this.E.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        this.n.getClass();
        tb20 tb20Var = ug.i;
        qziVar.getClass();
        if ((qziVar.b || !(qziVar instanceof yyi)) && (jP == 0 || (user = b40Var.getUser()) == null || user.getRemoteId() != jP)) {
            tb20Var = vg.i;
        }
        return new ki6(uf30.A(b40Var, lvpVarA, context, zE, tb20Var, this.D.a(b40Var), !(qziVar instanceof yyi), lxmVar));
    }

    @Override // defpackage.zb6
    public final void I(MapIdentifier mapIdentifier) {
        ln1.f0(a930.G(this), null, null, new l26((Object) mapIdentifier, (Object) this, (Continuation) null, (byte) 8), 3);
    }

    public final lg6 I6() {
        return (lg6) this.T.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J6(kzi kziVar, boolean z, j3h j3hVar, yk6 yk6Var) {
        be6 be6Var;
        int i;
        if (yk6Var instanceof be6) {
            be6Var = (be6) yk6Var;
            int i2 = be6Var.k;
            if ((i2 & Level.ALL_INT) != 0) {
                be6Var.k = i2 - Level.ALL_INT;
            } else {
                be6Var = new be6(this, yk6Var);
            }
        } else {
            be6Var = new be6(this, yk6Var);
        }
        Object objO = be6Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = be6Var.k;
        if (i3 == 0) {
            hzg.W(objO);
            int i4 = (kziVar.b || (z && ((qx4) j3hVar.c).e(kziVar.d) != null)) ? 1 : 0;
            e1s e1sVar = this.s.d;
            be6Var.h = i4;
            be6Var.k = 1;
            objO = cn3.O(e1sVar, be6Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
            i = i4;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = be6Var.h;
            hzg.W(objO);
        }
        if (objO instanceof e220) {
            return yf6.b;
        }
        return i != 0 ? xf6.b : fg6.b;
    }

    public final i9p K6(rg6 rg6Var) {
        if (rg6Var != null) {
            boolean z = rg6Var instanceof ng6;
            e6x e6xVar = this.I1;
            if (z) {
                return (i9p) ((Map) e6xVar.getValue()).get(new v30(((ng6) rg6Var).d.f.b));
            }
            if (rg6Var instanceof qg6) {
                Map map = (Map) e6xVar.getValue();
                t60 t60Var = ((qg6) rg6Var).a;
                return (i9p) map.get(t60Var != null ? new v30(t60Var.f.b) : null);
            }
        }
        return null;
    }

    @Override // defpackage.zb6
    public final void L() {
        if (this.h instanceof kzi) {
            this.c.b(new fen(wn0.ExploreTrails, yn0.List, ao0.NoContent, null, 17));
        }
        this.j.getClass();
        this.W.g(new v4o((byte) 11));
    }

    @Override // defpackage.zb6
    public final void L2() {
        zt9 zt9Var = this.Q;
        ((hz0) zt9Var.e).b(new acx(null, zt9Var.k(), ut0.Card, null));
    }

    public final void L6() {
        ln1.f0(a930.G(this), null, null, new xd6(this, null, (byte) 2), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M6(hy10 hy10Var, yk6 yk6Var) {
        de6 de6Var;
        h220 h220Var;
        fy10 fy10Var;
        if (yk6Var instanceof de6) {
            de6Var = (de6) yk6Var;
            int i = de6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                de6Var.j = i - Level.ALL_INT;
            } else {
                de6Var = new de6(this, yk6Var);
            }
        } else {
            de6Var = new de6(this, yk6Var);
        }
        Object objO = de6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = de6Var.j;
        boolean isCollaborative = false;
        if (i2 == 0) {
            hzg.W(objO);
            if (this.h instanceof kzi) {
                e1s e1sVar = hy10Var.d;
                de6Var.j = 1;
                objO = cn3.O(e1sVar, de6Var);
                if (objO == vo6Var) {
                    return vo6Var;
                }
            }
            return Boolean.valueOf(isCollaborative);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objO);
        f220 f220Var = objO instanceof f220 ? (f220) objO : null;
        if (f220Var != null && (h220Var = f220Var.a) != null && (fy10Var = h220Var.a) != null) {
            isCollaborative = fy10Var.getIsCollaborative();
        }
        return Boolean.valueOf(isCollaborative);
    }

    @Override // defpackage.zb6
    public final void N1() {
        this.F.c(new uln((byte) 24));
        L6();
    }

    public final void N6(mm0 mm0Var) {
        mm0Var.getClass();
        this.j.getClass();
        this.W.g(new k5o(mm0Var));
    }

    public final void O6() {
        ksw kswVar = (ksw) this.Z.K();
        if (kswVar == null) {
            kswVar = ksw.RECENTLY_ADDED;
        }
        ln1.f0(a930.G(this), null, null, new qx5(this, kswVar, null, (byte) 11), 3);
    }

    public final void P6() {
        if (!this.f.isConnected()) {
            R6(false);
        } else {
            this.i1.g(Unit.a);
            R6(true);
        }
    }

    @Override // defpackage.zb6
    public final void Q3() {
        this.j.getClass();
        this.W.g(new v4o((byte) 9));
    }

    public final void Q6() {
        this.j.getClass();
        this.W.g(new v4o((byte) 7));
    }

    public final void R6(boolean z) {
        while (true) {
            e6x e6xVar = this.T;
            Object value = e6xVar.getValue();
            boolean z2 = z;
            if (e6xVar.k(value, lg6.a((lg6) value, null, null, false, z2, false, false, null, null, false, 4087))) {
                return;
            } else {
                z = z2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S6(boolean z, qzi qziVar, yk6 yk6Var) {
        ge6 ge6Var;
        if (yk6Var instanceof ge6) {
            ge6Var = (ge6) yk6Var;
            int i = ge6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ge6Var.j = i - Level.ALL_INT;
            } else {
                ge6Var = new ge6(this, yk6Var);
            }
        } else {
            ge6Var = new ge6(this, yk6Var);
        }
        Object objO = ge6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ge6Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            if (z && (qziVar instanceof kzi)) {
                e1s e1sVar = this.s.d;
                ge6Var.j = 1;
                objO = cn3.O(e1sVar, ge6Var);
                if (objO == vo6Var) {
                    return vo6Var;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objO);
        boolean z2 = objO instanceof e220 ? false : true;
        return Boolean.valueOf(z2);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object T6(List list, ksw kswVar, yk6 yk6Var) {
        me6 me6Var;
        ArrayList arrayListY;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List listB0;
        List listV0;
        if (yk6Var instanceof me6) {
            me6Var = (me6) yk6Var;
            int i = me6Var.m;
            if ((i & Level.ALL_INT) != 0) {
                me6Var.m = i - Level.ALL_INT;
            } else {
                me6Var = new me6(this, yk6Var);
            }
        } else {
            me6Var = new me6(this, yk6Var);
        }
        Object obj = me6Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = me6Var.m;
        if (i2 == 0) {
            arrayListY = rr4.y(obj);
            List list2 = list;
            arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!j740.M((rg6) obj2)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list2) {
                if (j740.M((rg6) obj3)) {
                    arrayList4.add(obj3);
                }
            }
            int i3 = md6.a[kswVar.ordinal()];
            if (i3 == 1) {
                listB0 = CollectionsKt.B0(arrayList4, new gp6((byte) 25));
            } else if (i3 == 2) {
                listB0 = CollectionsKt.B0(arrayList4, new gp6((byte) 26));
            } else if (i3 == 3) {
                listB0 = CollectionsKt.B0(arrayList4, new gp6((byte) 27));
            } else if (i3 != 4) {
                listB0 = arrayList4;
                if (i3 != 5) {
                    k530.a();
                    return null;
                }
            } else {
                a9 a9Var = new a9(new k0(this.v.q(), (byte) 19), arrayList4, (byte) 17);
                me6Var.h = kswVar;
                me6Var.i = arrayListY;
                me6Var.j = arrayList;
                me6Var.m = 1;
                Object objM = cn3.M(a9Var, me6Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
                arrayList2 = arrayListY;
                obj = objM;
                arrayList3 = arrayList;
            }
            listV0 = listB0;
            if (md6.a[kswVar.ordinal()] == 2) {
                listV0 = CollectionsKt.v0(listB0);
            }
            arrayListY.addAll(arrayList);
            arrayListY.addAll(listV0);
            return arrayListY;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList3 = me6Var.j;
        arrayList2 = me6Var.i;
        kswVar = me6Var.h;
        hzg.W(obj);
        List list3 = (List) obj;
        arrayList = arrayList3;
        arrayListY = arrayList2;
        listB0 = list3;
        listV0 = listB0;
        if (md6.a[kswVar.ordinal()] == 2) {
            listV0 = CollectionsKt.v0(listB0);
        }
        arrayListY.addAll(arrayList);
        arrayListY.addAll(listV0);
        return arrayListY;
    }

    @Override // defpackage.zb6
    public final void U1(long j, boolean z) {
        this.j.getClass();
        this.W.g(new w5o(j, z));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object U6(hy10 hy10Var, yk6 yk6Var) {
        qe6 qe6Var;
        if (yk6Var instanceof qe6) {
            qe6Var = (qe6) yk6Var;
            int i = qe6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                qe6Var.j = i - Level.ALL_INT;
            } else {
                qe6Var = new qe6(this, yk6Var);
            }
        } else {
            qe6Var = new qe6(this, yk6Var);
        }
        Object objO = qe6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qe6Var.j;
        if (i2 == 0) {
            hzg.W(objO);
            e1s e1sVar = hy10Var.d;
            qe6Var.j = 1;
            objO = cn3.O(e1sVar, qe6Var);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        if (objO instanceof f220) {
            return (f220) objO;
        }
        return null;
    }

    @Override // defpackage.mf7
    public final void V4(h57 h57Var, Long l, boolean z) {
        h57Var.getClass();
        this.F.V4(h57Var, l, z);
    }

    @Override // defpackage.zb6
    public final void V5(kg6 kg6Var) {
        kg6Var.getClass();
        ji6 ki6Var = null;
        qzi qziVar = this.h;
        if (qziVar != null) {
            boolean z = qziVar instanceof hzi;
            hz0 hz0Var = this.c;
            if (z || (qziVar instanceof kzi)) {
                hz0Var.b(new e1t());
            } else if (qziVar instanceof pzi) {
                ag6 ag6Var = kg6Var instanceof ag6 ? (ag6) kg6Var : null;
                if (ag6Var != null) {
                    hz0Var.b(new bv8(String.valueOf(ag6Var.b.a.a.a)));
                }
            }
        }
        if (kg6Var instanceof zf6) {
            ki6Var = ((zf6) kg6Var).b;
        } else if (kg6Var instanceof hg6) {
            ki6Var = new mi6(((hg6) kg6Var).b);
        } else if (kg6Var instanceof ag6) {
            ki6Var = ((ag6) kg6Var).b;
        } else if (kg6Var instanceof gf6) {
            ki6Var = new ki6(((gf6) kg6Var).b);
        }
        if (ki6Var == null) {
            return;
        }
        cj9 cj9VarC0 = ln1.C0(this.g.b(ki6Var).k(this.o).g(this.p), "ContentListFragmentViewModel", new bc6(this, (byte) 1), 2);
        al5 al5Var = this.V;
        al5Var.getClass();
        al5Var.a(cj9VarC0);
    }

    public final ji6 V6(rg6 rg6Var, g0r g0rVar, d4y d4yVar, dhb dhbVar, Context context, qzi qziVar, i9p i9pVar, lxm lxmVar) {
        if (rg6Var != null) {
            if (rg6Var instanceof qg6) {
                t60 t60Var = ((qg6) rg6Var).a;
                if (t60Var != null) {
                    boolean zE = g0rVar.e();
                    d4yVar.getClass();
                    w6v w6vVar = w6v.BROAD;
                    w6vVar.getClass();
                    lxmVar.getClass();
                    try {
                        return new mi6(hct.v(t60Var, context, d4yVar, dhbVar, w6vVar, new qiz(zE), null, lxmVar));
                    } catch (Exception e) {
                        y.c("TrailCardFormattingExtensions", "Error converting trail data to UI model: " + t60Var + " - " + e, true);
                    }
                }
                return null;
            }
            if (rg6Var instanceof pg6) {
                return H6(((pg6) rg6Var).a, d4yVar, context, qziVar, lxmVar);
            }
            if (rg6Var instanceof ng6) {
                return new mi6(hct.v(((ng6) rg6Var).d, context, d4yVar, dhbVar, w6v.BROAD, new qiz(g0rVar.e()), (208 & 64) != 0 ? null : i9pVar, lxmVar));
            }
            if (rg6Var instanceof mg6) {
                return H6(((mg6) rg6Var).d, d4yVar, context, qziVar, lxmVar);
            }
            if (rg6Var instanceof og6) {
                return ((og6) rg6Var).a;
            }
        }
        k530.a();
        return null;
    }

    public final void W6(boolean z) {
        if (!z) {
            qzi qziVar = this.h;
            if ((qziVar instanceof nzi) && qziVar.b) {
                ln1.f0(a930.G(this), null, null, new xd6(this, null, (byte) 8), 3);
            }
        }
        this.y1.g(Boolean.valueOf(z));
    }

    @Override // defpackage.zb6
    public final void a3() {
        this.W.g(new x6o((baw) this.j.d));
    }

    @Override // defpackage.zb6
    public final void d6() {
        this.j.getClass();
        this.W.g(new v4o((byte) 3));
    }

    @Override // defpackage.zb6
    public final void j2(long j) {
        ListActionModalDialogConfig.DeleteMapListItem deleteMapListItem = new ListActionModalDialogConfig.DeleteMapListItem(j);
        this.j.getClass();
        this.W.g(new wi9(deleteMapListItem));
    }

    @Override // defpackage.zb6
    public final void j5(wt0 wt0Var, boolean z) {
        zt9 zt9Var = this.Q;
        ((hz0) zt9Var.e).b(new acx(Boolean.valueOf(z), zt9Var.k(), ut0.Tile, wt0Var));
    }

    @Override // defpackage.zb6
    public final void j6() {
        this.c.b(new pu6(ck0.SavedTab));
        this.E1 = true;
        this.j.getClass();
        this.W.g(new s6o());
    }

    @Override // defpackage.un
    public final void n0() {
        N6(mm0.ActivityYouNullState);
        Unit unit = Unit.a;
        cd6 cd6Var = this.J;
        hz0 hz0Var = cd6Var.a;
        if0 if0Var = if0.FirstPartyProfileActivities;
        kf0 kf0Var = kf0.NoContent;
        gf0 gf0Var = gf0.Navigator;
        uo1 uo1VarA = cd6Var.b.a();
        hz0Var.b(new a95(gf0Var, if0Var, kf0Var, uo1VarA != null ? uo1VarA.getAnalyticsId() : null));
    }

    @Override // defpackage.zb6
    public final void n3(goi goiVar) {
        ListId listId;
        qzi qziVar = this.h;
        nzi nziVar = qziVar instanceof nzi ? (nzi) qziVar : null;
        if (nziVar == null) {
            return;
        }
        boolean z = goiVar instanceof foi;
        hz0 hz0Var = this.c;
        if (z) {
            hz0Var.b(new w((byte) 12));
        } else if (goiVar instanceof eoi) {
            this.F.c(new dlu(qziVar.b));
        } else {
            if (!(goiVar instanceof doi)) {
                k530.a();
                return;
            }
            ListId listId2 = ((doi) goiVar).a;
            Long lValueOf = listId2 != null ? Long.valueOf(listId2.b) : null;
            Iterator it = I6().b.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                kg6 kg6Var = (kg6) it.next();
                zf6 zf6Var = kg6Var instanceof zf6 ? (zf6) kg6Var : null;
                goi goiVar2 = zf6Var != null ? zf6Var.b : null;
                doi doiVar = goiVar2 instanceof doi ? (doi) goiVar2 : null;
                if (Intrinsics.f((doiVar == null || (listId = doiVar.a) == null) ? null : Long.valueOf(listId.b), lValueOf)) {
                    break;
                } else {
                    i++;
                }
            }
            hz0Var.b(new wei(Long.valueOf(i), String.valueOf(((doi) goiVar).a.b)));
        }
        ws10 ws10Var = this.E.a.k;
        ws10Var.getClass();
        ln1.f0(a930.G(this), null, null, new t36(this, nziVar, ws10Var.r(nziVar.d), goiVar, (Continuation) null), 3);
    }

    @Override // defpackage.zb6
    public final void o() {
        this.c.b(new qen(yn0.List, ao0.NoContent, null, 9));
    }

    @Override // defpackage.zb6
    public final void o4() {
        ws10 ws10Var = this.E.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        mb20 mb20VarQ = ws10Var.q();
        this.j.getClass();
        this.W.g(new y5o(jP, mb20VarQ));
    }

    @Override // defpackage.zb6
    public final void r(goi goiVar) {
        qzi qziVar = this.h;
        Continuation continuation = null;
        if ((qziVar instanceof nzi ? (nzi) qziVar : null) == null) {
            return;
        }
        if ((goiVar instanceof doi) || (goiVar instanceof foi)) {
            ln1.f0(a930.G(this), null, null, new qx5(this, goiVar, continuation, (byte) 10), 3);
        } else {
            if (goiVar instanceof eoi) {
                return;
            }
            k530.a();
        }
    }

    @Override // defpackage.zb6
    public final void w() {
        zt9 zt9Var = this.Q;
        Long lK = zt9Var.k();
        if (lK != null) {
            ((hz0) zt9Var.e).b(new xbx(Long.valueOf(lK.longValue())));
        }
    }

    @Override // defpackage.zb6
    public final void z3() {
        this.F.c(new clu(wr0.CustomRoutesTab));
        L6();
    }
}
