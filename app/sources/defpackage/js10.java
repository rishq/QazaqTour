package defpackage;

import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.feature.yearinreview.ui.YearInReviewActivity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class js10 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ js10(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        Integer num;
        i910 i910Var;
        Integer num2;
        byte b = 29;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                e6x e6xVar = ((b020) this.receiver).r;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, d8j.C((f020) value, null)));
                return Unit.a;
            case 1:
                ((e6x) ((b020) this.receiver).j.d).l(null);
                return Unit.a;
            case 2:
                ((bw4) this.receiver).H6();
                return Unit.a;
            case 3:
                UserContentListActivity userContentListActivity = (UserContentListActivity) this.receiver;
                int i = UserContentListActivity.Q;
                sji sjiVarI = userContentListActivity.I();
                if (sjiVarI != null) {
                    ln1.f0(vbh.B(userContentListActivity.getLifecycle()), null, null, new hs10(userContentListActivity, sjiVarI, null), 3);
                }
                return Unit.a;
            case 4:
                e6x e6xVar2 = ((b020) this.receiver).r;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, d8j.D((f020) value2, null)));
                return Unit.a;
            case 5:
                b020 b020Var = (b020) this.receiver;
                sji sjiVarB = ((f020) b020Var.s.b.getValue()).b();
                if (sjiVarB != null) {
                    b020Var.M6(sjiVarB);
                }
                return Unit.a;
            case 6:
                jx10 jx10Var = (jx10) this.receiver;
                jx10Var.getClass();
                ln1.f0(a930.G(jx10Var), null, null, new bw10((byte) 2, jx10Var, continuation), 3);
                return Unit.a;
            case 7:
                jx10 jx10Var2 = (jx10) this.receiver;
                cl20 cl20Var = jx10Var2.H;
                jx10Var2.d.getClass();
                cl20Var.b(jv10.c);
                jx10Var2.z.b(jx10Var2.F6() ? if0.FirstPartyProfile : if0.ThirdPartyProfile, kf0.NoContent, gf0.Navigator);
                return Unit.a;
            case 8:
                ((pv10) this.receiver).c.b(new iyv(null, 3));
                return Unit.a;
            case 9:
                v820 v820Var = (v820) this.receiver;
                w1h w1hVar = v820Var.m;
                long j = v820Var.o;
                v820Var.l.b(new g8x(w1hVar.a.k.r(j), String.valueOf(j), st0.Achievements));
                return Unit.a;
            case 10:
                dl20 dl20Var = ((v820) this.receiver).d;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                i820 i820Var = i820.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(i820Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, i820Var, continuation, b), 3);
                return Unit.a;
            case 11:
                dl20 dl20Var2 = ((v820) this.receiver).d;
                dl20Var2.getClass();
                qxa qxaVar2 = dl20Var2.c;
                h820 h820Var = h820.a;
                if (qxaVar2 != null) {
                    ((p8b) qxaVar2).b(h820Var);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, h820Var, continuation, b), 3);
                return Unit.a;
            case 12:
                ((v820) this.receiver).D6();
                return Unit.a;
            case 13:
                ((th3) this.receiver).b();
                return Unit.a;
            case 14:
                ((th3) this.receiver).b();
                return Unit.a;
            case 15:
                ((v820) this.receiver).D6();
                return Unit.a;
            case 16:
                wp20 wp20Var = ((pp20) this.receiver).b;
                return Integer.valueOf((wp20Var == null || (num = wp20Var.h) == null) ? 250 : num.intValue());
            case 17:
                ((qt20) this.receiver).U3();
                return Unit.a;
            case 18:
                ((qt20) this.receiver).F0();
                return Unit.a;
            case 19:
                ((qt20) this.receiver).F1();
                return Unit.a;
            case 20:
                ((qt20) this.receiver).G();
                return Unit.a;
            case 21:
                ((qt20) this.receiver).F0();
                return Unit.a;
            case 22:
                ((qt20) this.receiver).F1();
                return Unit.a;
            case 23:
                ((qt20) this.receiver).U3();
                return Unit.a;
            case 24:
                ((qt20) this.receiver).G();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                mys mysVar = ((al3) this.receiver).a;
                return Integer.valueOf((mysVar == null || (i910Var = mysVar.e) == null || (num2 = i910Var.c) == null) ? 100 : num2.intValue());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((YearInReviewActivity) this.receiver).finish();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((ge30) this.receiver).h.g();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((uwl) this.receiver).b();
                return Unit.a;
            default:
                ((hd30) this.receiver).B6(null);
                return Unit.a;
        }
    }
}
