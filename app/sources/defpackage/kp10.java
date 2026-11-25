package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kp10 extends bl20 implements hxa {
    public final /* synthetic */ dl20 c;
    public final ep4 d;
    public final xmx e;
    public final gjr f;
    public final s9 g;
    public final fuv h;
    public final ofy i;
    public final pv5 j;
    public final f3h k;
    public final e8t l;
    public final dg10 m;
    public final m2q n;
    public final bte o;
    public final acc p;
    public final s5a q;
    public final g1s r;
    public final g1s s;
    public final e6x t;
    public final g1s u;
    public final e6x v;
    public final g1s w;
    public final vei x;
    public final g1s y;
    public final g1s z;

    public kp10(ep4 ep4Var, xmx xmxVar, gjr gjrVar, s9 s9Var, vwe vweVar, fuv fuvVar, ofy ofyVar, pv5 pv5Var, v9 v9Var, kx50 kx50Var, f3h f3hVar, e8t e8tVar, dg10 dg10Var, m2q m2qVar, bte bteVar, acc accVar, s5a s5aVar) {
        ycd gv6Var;
        ycd gv6Var2;
        ep4Var.getClass();
        xmxVar.getClass();
        gjrVar.getClass();
        s9Var.getClass();
        vweVar.getClass();
        fuvVar.getClass();
        ofyVar.getClass();
        f3hVar.getClass();
        e8tVar.getClass();
        m2qVar.getClass();
        bteVar.getClass();
        s5aVar.getClass();
        this.c = new dl20(null, 3);
        this.d = ep4Var;
        this.e = xmxVar;
        this.f = gjrVar;
        this.g = s9Var;
        this.h = fuvVar;
        this.i = ofyVar;
        this.j = pv5Var;
        this.k = f3hVar;
        this.l = e8tVar;
        this.m = dg10Var;
        this.n = m2qVar;
        this.o = bteVar;
        this.p = accVar;
        this.q = s5aVar;
        this.r = oo3.U(kx50Var.l(), a930.G(this), i5w.a(3), null);
        oo3.U(new nrv(v9Var.a(), this, (byte) 24), a930.G(this), i5w.a(3), 0L);
        tjx tjxVar = tjx.b;
        this.s = oo3.U(new gv6(tjxVar, (byte) 2), a930.G(this), i5w.a(3), tjxVar);
        e6x e6xVarO = al6.O(CollectionsKt.Q0(mp10.getEntries()));
        this.t = e6xVarO;
        this.u = oo3.s(e6xVarO);
        nnx.Companion.getClass();
        e6x e6xVarO2 = al6.O(CollectionsKt.Q0(knx.a()));
        this.v = e6xVarO2;
        this.w = oo3.s(e6xVarO2);
        vei veiVarB = a.b();
        lnx lnxVar = lnx.INSTANCE;
        veiVarB.add(new UpsellTrigger.GenericWithParams.UpsellDeeplink(lnxVar));
        veiVarB.add(new UpsellTrigger.GenericWithParams.MembershipBenefitsCard(mnx.INSTANCE));
        veiVarB.add(new UpsellTrigger.GenericWithParams.MembershipBenefitsCard(lnxVar));
        this.x = a.a(veiVarB);
        this.y = oo3.U(ued.a(new nfd(e6xVarO, e6xVarO2, new mse(3, null, (byte) 1)), new ep10(this, null)), a930.G(this), i5w.a(3), y9a.b);
        wra<UpsellTrigger.Behavioral> entries = UpsellTrigger.Behavioral.getEntries();
        ArrayList arrayList = new ArrayList(jz4.q(10, entries));
        for (UpsellTrigger.Behavioral behavioral : entries) {
            i3h i3hVar = (i3h) this.k;
            i3hVar.getClass();
            behavioral.getClass();
            oj10 oj10Var = i3hVar.a;
            oj10Var.getClass();
            k98 k98Var = oj10Var.b;
            fj10 cooloff = behavioral.getCooloff();
            cooloff.getClass();
            d0r d0rVar = new d0r(d6e.m(cooloff.name(), "_upsell_cooloff_timestamp_key"));
            k98Var.getClass();
            try {
                gv6Var = ued.a(k98Var.getData(), new vd8(d0rVar, null, (byte) 0));
            } catch (IOException e) {
                tfj.k(oj10Var.d, "UpsellCooloffDatastoreRepository", "Error reading cooloff end flow from Datastore", e, null, null, 24);
                Unit unit = Unit.a;
                gv6Var = new gv6(0L, (byte) 2);
            }
            ycd ycdVar = gv6Var;
            fj10 cooloff2 = behavioral.getCooloff();
            cooloff2.getClass();
            try {
                gv6Var2 = ued.a(k98Var.getData(), new vd8(new d0r(d6e.m(cooloff2.name(), "_snooze_timestamp_key")), null, (byte) 0));
            } catch (IOException e2) {
                tfj.k(oj10Var.d, "UpsellCooloffDatastoreRepository", "Error reading snooze end flow from Datastore", e2, null, null, 24);
                Unit unit2 = Unit.a;
                gv6Var2 = new gv6(0L, (byte) 2);
            }
            arrayList.add(new nfd(ycdVar, gv6Var2, new g3h(behavioral, null)));
        }
        this.z = oo3.U(new vz2((ycd[]) CollectionsKt.M0(arrayList).toArray(new ycd[0]), (byte) 12), a930.G(this), new t4x(0L, Long.MAX_VALUE), y9a.b);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.c.K2(function0);
    }
}
