package defpackage;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ou00 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou00(b020 b020Var) {
        super(0, b020Var, b020.class, "hideVerifiedCompletedDialog", "hideVerifiedCompletedDialog()V", 0);
        this.b = (byte) 15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        String str;
        Object value;
        l220 l220Var;
        tf5 tf5Var;
        Object value2;
        byte b = this.b;
        byte b2 = 7;
        gii giiVar = gii.a;
        byte b3 = 1;
        byte b4 = 0;
        Continuation continuation = null;
        switch (b) {
            case 0:
                ((iu00) this.receiver).x0();
                return Unit.a;
            case 1:
                ((iu00) this.receiver).r3();
                return Unit.a;
            case 2:
                ((iu00) this.receiver).k0();
                return Unit.a;
            case 3:
                ((iu00) this.receiver).R5();
                return Unit.a;
            case 4:
                uw00 uw00Var = (uw00) this.receiver;
                uw00Var.getClass();
                ln1.f0(a930.G(uw00Var), null, null, new ea(uw00Var, continuation, (byte) 28), 3);
                return Unit.a;
            case 5:
                uw00 uw00Var2 = (uw00) this.receiver;
                uw00Var2.getClass();
                ln1.f0(a930.G(uw00Var2), null, null, new j5z(uw00Var2, continuation, b2), 3);
                return Unit.a;
            case 6:
                ((uw00) this.receiver).m.b();
                return Unit.a;
            case 7:
                uw00 uw00Var3 = (uw00) this.receiver;
                Object value3 = uw00Var3.r.getValue();
                qv00 qv00Var = value3 instanceof qv00 ? (qv00) value3 : null;
                if (qv00Var != null && (str = qv00Var.a) != null) {
                    uw00Var3.B6(str, qv00Var.b, null, new sw00(uw00Var3, str, continuation, b4));
                }
                return Unit.a;
            case 8:
                uw00 uw00Var4 = (uw00) this.receiver;
                pz00 pz00Var = uw00Var4.y;
                if (pz00Var != null) {
                    ln1.f0(a930.G(uw00Var4), null, null, new tw00(uw00Var4, pz00Var, continuation, b3), 3);
                }
                return Unit.a;
            case 9:
                uw00 uw00Var5 = (uw00) this.receiver;
                aq4 aq4Var = uw00Var5.z;
                aq4Var.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - aq4Var.b >= aq4Var.a) {
                    aq4Var.b = jCurrentTimeMillis;
                    pz00 pz00Var2 = uw00Var5.y;
                    if (pz00Var2 == null) {
                        Unit unit = Unit.a;
                    } else {
                        y1x y1xVar = uw00Var5.x;
                        if (y1xVar != null) {
                            y1xVar.a(null);
                        }
                        uw00Var5.x = ln1.f0(a930.G(uw00Var5), null, null, new tw00(uw00Var5, pz00Var2, continuation, b4), 3);
                        Unit unit2 = Unit.a;
                    }
                }
                return Unit.a;
            case 10:
                e6x e6xVar = ((uw00) this.receiver).r;
                Object value4 = e6xVar.getValue();
                sv00 sv00Var = value4 instanceof sv00 ? (sv00) value4 : null;
                if (sv00Var != null) {
                    e6xVar.m(null, sv00.a(sv00Var, null, false, null, 13));
                }
                return Unit.a;
            case 11:
                ((uw00) this.receiver).m.b();
                return Unit.a;
            case 12:
                ((qt00) this.receiver).v1();
                return Unit.a;
            case 13:
                ((qt00) this.receiver).u2();
                return Unit.a;
            case 14:
                ((qt00) this.receiver).e1();
                return Unit.a;
            case 15:
                e6x e6xVar2 = ((b020) this.receiver).r;
                do {
                    value = e6xVar2.getValue();
                } while (!e6xVar2.k(value, d8j.E((f020) value, false)));
                return Unit.a;
            case 16:
                bw4 bw4Var = (bw4) this.receiver;
                bw4Var.getClass();
                ln1.f0(a930.G(bw4Var), null, null, new pv4(bw4Var, continuation, bw4Var, b3), 3);
                return Unit.a;
            case 17:
                bw4 bw4Var2 = (bw4) this.receiver;
                bw4Var2.getClass();
                ln1.f0(a930.G(bw4Var2), null, null, new pv4(bw4Var2, continuation, bw4Var2, b2), 3);
                return Unit.a;
            case 18:
                UserContentListActivity userContentListActivity = (UserContentListActivity) this.receiver;
                int i = UserContentListActivity.Q;
                userContentListActivity.K().C6();
                return Unit.a;
            case 19:
                ((bw4) this.receiver).H6();
                return Unit.a;
            case 20:
                ((bw4) this.receiver).H6();
                return Unit.a;
            case 21:
                ((h4o) this.receiver).c();
                return Unit.a;
            case 22:
                ((bw4) this.receiver).r2();
                return Unit.a;
            case 23:
                UserContentListActivity userContentListActivity2 = (UserContentListActivity) this.receiver;
                int i2 = UserContentListActivity.Q;
                sji sjiVarB = ((f020) userContentListActivity2.K().s.b.getValue()).b();
                if (sjiVarB != null && (l220Var = sjiVarB.e) != null) {
                    long j = l220Var.a;
                    y supportFragmentManager = userContentListActivity2.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    a aVar = new a(supportFragmentManager);
                    aVar.d("ListMapViewComposeFragment");
                    cki ckiVar = new cki(j);
                    ListMapViewComposeFragment listMapViewComposeFragment = new ListMapViewComposeFragment();
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("ListMapViewComposeFragment.LoadConfig", ckiVar);
                    int i3 = uad.t;
                    bundle.putParcelable("FlexMap.padding", null);
                    listMapViewComposeFragment.setArguments(bundle);
                    aVar.n(R.id.full_screen_layout, listMapViewComposeFragment, null);
                    aVar.g();
                }
                return Unit.a;
            case 24:
                ((e6x) ((b020) this.receiver).i.j).m(null, giiVar);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                b020 b020Var = (b020) this.receiver;
                rhi rhiVar = b020Var.p;
                vhi vhiVar = b020Var.i;
                ofy ofyVar = rhiVar.a;
                caz cazVar = rhi.b;
                ofyVar.f(cazVar);
                try {
                    new laz(ofyVar, cazVar).a(new tz0(new aep(yr0.OnListDetailsPage, null, 2)));
                    ofyVar.c(cazVar);
                    Object value5 = ((g1s) vhiVar.l).b.getValue();
                    hii hiiVar = value5 instanceof hii ? (hii) value5 : null;
                    String str2 = hiiVar != null ? hiiVar.a : null;
                    ((e6x) vhiVar.j).m(null, giiVar);
                    if (str2 != null) {
                        ln1.f0(a930.G(b020Var), null, null, new qs00((Object) b020Var, (Object) str2, continuation, (byte) 19), 3);
                    }
                    return Unit.a;
                } catch (Exception e) {
                    ofyVar.e(cazVar);
                    throw e;
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                b020 b020Var2 = (b020) this.receiver;
                e020 e020VarE6 = b020.E6((f020) b020Var2.s.b.getValue());
                if (e020VarE6 != null) {
                    ry10 ry10Var = b020Var2.o;
                    ry10Var.getClass();
                    ofy ofyVar2 = ry10Var.b;
                    caz cazVar2 = ry10.c;
                    ofyVar2.f(cazVar2);
                    try {
                        laz lazVar = new laz(ofyVar2, cazVar2);
                        long jF = ry10.f(e020VarE6);
                        sji sjiVar = e020VarE6.a;
                        lazVar.a(new tz0(new xmi(Long.valueOf(jF), Long.valueOf(ry10.g(e020VarE6).size()), StringsKt.p0(10, ry10.a(sjiVar)), StringsKt.q0(ry10Var.e(sjiVar)))));
                        ofyVar2.c(cazVar2);
                    } catch (Exception e2) {
                        ofyVar2.e(cazVar2);
                        throw e2;
                    }
                    break;
                }
                b020Var2.N6(false);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                b020 b020Var3 = (b020) this.receiver;
                e020 e020VarE7 = b020.E6((f020) b020Var3.s.b.getValue());
                if (e020VarE7 != null) {
                    ry10 ry10Var2 = b020Var3.o;
                    ry10Var2.getClass();
                    ofy ofyVar3 = ry10Var2.b;
                    caz cazVar3 = ry10.c;
                    ofyVar3.f(cazVar3);
                    try {
                        laz lazVar2 = new laz(ofyVar3, cazVar3);
                        long jF2 = ry10.f(e020VarE7);
                        sji sjiVar2 = e020VarE7.a;
                        lazVar2.a(new tz0(new ymi(Long.valueOf(jF2), Long.valueOf(ry10.g(e020VarE7).size()), StringsKt.p0(10, ry10.a(sjiVar2)), StringsKt.q0(ry10Var2.e(sjiVar2)))));
                        ofyVar3.c(cazVar3);
                    } catch (Exception e3) {
                        ofyVar3.e(cazVar3);
                        throw e3;
                    }
                    break;
                }
                b020Var3.N6(true);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                bw4 bw4Var3 = (bw4) this.receiver;
                bw4Var3.getClass();
                ln1.f0(a930.G(bw4Var3), null, null, new pv4(bw4Var3, continuation, bw4Var3, (byte) 4), 3);
                return Unit.a;
            default:
                b020 b020Var4 = (b020) this.receiver;
                e020 e020VarE8 = b020.E6((f020) b020Var4.s.b.getValue());
                if (e020VarE8 != null && (tf5Var = e020VarE8.i) != null) {
                    b020Var4.O6(tf5Var.a, !tf5Var.b);
                    e6x e6xVar3 = b020Var4.r;
                    do {
                        value2 = e6xVar3.getValue();
                    } while (!e6xVar3.k(value2, d8j.C((f020) value2, null)));
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou00(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou00(UserContentListActivity userContentListActivity) {
        super(0, userContentListActivity, UserContentListActivity.class, "deleteDisplayedList", "deleteDisplayedList()V", 0);
        this.b = (byte) 18;
    }
}
