package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import com.alltrails.alltrails.R;
import io.ktor.sse.ServerSentEventKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dfs extends bl20 implements lit {
    public final e1s A;
    public final ycd B;
    public final mgl C;
    public final mgl D;
    public final mgl E;
    public final mgl F;
    public final mgl G;
    public final e6x H;
    public final qbk I;
    public final xcs J;
    public final nv5 c;
    public final ti00 d;
    public final g0r e;
    public final io6 f;
    public final hz0 g;
    public final i3t h;
    public final c06 i;
    public final nxe j;
    public final sfk k;
    public final k8r l;
    public final ofy m;
    public final e0t n;
    public final a64 o;
    public final vyx p;
    public final ete q;
    public final s0o r;
    public final xte s;
    public final p9b t;
    public final o84 u;
    public final zt9 v;
    public final w110 w;
    public final e6x x;
    public final g1s y;
    public final m4w z;

    public dfs(nv5 nv5Var, ti00 ti00Var, g0r g0rVar, io6 io6Var, hz0 hz0Var, i3t i3tVar, c06 c06Var, nxe nxeVar, sfk sfkVar, k8r k8rVar, ofy ofyVar, e0t e0tVar, a64 a64Var, vyx vyxVar, ete eteVar, s0o s0oVar, xte xteVar, p9b p9bVar, o84 o84Var, zt9 zt9Var, w110 w110Var, hys hysVar) {
        ti00Var.getClass();
        g0rVar.getClass();
        io6Var.getClass();
        hz0Var.getClass();
        i3tVar.getClass();
        nxeVar.getClass();
        sfkVar.getClass();
        k8rVar.getClass();
        ofyVar.getClass();
        vyxVar.getClass();
        eteVar.getClass();
        s0oVar.getClass();
        xteVar.getClass();
        this.c = nv5Var;
        this.d = ti00Var;
        this.e = g0rVar;
        this.f = io6Var;
        this.g = hz0Var;
        this.h = i3tVar;
        this.i = c06Var;
        this.j = nxeVar;
        this.k = sfkVar;
        this.l = k8rVar;
        this.m = ofyVar;
        this.n = e0tVar;
        this.o = a64Var;
        this.p = vyxVar;
        this.q = eteVar;
        this.r = s0oVar;
        this.s = xteVar;
        this.t = p9bVar;
        this.u = o84Var;
        this.v = zt9Var;
        this.w = w110Var;
        eei eeiVar = new eei(cei.o, false, "", R.string.title_select_trail_for_recording, false, false, false, false);
        y9a y9aVar = y9a.b;
        final byte b = 0;
        e6x e6xVarO = al6.O(new ecs(false, false, null, null, 0L, null, null, null, false, "", R.string.activity_details_your_route_label, eeiVar, "", false, "", "", 0, "", "", y9aVar, 0.0f, "", false, igt.HIDE, false, y9aVar, y9aVar, false, false, null, rh.a));
        this.x = e6xVarO;
        this.y = oo3.s(e6xVarO);
        Continuation continuation = null;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.z = m4wVarC;
        this.A = oo3.r(m4wVarC);
        this.B = hysVar.n();
        this.C = new mgl();
        mgl mglVar = new mgl();
        this.D = mglVar;
        mgl mglVar2 = new mgl(Float.valueOf(0.0f));
        this.E = mglVar2;
        this.F = new mgl("");
        mgl mglVar3 = new mgl(0);
        this.G = mglVar3;
        this.H = al6.O(Boolean.FALSE);
        this.I = new qbk();
        final xcs xcsVar = new xcs();
        ln1.m0(mglVar3, mglVar, new Function2() { // from class: ies
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                byte b2 = b;
                xcs xcsVar2 = xcsVar;
                Integer num = (Integer) obj;
                switch (b2) {
                    case 0:
                        Integer num2 = (Integer) obj2;
                        int iMin = Math.min(255, Math.max(0, (num.intValue() * 255) / 300));
                        mgl mglVar4 = xcsVar2.c;
                        num2.getClass();
                        mglVar4.k(Integer.valueOf(r05.d(num2.intValue(), iMin)));
                        break;
                    default:
                        Float f = (Float) obj2;
                        float fMin = Math.min(f.floatValue(), Math.max(0.0f, (f.floatValue() * num.intValue()) / 300.0f));
                        xcsVar2.d.k(Float.valueOf(fMin));
                        xcsVar2.e.k(Float.valueOf(f.floatValue() - fMin));
                        break;
                }
                return Unit.a;
            }
        });
        final byte b2 = 1;
        ln1.m0(mglVar3, mglVar2, new Function2() { // from class: ies
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                byte b3 = b2;
                xcs xcsVar2 = xcsVar;
                Integer num = (Integer) obj;
                switch (b3) {
                    case 0:
                        Integer num2 = (Integer) obj2;
                        int iMin = Math.min(255, Math.max(0, (num.intValue() * 255) / 300));
                        mgl mglVar4 = xcsVar2.c;
                        num2.getClass();
                        mglVar4.k(Integer.valueOf(r05.d(num2.intValue(), iMin)));
                        break;
                    default:
                        Float f = (Float) obj2;
                        float fMin = Math.min(f.floatValue(), Math.max(0.0f, (f.floatValue() * num.intValue()) / 300.0f));
                        xcsVar2.d.k(Float.valueOf(fMin));
                        xcsVar2.e.k(Float.valueOf(f.floatValue() - fMin));
                        break;
                }
                return Unit.a;
            }
        });
        this.J = xcsVar;
        o84Var.m = a930.G(this);
        zt9Var.e = a930.G(this);
        ced cedVar = new ced(o84Var.q(), new uds(o84Var, (Continuation) null), (byte) 2);
        mr4 mr4Var = (mr4) o84Var.m;
        if (mr4Var == null) {
            Intrinsics.l(Action.SCOPE_ATTRIBUTE);
            throw null;
        }
        uq50.O(cedVar, mr4Var);
        e6x e6xVar = (e6x) o84Var.r;
        e6x e6xVar2 = (e6x) o84Var.n;
        ced cedVar2 = new ced(j740.v(ut3.e0(e6xVar, j740.v(new olm(e6xVar2, (byte) 5)), j740.v(new olm(e6xVar2, (byte) 6)), ((xil) o84Var.i).e, (e6x) o84Var.s, new hes(o84Var, null))), new vds(o84Var, continuation, b), (byte) 2);
        mr4 mr4Var2 = (mr4) o84Var.m;
        if (mr4Var2 == null) {
            Intrinsics.l(Action.SCOPE_ATTRIBUTE);
            throw null;
        }
        uq50.O(cedVar2, mr4Var2);
        ced cedVar3 = new ced(new w8b(new olm(e6xVar2, (byte) 3), (byte) 1), new vds(o84Var, continuation, b2), (byte) 2);
        mr4 mr4Var3 = (mr4) o84Var.m;
        if (mr4Var3 == null) {
            Intrinsics.l(Action.SCOPE_ATTRIBUTE);
            throw null;
        }
        uq50.O(cedVar3, mr4Var3);
        ln1.f0(a930.G(this), null, null, new res(this, continuation, b), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable B6(b40 b40Var, yk6 yk6Var) {
        tes tesVar;
        cpy cpyVar;
        ArrayList arrayList;
        if (yk6Var instanceof tes) {
            tesVar = (tes) yk6Var;
            int i = tesVar.l;
            if ((i & Level.ALL_INT) != 0) {
                tesVar.l = i - Level.ALL_INT;
            } else {
                tesVar = new tes(this, yk6Var);
            }
        } else {
            tesVar = new tes(this, yk6Var);
        }
        Object obj = tesVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tesVar.l;
        tu tuVar = null;
        if (i2 == 0) {
            hzg.W(obj);
            te9 te9Var = xe9.Companion;
            Integer difficulty = b40Var.getDifficulty();
            te9Var.getClass();
            xe9 xe9VarA = te9.a(difficulty);
            cpy textUnresolved = xe9VarA != null ? xe9VarA.toTextUnresolved() : null;
            List<ggz> obstacles = b40Var.getObstacles();
            if (obstacles == null) {
                obstacles = y9a.b;
            }
            List<ro5> conditionReportResponses = b40Var.getConditionReportResponses();
            if (conditionReportResponses == null) {
                conditionReportResponses = y9a.b;
            }
            tesVar.h = b40Var;
            tesVar.i = textUnresolved;
            tesVar.l = 1;
            Serializable serializableA = ((zte) this.s).a(obstacles, conditionReportResponses, tesVar);
            if (serializableA == vo6Var) {
                return vo6Var;
            }
            cpy cpyVar2 = textUnresolved;
            obj = serializableA;
            cpyVar = cpyVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cpyVar = tesVar.i;
            b40Var = tesVar.h;
            hzg.W(obj);
        }
        List list = (List) obj;
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String name = ((ggz) it.next()).getName();
            name.getClass();
            arrayList2.add(new apy(name));
        }
        List<String> trailInfoUids = b40Var.getTrailInfoUids();
        if (trailInfoUids != null) {
            List<String> list3 = trailInfoUids;
            arrayList = new ArrayList(jz4.q(10, list3));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList.add(new apy(CollectionsKt.b0(StringsKt__StringsKt.split$default((String) it2.next(), new String[]{"-"}, false, 0, 6, null), ServerSentEventKt.SPACE, null, null, new jtr((byte) 15), 30)));
            }
        } else {
            arrayList = null;
        }
        tu tuVar2 = cpyVar != null ? new tu(new bpy(R.string.activity_details_difficulty_title), isg.G(cpyVar)) : null;
        tu tuVar3 = list.isEmpty() ? null : new tu(new bpy(R.string.activity_details_conditions_title), isg.c0(arrayList2));
        if (arrayList != null && !arrayList.isEmpty()) {
            tuVar = new tu(new bpy(R.string.activity_details_parking_title), isg.c0(arrayList));
        }
        return w52.v(new tu[]{tuVar2, tuVar3, tuVar});
    }

    public final void C6(qgn qgnVar, ycd ycdVar) {
        uq50.O(new ced(eo1.m(p45.G(ut3.f0(ued.c(cn1.i(qgnVar), new lx1(this, null)), ycdVar, p9q.q(this.F), this.r.b(0L), new dq7(this, null, (byte) 2)), this.f), "RecordingDetailViewModel", "Error getting map and linked trail"), new ues(this, null), (byte) 2), a930.G(this));
    }

    public final mgl D6() {
        return this.D;
    }

    public final mgl E6() {
        return this.E;
    }

    public final mgl F6() {
        return this.F;
    }

    public final xcs G6() {
        return this.J;
    }

    public final void H6(long j, long j2) {
        y.g("RecordingDetailViewModel", "handleFreshRecordingReview");
        ln1.f0(a930.G(this), null, null, new gdf(j2, this, j, (Continuation) null), 3);
    }

    public final void I6(long j, long j2, qr0 qr0Var, int i, boolean z) {
        qr0Var.getClass();
        y.g("RecordingDetailViewModel", "handleEditReview");
        ln1.f0(a930.G(this), null, null, new ves(j2, z, j, qr0Var, i, this, null), 3);
    }

    public final void J6(jyk jykVar) {
        jykVar.getClass();
        y.g("RecordingDetailViewModel", "handleShowRecap: " + jykVar);
        ln1.f0(a930.G(this), null, null, new riq((Object) this, (Object) jykVar, (Continuation) null, (byte) 17), 3);
    }

    public final void K6(String str) {
        str.getClass();
        y.g("RecordingDetailViewModel", "handleSkipReviewFlowEvent");
        ln1.f0(a930.G(this), null, null, new riq((Object) str, (Object) this, (Continuation) null, (byte) 18), 3);
    }

    public final mgl L6() {
        return this.C;
    }

    public final void M6() {
        o84 o84Var = this.u;
        ((ids) o84Var.k).a.b(new ci20(null, null, Boolean.valueOf(((kds) ((e6x) o84Var.n).getValue()).b), null, jds.a, 11));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N6(b40 b40Var, yk6 yk6Var) {
        xes xesVar;
        b40 b40Var2;
        b40 b40Var3;
        if (yk6Var instanceof xes) {
            xesVar = (xes) yk6Var;
            int i = xesVar.k;
            if ((i & Level.ALL_INT) != 0) {
                xesVar.k = i - Level.ALL_INT;
            } else {
                xesVar = new xes(this, yk6Var);
            }
        } else {
            xesVar = new xes(this, yk6Var);
        }
        Object objO = xesVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xesVar.k;
        if (i2 == 0) {
            hzg.W(objO);
            vf3 vf3VarN0 = this.k.n0(b40Var);
            xesVar.k = 1;
            objO = p45.o(vf3VarN0, k6l.FIRST, xesVar);
            if (objO != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            hzg.W(objO);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b40Var3 = xesVar.h;
            hzg.W(objO);
        }
        b40Var2 = b40Var3;
        b40Var2.getClass();
        return b40Var2;
        b40Var2 = (b40) objO;
        if (b40Var2.getPrivacyLevel() == null) {
            xesVar.h = b40Var2;
            xesVar.k = 2;
            if (this.l.a(b40Var2, xesVar) != vo6Var) {
                b40Var3 = b40Var2;
                b40Var2 = b40Var3;
            }
            return vo6Var;
        }
        b40Var2.getClass();
        return b40Var2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0084, code lost:
    
        if (r6.z.emit(r7, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O6(defpackage.nhn r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.yes
            if (r0 == 0) goto L13
            r0 = r8
            yes r0 = (defpackage.yes) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            yes r0 = new yes
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r8)
            goto L87
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L31:
            defpackage.hzg.W(r8)
            goto L5b
        L35:
            defpackage.hzg.W(r8)
            jtr r8 = new jtr
            r2 = 16
            r8.<init>(r2)
            g9s r2 = new g9s
            r5 = 3
            r2.<init>(r8, r5)
            qhn r7 = r7.q(r2)
            nhn r8 = new nhn
            r8.<init>(r7, r5)
            nw3 r7 = defpackage.cn1.i(r8)
            r0.j = r4
            java.lang.Object r8 = defpackage.cn3.O(r7, r0)
            if (r8 != r1) goto L5b
            goto L86
        L5b:
            b40 r8 = (defpackage.b40) r8
            if (r8 == 0) goto L87
            e0t r7 = r6.n
            r7.getClass()
            boolean r7 = defpackage.e0t.M(r8)
            if (r7 == 0) goto L87
            a64 r7 = r6.o
            boolean r7 = r7.a(r8)
            if (r7 == 0) goto L87
            ycs r7 = new ycs
            y2w r8 = new y2w
            r8.<init>()
            r7.<init>(r8)
            r0.j = r3
            m4w r6 = r6.z
            java.lang.Object r6 = r6.emit(r7, r0)
            if (r6 != r1) goto L87
        L86:
            return r1
        L87:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dfs.O6(nhn, yk6):java.lang.Object");
    }

    public final void P6(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        e6x e6xVar = this.H;
        e6xVar.getClass();
        e6xVar.m(null, boolValueOf);
    }

    public final void Q6(boolean z) {
        this.t.w(z);
    }

    public final void R6(boolean z) {
        this.t.y(z);
    }
}
