package defpackage;

import android.content.Context;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.GlideResponseInterceptor;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jx10 extends bl20 {
    public final s0o A;
    public final tuc B;
    public final mq50 C;
    public final ecf D;
    public final tfj E;
    public final zct F;
    public final al5 G;
    public final cl20 H;
    public final eh4 I;
    public final bps J;
    public final e6x K;
    public final no6 L;
    public final g1s M;
    public final c6x N;
    public final g1s O;
    public final g1s P;
    public final lx10 c;
    public final iv10 d;
    public final ba20 e;
    public final cdo f;
    public final s9 g;
    public final z420 h;
    public final k8r i;
    public final long j;
    public final zz5 k;
    public final GlideResponseInterceptor l;
    public final g0r m;
    public final mhv n;
    public final tuc o;
    public final ov9 p;
    public final q0b q;
    public final gif r;
    public final io6 s;
    public final to6 t;
    public final lng u;
    public final c06 v;
    public final c06 w;
    public final ofy x;
    public final tnt y;
    public final z85 z;

    public jx10(x320 x320Var, lx10 lx10Var, iv10 iv10Var, ba20 ba20Var, cdo cdoVar, s9 s9Var, z420 z420Var, k8r k8rVar, long j, zz5 zz5Var, GlideResponseInterceptor glideResponseInterceptor, g0r g0rVar, mhv mhvVar, tuc tucVar, ov9 ov9Var, zt9 zt9Var, i710 i710Var, q0b q0bVar, gif gifVar, io6 io6Var, to6 to6Var, lng lngVar, c06 c06Var, c06 c06Var2, ofy ofyVar, tnt tntVar, z85 z85Var, s0o s0oVar, tuc tucVar2, mq50 mq50Var, kpe kpeVar, ecf ecfVar, grf grfVar, tfj tfjVar, zct zctVar) {
        x320Var.getClass();
        lx10Var.getClass();
        iv10Var.getClass();
        ba20Var.getClass();
        cdoVar.getClass();
        s9Var.getClass();
        z420Var.getClass();
        k8rVar.getClass();
        zz5Var.getClass();
        glideResponseInterceptor.getClass();
        g0rVar.getClass();
        i710Var.getClass();
        io6Var.getClass();
        to6Var.getClass();
        ofyVar.getClass();
        z85Var.getClass();
        s0oVar.getClass();
        kpeVar.getClass();
        tfjVar.getClass();
        zctVar.getClass();
        this.c = lx10Var;
        this.d = iv10Var;
        this.e = ba20Var;
        this.f = cdoVar;
        this.g = s9Var;
        this.h = z420Var;
        this.i = k8rVar;
        this.j = j;
        this.k = zz5Var;
        this.l = glideResponseInterceptor;
        this.m = g0rVar;
        this.n = mhvVar;
        this.o = tucVar;
        this.p = ov9Var;
        this.q = q0bVar;
        this.r = gifVar;
        this.s = io6Var;
        this.t = to6Var;
        this.u = lngVar;
        this.v = c06Var;
        this.w = c06Var2;
        this.x = ofyVar;
        this.y = tntVar;
        this.z = z85Var;
        this.A = s0oVar;
        this.B = tucVar2;
        this.C = mq50Var;
        this.D = ecfVar;
        this.E = tfjVar;
        this.F = zctVar;
        this.G = new al5();
        cl20 cl20Var = new cl20(this);
        this.H = cl20Var;
        this.I = j740.S(cl20Var.c);
        bps bpsVar = new bps();
        this.J = bpsVar;
        boolean zF6 = F6();
        boolean zT = lx10Var.c.k.t();
        jnx jnxVar = jnx.INSTANCE;
        k8j k8jVar = new k8j();
        Continuation continuation = null;
        ut10 ut10Var = new ut10(new tt10(vt10.STATS, null), new tt10(vt10.PHOTOS, null), new tt10(vt10.REVIEWS, null), new tt10(vt10.ACTIVITIES, null), new tt10(vt10.COMPLETED, null), new tt10(vt10.LISTS, null), new tt10(vt10.MAPS, null));
        y9a y9aVar = y9a.b;
        String string = lx10Var.b.getString(R.string.follow_member);
        string.getClass();
        cu10 cu10Var = new cu10(new i06(string), null, false, null, null, null);
        byte b = 0;
        e6x e6xVarO = al6.O(new kx10(-1L, zF6, zT, "", "", "", jnxVar, k8jVar, 0, 0, ut10Var, "", y9aVar, cu10Var, pt10.b, true, z5j.a, false, false, false, null, null, null, null, 0, 0, false, null, false, null));
        this.K = e6xVarO;
        byte b2 = 2;
        this.L = p9q.r(e6xVarO, a930.G(this).b, 2);
        byte b3 = 3;
        this.M = oo3.U(new olm(e6xVarO, HttpConstants.CR), a930.G(this), i5w.a(3), null);
        this.N = zctVar.offlineRetryStateFlow(a930.G(this));
        byte b4 = 1;
        yw10 yw10Var = new yw10(e6xVarO, this, b4);
        dsn dsnVar = (dsn) tucVar2.b;
        this.O = oo3.U(ut3.e0(yw10Var, ued.a(j740.v(((zif) kpeVar.a).a(ife.b)), new uw7(kpeVar, null)), s0oVar.b(0L), new yw10(((jnn) dsnVar).m(4L), this, b2), new gpn(((jnn) dsnVar).l(), (byte) 0), new a900(continuation, b4)), a930.G(this), i5w.a(3), null);
        this.P = oo3.U(grfVar.b.a(ggc.ProfileMemberBenefits), a930.G(this), i5w.a(3), Boolean.FALSE);
        ced cedVar = new ced(new yw10(i710Var.c(new dbu((byte) 8), new gv6(a.c(Long.valueOf(j)), (byte) 2)), this, b3), new bw10(b3, this, continuation), b2);
        byte b5 = 25;
        oh4 oh4VarC = ued.c(new ced(new xdd(new xdd(ued.c(new nrv(new ced(bpsVar, new yv10(b4, this, continuation)), this, (byte) 26), new iw10(b4, this, continuation)), new e6m(this, continuation, b5), (byte) 1), new zv10(b4, this, continuation), (byte) 0), new xv10(b3, this, continuation), b2), new jnz(continuation, (Object) zt9Var, (byte) 7));
        byte b6 = 4;
        uq50.O(new nrv(new ced(oh4VarC, new xv10(b6, this, continuation), b2), this, (byte) 27), a930.G(this));
        uq50.O(new xdd(new ced(new kf(ued.c(new nrv(new fw10(bpsVar, this, (byte) 0), this, b5), new iw10(b, this, continuation)), (byte) 10), new xv10(b2, this, continuation), b2), new aw10(b3, continuation, b4), (byte) 1), a930.G(this));
        ln1.f0(a930.G(this), null, null, new bw10(b6, this, continuation), 3);
        B6();
        uq50.O(new xdd(new ced(ued.c(new nrv(new nrv(new fw10(bpsVar, this, (byte) 1), this, (byte) 28), this, (byte) 29), new iw10(b2, this, continuation)), new xv10(b4, this, continuation), b2), new zv10(b, this, continuation), (byte) 1), a930.G(this));
        uq50.O(new ced(new xdd(ued.c(new yw10(x320Var.a, this, b), new iw10(b3, this, continuation)), new aw10(b3, continuation, b), (byte) 1), new xv10(b, this, continuation), b2), a930.G(this));
        uq50.O(new ced(new on7(j740.w(e6xVarO, new pu10(b4), j740.g), (byte) 2), new yv10(b, this, continuation), b2), a930.G(this));
        uq50.O(cedVar, a930.G(this));
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.G.d();
    }

    public final void B6() {
        boolean zIsConnected = this.A.isConnected();
        boolean z = !zIsConnected;
        if (!zIsConnected) {
            this.d.getClass();
            this.H.b(new jv10((byte) 5));
        }
        kx10 kx10VarD6 = D6();
        this.c.getClass();
        kx10 kx10VarA = lx10.a(kx10VarD6, z);
        e6x e6xVar = this.K;
        e6xVar.getClass();
        e6xVar.m(null, kx10VarA);
    }

    public final void C6() {
        boolean zIsConnected = this.A.isConnected();
        boolean z = !zIsConnected;
        if (!zIsConnected) {
            this.d.getClass();
            this.H.b(new jv10((byte) 5));
        }
        kx10 kx10VarD6 = D6();
        this.c.getClass();
        kx10 kx10VarA = lx10.a(kx10VarD6, z);
        e6x e6xVar = this.K;
        e6xVar.getClass();
        e6xVar.m(null, kx10VarA);
    }

    public final kx10 D6() {
        return (kx10) this.K.getValue();
    }

    public final void E6(boolean z) {
        e6x e6xVar = this.K;
        kx10 kx10Var = (kx10) e6xVar.getValue();
        this.c.getClass();
        Continuation continuation = null;
        e6xVar.m(null, lx10.b(kx10Var, false, null));
        kx10 kx10Var2 = (kx10) e6xVar.getValue();
        kx10Var2.getClass();
        e6xVar.m(null, kx10.a(kx10Var2, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, null, null, null, Boolean.valueOf(z), 0, 0, false, null, false, null, 1065353215));
        boolean zF6 = F6();
        if (!z) {
            this.z.a(zF6 ? if0.FirstPartyProfile : if0.ThirdPartyProfile, kf0.NoContent);
        }
        ln1.f0(a930.G(this), null, null, new bw10((byte) 4, this, continuation), 3);
    }

    public final boolean F6() {
        ws10 ws10Var = this.g.a.k;
        ws10Var.getClass();
        return ws10Var.r(this.j);
    }

    public final void G6(utk utkVar) {
        Continuation continuation = null;
        if (utkVar.equals(ptk.a)) {
            ln1.f0(a930.G(this), null, null, new pw10((byte) 0, this, continuation), 3);
            return;
        }
        if (utkVar.equals(qtk.a)) {
            ln1.f0(a930.G(this), null, null, new pw10((byte) 1, this, continuation), 3);
            return;
        }
        if (utkVar instanceof rtk) {
            ln1.f0(a930.G(this), null, null, new moq(this, utkVar, continuation, (byte) 26), 3);
            return;
        }
        if (utkVar.equals(stk.a)) {
            Unit unit = Unit.a;
        } else if (utkVar.equals(ttk.a)) {
            Unit unit2 = Unit.a;
        } else {
            k530.a();
        }
    }

    public final void H6(long j, sdi sdiVar, String str) {
        str.getClass();
        iv10 iv10Var = this.d;
        cl20 cl20Var = this.H;
        if (sdiVar == null) {
            y.c("UserDetailsViewModel", "no action LinkModel when one is expected in additional options", true);
            iv10Var.getClass();
            cl20Var.b(jv10.f);
        } else {
            xj00 xj00Var = new xj00(this, (byte) 9);
            iv10Var.getClass();
            cl20Var.b(new vv10(iv10Var.g.k.p(), j, sdiVar, str, iv10Var.h, xj00Var));
        }
    }

    public final void I6() {
        b6j b6jVar = D6().q;
        if (b6jVar instanceof z5j) {
            return;
        }
        y5j y5jVar = b6jVar instanceof y5j ? (y5j) b6jVar : null;
        String path = y5jVar != null ? y5jVar.a.getPath() : null;
        a6j a6jVar = b6jVar instanceof a6j ? (a6j) b6jVar : null;
        String str = a6jVar != null ? a6jVar.a : null;
        long j = D6().a;
        String str2 = D6().f;
        iv10 iv10Var = this.d;
        iv10Var.getClass();
        this.H.b(new wv10(iv10Var.h, path, str, j, str2));
    }

    public final void J6(yt10 yt10Var) {
        e6x e6xVar = this.K;
        kx10 kx10Var = (kx10) e6xVar.getValue();
        ws10 ws10Var = this.g.a.k;
        ws10Var.getClass();
        long jP = ws10Var.p();
        lx10 lx10Var = this.c;
        lx10Var.getClass();
        kx10Var.getClass();
        yt10Var.getClass();
        wq10 user = yt10Var.getUser();
        boolean z = user.getRemoteId() == jP;
        b6j a6jVar = kx10Var.q;
        if (!(a6jVar instanceof y5j)) {
            ri1 ri1Var = ri1.a;
            Context context = lx10Var.a;
            ri1Var.getClass();
            a6jVar = new a6j(new oeg(ri1.a(context), d6e.j(user.getRemoteId(), "v3/profile_photos/", "/image"), beg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p);
        }
        b6j b6jVar = a6jVar;
        long remoteId = user.getRemoteId();
        y30 y30Var = z30.Companion;
        String uuid = user.getUuid();
        y30Var.getClass();
        mb20 mb20VarA = y30.a(uuid);
        boolean zT = lx10Var.c.k.t();
        String firstName = user.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String lastName = user.getLastName();
        if (lastName == null) {
            lastName = "";
        }
        String strH = mwr.H(user);
        inx inxVar = onx.Companion;
        String subscriptionTier = user.getSubscriptionTier();
        subscriptionTier.getClass();
        boolean zIsPro = user.isPro();
        inxVar.getClass();
        onx onxVarA = inx.a(subscriptionTier, zIsPro);
        k8j location = user.getLocation();
        Integer followers = user.getFollowers();
        Integer following = user.getFollowing();
        String str = firstName;
        ut10 ut10Var = new ut10(new tt10(vt10.STATS, null), new tt10(vt10.PHOTOS, Integer.valueOf(yt10Var.b())), new tt10(vt10.REVIEWS, Integer.valueOf(yt10Var.a())), new tt10(vt10.ACTIVITIES, Integer.valueOf(yt10Var.getUser().getTracks())), new tt10(vt10.COMPLETED, Integer.valueOf(yt10Var.getUser().getCompleted())), new tt10(vt10.LISTS, Integer.valueOf(yt10Var.getUser().getLists())), new tt10(vt10.MAPS, Integer.valueOf(yt10Var.getUser().getMaps())));
        String slug = user.getSlug();
        String str2 = slug != null ? slug : "";
        List<ggz> favoriteActivities = user.getFavoriteActivities();
        favoriteActivities.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = favoriteActivities.iterator();
        while (it.hasNext()) {
            String name = ((ggz) it.next()).getName();
            if (name != null) {
                arrayList.add(name);
            }
        }
        kx10 kx10VarA = kx10.a(kx10Var, remoteId, z, zT, str, lastName, strH, onxVarA, location, followers, following, ut10Var, str2, arrayList, z ? null : kx10Var.n, null, false, b6jVar, false, false, false, null, null, null, null, user.getCompleted(), user.getTracks(), false, null, false, mb20VarA, 486457344);
        e6xVar.getClass();
        e6xVar.m(null, kx10VarA);
    }
}
