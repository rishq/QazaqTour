package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.SystemClock;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.track.util.ExtensionsKt;
import com.alltrails.alltrails.track.util.KalmanSmoother;
import com.alltrails.alltrails.track.util.MapSmootherWorker;
import com.alltrails.alltrails.track.util.TrackPointLocationUtil;
import com.google.gson.Gson;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pcz implements qdz, ydz, x7s {
    public final s9 A;
    public final ho3 B;
    public final ip2 C;
    public final pxm D;
    public final j6b E;
    public final und F;
    public final m4w G;
    public final e6x H;
    public y1x I;
    public qx3 J;
    public long K;
    public long L;
    public long M;
    public y1x N;
    public ggz O;
    public final v93 P;
    public b40 Q;
    public abz R;
    public lci S;
    public s93 T;
    public final v93 U;
    public wnh V;
    public eez W;
    public final e6x X;
    public final e1s Y;
    public final AtomicLong Z;
    public final AtomicLong a0;
    public final Context b;
    public vie b0;
    public final xdz c;
    public final AtomicLong c0;
    public final g0r d;
    public final AtomicLong d0;
    public final mfm e;
    public boolean e0;
    public final eaj f;
    public boolean f0;
    public final tez g;
    public long g0;
    public final List h;
    public rbz h0;
    public final wvh i;
    public boolean i0;
    public final wvh j;
    public String j0;
    public final to6 k;
    public final m4w k0;
    public final MapSmootherWorker l;
    public final v2y l0;
    public final noe m;
    public y1x m0;
    public final Gson n;
    public final xvh n0;
    public final fre o;
    public onw o0;
    public final swf p;
    public rj00 p0;
    public final it9 q;
    public final m4w q0;
    public final g4y r;
    public Double r0;
    public final io6 s;
    public final ge5 s0;
    public final tfj t;
    public final ArrayList t0;
    public final ofy u;
    public final mpd v;
    public final euw w;
    public final tcz x;
    public final io6 y;
    public final unm z;

    /* JADX WARN: Multi-variable type inference failed */
    public pcz(Context context, xdz xdzVar, g0r g0rVar, mfm mfmVar, eaj eajVar, tez tezVar, List list, wvh wvhVar, wvh wvhVar2, to6 to6Var, MapSmootherWorker mapSmootherWorker, noe noeVar, Gson gson, fre freVar, swf swfVar, it9 it9Var, g4y g4yVar, io6 io6Var, tfj tfjVar, ofy ofyVar, mpd mpdVar, euw euwVar, tcz tczVar, io6 io6Var2, unm unmVar, s9 s9Var, ho3 ho3Var, ip2 ip2Var, pxm pxmVar, j6b j6bVar, und undVar) {
        Object next;
        xdzVar.getClass();
        g0rVar.getClass();
        SharedPreferences sharedPreferences = g0rVar.a;
        eajVar.getClass();
        tezVar.getClass();
        wvhVar.getClass();
        wvhVar2.getClass();
        to6Var.getClass();
        noeVar.getClass();
        gson.getClass();
        it9Var.getClass();
        g4yVar.getClass();
        io6Var.getClass();
        tfjVar.getClass();
        ofyVar.getClass();
        io6Var2.getClass();
        s9Var.getClass();
        ip2Var.getClass();
        j6bVar.getClass();
        undVar.getClass();
        this.b = context;
        this.c = xdzVar;
        this.d = g0rVar;
        this.e = mfmVar;
        this.f = eajVar;
        this.g = tezVar;
        this.h = list;
        this.i = wvhVar;
        this.j = wvhVar2;
        this.k = to6Var;
        this.l = mapSmootherWorker;
        this.m = noeVar;
        this.n = gson;
        this.o = freVar;
        this.p = swfVar;
        this.q = it9Var;
        this.r = g4yVar;
        this.s = io6Var;
        this.t = tfjVar;
        this.u = ofyVar;
        this.v = mpdVar;
        this.w = euwVar;
        this.x = tczVar;
        this.y = io6Var2;
        this.z = unmVar;
        this.A = s9Var;
        this.B = ho3Var;
        this.C = ip2Var;
        this.D = pxmVar;
        this.E = j6bVar;
        this.F = undVar;
        this.G = cn1.c(0, 0, null, 7);
        this.H = al6.O(v7s.a);
        this.P = v93.r(n2f.NO_STATUS);
        this.U = new v93();
        this.W = eez.OFF;
        dez dezVar = dez.n;
        e6x e6xVarO = al6.O(e9j.F());
        this.X = e6xVarO;
        this.Y = oo3.r(e6xVarO);
        this.Z = new AtomicLong(-1L);
        this.a0 = new AtomicLong(-1L);
        this.c0 = new AtomicLong(-1L);
        this.d0 = new AtomicLong(-1L);
        this.g0 = -1L;
        this.k0 = cn1.c(1, 0, null, 6);
        this.l0 = myh.b(new pbz(this, (byte) 0));
        this.n0 = myh.a(f2i.NONE, new pbz(this, (byte) 1));
        this.o0 = new onw(mapSmootherWorker.getCurrentVariantKey());
        this.q0 = cn1.c(0, 0, null, 7);
        this.s0 = cn3.d();
        tfj.c(tfjVar, "TrackRecorder", "initialize", null, 12);
        if (this.O == null) {
            ArrayList arrayListP = ((v78) xdzVar).p();
            String string = sharedPreferences.getString("CURRENT_ACTIVITY_UID", null);
            Iterator it = arrayListP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!c.n(((ggz) next).getUid(), string, true));
            C((ggz) next);
        }
        long j = sharedPreferences.getLong("TRACKER_MAP_LOCAL_ID", -1L);
        long j2 = sharedPreferences.getLong("TRACKER_TRACK_ID", -1L);
        tfj tfjVar2 = this.t;
        StringBuilder sbP = fbu.p(j, "Local track state: Map: ", " Track ");
        sbP.append(j2);
        tfj.b(tfjVar2, "TrackRecorder", sbP.toString(), null, 12);
        eez eezVar = eez.values()[sharedPreferences.getInt("RECORDER_STATUS", 0)];
        tfj.b(this.t, "TrackRecorder", "Previous recorder state: " + eezVar, null, 12);
        D(eez.OFF);
        g0rVar.g(this.W.ordinal());
        if (j != -1) {
            byte b = eezVar != eez.RECORDING ? (byte) 0 : (byte) 1;
            tfj tfjVar3 = this.t;
            StringBuilder sbP2 = fbu.p(j, "initializeWithExistingMap ", ServerSentEventKt.SPACE);
            sbP2.append(j2);
            tfj.b(tfjVar3, "TrackRecorder", sbP2.toString(), null, 12);
            ln1.f0(this.k, null, null, new dcz((byte) 0, j, this, null, b), 3);
        } else {
            this.k0.a(null);
            this.Q = null;
            this.R = null;
            this.S = null;
            this.i0 = false;
            b();
            this.s0.S(Unit.a);
        }
        H();
        d();
        this.t0 = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(b40 b40Var, yk6 yk6Var) {
        lcz lczVar;
        Object fctVar;
        if (yk6Var instanceof lcz) {
            lczVar = (lcz) yk6Var;
            int i = lczVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lczVar.j = i - Level.ALL_INT;
            } else {
                lczVar = new lcz(this, yk6Var);
            }
        } else {
            lczVar = new lcz(this, yk6Var);
        }
        Object obj = lczVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lczVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ect ectVar = gct.c;
                tez tezVar = this.g;
                lczVar.j = 1;
                if (tezVar.b(b40Var, lczVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(this.t, "TrackRecorder", "Error finishing recording and syncing to server", thB, null, null, 24);
        }
        return fctVar;
    }

    public final void B() {
        b40 b40Var = this.Q;
        g0r g0rVar = this.d;
        if (b40Var == null) {
            g0rVar.j(-1L, "TRACKER_MAP_LOCAL_ID");
            g0rVar.j(-1L, "TRACKER_TRACK_ID");
        } else {
            long localId = b40Var.getLocalId();
            g0rVar.j(localId, "TRACKER_MAP_LOCAL_ID");
            g0rVar.j(localId, "TRACKER_TRACK_ID");
        }
    }

    public final void C(ggz ggzVar) {
        this.O = ggzVar;
        if (ggzVar != null) {
            rj00 rj00Var = this.p0;
            if (rj00Var != null) {
                rj00Var.p(c8j.l0(ggzVar));
            }
            d();
        }
    }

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
    public final void D(eez eezVar) {
        e6x e6xVar;
        Object value;
        w7s w7sVarA;
        this.W = eezVar;
        do {
            e6xVar = this.H;
            value = e6xVar.getValue();
            w7sVarA = (w7s) value;
            int iZ = yjx.z(w7sVarA);
            if (iZ != 0) {
                if (iZ != 1) {
                    k530.a();
                    return;
                }
                w7sVarA = u7s.a((u7s) w7sVarA, null, null, eezVar, null, 0, null, null, false, 0.0f, 4079);
            }
        } while (!e6xVar.k(value, w7sVarA));
    }

    public final void E(b9m b9mVar) {
        b9mVar.getClass();
        ln1.f0(this.k, null, null, new ybz(this, b9mVar, null, (byte) 4), 3);
    }

    public final void F(ggz ggzVar) {
        pcz pczVar;
        List<abz> tracks;
        abz abzVar;
        String uid = ggzVar.getUid();
        g0r g0rVar = this.d;
        g0rVar.k("CURRENT_ACTIVITY_UID", uid);
        g0rVar.k("LAST_ACTIVITY_UID", ggzVar.getUid());
        G();
        b40 b40Var = this.Q;
        if (b40Var != null) {
            b40Var.setActivity(ggzVar);
        }
        b40 b40Var2 = this.Q;
        if (b40Var2 != null && (tracks = b40Var2.getTracks()) != null && (abzVar = (abz) CollectionsKt.U(tracks)) != null) {
            abzVar.setActivity(ggzVar);
        }
        abz abzVar2 = this.R;
        if (abzVar2 != null) {
            abzVar2.setActivity(ggzVar);
        }
        abz abzVar3 = this.R;
        b40 b40Var3 = this.Q;
        if (abzVar3 == null || b40Var3 == null) {
            pczVar = this;
        } else {
            pczVar = this;
            ln1.f0(pczVar.k, null, null, new lhy(pczVar, abzVar3, b40Var3, null, (byte) 2), 3);
        }
        pczVar.C(ggzVar);
    }

    public final void G() {
        if (this.W == eez.RECORDING) {
            r();
            qx3 qx3Var = this.J;
            ggz ggzVar = this.O;
            ggzVar.getClass();
            String uid = ggzVar.getUid();
            MapSmootherWorker mapSmootherWorker = this.l;
            mapSmootherWorker.updateCalorieInformation(qx3Var, uid);
            abz abzVar = this.R;
            if (abzVar != null) {
                mapSmootherWorker.updateTrackData(abzVar);
            }
        }
    }

    public final void H() {
        ln1.f0(this.k, null, null, new ocz((Object) this, (Continuation) null, (byte) 0), 3);
    }

    public final void I(tfg tfgVar) {
        tfgVar.getClass();
        b40 b40Var = this.Q;
        if (b40Var != null) {
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            Iterator<E> it = tfgVar.iterator();
            while (it.hasNext()) {
                arrayList.add(gr20.a((h50) it.next()));
            }
            b40Var.setWaypoints(new ArrayList(arrayList));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007d, code lost:
    
        if (r3.i(r7, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.qx3 r8, java.lang.String r9, defpackage.yk6 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.vbz
            if (r0 == 0) goto L13
            r0 = r10
            vbz r0 = (defpackage.vbz) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            vbz r0 = new vbz
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            j6b r3 = r7.E
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L33
            if (r2 != r5) goto L2d
            defpackage.hzg.W(r10)
            goto L80
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L33:
            java.lang.String r9 = r0.i
            qx3 r8 = r0.h
            defpackage.hzg.W(r10)
            goto L4d
        L3b:
            defpackage.hzg.W(r10)
            afg r10 = defpackage.afg.h
            r0.h = r8
            r0.i = r9
            r0.l = r6
            java.lang.Object r10 = r3.f(r10, r0)
            if (r10 != r1) goto L4d
            goto L7f
        L4d:
            bfg r10 = (defpackage.bfg) r10
            int[] r2 = defpackage.ubz.b
            int r10 = r10.ordinal()
            r10 = r2[r10]
            if (r10 == r6) goto L66
            if (r10 != r5) goto L62
            com.alltrails.alltrails.track.util.KalmanSmoother$Companion r10 = com.alltrails.alltrails.track.util.KalmanSmoother.INSTANCE
            rnw r10 = r10.getImmConfig()
            goto L6c
        L62:
            defpackage.k530.a()
            return r4
        L66:
            com.alltrails.alltrails.track.util.KalmanSmoother$Companion r10 = com.alltrails.alltrails.track.util.KalmanSmoother.INSTANCE
            rnw r10 = r10.getDefaultConfig()
        L6c:
            com.alltrails.alltrails.track.util.MapSmootherWorker r7 = r7.l
            r7.beginSession(r10, r8, r9)
            afg r7 = defpackage.afg.h
            r0.h = r4
            r0.i = r4
            r0.l = r5
            java.lang.Object r7 = r3.i(r7, r0)
            if (r7 != r1) goto L80
        L7f:
            return r1
        L80:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcz.a(qx3, java.lang.String, yk6):java.lang.Object");
    }

    public final void b() {
        e6x e6xVar;
        Object value;
        this.p0 = null;
        MapSmootherWorker mapSmootherWorker = this.l;
        this.o0 = new onw(mapSmootherWorker.getCurrentVariantKey());
        mapSmootherWorker.setTrailSession(null);
        this.g0 = -1L;
        this.h0 = null;
        do {
            e6xVar = this.H;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, v7s.a));
    }

    public final void c() {
        lci lciVar;
        List<lci> lineTimedSegments;
        List<abz> tracks;
        b40 b40Var;
        tfj tfjVar = this.t;
        tfj.b(tfjVar, "TrackRecorder", "createMap", null, 12);
        this.Q = new b40();
        Object value = this.H.getValue();
        u7s u7sVar = value instanceof u7s ? (u7s) value : null;
        if (u7sVar != null && (b40Var = this.Q) != null) {
            b40Var.setTrailId(u7sVar.b());
        }
        b40 b40Var2 = this.Q;
        if (b40Var2 != null) {
            b40Var2.setPresentationType("track");
        }
        s9 s9Var = this.A;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        long jN = ws10Var.n();
        v78 v78Var = (v78) this.c;
        ca20 ca20VarR = v78Var.x.r(jN);
        wq10 wq10VarZ = ca20VarR == null ? null : v78Var.z(ca20VarR, false);
        b40 b40Var3 = this.Q;
        if (b40Var3 != null) {
            b40Var3.setUser(wq10VarZ);
        }
        b40 b40Var4 = this.Q;
        byte b = 1;
        if (b40Var4 != null) {
            b40Var4.setActivity((ggz) new rew(new ve(this, (byte) 14), b).d());
        }
        o();
        long jD = v78Var.D(this.Q);
        b40 b40VarS = v78Var.s(jD, true);
        this.Q = b40VarS;
        abz abzVar = (b40VarS == null || (tracks = b40VarS.getTracks()) == null) ? null : (abz) CollectionsKt.U(tracks);
        this.R = abzVar;
        if (abzVar == null || (lineTimedSegments = abzVar.getLineTimedSegments()) == null || (lciVar = (lci) CollectionsKt.U(lineTimedSegments)) == null) {
            lciVar = null;
        } else {
            lciVar.resetTrackPointLocationList();
        }
        this.S = lciVar;
        tfj.b(tfjVar, "TrackRecorder", d6e.i(jD, "createMap - new map created - "), null, 12);
    }

    public final void d() {
        g40 g40VarE;
        String strB;
        ggz activity;
        ArrayList arrayList;
        List<lci> lineTimedSegments;
        List<abz> tracks;
        abz abzVar;
        kci lineTimedGeoStats;
        Long lC;
        b40 b40Var = this.Q;
        h40 h40VarD = b40Var != null ? a5i.d(b40Var) : null;
        while (true) {
            e6x e6xVar = this.X;
            Object value = e6xVar.getValue();
            dez dezVar = (dez) value;
            eez eezVar = this.W;
            rbz rbzVar = this.h0;
            if (rbzVar == null || (lC = rbzVar.c()) == null) {
                g40VarE = h40VarD != null ? h40VarD.e() : null;
            } else {
                g40VarE = g40.a(lC.longValue());
            }
            rbz rbzVar2 = this.h0;
            if (rbzVar2 == null || (strB = rbzVar2.b()) == null) {
                strB = this.j0;
            }
            String str = strB;
            rj00 rj00Var = this.p0;
            n3l n3lVar = rj00Var != null ? new n3l(rj00Var.k()) : null;
            fez fezVar = (g40VarE == null || str == null || n3lVar == null) ? null : new fez(n3lVar.a, g40VarE.b(), str);
            b40 b40Var2 = this.Q;
            sdz sdzVarY = (b40Var2 == null || (tracks = b40Var2.getTracks()) == null || (abzVar = (abz) CollectionsKt.f0(tracks)) == null || (lineTimedGeoStats = abzVar.getLineTimedGeoStats()) == null) ? null : z7j.Y(lineTimedGeoStats);
            Double dH = h();
            b40 b40Var3 = this.Q;
            udz udzVarV = b40Var3 != null ? d8j.V(b40Var3) : null;
            b40 b40Var4 = this.Q;
            if (b40Var4 == null || (activity = b40Var4.getActivity()) == null) {
                activity = this.O;
            }
            abz abzVar2 = this.R;
            if (abzVar2 == null || (lineTimedSegments = abzVar2.getLineTimedSegments()) == null) {
                arrayList = null;
            } else {
                List<lci> list = lineTimedSegments;
                arrayList = new ArrayList(jz4.q(10, list));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<lbz> trackPointLocationList = ((lci) it.next()).getTrackPointLocationList();
                    trackPointLocationList.getClass();
                    arrayList.add(nbz.toEncodedPolyline(trackPointLocationList));
                }
            }
            fez fezVar2 = fezVar;
            ggz ggzVar = activity;
            Double dM = m();
            boolean zQ = q();
            sdz sdzVar = sdzVarY;
            udz udzVar = udzVarV;
            ArrayList arrayList2 = arrayList;
            vie vieVar = this.b0;
            h40 h40Var = h40VarD;
            a0a a0aVar = new a0a(this.L, this.M);
            boolean zF = Intrinsics.f(this.C.a().b.getValue(), lp2.a);
            dezVar.getClass();
            dez dezVarA = dez.a(eezVar, h40Var, fezVar2, sdzVar, udzVar, dH, ggzVar, arrayList2, dM, zQ, vieVar, a0aVar, zF);
            this.q.b(dezVarA);
            if (e6xVar.k(value, dezVarA)) {
                return;
            } else {
                h40VarD = h40Var;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(boolean z, yk6 yk6Var) {
        acz aczVar;
        if (yk6Var instanceof acz) {
            aczVar = (acz) yk6Var;
            int i = aczVar.j;
            if ((i & Level.ALL_INT) != 0) {
                aczVar.j = i - Level.ALL_INT;
            } else {
                aczVar = new acz(this, yk6Var);
            }
        } else {
            aczVar = new acz(this, yk6Var);
        }
        Object obj = aczVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aczVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            qdz.a.getClass();
            long jA = pdz.a();
            bcz bczVar = new bcz(this, z, null);
            aczVar.j = 1;
            if (isi.a0(jA, bczVar, aczVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    public final Long f() {
        s93 s93VarJ0 = khg.j0(this.b);
        if (s93VarJ0 != null) {
            return Long.valueOf((long) s93VarJ0.a());
        }
        return null;
    }

    public final eez g() {
        return ((dez) this.X.getValue()).getTrackRecorderStatus();
    }

    public final Double h() {
        rj00 rj00Var;
        rj00 rj00Var2 = this.p0;
        if (rj00Var2 == null || rj00Var2.q() || !c8j.A(this.O) || (rj00Var = this.p0) == null) {
            return null;
        }
        return Double.valueOf(rj00Var.b());
    }

    public final long i() {
        rj00 rj00Var;
        if (!c8j.A(this.O) || (rj00Var = this.p0) == null) {
            return -1L;
        }
        long jD = rj00Var.d();
        vu9 vu9Var = wu9.c;
        return wu9.q(jD, cv9.SECONDS);
    }

    public final String j() {
        wu9 wu9Var;
        rj00 rj00Var = this.p0;
        if (rj00Var == null || rj00Var.q() || !c8j.A(this.O)) {
            return "⸺";
        }
        rj00 rj00Var2 = this.p0;
        if (rj00Var2 != null) {
            long jC = rj00Var2.c();
            if (jC < 0) {
                jC = wu9.s(jC);
            } else {
                vu9 vu9Var = wu9.c;
            }
            wu9Var = new wu9(jC);
        } else {
            wu9Var = null;
        }
        if (wu9Var == null) {
            return "⸺";
        }
        long j = wu9Var.b;
        long jQ = wu9.q(j, cv9.HOURS);
        int iG = wu9.g(j);
        wu9.i(j);
        StringBuilder sb = new StringBuilder();
        if (jQ > 0) {
            sb.append(jQ + "h ");
        }
        sb.append(iG + "m");
        return sb.toString();
    }

    public final xcm k(b9m b9mVar, v6u v6uVar, boolean z) {
        Long lValueOf;
        Long lValueOf2;
        double distanceTotal;
        znw smootherState;
        wq10 user;
        rj00 rj00Var;
        List<abz> tracks;
        b9mVar.getClass();
        b40 b40Var = this.Q;
        List<lci> allLineTimedSegments = (b40Var == null || (tracks = b40Var.getTracks()) == null) ? null : ExtensionsKt.getAllLineTimedSegments(tracks);
        if (allLineTimedSegments != null) {
            Iterator<T> it = allLineTimedSegments.iterator();
            long timeMoving = 0;
            while (it.hasNext()) {
                kci lineTimedGeoStats = ((lci) it.next()).getLineTimedGeoStats();
                timeMoving += lineTimedGeoStats != null ? lineTimedGeoStats.getTimeMoving() : 0L;
            }
            lValueOf = Long.valueOf(timeMoving);
        } else {
            lValueOf = null;
        }
        if (allLineTimedSegments != null) {
            Iterator<T> it2 = allLineTimedSegments.iterator();
            long timeTotal = 0;
            while (it2.hasNext()) {
                kci lineTimedGeoStats2 = ((lci) it2.next()).getLineTimedGeoStats();
                timeTotal += lineTimedGeoStats2 != null ? lineTimedGeoStats2.getTimeTotal() : 0L;
            }
            lValueOf2 = Long.valueOf(timeTotal);
        } else {
            lValueOf2 = null;
        }
        double d = 0.0d;
        if (allLineTimedSegments != null) {
            Iterator<T> it3 = allLineTimedSegments.iterator();
            distanceTotal = 0.0d;
            while (it3.hasNext()) {
                kci lineTimedGeoStats3 = ((lci) it3.next()).getLineTimedGeoStats();
                distanceTotal += lineTimedGeoStats3 != null ? lineTimedGeoStats3.getDistanceTotal() : 0.0d;
            }
        } else {
            distanceTotal = 0.0d;
        }
        if (allLineTimedSegments != null) {
            Iterator<T> it4 = allLineTimedSegments.iterator();
            long elevationGain = 0;
            while (it4.hasNext()) {
                kci lineTimedGeoStats4 = ((lci) it4.next()).getLineTimedGeoStats();
                elevationGain += lineTimedGeoStats4 != null ? lineTimedGeoStats4.getElevationGain() : 0L;
            }
            d = elevationGain;
        }
        b40 b40Var2 = this.Q;
        Long lValueOf3 = b40Var2 != null ? Long.valueOf(b40Var2.getTrailId()) : null;
        long jI = i();
        cv9 cv9Var = cv9.SECONDS;
        long jH0 = bb20.H0(jI, cv9Var);
        long jQ = -1;
        if (c8j.A(this.O) && (rj00Var = this.p0) != null) {
            jQ = wu9.q(rj00Var.c(), cv9Var);
        }
        long jH1 = bb20.H0(jQ, cv9Var);
        wu9 wu9Var = lValueOf != null ? new wu9(bb20.H0(lValueOf.longValue(), cv9Var)) : null;
        wu9 wu9Var2 = lValueOf2 != null ? new wu9(bb20.H0(lValueOf2.longValue(), cv9Var)) : null;
        rj00 rj00Var2 = this.p0;
        n3l n3lVar = rj00Var2 != null ? new n3l(rj00Var2.k()) : null;
        b40 b40Var3 = this.Q;
        Long lValueOf4 = (b40Var3 == null || (user = b40Var3.getUser()) == null) ? null : Long.valueOf(user.getRemoteId());
        onw onwVar = this.o0;
        MapSmootherWorker mapSmootherWorker = this.l;
        KalmanSmoother kalmanSmoother = mapSmootherWorker instanceof KalmanSmoother ? (KalmanSmoother) mapSmootherWorker : null;
        onw onwVarA = onw.a(onwVar, mapSmootherWorker.getCurrentVariantKey(), null, null, 0, (kalmanSmoother == null || (smootherState = kalmanSmoother.getSmootherState()) == null) ? null : Double.valueOf(smootherState.b()), 14);
        ggz ggzVar = this.O;
        ed0 ed0VarB = zi3.B(ggzVar != null ? ggzVar.getUid() : null);
        b40 b40Var4 = this.Q;
        return new xcm(lValueOf3, new wu9(jH0), new wu9(jH1), wu9Var, wu9Var2, new n3l(distanceTotal), n3lVar, new n3l(d), lValueOf4, b40Var4 != null ? b40Var4.getDataUid() : null, onwVarA, ed0VarB, b9mVar, v6uVar, z);
    }

    public final mx10 l() {
        rj00 rj00Var = this.p0;
        vg9 vg9VarL = rj00Var != null ? rj00Var.l() : null;
        int i = vg9VarL == null ? -1 : ubz.a[vg9VarL.ordinal()];
        if (i == -1) {
            return mx10.Forward;
        }
        if (i == 1) {
            return mx10.Forward;
        }
        if (i == 2) {
            return mx10.Backward;
        }
        k530.a();
        return null;
    }

    public final Double m() {
        rj00 rj00Var;
        if (q()) {
            return null;
        }
        rj00 rj00Var2 = this.p0;
        if (rj00Var2 != null && !rj00Var2.o()) {
            return null;
        }
        rj00 rj00Var3 = this.p0;
        if (Intrinsics.a(0.0d, rj00Var3 != null ? Double.valueOf(rj00Var3.n()) : null) || (rj00Var = this.p0) == null) {
            return null;
        }
        return Double.valueOf(rj00Var.n());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(yk6 yk6Var) {
        ccz cczVar;
        List<lci> lineTimedSegments;
        List<lci> lineTimedSegments2;
        if (yk6Var instanceof ccz) {
            cczVar = (ccz) yk6Var;
            int i = cczVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cczVar.j = i - Level.ALL_INT;
            } else {
                cczVar = new ccz(this, yk6Var);
            }
        } else {
            cczVar = new ccz(this, yk6Var);
        }
        Object obj = cczVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = cczVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            if (this.R == null) {
                tfj.k(this.t, "TrackRecorder", "initializeNewSegment - No track present", new Exception() { // from class: com.alltrails.alltrails.track.recorder.TrackRecorder$TrackMissingException
                }, null, null, 24);
                o();
            }
            lci lciVar = new lci();
            lciVar.setLineTimedGeoStats(new kci());
            abz abzVar = this.R;
            if (abzVar != null) {
                long localId = abzVar.getLocalId();
                b40 b40Var = this.Q;
                v78 v78Var = (v78) this.c;
                v78Var.getClass();
                y.a("DataManager", "DataManager insertLineTimedSegment:" + lciVar.getLocalId());
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jA = v78Var.r.A(c88.n(lciVar.getLineTimedGeoStats(), b40Var));
                lciVar.getLineTimedGeoStats().setLocalId(jA);
                gci gciVarB = c88.b(lciVar, b40Var);
                gciVarB.g = jA;
                gciVarB.d = localId;
                long jB = v78Var.s.B(gciVarB);
                lciVar.setLocalId(jB);
                y.a("DataManager", "DataManager insertLineTimedSegment completed, lineSegmentId:" + jB + ", duration:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                lciVar.resetTrackPointLocationList();
                this.S = lciVar;
                abz abzVar2 = this.R;
                if (abzVar2 != null && (lineTimedSegments = abzVar2.getLineTimedSegments()) != null) {
                    lineTimedSegments.add(this.S);
                }
            }
            if (this.J == null) {
                H();
            }
            r();
            qx3 qx3Var = this.J;
            ggz ggzVar = this.O;
            ggzVar.getClass();
            String uid = ggzVar.getUid();
            cczVar.j = 1;
            if (a(qx3Var, uid, cczVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        abz abzVar3 = this.R;
        Integer num = (abzVar3 == null || (lineTimedSegments2 = abzVar3.getLineTimedSegments()) == null) ? null : new Integer(lineTimedSegments2.size());
        lci lciVar2 = this.S;
        Long l = lciVar2 != null ? new Long(lciVar2.getLocalId()) : null;
        abz abzVar4 = this.R;
        tfj.b(this.t, "TrackRecorder", "initializeNewSegment - Track now contains " + num + " segments - " + l + " - " + (abzVar4 != null ? new Long(abzVar4.getLocalId()) : null), null, 12);
        return Unit.a;
    }

    public final void o() {
        List<abz> arrayList;
        List<abz> tracks;
        if (this.Q == null) {
            c();
            tfj.k(this.t, "TrackRecorder", "initializeTrack being called with no map in place", new RuntimeException("initializeTrack being called with no map in place"), null, null, 24);
            return;
        }
        abz abzVar = new abz();
        abzVar.setLineTimedGeoStats(new kci());
        b40 b40Var = this.Q;
        abzVar.setActivity(b40Var != null ? b40Var.getActivity() : null);
        lci lciVar = new lci();
        lciVar.setLineTimedGeoStats(new kci());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(lciVar);
        abzVar.setLineTimedSegments(arrayList2);
        lciVar.resetTrackPointLocationList();
        b40 b40Var2 = this.Q;
        if (b40Var2 == null || (arrayList = b40Var2.getTracks()) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(abzVar);
        b40 b40Var3 = this.Q;
        if (b40Var3 != null) {
            b40Var3.setTracks(arrayList);
        }
        long localId = abzVar.getLocalId();
        b40 b40Var4 = this.Q;
        tfj.b(this.t, "TrackRecorder", "initializeTrack - " + localId + " - " + ((b40Var4 == null || (tracks = b40Var4.getTracks()) == null) ? null : Integer.valueOf(tracks.size())), null, 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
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
    public final Object p(Location location, yk6 yk6Var) {
        ecz eczVar;
        String str;
        Exception exc;
        lbz lbzVar;
        abz abzVar;
        Double d;
        Double dM;
        Object value;
        w7s w7sVarA;
        Location location2 = location;
        MapSmootherWorker mapSmootherWorker = this.l;
        if (yk6Var instanceof ecz) {
            eczVar = (ecz) yk6Var;
            int i = eczVar.m;
            if ((i & Level.ALL_INT) != 0) {
                eczVar.m = i - Level.ALL_INT;
            } else {
                eczVar = new ecz(this, yk6Var);
            }
        } else {
            eczVar = new ecz(this, yk6Var);
        }
        Object obj = eczVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = eczVar.m;
        tfj tfjVar = this.t;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                abz abzVar2 = this.R;
                if (abzVar2 == null) {
                    return Unit.a;
                }
                s(location);
                tfj.i(tfjVar, "TrackRecorder", "Adding location to ETR", null, 12);
                try {
                    if (this.W == eez.RECORDING) {
                        rj00 rj00Var = this.p0;
                        if (rj00Var != null) {
                            try {
                                rj00Var.a(location2.getLatitude(), location2.getLongitude(), location2.getAltitude());
                            } catch (Exception e) {
                                exc = e;
                                str = "TrackRecorder";
                                tfj.k(this.t, "TrackRecorder", "ETR - exception adding user location", exc, null, null, 24);
                            }
                        }
                        if (location2.hasAccuracy()) {
                            str = "TrackRecorder";
                            try {
                                d = new Double(location2.getAccuracy());
                            } catch (Exception e2) {
                                e = e2;
                                exc = e;
                                tfj.k(this.t, "TrackRecorder", "ETR - exception adding user location", exc, null, null, 24);
                            }
                        } else {
                            str = "TrackRecorder";
                            d = null;
                        }
                        this.r0 = d;
                        rj00 rj00Var2 = this.p0;
                        if (rj00Var2 != null && (dM = rj00Var2.m()) != null) {
                            if (dM.doubleValue() >= 100.0d) {
                                dM = null;
                            }
                            if (dM != null) {
                                double dDoubleValue = dM.doubleValue();
                                onw onwVar = this.o0;
                                Double dB = onwVar.b();
                                Double dValueOf = Double.valueOf((dB != null ? dB.doubleValue() : 0.0d) + dDoubleValue);
                                Integer numC = onwVar.c();
                                this.o0 = onw.a(onwVar, null, dValueOf, Integer.valueOf((numC != null ? numC.intValue() : 0) + 1), 0, null, 25);
                            }
                        }
                    } else {
                        str = "TrackRecorder";
                    }
                } catch (Exception e3) {
                    e = e3;
                    str = "TrackRecorder";
                }
                lbz lbzVar2 = new lbz();
                abz abzVar3 = this.R;
                abzVar3.getClass();
                lbzVar2.setTrackLocalId(abzVar3.getLocalId());
                lci lciVar = this.S;
                lciVar.getClass();
                lbzVar2.setSegmentLocalId(lciVar.getLocalId());
                lbzVar2.setSystemTime(System.currentTimeMillis());
                TrackPointLocationUtil.populateFromLocation(lbzVar2, location2);
                io6 io6Var = this.y;
                h7x h7xVar = new h7x(this, lbzVar2, continuation, (byte) 11);
                eczVar.h = location2;
                eczVar.i = abzVar2;
                eczVar.j = lbzVar2;
                eczVar.m = 1;
                Object objK0 = ln1.K0(io6Var, h7xVar, eczVar);
                if (objK0 == vo6Var) {
                    return vo6Var;
                }
                lbzVar = lbzVar2;
                obj = objK0;
                abzVar = abzVar2;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lbz lbzVar3 = eczVar.j;
                abzVar = eczVar.i;
                Location location3 = eczVar.h;
                hzg.W(obj);
                lbzVar = lbzVar3;
                location2 = location3;
                str = "TrackRecorder";
            }
            lbzVar.setId(((Number) obj).longValue());
            String str2 = str;
            Location location4 = location2;
            lbz lbzVar4 = lbzVar;
            abz abzVar4 = abzVar;
            tfj.c(tfjVar, str2, "TPL Saved: " + lbzVar.getId() + " - " + lbzVar.getTrackLocalId() + " - " + lbzVar.getSegmentLocalId() + " - " + lbzVar.getSystemTime() + " - " + lbzVar.getTime() + " - " + lbzVar.getLatitude() + ", " + lbzVar4.getLongitude(), null, 12);
            lci lciVar2 = this.S;
            lciVar2.getClass();
            lciVar2.getTrackPointLocationList().add(lbzVar4);
            mapSmootherWorker.updateTrackWithSystemTime(abzVar4, location4.getTime());
            mapSmootherWorker.updateTrackData(abzVar4);
            tfj.c(tfjVar, str2, "insertTrackPointLocation(): mapSmoother.updateTrackData succeeded", null, 12);
            lci lciVar3 = this.S;
            kci lineTimedGeoStats = lciVar3 != null ? lciVar3.getLineTimedGeoStats() : null;
            kci lineTimedGeoStats2 = abzVar4.getLineTimedGeoStats();
            xdz xdzVar = this.c;
            b40 b40Var = this.Q;
            v78 v78Var = (v78) xdzVar;
            v78Var.getClass();
            v78Var.r.J(c88.n(lineTimedGeoStats, b40Var));
            v78Var.r.J(c88.n(lineTimedGeoStats2, this.Q));
            tfj.c(tfjVar, str2, "insertTrackPointLocation(): dataManager.updateLineTimedGeoStats - this.lineTimedSegment - succeeded", null, 12);
            tfj.c(tfjVar, str2, "insertTrackPointLocation(): dataManager.updateLineTimedGeoStats - trackLocal - succeeded", null, 12);
            d();
            tfj.c(tfjVar, str2, "insertTrackPointLocation(): emitState - succeeded", null, 12);
            this.U.g(new Object());
            this.d0.set(System.currentTimeMillis());
            tfj.c(tfjVar, str2, "insertTrackPointLocation(): recordingPointListenerUpdateProcessor - succeeded", null, 12);
            e6x e6xVar = this.H;
            do {
                value = e6xVar.getValue();
                w7sVarA = (w7s) value;
                int iZ = yjx.z(w7sVarA);
                if (iZ != 0) {
                    if (iZ != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    u7s u7sVar = (u7s) w7sVarA;
                    Double dM2 = m();
                    mx10 mx10VarL = l();
                    rj00 rj00Var3 = this.p0;
                    float fR = rj00Var3 != null ? rj00Var3.r() : 0.0f;
                    rj00 rj00Var4 = this.p0;
                    wu9 wu9Var = rj00Var4 != null ? new wu9(rj00Var4.c()) : null;
                    Long lF = f();
                    int iLongValue = lF != null ? (int) lF.longValue() : 0;
                    rj00 rj00Var5 = this.p0;
                    w7sVarA = u7s.a(u7sVar, dM2, mx10VarL, null, wu9Var, iLongValue, rj00Var5 != null ? (Integer) rj00Var5.f().b : null, location4.hasAccuracy() ? new Float(location4.getAccuracy()) : null, q(), fR, 2067);
                }
            } while (!e6xVar.k(value, w7sVarA));
        } catch (Exception e4) {
            tfj.k(this.t, "TrackRecorder", "Unable to record track point location", e4, null, null, 24);
        }
        return Unit.a;
    }

    public final boolean q() {
        Double dM;
        Double dValueOf;
        Double d = this.r0;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            rj00 rj00Var = this.p0;
            if (rj00Var != null && (dM = rj00Var.m()) != null) {
                double dDoubleValue2 = dM.doubleValue();
                if (dDoubleValue < 15.0d) {
                    dValueOf = Double.valueOf(25.0d);
                } else {
                    dValueOf = dDoubleValue < 40.0d ? Double.valueOf(50.0d) : null;
                }
                if (dValueOf != null && dDoubleValue2 >= dValueOf.doubleValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void r() {
        if (this.O != null) {
            return;
        }
        try {
            ArrayList arrayListP = ((v78) this.c).p();
            Object obj = null;
            String string = this.d.a.getString("LAST_ACTIVITY_UID", null);
            if (string == null) {
                string = "hiking";
            }
            String.format("TrackRecorder", Arrays.copyOf(new Object[]{"Setting default activity type:".concat(string)}, 1));
            for (Object obj2 : arrayListP) {
                if (Intrinsics.f(((ggz) obj2).getUid(), string)) {
                    obj = obj2;
                    break;
                }
            }
            C((ggz) obj);
        } catch (Exception e) {
            tfj.h(this.t, "TrackRecorder", "Error loading default activity type", e, null, null, 24);
        }
        if (this.O == null) {
            tfj.h(this.t, "TrackRecorder", "Unable to find hiking activity", null, null, null, 28);
            C(new ggz(ggz.b.Activity, 0L, "hiking", "Hiking", true, 0));
        }
    }

    public final void s(Location location) {
        Object fctVar;
        List<lci> lineTimedSegments;
        try {
            ect ectVar = gct.c;
            tfj.i(this.t, "LocFixRec", j61.n0(location, true), null, 12);
            abz abzVar = this.R;
            int i = 0;
            int iIndexOf = (abzVar == null || (lineTimedSegments = abzVar.getLineTimedSegments()) == null) ? 0 : lineTimedSegments.indexOf(this.S);
            if (iIndexOf >= 0) {
                i = iIndexOf;
            }
            b40 b40Var = this.Q;
            if (b40Var != null) {
                kbj kbjVar = new kbj(b40Var.getDataUid(), i);
                bqj bqjVar = new bqj();
                String provider = location.getProvider();
                if (provider != null) {
                }
                if (location.isFromMockProvider()) {
                    bqjVar.put("location.mock", "true");
                }
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                Long lValueOf = elapsedRealtimeNanos > 0 ? Long.valueOf(elapsedRealtimeNanos) : null;
                if (lValueOf != null) {
                }
                bqjVar.put("recorder.status", this.W.name());
                n2f n2fVar = (n2f) this.P.s();
                if (n2fVar != null) {
                    bqjVar.put("recorder.gps_status", n2fVar.name());
                }
                Unit unit = Unit.a;
                this.u.d(new lbj(location, kbjVar, bqjVar.b()));
            }
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(this.t, "TrackRecorder", "Error logging location", thB, null, null, 24);
        }
    }

    public final void t(String str, Location location, Location location2) {
        String str2 = str;
        AtomicLong atomicLong = this.a0;
        Gson gson = this.n;
        try {
            ArrayList arrayList = this.t0;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Location) it.next()).getTime()));
            }
            String strB0 = CollectionsKt.b0(arrayList2, ",", null, null, null, 62);
            tfj tfjVar = this.t;
            long time = location.getTime();
            Object objValueOf = location2 != null ? Long.valueOf(location2.getTime()) : "n/a";
            long j = atomicLong.get();
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            try {
                sb.append(": previous=[");
                sb.append(strB0);
                sb.append("] received=");
                sb.append(time);
                sb.append(" smoothed=");
                sb.append(objValueOf);
                sb.append(" lastAccepted=");
                sb.append(j);
                tfj.k(tfjVar, "TrackRecorder", sb.toString(), null, null, null, 28);
                String json = gson.toJson(sjk.e(new Pair("last_accepted", Long.valueOf(atomicLong.get())), new Pair("raw_gps", Long.valueOf(location.getTime())), new Pair("smoothed_gps", location2 != null ? Long.valueOf(location2.getTime()) : ""), new Pair("now", Long.valueOf(System.currentTimeMillis())), new Pair("prev_gps", strB0)));
                String json2 = gson.toJson(sjk.e(new Pair("raw", Long.valueOf(location.getElapsedRealtimeNanos())), new Pair("smoothed", location2 != null ? Long.valueOf(location2.getElapsedRealtimeNanos()) : ""), new Pair("now", Long.valueOf(SystemClock.elapsedRealtimeNanos()))));
                tsa tsaVarL = this.v.l(this.b);
                Pair pair = new Pair("status", this.W.name());
                Pair pair2 = new Pair("mem_free", Long.valueOf(tsaVarL.d()));
                s93 s93VarA = tsaVarL.a();
                Pair pair3 = new Pair("bat", s93VarA != null ? Double.valueOf(s93VarA.a()) : -1);
                Object objS = tsaVarL.f().s();
                if (objS == null) {
                    objS = "";
                }
                Pair pair4 = new Pair("pwr_save", objS);
                Object objR = tsaVarL.f().r();
                if (objR == null) {
                    objR = "";
                }
                String json3 = gson.toJson(sjk.e(pair, pair2, pair3, pair4, new Pair("idle", objR)));
                Pair pair5 = new Pair("play_v", Integer.valueOf(tsaVarL.e()));
                Pair pair6 = new Pair("providers", tsaVarL.g());
                Pair pair7 = new Pair("net", Boolean.valueOf(tsaVarL.b()));
                Pair pair8 = new Pair("wifi", Boolean.valueOf(tsaVarL.c()));
                s93 s93VarA2 = tsaVarL.a();
                String json4 = gson.toJson(sjk.e(pair5, pair6, pair7, pair8, new Pair("bat_chg", s93VarA2 != null ? Boolean.valueOf(s93VarA2.b()) : "")));
                String json5 = gson.toJson(sjk.e(new Pair("raw", sdx.J(200, j61.n0(location, false))), new Pair("smoothed", sdx.J(200, location2 != null ? j61.n0(location2, false) : ""))));
                tfj tfjVar2 = this.t;
                Map mapE = sjk.e(new Pair("timing", json), new Pair("nanos", json2), new Pair("state", json3), new Pair("device", json4), new Pair("locations", json5));
                str2 = str;
                tfj.k(tfjVar2, "TrackRecorder", str2, null, mapE, luv.b(pfj.a), 4);
            } catch (Exception e) {
                e = e;
                str2 = str;
                tfj.k(this.t, "TrackRecorder", "Error logging ".concat(str2), e, null, null, 24);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    public final void u(b40 b40Var) {
        rbz rbzVar;
        Long lValueOf;
        Integer numA = this.F.a(b40Var.getLocalId());
        if (this.p0 != null && b40Var.getLocalId() == this.g0) {
            rbz rbzVar2 = this.h0;
            if (Intrinsics.f(numA, rbzVar2 != null ? Integer.valueOf(rbzVar2.a()) : null)) {
                return;
            }
        }
        tfj.b(this.t, "TrackRecorder", d6e.j(b40Var.getRemoteId(), "New TrailSession for map: ", numA != null ? fbu.f(numA.intValue(), ", segment: ") : ""), null, 12);
        xwt xwtVar = numA != null ? (xwt) CollectionsKt.W(numA.intValue(), b40Var.getRoutes()) : null;
        this.g0 = b40Var.getLocalId();
        if (numA != null) {
            int iIntValue = numA.intValue();
            if (xwtVar != null) {
                long trailRemoteId = xwtVar.getTrailRemoteId();
                lValueOf = Long.valueOf(trailRemoteId);
                if (trailRemoteId == 0) {
                    lValueOf = null;
                }
            } else {
                lValueOf = null;
            }
            rbzVar = new rbz(iIntValue, lValueOf, xwtVar != null ? xwtVar.getName() : null);
        } else {
            rbzVar = null;
        }
        this.h0 = rbzVar;
        this.i0 = false;
        this.j0 = b40Var.getName();
        b40 b40Var2 = this.Q;
        if (b40Var2 != null) {
            b40Var2.setTrailId(b40Var.getTrailId());
        }
        r7s r7sVar = (r7s) this.i.get();
        b40 b40Var3 = r7sVar.o;
        if (b40Var3 != null) {
            r7sVar.f.loadMap(b40Var3, r7sVar.p, true, numA);
        }
        rj00 rj00VarX = this.D.x(b40Var, numA);
        if (rj00VarX != null) {
            ggz ggzVar = this.O;
            rj00VarX.p(ggzVar != null ? c8j.l0(ggzVar) : null);
            this.p0 = rj00VarX;
            MapSmootherWorker mapSmootherWorker = this.l;
            this.o0 = new onw(mapSmootherWorker.getCurrentVariantKey());
            mapSmootherWorker.setTrailSession(rj00VarX);
            d();
            e6x e6xVar = this.H;
            long trailId = b40Var.getTrailId();
            double dK = rj00VarX.k();
            eez eezVar = this.W;
            Double dM = m();
            mx10 mx10VarL = l();
            rj00 rj00Var = this.p0;
            wu9 wu9Var = rj00Var != null ? new wu9(rj00Var.c()) : null;
            Long lF = f();
            u7s u7sVar = new u7s(trailId, dK, dM, mx10VarL, eezVar, wu9Var, lF != null ? (int) lF.longValue() : 0, q(), (numA == null || xwtVar == null) ? null : numA);
            e6xVar.getClass();
            e6xVar.m(null, u7sVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:33:0x00d5->B:53:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        if (r17.q0.emit(r1, r3) == r6) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(android.location.Location r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pcz.v(android.location.Location, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void w(b9m b9mVar) {
        b9mVar.getClass();
        ln1.f0(this.k, null, null, new ybz(this, b9mVar, null, (byte) 3), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object x(Location location, Location location2, long j, yk6 yk6Var) {
        jcz jczVar;
        ArrayList arrayList = this.t0;
        if (yk6Var instanceof jcz) {
            jczVar = (jcz) yk6Var;
            int i = jczVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jczVar.j = i - Level.ALL_INT;
            } else {
                jczVar = new jcz(this, yk6Var);
            }
        } else {
            jczVar = new jcz(this, yk6Var);
        }
        Object obj = jczVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = jczVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            try {
                if (location.getTime() < j) {
                    t("Recorder_Time_Backwards_Post_Smooth", location2, location);
                }
                arrayList.add(location);
                if (arrayList.size() > 5) {
                    arrayList.remove(0);
                }
                this.a0.set(location.getTime());
                this.b0 = new vie(location.getLatitude(), location.getLongitude(), new Double(location.getAltitude()));
            } catch (Exception e) {
                tfj.k(this.t, "TrackRecorder", "Error logging location time regression", e, null, null, 24);
            }
            jczVar.j = 1;
            if (p(location, jczVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        this.P.g(n2f.OK);
        tfj.i(this.t, "TrackRecorder", "onNewLocation(): Gps status is ok after inserting track point location", null, 12);
        return Unit.a;
    }

    public final void y() {
        List<zq20> waypoints;
        List<a8k> mapPhotos;
        b40 b40Var = this.Q;
        if (b40Var != null) {
            long localId = b40Var.getLocalId();
            b40 b40Var2 = this.Q;
            xdz xdzVar = this.c;
            if (b40Var2 != null) {
                v78 v78Var = (v78) xdzVar;
                v78Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayListS = v78Var.l.s(localId);
                if (!arrayListS.isEmpty()) {
                    Iterator it = arrayListS.iterator();
                    while (it.hasNext()) {
                        arrayList.add(v78Var.l((w8k) it.next(), -1L));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    pd00 trailPhoto = ((a8k) obj).getTrailPhoto();
                    if (trailPhoto != null && !trailPhoto.isMarkedForDeletion()) {
                        arrayList2.add(obj);
                    }
                }
                b40Var2.setMapPhotos(new ArrayList(arrayList2));
            }
            b40 b40Var3 = this.Q;
            if (b40Var3 != null) {
                v78 v78Var2 = (v78) xdzVar;
                ArrayList<n5k> arrayListT = v78Var2.u.t(localId, zq20.MAP_MARKER_TYPE);
                ArrayList arrayList3 = new ArrayList();
                for (n5k n5kVar : arrayListT) {
                    zq20 zq20VarR = c88.r(n5kVar);
                    if (zq20VarR != null) {
                        zq20VarR.setLocation(c88.d(v78Var2.k.o(n5kVar.f)));
                        arrayList3.add(zq20VarR);
                    }
                }
                b40Var3.setWaypoints(arrayList3);
            }
            b40 b40Var4 = this.Q;
            String str = "refreshPhotosAndWaypoints: photos: " + ((b40Var4 == null || (mapPhotos = b40Var4.getMapPhotos()) == null) ? null : Integer.valueOf(mapPhotos.size()));
            tfj tfjVar = this.t;
            tfj.b(tfjVar, "TrackRecorder", str, null, 12);
            b40 b40Var5 = this.Q;
            tfj.b(tfjVar, "TrackRecorder", "refreshPhotosAndWaypoints: waypoints: " + ((b40Var5 == null || (waypoints = b40Var5.getWaypoints()) == null) ? null : Integer.valueOf(waypoints.size())), null, 12);
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x0125  */
    /* JADX WARN: Code duplicated, block: B:56:0x0190  */
    /* JADX WARN: Code duplicated, block: B:59:0x019d  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object z(b9m b9mVar, yk6 yk6Var) {
        kcz kczVar;
        lci lciVar;
        kci lineTimedGeoStats;
        b9m b9mVar2;
        abz abzVar;
        byte b;
        if (yk6Var instanceof kcz) {
            kczVar = (kcz) yk6Var;
            int i = kczVar.k;
            if ((i & Level.ALL_INT) != 0) {
                kczVar.k = i - Level.ALL_INT;
            } else {
                kczVar = new kcz(this, yk6Var);
            }
        } else {
            kczVar = new kcz(this, yk6Var);
        }
        Object obj = kczVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = kczVar.k;
        String str = "TrackRecorder";
        to6 to6Var = this.k;
        Context context = this.b;
        byte b2 = 2;
        Continuation continuation = null;
        char c = 1;
        char c2 = 1;
        if (i2 == 0) {
            hzg.W(obj);
            lci lciVar2 = this.S;
            if (lciVar2 != null) {
                List<lbz> trackPointLocationList = lciVar2.getTrackPointLocationList();
                trackPointLocationList.getClass();
                if (trackPointLocationList.isEmpty()) {
                    if (this.K > 0 && (lciVar = this.S) != null && (lineTimedGeoStats = lciVar.getLineTimedGeoStats()) != null) {
                        lineTimedGeoStats.setPauseOffset((System.currentTimeMillis() - this.K) + lineTimedGeoStats.getPauseOffset());
                    }
                    b9mVar = b9mVar;
                }
            }
            kczVar.h = b9mVar;
            kczVar.k = 1;
            if (n(kczVar) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            b9m b9mVar3 = kczVar.h;
            hzg.W(obj);
            b9mVar = b9mVar3;
            to6Var = to6Var;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b9mVar2 = kczVar.h;
            hzg.W(obj);
        }
        eez eezVar = eez.RECORDING;
        D(eezVar);
        abzVar = this.R;
        if (abzVar != null) {
            this.l.updateTrackWithSystemTime(abzVar, System.currentTimeMillis());
        }
        d();
        this.d.g(this.W.ordinal());
        b = 0;
        if (this.V == null) {
            this.V = (wnh) this.U.d(200L).h(new s3x(new fmy((byte) 17), (byte) 19)).k(100, false).j(tvu.a).n(new qbz(new obz(this, c2 == true ? 1 : 0), b), new pnk(str, "Error with recordingPointListenerUpdateProcessor", c == true ? 1 : 0), cn1.e, aid.INSTANCE);
        }
        this.Z.set(System.currentTimeMillis());
        this.a0.set(-1L);
        this.t0.clear();
        this.b0 = null;
        this.I = ln1.f0(to6Var, null, null, new wbz(this, continuation, (byte) 3), 3);
        ln1.f0(to6Var, null, null, new f0(this, this.W == eezVar, (Continuation) null), 3);
        if (b9mVar2 != b9m.TrackRecorderServiceAutoResume) {
            this.z.Q0(context, b9mVar2);
        } else {
            tfj.h(this.t, "TrackRecorder", "Not starting TrackRecorderService because it's already running due to an auto-resume", null, null, null, 28);
        }
        return Unit.a;
        this.K = 0L;
        this.M = System.currentTimeMillis();
        this.T = khg.j0(context);
        if (this.J == null) {
            H();
        }
        r();
        tfj.b(this.t, "TrackRecorder", "recordingLocationObservable subscribed", null, 12);
        y1x y1xVar = this.N;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        to6Var = to6Var;
        this.N = ln1.f0(to6Var, null, null, new wbz(this, continuation, b2), 3);
        y1x y1xVar2 = this.m0;
        if (y1xVar2 != null) {
            y1xVar2.a(null);
        }
        this.m0 = ((ial) this.l0.getValue()).a((fcz) this.n0.getValue());
        qx3 qx3Var = this.J;
        ggz ggzVar = this.O;
        ggzVar.getClass();
        String uid = ggzVar.getUid();
        kczVar.h = b9mVar;
        kczVar.k = 2;
        if (a(qx3Var, uid, kczVar) != obj2) {
            b9mVar2 = b9mVar;
            eez eezVar2 = eez.RECORDING;
            D(eezVar2);
            abzVar = this.R;
            if (abzVar != null) {
                this.l.updateTrackWithSystemTime(abzVar, System.currentTimeMillis());
            }
            d();
            this.d.g(this.W.ordinal());
            b = 0;
            if (this.V == null) {
                this.V = (wnh) this.U.d(200L).h(new s3x(new fmy((byte) 17), (byte) 19)).k(100, false).j(tvu.a).n(new qbz(new obz(this, c2 == true ? 1 : 0), b), new pnk(str, "Error with recordingPointListenerUpdateProcessor", c == true ? 1 : 0), cn1.e, aid.INSTANCE);
            }
            this.Z.set(System.currentTimeMillis());
            this.a0.set(-1L);
            this.t0.clear();
            this.b0 = null;
            this.I = ln1.f0(to6Var, null, null, new wbz(this, continuation, (byte) 3), 3);
            ln1.f0(to6Var, null, null, new f0(this, this.W == eezVar2, (Continuation) null), 3);
            if (b9mVar2 != b9m.TrackRecorderServiceAutoResume) {
                this.z.Q0(context, b9mVar2);
            } else {
                tfj.h(this.t, "TrackRecorder", "Not starting TrackRecorderService because it's already running due to an auto-resume", null, null, null, 28);
            }
            return Unit.a;
        }
        return obj2;
    }
}
