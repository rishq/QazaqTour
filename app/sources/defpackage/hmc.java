package defpackage;

import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hmc extends efu {
    public final ov9 b;
    public final s0o c;
    public final qhn d;
    public final af0 e;
    public final s65 f;
    public final rc2 g;
    public final ycj h;
    public final ene i;
    public final tfj j;

    public hmc(ov9 ov9Var, s0o s0oVar, qhn qhnVar, af0 af0Var, s65 s65Var, rc2 rc2Var, ycj ycjVar, ene eneVar, tfj tfjVar) {
        ov9Var.getClass();
        s0oVar.getClass();
        af0Var.getClass();
        s65Var.getClass();
        eneVar.getClass();
        tfjVar.getClass();
        this.b = ov9Var;
        this.c = s0oVar;
        this.d = qhnVar;
        this.e = af0Var;
        this.f = s65Var;
        this.g = rc2Var;
        this.h = ycjVar;
        this.i = eneVar;
        this.j = tfjVar;
    }

    @Override // defpackage.w1p
    public final Object a(x1p x1pVar) {
        x1pVar.getClass();
        return null;
    }

    @Override // defpackage.efu
    public final ddw e(r1p r1pVar) {
        Pair pair;
        String lowerCase;
        t4d t4dVar;
        af0 af0VarA;
        CommunityFeedConfiguration communityFeedConfigurationV;
        String str;
        r1pVar.getClass();
        gmc gmcVar = (gmc) r1pVar.a();
        if (gmcVar == null || (str = gmcVar.a) == null) {
            pair = new Pair(this.d, Boolean.TRUE);
        } else {
            ov9 ov9Var = this.b;
            ov9Var.getClass();
            qgn<dmc> feedByCursor = ((coc) ov9Var.b).getFeedByCursor(str);
            feedByCursor.getClass();
            pair = new Pair(feedByCursor.E(tvu.a), Boolean.FALSE);
        }
        qgn qgnVar = (qgn) pair.b;
        boolean zBooleanValue = ((Boolean) pair.c).booleanValue();
        if (zBooleanValue) {
            rc2 rc2Var = this.g;
            ofy ofyVar = (ofy) rc2Var.e;
            g1s g1sVar = (g1s) rc2Var.d;
            CommunityFeedConfiguration communityFeedConfigurationV2 = cd2.v(g1sVar);
            if (communityFeedConfigurationV2 != null && (af0VarA = zic.a(communityFeedConfigurationV2)) != null && (communityFeedConfigurationV = cd2.v(g1sVar)) != null) {
                wic wicVar = (wic) rc2Var.c;
                wicVar.getClass();
                wicVar.b.c(wic.e(af0VarA), new vic(wicVar, af0VarA, communityFeedConfigurationV, null));
            }
            ofyVar.f(np1.FeedFetch);
            dvp dvpVar = new dvp("is_initial", Boolean.valueOf(rc2Var.b));
            CommunityFeedConfiguration communityFeedConfigurationV3 = cd2.v(g1sVar);
            if (communityFeedConfigurationV3 != null) {
                if (communityFeedConfigurationV3 instanceof CommunityFeedConfiguration.Local) {
                    t4dVar = t4d.Local;
                } else if (communityFeedConfigurationV3 instanceof CommunityFeedConfiguration.MyFeed) {
                    t4dVar = t4d.Personal;
                } else if (communityFeedConfigurationV3 instanceof CommunityFeedConfiguration.ProfileFeed) {
                    t4dVar = t4d.Profile;
                } else if (communityFeedConfigurationV3 instanceof CommunityFeedConfiguration.Timeline) {
                    t4dVar = t4d.Timeline;
                } else {
                    if (!(communityFeedConfigurationV3 instanceof CommunityFeedConfiguration.Single)) {
                        k530.a();
                        return null;
                    }
                    t4dVar = t4d.None;
                }
                lowerCase = t4dVar.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = "";
            }
            Iterator it = w52.a0(new dvp[]{dvpVar, new dvp("feed_id", lowerCase)}).iterator();
            while (it.hasNext()) {
                ofyVar.m((dvp) it.next(), np1.FeedFetch);
            }
            rc2Var.b = false;
        }
        gmc gmcVar2 = (gmc) r1pVar.a();
        yto ytoVar = gmcVar2 != null ? gmcVar2.b : new yto(0);
        lxm lxmVarA = this.i.a();
        return lxmVarA.a() ? ddw.f(new s1p(new ync(lxmVarA instanceof kxm))) : new zmk(new bfw(qgnVar.A(), new k8c(new u81(this, r1pVar, ytoVar, zBooleanValue, (byte) 1), (byte) 2), (byte) 1), new k8c(new adb(1, this, hmc.class, "handleError", "handleError(Ljava/lang/Throwable;)Lio/reactivex/Single;", 0, (byte) 24), (byte) 3), (byte) 4);
    }
}
