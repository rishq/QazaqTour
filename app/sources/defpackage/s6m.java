package defpackage;

import android.content.Context;
import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.model.MapIdentifier;
import io.netty.handler.codec.http.HttpConstants;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s6m implements t6m {
    public final g1s A;
    public final e6x B;
    public final g1s C;
    public final e6x D;
    public final g1s E;
    public final s4j F;
    public final nfd G;
    public final ycd H;
    public final ycd I;
    public final g1s J;
    public final Context a;
    public final ugm b;
    public final ofm c;
    public final ycd d;
    public final a e;
    public final aum f;
    public final ipo g;
    public final f7k h;
    public final t2h i;
    public final swp j;
    public final swp k;
    public final daj l;
    public final nhf m;
    public final r7s n;
    public final chm o;
    public final om9 p;
    public final erq q;
    public final zum r;
    public final gyi s;
    public final w7i t;
    public final eej u;
    public final v4m v;
    public final w4u w;
    public final hsk x;
    public final ofy y;
    public final e6x z;

    public s6m(Context context, ugm ugmVar, ofm ofmVar, ycd ycdVar, a aVar, aum aumVar, ipo ipoVar, f7k f7kVar, t2h t2hVar, swp swpVar, swp swpVar2, daj dajVar, nhf nhfVar, r7s r7sVar, chm chmVar, om9 om9Var, qlo qloVar, erq erqVar, zum zumVar, gyi gyiVar, w7i w7iVar, ez6 ez6Var, wv wvVar, wv wvVar2, eej eejVar, v4m v4mVar, w4u w4uVar, hsk hskVar, ofy ofyVar) {
        context.getClass();
        ycdVar.getClass();
        aVar.getClass();
        aumVar.getClass();
        ipoVar.getClass();
        f7kVar.getClass();
        t2hVar.getClass();
        swpVar.getClass();
        swpVar2.getClass();
        dajVar.getClass();
        chmVar.getClass();
        om9Var.getClass();
        erqVar.getClass();
        zumVar.getClass();
        gyiVar.getClass();
        ez6Var.getClass();
        wvVar.getClass();
        wvVar2.getClass();
        v4mVar.getClass();
        w4uVar.getClass();
        ofyVar.getClass();
        this.a = context;
        this.b = ugmVar;
        this.c = ofmVar;
        this.d = ycdVar;
        this.e = aVar;
        this.f = aumVar;
        this.g = ipoVar;
        this.h = f7kVar;
        this.i = t2hVar;
        this.j = swpVar;
        this.k = swpVar2;
        this.l = dajVar;
        this.m = nhfVar;
        this.n = r7sVar;
        this.o = chmVar;
        this.p = om9Var;
        this.q = erqVar;
        this.r = zumVar;
        this.s = gyiVar;
        this.t = w7iVar;
        this.u = eejVar;
        this.v = v4mVar;
        this.w = w4uVar;
        this.x = hskVar;
        this.y = ofyVar;
        e6x e6xVarO = al6.O(null);
        this.z = e6xVarO;
        this.A = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(null);
        this.B = e6xVarO2;
        this.C = oo3.s(e6xVarO2);
        this.D = al6.O(qloVar);
        eb9 eb9Var = aumVar.q;
        ycd[] ycdVarArr = {eb9Var.e, new s4j(eb9Var.g, this, (byte) 14)};
        int i = ued.a;
        s4j s4jVar = new s4j(ued.b(w52.r(ycdVarArr)), this, (byte) 15);
        ab9 ab9Var = ab9.f;
        c56 c56Var = i5w.a;
        g1s g1sVarU = oo3.U(s4jVar, w7iVar, c56Var, ab9Var);
        hh4 hh4VarA = c0s.a(r7sVar.j());
        c6x c6xVarE6 = aVar.E6();
        hgc hgcVar = ez6Var.a;
        ggc ggcVar = ggc.TrexRmHideNavigatorCloseButton;
        ycd ycdVarA = hgcVar.a(ggcVar);
        w07 w07Var = aumVar.p;
        e6x e6xVar = (e6x) w07Var.j;
        k0 k0Var = new k0((e6x) w07Var.e, (byte) 22);
        g1s g1sVar = aumVar.m.m;
        g1s g1sVar2 = aumVar.r.k;
        g1s g1sVar3 = aumVar.t.e;
        byte b = 3;
        rwj rwjVar = new rwj(aumVar.n.i, b);
        byte b2 = 10;
        this.E = oo3.U(new s4j(new ycd[]{hh4VarA, c6xVarE6, ycdVarA, e6xVar, k0Var, g1sVarU, g1sVar, g1sVar2, g1sVar3, rwjVar, new ubk(gyiVar.w, b2), wvVar.a.a(ggc.CustomRouteMultiSegmentStart), wvVar2.a.a(ggc.PostStartNavigatorStats)}, this, HttpConstants.CR), w7iVar, c56Var, new npm(false, false, null, new tfg(), isg.H(new g1m[0]), sgm.VIEW_STATE_EMPTY_DEFAULT, gpm.c, false, n2f.NO_STATUS, new MapIdentifier(null, null, null, null), null, false, false, xom.Default, c2m.a, false, ab9Var, false, mpm.None, false, false));
        s4j s4jVar2 = new s4j(aVar.E6(), this, (byte) 16);
        this.F = s4jVar2;
        Continuation continuation = null;
        this.G = new nfd(s4jVar2, r7sVar.q, new e6m((int) b, continuation, (byte) 1));
        this.H = j740.v(new nfd(c0s.a(r7sVar.j()), s4jVar2, new e6m((int) b, continuation, (byte) 2)));
        this.I = j740.v(new nfd(hgcVar.a(ggcVar), s4jVar2, new v61(b, continuation, b2)));
        this.J = aVar.j2;
    }

    public static String a(double d, boolean z) {
        String strB = ec10.b((z ? new yih(d * 3.6d) : new x3l(d * 2.236936d)).getValue());
        strB.getClass();
        return strB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum b(yk6 yk6Var) {
        r5m r5mVar;
        if (yk6Var instanceof r5m) {
            r5mVar = (r5m) yk6Var;
            int i = r5mVar.j;
            if ((i & Level.ALL_INT) != 0) {
                r5mVar.j = i - Level.ALL_INT;
            } else {
                r5mVar = new r5m(this, yk6Var);
            }
        } else {
            r5mVar = new r5m(this, yk6Var);
        }
        Object objP6 = r5mVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r5mVar.j;
        if (i2 == 0) {
            hzg.W(objP6);
            e6x e6xVar = this.D;
            if (e6xVar.getValue() != null) {
                qlo qloVar = (qlo) e6xVar.getValue();
                e6xVar.l(null);
                return qloVar;
            }
            r5mVar.j = 1;
            objP6 = this.e.P6(r5mVar);
            if (objP6 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objP6);
        }
        if (((Boolean) objP6).booleanValue()) {
            return qlo.HeatmapOverlay;
        }
        return null;
    }

    public final void c() {
        String strK;
        b40 map;
        b40 map2;
        String name;
        String str;
        a aVar = this.e;
        c6x c6xVarE6 = aVar.E6();
        g1s g1sVar = aVar.Q1;
        ggz ggzVar = ((ypm) c6xVarE6.getValue()).b.o;
        String uid = ggzVar != null ? ggzVar.getUid() : null;
        bf20 bf20Var = aVar.U1;
        Context context = this.a;
        if (bf20Var == null || (map2 = bf20Var.getMap()) == null || (name = map2.getName()) == null) {
            strK = dgn.k(new dgn(context), uid);
        } else {
            t60 t60Var = (t60) g1sVar.b.getValue();
            if (t60Var != null && (str = t60Var.c.c) != null) {
                name = str;
            }
            dgn dgnVar = new dgn(context);
            LocalTime localTimeNow = LocalTime.now();
            localTimeNow.getClass();
            z4f z4fVarK = pw5.k(localTimeNow);
            String strL = dgnVar.l(uid);
            Context context2 = (Context) dgnVar.c;
            if (z4fVarK == null) {
                strK = context2.getString(R.string.activity_and_trail_name_format, strL, name);
                strK.getClass();
            } else {
                strK = context2.getString(z4fVarK.getGreetStringWithActivityAndTrailName(), strL, name);
                strK.getClass();
            }
        }
        tfj tfjVarA = this.y.a();
        t60 t60Var2 = (t60) g1sVar.b.getValue();
        String str2 = t60Var2 != null ? t60Var2.c.c : null;
        bf20 bf20Var2 = aVar.U1;
        tfj.c(tfjVarA, "NavigatorBehaviorDelegate", u.q(rr4.w("generateRecordingNameTiedToRoute: trailName=", str2, " mapName=", (bf20Var2 == null || (map = bf20Var2.getMap()) == null) ? null : map.getName(), " activityUid="), uid, " recordingDefaultName=", strK), null, 12);
        aVar.B6(new uxl(strK));
    }

    public final void d(tom tomVar) {
        tomVar.getClass();
        int i = q5m.b[tomVar.ordinal()];
        wwl wwlVar = wwl.b;
        hsk hskVar = this.x;
        g1s g1sVar = this.E;
        aum aumVar = this.f;
        a aVar = this.e;
        switch (i) {
            case 1:
                aVar.getClass();
                aVar.R6(cg0.ActivityChanged);
                this.u.invoke();
                break;
            case 2:
                aVar.B6(wwlVar);
                break;
            case 3:
                aVar.B6(ixl.b);
                break;
            case 4:
                aVar.B6(wwlVar);
                break;
            case 5:
                aVar.B6(new fzl(bxl.Drawer));
                break;
            case 6:
                aVar.B6(new fzl(bxl.PersistentFooter));
                break;
            case 7:
                aVar.B6(xxl.b);
                break;
            case 8:
                ifv ifvVar = ((npm) g1sVar.b.getValue()).c;
                if (ifvVar != null) {
                    aVar.B6(new yyl(ifvVar));
                }
                break;
            case 9:
                Long mapLocalId = ((npm) g1sVar.b.getValue()).j.getMapLocalId();
                if (mapLocalId != null) {
                    aumVar.R(new k3u(new f40(mapLocalId.longValue())));
                }
                aVar.B6(tyl.b);
                break;
            case 10:
                ifv ifvVar2 = ((npm) g1sVar.b.getValue()).c;
                if (ifvVar2 != null) {
                    aVar.B6(new yyl(ifvVar2));
                }
                break;
            case 11:
                aVar.B6(vyl.b);
                break;
            case 12:
                this.s.H6();
                break;
            case 13:
                aVar.B6(xyl.b);
                break;
            case 14:
                aumVar.R(ewl.b);
                break;
            case 15:
                aumVar.R(new d4m(jzt.a));
                aumVar.R(n07.b);
                break;
            case 16:
                aumVar.R(ya9.b);
                break;
            case 17:
                hskVar.invoke(ua9.b);
                break;
            case 18:
                hskVar.invoke(va9.b);
                break;
            default:
                k530.a();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(uhs uhsVar) {
        int i = q5m.c[uhsVar.ordinal()];
        a aVar = this.e;
        if (i == 1) {
            aVar.B6(new uzl(!((ypm) aVar.E6().getValue()).j));
            return;
        }
        if (i == 2) {
            aVar.B6(azl.b);
            return;
        }
        if (i == 3) {
            aVar.B6(jxl.b);
            return;
        }
        if (i != 4) {
            if (i == 5) {
                aVar.B6(ezl.b);
                return;
            } else {
                k530.a();
                return;
            }
        }
        v4m v4mVar = this.v;
        v0s v0sVar = v4mVar.b;
        v0s v0sVar2 = v4mVar.b;
        dgh[] dghVarArr = v4m.d;
        boolean zBooleanValue = ((Boolean) v0sVar.getValue(v4mVar, dghVarArr[0])).booleanValue();
        aum aumVar = this.f;
        if (zBooleanValue) {
            v0sVar2.setValue(v4mVar, dghVarArr[0], Boolean.FALSE);
            aVar.B6(new qzl(false));
            aumVar.R(new jp2(false));
            return;
        }
        swp swpVar = this.k;
        List list = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (swpVar.b()) {
            v0sVar2.setValue(v4mVar, dghVarArr[0], Boolean.TRUE);
            aVar.B6(new qzl(true));
            aumVar.R(new jp2(true));
            aumVar.R(new t3m(et9.AutoPause, list, 6));
            return;
        }
        Context context = this.a;
        String string = context.getString(R.string.navigator_auto_pause_permission_title);
        int i2 = 12;
        vyr vyrVar = new vyr(string, sh5.p(context, R.string.navigator_auto_pause_permission_body, string), (String) (objArr2 == true ? 1 : 0), i2);
        String string2 = context.getString(R.string.navigator_auto_pause_permission_title);
        swpVar.j(vyrVar, new vyr(string2, sh5.p(context, R.string.navigator_auto_pause_permission_body, string2), (String) (objArr == true ? 1 : 0), i2), (8 & 4) == 0, zwp.Unknown);
    }

    public final void f() {
        this.r.D6(null);
        this.e.B6(new myl(cm0.NavigatorScreen));
    }

    public final boolean g() {
        dl6 dl6Var = ((ypm) this.e.E6().getValue()).b;
        return dl6Var.q || dl6Var.p;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x045d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0462  */
    /* JADX WARN: Code duplicated, block: B:105:0x0466  */
    /* JADX WARN: Code duplicated, block: B:106:0x0469  */
    /* JADX WARN: Code duplicated, block: B:108:0x046d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0470  */
    /* JADX WARN: Code duplicated, block: B:111:0x0474  */
    /* JADX WARN: Code duplicated, block: B:112:0x0477  */
    /* JADX WARN: Code duplicated, block: B:114:0x047b  */
    /* JADX WARN: Code duplicated, block: B:115:0x047e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0482  */
    /* JADX WARN: Code duplicated, block: B:120:0x049d  */
    /* JADX WARN: Code duplicated, block: B:121:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:123:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:125:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:128:0x04af  */
    /* JADX WARN: Code duplicated, block: B:130:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:131:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:133:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:134:0x04bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:136:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:139:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x0379 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x037b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0394  */
    /* JADX WARN: Code duplicated, block: B:87:0x039a  */
    /* JADX WARN: Code duplicated, block: B:90:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:91:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:93:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:95:0x0420  */
    /* JADX WARN: Code duplicated, block: B:96:0x0426  */
    /* JADX WARN: Code duplicated, block: B:98:0x0443  */
    public final npm h(ypm ypmVar, d7s d7sVar, boolean z, boolean z2, boolean z3, ab9 ab9Var, boolean z4, a4u a4uVar, ifv ifvVar, boolean z5, boolean z6, boolean z7, boolean z8) {
        mpm mpmVar;
        t1m t1mVar;
        boolean z9;
        tfg tfgVarH;
        String name;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        tfg tfgVarA;
        ArrayList arrayListL;
        wgj wgjVar;
        boolean z14;
        xom xomVar;
        ArrayList arrayListL2;
        b40 map;
        ofy ofyVar = this.y;
        tfj.i(ofyVar.a(), "NavigatorBehaviorDelegate", "State: [" + ypmVar + "]", null, 12);
        tfj tfjVarA = ofyVar.a();
        bf20 bf20Var = d7sVar.f;
        tfj.i(tfjVarA, "NavigatorBehaviorDelegate", rr4.l("Current Map: ", (bf20Var == null || (map = bf20Var.getMap()) == null) ? null : i50.logIdString(map)), null, 12);
        dl6 dl6Var = ypmVar.b;
        boolean z15 = ypmVar.e;
        b3j b3jVar = ypmVar.f;
        bf20 bf20Var2 = d7sVar.f;
        b40 map2 = bf20Var2 != null ? bf20Var2.getMap() : null;
        MapIdentifier mapIdentifier = j0k.toMapIdentifier(map2);
        boolean z16 = ypmVar.e;
        if (a4uVar instanceof w3u) {
            mpmVar = mpm.Loading;
        } else if (a4uVar instanceof y3u) {
            mpmVar = mpm.Active;
        } else if (a4uVar instanceof z3u) {
            mpmVar = mpm.SegmentSwitch;
        } else {
            if (!a4uVar.equals(x3u.a) && !a4uVar.equals(v3u.a)) {
                k530.a();
                return null;
            }
            mpmVar = mpm.None;
        }
        mpm mpmVar2 = mpmVar;
        boolean z17 = dl6Var.q;
        boolean z18 = dl6Var.p;
        boolean z19 = ypmVar.e;
        dl6 dl6Var2 = ypmVar.b;
        wu9 wu9Var = dl6Var2.h;
        boolean z20 = dl6Var2.i;
        double d = dl6Var2.f;
        b40 b40Var = map2;
        long j = dl6Var2.c;
        double d2 = dl6Var2.b;
        long j2 = dl6Var2.a;
        long j3 = dl6Var2.e;
        cc10 cc10Var = z20 ? q3l.a : ggg.a;
        boolean z21 = dl6Var2.p;
        if (dl6Var2.q || z21) {
            t1mVar = z21 ? t1m.Paused : t1m.InProgress;
        } else {
            t1mVar = t1m.PreStart;
        }
        int i = q5m.a[t1mVar.ordinal()];
        Context context = this.a;
        if (i == 1 || i == 2) {
            vu9 vu9Var = wu9.c;
            cv9 cv9Var = cv9.SECONDS;
            String strF = ec10.f(wu9.q(j2, cv9Var));
            strF.getClass();
            String string = context.getString(R.string.navigator_stat_label_time);
            string.getClass();
            Resources resources = context.getResources();
            resources.getClass();
            wpm wpmVar = new wpm(strF, null, string, cc10Var.l(j2, resources));
            String strN = cc10Var.n(d2, bc10.DOUBLE_PLACE);
            Resources resources2 = context.getResources();
            resources2.getClass();
            String strH = cc10Var.h(resources2);
            String string2 = context.getString(R.string.navigator_stat_label_distance);
            string2.getClass();
            Resources resources3 = context.getResources();
            resources3.getClass();
            wpm wpmVar2 = new wpm(strN, strH, string2, cc10Var.r(resources3, d2));
            double d3 = j;
            String strC = ec10.c((z20 ? new n3l(d3) : new lqc(new n3l(d3).c())).getValue());
            strC.getClass();
            Resources resources4 = context.getResources();
            resources4.getClass();
            String strD = cc10Var.d(resources4);
            String string3 = context.getString(R.string.navigator_stat_label_elevation_gain);
            string3.getClass();
            Resources resources5 = context.getResources();
            resources5.getClass();
            wpm wpmVar3 = new wpm(strC, strD, string3, cc10Var.b(resources5, d3));
            String string4 = context.getString(R.string.navigator_stat_label_etr);
            string4.getClass();
            Resources resources6 = context.getResources();
            resources6.getClass();
            String strQ = cc10Var.q(wu9Var != null ? wu9Var.b : bb20.G0(0, cv9Var), resources6);
            z9 = z15;
            xpm xpmVar = new xpm(wu9Var, z9, string4, strQ);
            String strF2 = thj.F(j3);
            Resources resources7 = context.getResources();
            resources7.getClass();
            String strL = rr4.l("/", cc10Var.h(resources7));
            String string5 = context.getString(R.string.navigator_stat_label_pace);
            string5.getClass();
            Resources resources8 = context.getResources();
            resources8.getClass();
            wpm wpmVar4 = new wpm(strF2, strL, string5, cc10Var.k(j3, resources8));
            String strA = a(d, z20);
            Resources resources9 = context.getResources();
            resources9.getClass();
            String strP = cc10Var.p(resources9);
            String string6 = context.getString(R.string.navigator_stat_label_speed);
            string6.getClass();
            Resources resources10 = context.getResources();
            resources10.getClass();
            tfgVarH = isg.H(wpmVar, wpmVar2, wpmVar3, xpmVar, wpmVar4, new wpm(strA, strP, string6, cc10Var.o(resources10, d)));
        } else {
            if (i != 3) {
                k530.a();
                return null;
            }
            String string7 = context.getString(R.string.navigator_stat_label_time);
            string7.getClass();
            Resources resources11 = context.getResources();
            resources11.getClass();
            vu9 vu9Var2 = wu9.c;
            cv9 cv9Var2 = cv9.SECONDS;
            wpm wpmVar5 = new wpm("0:00", null, string7, cc10Var.l(bb20.G0(0, cv9Var2), resources11));
            String strN2 = cc10Var.n(0.0d, bc10.DOUBLE_PLACE);
            Resources resources12 = context.getResources();
            resources12.getClass();
            String strH2 = cc10Var.h(resources12);
            String string8 = context.getString(R.string.navigator_stat_label_distance);
            string8.getClass();
            Resources resources13 = context.getResources();
            resources13.getClass();
            wpm wpmVar6 = new wpm(strN2, strH2, string8, cc10Var.r(resources13, 0.0d));
            Resources resources14 = context.getResources();
            resources14.getClass();
            String strD2 = cc10Var.d(resources14);
            String string9 = context.getString(R.string.navigator_stat_label_elevation_gain);
            string9.getClass();
            Resources resources15 = context.getResources();
            resources15.getClass();
            wpm wpmVar7 = new wpm("0", strD2, string9, cc10Var.b(resources15, 0.0d));
            String string10 = context.getString(R.string.navigator_stat_label_etr);
            string10.getClass();
            Resources resources16 = context.getResources();
            resources16.getClass();
            wpm wpmVar8 = new wpm("-", null, string10, cc10Var.q(bb20.G0(0, cv9Var2), resources16));
            Resources resources17 = context.getResources();
            resources17.getClass();
            String strL2 = rr4.l("/", cc10Var.h(resources17));
            String string11 = context.getString(R.string.navigator_stat_label_pace);
            string11.getClass();
            Resources resources18 = context.getResources();
            resources18.getClass();
            wpm wpmVar9 = new wpm("0:00", strL2, string11, cc10Var.k(j3, resources18));
            String strA2 = a(0.0d, z20);
            Resources resources19 = context.getResources();
            resources19.getClass();
            String strP2 = cc10Var.p(resources19);
            String string12 = context.getString(R.string.navigator_stat_label_speed);
            string12.getClass();
            Resources resources20 = context.getResources();
            resources20.getClass();
            tfgVarH = isg.H(wpmVar5, wpmVar6, wpmVar7, wpmVar8, wpmVar9, new wpm(strA2, strP2, string12, cc10Var.o(resources20, 0.0d)));
            z9 = z15;
        }
        boolean z22 = dl6Var.q;
        ggz ggzVar = dl6Var.o;
        if (ggzVar == null || (name = ggzVar.getName()) == null) {
            name = "Hiking";
        }
        z1m z1mVar = new z1m(name, ggzVar != null ? fti.f0(ggzVar) : R.drawable.ic_denali_hiking);
        boolean z23 = ypmVar.r;
        boolean z24 = this.e.h2 != null;
        if (b40Var != null) {
            z10 = true;
            z11 = b40Var.isCustomRoute();
            tom[] tomVarArr = vom.a;
            ab9Var.getClass();
            if (z22) {
                z12 = z10;
                z13 = false;
                if (z9) {
                    arrayListL = iz4.l(tom.Activity);
                    arrayListL.add(tom.OnTrailDirections);
                    arrayListL.add(tom.DeviceConnectionNone);
                    arrayListL.add(tom.DeviceConnectionCoros);
                    arrayListL.add(tom.DeviceConnectionGarmin);
                    arrayListL.add(tom.LiveShare);
                    arrayListL.add(tom.DrivingDirections);
                    arrayListL.add(tom.Share);
                    if (z11) {
                        arrayListL.add(tom.RouteOverview);
                    } else {
                        arrayListL.add(tom.TrailOverview);
                    }
                    tfgVarA = vom.a((tom[]) arrayListL.toArray(new tom[0]), z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
                } else {
                    tfgVarA = vom.a(vom.a, z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
                }
            } else if (z9) {
                arrayListL2 = iz4.l(tom.Activity, tom.OnTrailDirections, tom.DeviceConnectionNone, tom.DeviceConnectionCoros, tom.DeviceConnectionGarmin);
                arrayListL2.add(tom.LiveShare);
                if (z11) {
                    arrayListL2.add(tom.RouteOverview);
                } else {
                    arrayListL2.add(tom.TrailOverview);
                }
                arrayListL2.add(tom.ChangeRoute);
                arrayListL2.add(tom.AddWaypoint);
                arrayListL2.add(tom.GPSDetails);
                arrayListL2.add(tom.MinimizeNavigation);
                z13 = false;
                z12 = z10;
                tfgVarA = vom.a((tom[]) arrayListL2.toArray(new tom[0]), z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
            } else {
                z12 = z10;
                z13 = false;
                tfgVarA = vom.a(vom.b, z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
            }
            tfg tfgVar = tfgVarA;
            sgm sgmVar = d7sVar.d;
            if (b3jVar instanceof ktj) {
                wgjVar = gpm.c;
            } else if (b3jVar instanceof ltj) {
                wgjVar = hpm.c;
            } else if (b3jVar instanceof mtj) {
                wgjVar = ipm.c;
            } else if (b3jVar instanceof ptj) {
                wgjVar = lpm.c;
            } else if (b3jVar instanceof ntj) {
                wgjVar = jpm.c;
            } else {
                if (b3jVar instanceof otj) {
                    k530.a();
                    return null;
                }
                wgjVar = kpm.c;
            }
            wgj wgjVar2 = wgjVar;
            n2f n2fVar = ypmVar.d;
            f7w f7wVar = ypmVar.k;
            boolean z25 = ypmVar.l;
            boolean z26 = ypmVar.m;
            if (((jtq) this.q.n.b.getValue()).c != null) {
                z14 = z12;
            } else {
                z14 = z13;
            }
            if (z2) {
                xomVar = xom.RouteDirectionsCueSheet;
            } else if (b3jVar instanceof ptj) {
                xomVar = xom.WaypointPage;
            } else if (b3jVar instanceof ntj) {
                xomVar = xom.WaypointEdit;
            } else if (b3jVar instanceof otj) {
                xomVar = xom.WaypointCategorySelection;
            } else if (z14) {
                xomVar = xom.Poi;
            } else {
                xomVar = xom.Default;
            }
            return new npm(z17, z18, ifvVar, tfgVarH, tfgVar, sgmVar, wgjVar2, z5, n2fVar, mapIdentifier, f7wVar, z25, z26, xomVar, ypmVar.n, ypmVar.o, ab9Var, z4, mpmVar2, z19, z8);
        }
        z10 = true;
        tom[] tomVarArr2 = vom.a;
        ab9Var.getClass();
        if (z22) {
            z12 = z10;
            z13 = false;
            if (z9) {
                arrayListL = iz4.l(tom.Activity);
                arrayListL.add(tom.OnTrailDirections);
                arrayListL.add(tom.DeviceConnectionNone);
                arrayListL.add(tom.DeviceConnectionCoros);
                arrayListL.add(tom.DeviceConnectionGarmin);
                arrayListL.add(tom.LiveShare);
                arrayListL.add(tom.DrivingDirections);
                arrayListL.add(tom.Share);
                if (z11) {
                    arrayListL.add(tom.RouteOverview);
                } else {
                    arrayListL.add(tom.TrailOverview);
                }
                tfgVarA = vom.a((tom[]) arrayListL.toArray(new tom[0]), z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
            } else {
                tfgVarA = vom.a(vom.a, z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
            }
        } else if (z9) {
            arrayListL2 = iz4.l(tom.Activity, tom.OnTrailDirections, tom.DeviceConnectionNone, tom.DeviceConnectionCoros, tom.DeviceConnectionGarmin);
            arrayListL2.add(tom.LiveShare);
            if (z11) {
                arrayListL2.add(tom.RouteOverview);
            } else {
                arrayListL2.add(tom.TrailOverview);
            }
            arrayListL2.add(tom.ChangeRoute);
            arrayListL2.add(tom.AddWaypoint);
            arrayListL2.add(tom.GPSDetails);
            arrayListL2.add(tom.MinimizeNavigation);
            z13 = false;
            z12 = z10;
            tfgVarA = vom.a((tom[]) arrayListL2.toArray(new tom[0]), z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
        } else {
            z12 = z10;
            z13 = false;
            tfgVarA = vom.a(vom.b, z1mVar, z23, z24, z16, z6, z, z3, ab9Var, z7);
        }
        tfg tfgVar2 = tfgVarA;
        sgm sgmVar2 = d7sVar.d;
        if (b3jVar instanceof ktj) {
            wgjVar = gpm.c;
        } else if (b3jVar instanceof ltj) {
            wgjVar = hpm.c;
        } else if (b3jVar instanceof mtj) {
            wgjVar = ipm.c;
        } else if (b3jVar instanceof ptj) {
            wgjVar = lpm.c;
        } else if (b3jVar instanceof ntj) {
            wgjVar = jpm.c;
        } else {
            if (b3jVar instanceof otj) {
                k530.a();
                return null;
            }
            wgjVar = kpm.c;
        }
        wgj wgjVar3 = wgjVar;
        n2f n2fVar2 = ypmVar.d;
        f7w f7wVar2 = ypmVar.k;
        boolean z27 = ypmVar.l;
        boolean z28 = ypmVar.m;
        if (((jtq) this.q.n.b.getValue()).c != null) {
            z14 = z12;
        } else {
            z14 = z13;
        }
        if (z2) {
            xomVar = xom.RouteDirectionsCueSheet;
        } else if (b3jVar instanceof ptj) {
            xomVar = xom.WaypointPage;
        } else if (b3jVar instanceof ntj) {
            xomVar = xom.WaypointEdit;
        } else if (b3jVar instanceof otj) {
            xomVar = xom.WaypointCategorySelection;
        } else if (z14) {
            xomVar = xom.Poi;
        } else {
            xomVar = xom.Default;
        }
        return new npm(z17, z18, ifvVar, tfgVarH, tfgVar2, sgmVar2, wgjVar3, z5, n2fVar2, mapIdentifier, f7wVar2, z27, z28, xomVar, ypmVar.n, ypmVar.o, ab9Var, z4, mpmVar2, z19, z8);
    }

    public final void i(long j) {
        if (g()) {
            this.f.R(new p3u(j, sgm.NAVIGATOR_NEARBY_TRAILS_PIN));
        } else {
            this.e.B6(new fyl(j));
        }
    }

    public final void j(long j) {
        if (g()) {
            this.f.R(new s3u(j, sgm.NAVIGATOR_NEARBY_TRAILS_PIN));
        } else {
            this.e.B6(new gyl(j));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        if (r4 == r6) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.ab9 r23, long r24, defpackage.yk6 r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r4 = r26
            boolean r5 = r4 instanceof defpackage.r6m
            if (r5 == 0) goto L1b
            r5 = r4
            r6m r5 = (defpackage.r6m) r5
            int r6 = r5.m
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1b
            int r6 = r6 - r7
            r5.m = r6
            goto L20
        L1b:
            r6m r5 = new r6m
            r5.<init>(r0, r4)
        L20:
            java.lang.Object r4 = r5.k
            vo6 r6 = defpackage.vo6.COROUTINE_SUSPENDED
            int r7 = r5.m
            w4u r0 = r0.w
            r8 = 2
            r9 = 1
            if (r7 == 0) goto L4c
            if (r7 == r9) goto L3f
            if (r7 != r8) goto L38
            long r0 = r5.j
            ab9 r2 = r5.h
            defpackage.hzg.W(r4)
            goto L8b
        L38:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L3f:
            long r1 = r5.i
            ab9 r3 = r5.h
            defpackage.hzg.W(r4)
            r20 = r1
            r1 = r3
            r2 = r20
            goto L69
        L4c:
            defpackage.hzg.W(r4)
            bb9 r4 = r1.a
            boolean r7 = r4.f
            if (r7 == 0) goto L56
            return r1
        L56:
            boolean r4 = r4.b
            if (r4 == 0) goto L70
            iy5 r4 = defpackage.iy5.Coros
            r5.h = r1
            r5.i = r2
            r5.m = r9
            java.lang.Object r4 = r0.a(r4, r2, r5)
            if (r4 != r6) goto L69
            goto L88
        L69:
            java.lang.Number r4 = (java.lang.Number) r4
            long r9 = r4.longValue()
            goto L72
        L70:
            long r9 = r1.e
        L72:
            bb9 r4 = r1.a
            boolean r4 = r4.a
            if (r4 == 0) goto L96
            iy5 r4 = defpackage.iy5.Garmin
            r5.h = r1
            r5.i = r2
            r5.j = r9
            r5.m = r8
            java.lang.Object r4 = r0.a(r4, r2, r5)
            if (r4 != r6) goto L89
        L88:
            return r6
        L89:
            r2 = r1
            r0 = r9
        L8b:
            java.lang.Number r4 = (java.lang.Number) r4
            long r3 = r4.longValue()
            r17 = r0
            r11 = r2
        L94:
            r15 = r3
            goto L9c
        L96:
            long r3 = r1.d
            r11 = r1
            r17 = r9
            goto L94
        L9c:
            r14 = 0
            r19 = 7
            r12 = 0
            r13 = 0
            ab9 r0 = defpackage.ab9.a(r11, r12, r13, r14, r15, r17, r19)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s6m.k(ab9, long, yk6):java.lang.Object");
    }
}
