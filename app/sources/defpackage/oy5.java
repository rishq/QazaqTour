package defpackage;

import android.os.Looper;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oy5 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy5(Object obj, byte b) {
        super(0, obj, bt4.class, "onCollaboratorBubbleStackClick", "onCollaboratorBubbleStackClick()V", 0);
        this.b = b;
        switch (b) {
            case 16:
                super(0, obj, zb6.class, "onCustomRoutesListCtaClick", "onCustomRoutesListCtaClick()V", 0);
                break;
            case 17:
                super(0, obj, zb6.class, "onFirstPartyUserStatsClicked", "onFirstPartyUserStatsClicked()V", 0);
                break;
            case 18:
                super(0, obj, zb6.class, "onParkStampsClick", "onParkStampsClick()V", 0);
                break;
            case 19:
                super(0, obj, zb6.class, "onMonthlyStreakCardClick", "onMonthlyStreakCardClick()V", 0);
                break;
            case 20:
                super(0, obj, zb6.class, "onMonthlyStreakCardViewed", "onMonthlyStreakCardViewed()V", 0);
                break;
            case 21:
                super(0, obj, zb6.class, "onYearInReviewEntryCardClick", "onYearInReviewEntryCardClick()V", 0);
                break;
            case 22:
                super(0, obj, zb6.class, "onCustomRoutesListCtaClick", "onCustomRoutesListCtaClick()V", 0);
                break;
            case 23:
                super(0, obj, zb6.class, "getProClicked", "getProClicked()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        byte b = 8;
        byte b2 = 0;
        byte b3 = 1;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                ((nz5) this.receiver).E6();
                return Unit.a;
            case 1:
                nz5 nz5Var = (nz5) this.receiver;
                nz5Var.getClass();
                ln1.f0(a930.G(nz5Var), null, null, new hz5(nz5Var, continuation, b3), 3);
                return Unit.a;
            case 2:
                nz5 nz5Var2 = (nz5) this.receiver;
                nz5Var2.l.H(new jv1(2, nz5Var2, nz5.class, "onCorosAuthUrlAvailable", "onCorosAuthUrlAvailable-PhcsySA(Ljava/lang/String;Ljava/lang/String;)V", 0, (byte) 8));
                return Unit.a;
            case 3:
                kvf kvfVar = ((nz5) this.receiver).k;
                nn3.Companion.getClass();
                kvfVar.u(new erh(mn3.a().getBundleId()));
                return Unit.a;
            case 4:
                nz5 nz5Var3 = (nz5) this.receiver;
                nz5Var3.getClass();
                ln1.f0(a930.G(nz5Var3), null, null, new hz5(nz5Var3, continuation, b2), 3);
                return Unit.a;
            case 5:
                nz5 nz5Var4 = (nz5) this.receiver;
                nz5Var4.getClass();
                ln1.f0(a930.G(nz5Var4), null, null, new dz5(nz5Var4, continuation, (byte) 4), 3);
                return Unit.a;
            case 6:
                nz5 nz5Var5 = (nz5) this.receiver;
                nz5Var5.J6(R.string.coros_settings_error_unable_to_connect);
                nz5Var5.N6(iy5.Coros, false);
                return Unit.a;
            case 7:
                nz5 nz5Var6 = (nz5) this.receiver;
                nz5Var6.getClass();
                ln1.f0(a930.G(nz5Var6), null, null, new dz5(nz5Var6, continuation, b), 3);
                return Unit.a;
            case 8:
                nz5 nz5Var7 = (nz5) this.receiver;
                nz5Var7.getClass();
                ln1.f0(a930.G(nz5Var7), null, null, new dz5(nz5Var7, continuation, b), 3);
                return Unit.a;
            case 9:
                ((f56) this.receiver).b();
                return Unit.a;
            case 10:
                ((f56) this.receiver).a();
                return Unit.a;
            case 11:
                ((f56) this.receiver).c();
                return Unit.a;
            case 12:
                ConnectionsFragment connectionsFragment = (ConnectionsFragment) this.receiver;
                vs5 vs5Var = ConnectionsFragment.r;
                connectionsFragment.a0().t.setRefreshing(true);
                knc kncVar = connectionsFragment.j;
                if (kncVar != null) {
                    kncVar.a.g(Boolean.TRUE);
                    return Unit.a;
                }
                Intrinsics.l("connectionsRefreshTrigger");
                throw null;
            case 13:
                re6 re6Var = (re6) this.receiver;
                re6Var.getClass();
                re6Var.G6(fu6.Description);
                return Unit.a;
            case 14:
                ((re6) this.receiver).O6();
                return Unit.a;
            case 15:
                ((bt4) this.receiver).r2();
                return Unit.a;
            case 16:
                ((zb6) this.receiver).z3();
                return Unit.a;
            case 17:
                ((zb6) this.receiver).o4();
                return Unit.a;
            case 18:
                ((zb6) this.receiver).d6();
                return Unit.a;
            case 19:
                ((zb6) this.receiver).L2();
                return Unit.a;
            case 20:
                ((zb6) this.receiver).w();
                return Unit.a;
            case 21:
                ((zb6) this.receiver).F();
                return Unit.a;
            case 22:
                ((zb6) this.receiver).z3();
                return Unit.a;
            case 23:
                ((zb6) this.receiver).a3();
                return Unit.a;
            case 24:
                ((kr6) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                return Boolean.valueOf(StringsKt.L(name, "Firebase Background Thread #", false));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((kr6) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                return Boolean.valueOf(StringsKt.L(name2, "Firebase Blocking Thread #", false));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((kr6) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uy6 uy6Var = (uy6) this.receiver;
                uy6Var.getClass();
                ln1.f0(a930.G(uy6Var), null, null, new wc1(uy6Var, continuation, (byte) 2), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                uy6 uy6Var2 = (uy6) this.receiver;
                uy6Var2.getClass();
                ln1.f0(a930.G(uy6Var2), null, null, new ty6(uy6Var2, continuation, b3), 3);
                return Unit.a;
            default:
                e6x e6xVar = ((uy6) this.receiver).j;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, vy6.a((vy6) value, null, null, null, null, null, null, null, null, false, false, false, null, false, 6143)));
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oy5(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
