package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h3m implements hhm {
    public final hz0 b;
    public final qdz c;
    public final s9 d;
    public final bzt e;
    public final aa9 f;
    public final AtomicBoolean g;
    public long h;
    public b40 i;

    public h3m(hz0 hz0Var, qdz qdzVar, s9 s9Var, bzt bztVar, aa9 aa9Var) {
        hz0Var.getClass();
        qdzVar.getClass();
        s9Var.getClass();
        bztVar.getClass();
        this.b = hz0Var;
        this.c = qdzVar;
        this.d = s9Var;
        this.e = bztVar;
        this.f = aa9Var;
        this.g = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x022a  */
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
    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        gn0 gn0Var;
        sy0 twqVar;
        v30 v30Var;
        fhmVar.getClass();
        if (!(fhmVar instanceof h4m)) {
            if (fhmVar instanceof sc0) {
                sc0 sc0Var = (sc0) fhmVar;
                if (sc0Var instanceof e68) {
                    this.i = ((e68) sc0Var).b;
                    return;
                } else if (sc0Var instanceof g68) {
                    this.h = ((g68) sc0Var).c.b.a.size();
                    return;
                } else {
                    k530.a();
                    return;
                }
            }
            return;
        }
        h4m h4mVar = (h4m) fhmVar;
        boolean zEquals = h4mVar.equals(o3m.b);
        hz0 hz0Var = this.b;
        if (zEquals) {
            long j = this.h;
            b40 b40Var = this.i;
            hz0Var.b(new c7m(j, b40Var != null ? b40Var.getTrailId() : 0L));
            return;
        }
        if (h4mVar.equals(p3m.b)) {
            long j2 = this.h;
            b40 b40Var2 = this.i;
            hz0Var.b(new d7m(j2, b40Var2 != null ? b40Var2.getTrailId() : 0L));
            return;
        }
        l = null;
        Long l = null;
        kn0 kn0Var = null;
        r30Var = null;
        r30 r30Var = null;
        if (h4mVar.equals(q3m.b)) {
            b40 b40Var3 = this.i;
            if (b40Var3 == null || this.g.getAndSet(true)) {
                return;
            }
            ws10 ws10Var = this.d.a.k;
            ws10Var.getClass();
            wq10 user = b40Var3.getUser();
            boolean zR = ws10Var.r(user != null ? user.getRemoteId() : 0L);
            Long lValueOf = Long.valueOf(b40Var3.getRemoteId());
            if (b40Var3.originalMapIdIsNotSet() && zR) {
                l = lValueOf;
            }
            hz0Var.b(new e7m(l, Long.valueOf(b40Var3.getRemoteId()), this.h));
            return;
        }
        if (h4mVar.equals(u3m.b)) {
            Long lValueOf2 = Long.valueOf(this.h);
            b40 b40Var4 = this.i;
            hz0Var.b(new ucm(lValueOf2, b40Var4 != null ? b40Var4.getTrailId() : 0L));
            return;
        }
        if (h4mVar.equals(x3m.b)) {
            b40 b40Var5 = this.i;
            hz0Var.b(new v8m(cm0.NavigatorScreen, b40Var5 != null ? String.valueOf(b40Var5.getTrailId()) : null));
            return;
        }
        boolean z = h4mVar instanceof t3m;
        qdz qdzVar = this.c;
        if (z) {
            t3m t3mVar = (t3m) h4mVar;
            et9 et9Var = t3mVar.b;
            boolean z2 = t3mVar.c;
            List list = t3mVar.d;
            eez eezVarG = ((pcz) qdzVar).g();
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zIsPaused = eezVarG.isPaused();
            boolean zIsRecording = eezVarG.isRecording();
            b40 b40Var6 = this.i;
            Boolean boolValueOf2 = Boolean.valueOf((b40Var6 != null ? b40Var6.getPresentationType() : null) != null);
            km0 analyticsValue$navigator_ui = et9Var.getAnalyticsValue$navigator_ui();
            b40 b40Var7 = this.i;
            hz0Var.b(new vbm(boolValueOf, zIsPaused, zIsRecording, boolValueOf2, analyticsValue$navigator_ui, b40Var7 != null ? Long.valueOf(b40Var7.getTrailId()) : null, list));
            return;
        }
        if (h4mVar.equals(s3m.b)) {
            Boolean boolValueOf3 = Boolean.valueOf(((pcz) qdzVar).g().isRecording());
            b40 b40Var8 = this.i;
            hz0Var.b(new ubm(b40Var8 != null ? String.valueOf(b40Var8.getTrailId()) : null, boolValueOf3));
            return;
        }
        if (h4mVar.equals(b4m.b)) {
            b40 b40Var9 = this.i;
            Boolean boolValueOf4 = Boolean.valueOf((b40Var9 != null ? b40Var9.getPresentationType() : null) != null);
            b40 b40Var10 = this.i;
            hz0Var.b(new zim(boolValueOf4, b40Var10 != null ? Long.valueOf(b40Var10.getTrailId()) : null));
            return;
        }
        if (h4mVar.equals(r3m.b)) {
            b40 b40Var11 = this.i;
            hz0Var.b(new yam(b40Var11 != null ? Long.valueOf(b40Var11.getTrailId()) : null));
            return;
        }
        if (h4mVar instanceof y3m) {
            y3m y3mVar = (y3m) h4mVar;
            Double d = y3mVar.b;
            um0 um0Var = y3mVar.c;
            wm0 wm0Var = y3mVar.d;
            b40 b40Var12 = this.i;
            Boolean boolValueOf5 = Boolean.valueOf((b40Var12 != null ? b40Var12.getPresentationType() : null) != null);
            b40 b40Var13 = this.i;
            hz0Var.b(new ycm(d, um0Var, wm0Var, boolValueOf5, b40Var13 != null ? Long.valueOf(b40Var13.getTrailId()) : null));
            return;
        }
        if (h4mVar instanceof n3m) {
            f5m f5mVar = ((n3m) h4mVar).b;
            f5mVar.getClass();
            if (f5mVar.equals(e5m.a)) {
                kn0Var = kn0.Paused;
            } else if (f5mVar.equals(c5m.a)) {
                kn0Var = kn0.AutoPaused;
            } else if (f5mVar.equals(d5m.a)) {
                kn0Var = kn0.OffRoute;
            } else if (f5mVar instanceof x110) {
                kn0Var = kn0.RouteCompleted;
            }
            if (kn0Var != null) {
                hz0Var.b(new zpm(kn0Var));
                return;
            }
            return;
        }
        if (h4mVar instanceof d4m) {
            qzt qztVar = ((d4m) h4mVar).b;
            b40 b40Var14 = this.i;
            if (b40Var14 != null) {
                long trailId = b40Var14.getTrailId();
                if (trailId != 0) {
                    v30Var = new v30(trailId);
                } else {
                    v30Var = null;
                }
            } else {
                v30Var = null;
            }
            b40 b40Var15 = this.i;
            if (b40Var15 != null) {
                long remoteId = b40Var15.getRemoteId();
                if (remoteId != 0) {
                    r30Var = new r30(remoteId);
                }
            }
            bzt bztVar = this.e;
            bztVar.getClass();
            if (qztVar.equals(czt.a)) {
                bztVar.a(v30Var, r30Var, gm0.BannerCueSheet, em0.Closed);
                return;
            }
            if (qztVar.equals(dzt.a)) {
                bztVar.a(v30Var, r30Var, gm0.BannerCueSheet, em0.Scrolled);
                return;
            }
            if (qztVar.equals(ezt.a)) {
                bztVar.a(v30Var, r30Var, gm0.BannerCueSheet, em0.Tapped);
                return;
            }
            if (qztVar.equals(fzt.a)) {
                bztVar.b(v30Var, r30Var, gm0.BannerCueSheet);
                return;
            }
            if (qztVar.equals(hzt.a)) {
                bztVar.a(v30Var, r30Var, gm0.OnTrailDirections, em0.Closed);
                return;
            }
            if (qztVar.equals(izt.a)) {
                bztVar.a(v30Var, r30Var, gm0.OnTrailDirections, em0.Scrolled);
                return;
            }
            if (qztVar.equals(jzt.a)) {
                bztVar.a(v30Var, r30Var, gm0.OnTrailDirections, em0.Tapped);
                return;
            }
            if (qztVar.equals(kzt.a)) {
                bztVar.b(v30Var, r30Var, gm0.OnTrailDirections);
                return;
            }
            if (qztVar.equals(mzt.a)) {
                bztVar.a(v30Var, r30Var, gm0.Banner, em0.Closed);
                return;
            }
            if (qztVar.equals(nzt.a)) {
                bztVar.a(v30Var, r30Var, gm0.Banner, em0.Tapped);
                return;
            } else if (qztVar.equals(ozt.a)) {
                bztVar.b(v30Var, r30Var, gm0.Banner);
                return;
            } else {
                k530.a();
                return;
            }
        }
        if (h4mVar instanceof c4m) {
            swq swqVar = ((c4m) h4mVar).b;
            hz0 hz0Var2 = this.f.a;
            if (swqVar.equals(nwq.a)) {
                twqVar = new uln((byte) 6);
            } else if (swqVar.equals(pwq.a)) {
                twqVar = new uln((byte) 5);
            } else if (swqVar.equals(qwq.a)) {
                twqVar = new twq(gh0.NotNow);
            } else if (swqVar.equals(rwq.a)) {
                twqVar = new twq(gh0.Swipe);
            } else {
                if (!swqVar.equals(owq.a)) {
                    k530.a();
                    return;
                }
                twqVar = new twq(gh0.XOut);
            }
            hz0Var2.b(twqVar);
            return;
        }
        if (h4mVar instanceof w3m) {
            w3m w3mVar = (w3m) h4mVar;
            boolean z3 = w3mVar.c;
            int i = w2m.a[w3mVar.b.ordinal()];
            if (i == 1) {
                gn0Var = gn0.KeepScreenOn;
            } else if (i == 2) {
                gn0Var = gn0.TurnByTurn;
            } else if (i == 3) {
                gn0Var = gn0.AutoPause;
            } else if (i == 4) {
                gn0Var = gn0.WrongTurnAlerts;
            } else {
                if (i != 5) {
                    k530.a();
                    return;
                }
                gn0Var = gn0.AudioAlerts;
            }
            hz0Var.b(new som(z3, gn0Var));
            return;
        }
        if (h4mVar instanceof a4m) {
            a4m a4mVar = (a4m) h4mVar;
            yu0 yu0Var = a4mVar.b;
            av0 av0Var = a4mVar.c;
            String str = a4mVar.d;
            hz0Var.b(new qby(yu0Var, kl0.Navigator, av0Var, str != null ? str : null));
            return;
        }
        if (h4mVar instanceof v3m) {
            v3m v3mVar = (v3m) h4mVar;
            boolean z4 = v3mVar.b;
            av0 av0Var2 = v3mVar.c;
            String str2 = v3mVar.d;
            hz0Var.b(new j9k(Boolean.valueOf(z4), Boolean.valueOf(((pcz) qdzVar).g().isRecording()), v3mVar.e, v3mVar.f, kl0.Navigator, av0Var2, el0.LongPress, str2 == null ? null : str2));
            return;
        }
        if (h4mVar instanceof z3m) {
            z3m z3mVar = (z3m) h4mVar;
            hz0Var.b(new tjm(null, z3mVar.c, z3mVar.d, z3mVar.b, null, 41));
            return;
        }
        if (h4mVar instanceof g4m) {
            g4m g4mVar = (g4m) h4mVar;
            if (g4mVar instanceof f4m) {
                hz0Var.b(new k9y(kl0.Navigator));
                return;
            } else if (g4mVar instanceof e4m) {
                hz0Var.b(new j9y(((e4m) g4mVar).b, kl0.Navigator));
                return;
            } else {
                k530.a();
                return;
            }
        }
        if (!(h4mVar instanceof m3m)) {
            k530.a();
            return;
        }
        m3m m3mVar = (m3m) h4mVar;
        boolean zIsRecording2 = ((pcz) qdzVar).g().isRecording();
        b40 b40Var16 = this.i;
        Long lValueOf3 = b40Var16 != null ? Long.valueOf(b40Var16.getRemoteId()) : null;
        b40 b40Var17 = this.i;
        String strValueOf = b40Var17 != null ? String.valueOf(b40Var17.getTrailId()) : null;
        if (m3mVar.equals(k3m.b)) {
            hz0Var.b(new qmm(Boolean.valueOf(zIsRecording2), lValueOf3, strValueOf));
            return;
        }
        if (m3mVar instanceof j3m) {
            Set set = ((j3m) m3mVar).b;
            Set set2 = set;
            ArrayList arrayList = new ArrayList(jz4.q(10, set2));
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                arrayList.add(((u90) it.next()).getAnalyticsFilter());
            }
            hz0Var.b(new pmm(arrayList, Boolean.valueOf(zIsRecording2), lValueOf3, set.size(), strValueOf));
            return;
        }
        if (!(m3mVar instanceof l3m)) {
            k530.a();
            return;
        }
        Set set3 = ((l3m) m3mVar).b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, set3));
        Iterator it2 = set3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((u90) it2.next()).getAnalyticsFilter());
        }
        hz0Var.b(new rmm(arrayList2, Boolean.valueOf(zIsRecording2), lValueOf3, strValueOf));
    }
}
