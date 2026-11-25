package defpackage;

import android.view.View;
import androidx.fragment.app.q;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.alltrails.alltrails.ui.homepage.hybrid.compose.ExploreFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vi7 extends v4e implements Function1 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi7(byte b) {
        super(1, v6i.d, o6i.class, "meters", "meters(D)Landroidx/health/connect/client/units/Length;", 0);
        this.b = b;
        switch (b) {
            case 18:
                super(1, v6i.d, o6i.class, "meters", "meters(D)Landroidx/health/connect/client/units/Length;", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        Object value2;
        Object value3;
        Object objA;
        Object value4;
        BottomNavigationView bottomNavigationView;
        byte b = 0;
        ?? r3 = 0;
        switch (this.b) {
            case 0:
                List list = (List) obj;
                list.getClass();
                ((lf7) this.receiver).r6(list);
                return Unit.a;
            case 1:
                cgc cgcVar = (cgc) obj;
                cgcVar.getClass();
                ((lf7) this.receiver).Y1(cgcVar);
                return Unit.a;
            case 2:
                ((e2v) this.receiver).T(((Boolean) obj).booleanValue());
                return Unit.a;
            case 3:
                String str = (String) obj;
                str.getClass();
                ((e2v) this.receiver).B6(str);
                return Unit.a;
            case 4:
                m57 m57Var = (m57) obj;
                m57Var.getClass();
                ((lf7) this.receiver).q1(m57Var);
                return Unit.a;
            case 5:
                ((lf7) this.receiver).f0(((z1o) obj).a);
                return Unit.a;
            case 6:
                ((lf7) this.receiver).q(((z1o) obj).a);
                return Unit.a;
            case 7:
                ((lf7) this.receiver).f5(((Number) obj).intValue());
                return Unit.a;
            case 8:
                ((lf7) this.receiver).M0(((Boolean) obj).booleanValue());
                return Unit.a;
            case 9:
                ((lf7) this.receiver).l(((Boolean) obj).booleanValue());
                return Unit.a;
            case 10:
                ((lf7) this.receiver).l(((Boolean) obj).booleanValue());
                return Unit.a;
            case 11:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                final yq7 yq7Var = (yq7) this.receiver;
                at7 at7Var = yq7Var.N;
                if (!zBooleanValue) {
                    return new u82((Object) yq7Var, at7Var.j.b.getValue(), (Object) yq7Var.Z6(), at7Var.o.getValue(), (Object) yq7Var.d.g().a, (byte) 2);
                }
                final qv20 qv20Var = (qv20) yq7Var.f.e.b.getValue();
                return new wks() { // from class: ol7
                    @Override // defpackage.wks
                    public final void invoke() {
                        yq7 yq7Var2 = yq7Var;
                        ln1.f0(a930.G(yq7Var2), null, null, new um7(yq7Var2, qv20Var, null, (byte) 0), 3);
                    }
                };
            case 12:
                oue oueVar = (oue) obj;
                oueVar.getClass();
                yq7 yq7Var2 = (yq7) this.receiver;
                yq7Var2.getClass();
                ln1.f0(a930.G(yq7Var2), yq7Var2.z, null, new ym7(yq7Var2, oueVar, (Continuation) r3, b), 2);
                return Unit.a;
            case 13:
                String str2 = (String) obj;
                str2.getClass();
                return ((p69) this.receiver).m(str2);
            case 14:
                ckl cklVar = (ckl) obj;
                cklVar.getClass();
                return ((n79) this.receiver).s0(cklVar);
            case 15:
                double dDoubleValue = ((Number) obj).doubleValue();
                ((o6i) this.receiver).getClass();
                return o6i.a(dDoubleValue);
            case 16:
                String str3 = (String) obj;
                str3.getClass();
                ty9 ty9Var = (ty9) this.receiver;
                ty9Var.getClass();
                e6x e6xVar = ty9Var.h;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, qy9.a((qy9) value, str3, null, null, null, null, 122)));
                return Unit.a;
            case 17:
                String str4 = (String) obj;
                str4.getClass();
                ty9 ty9Var2 = (ty9) this.receiver;
                ty9Var2.getClass();
                e6x e6xVar2 = ty9Var2.h;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, qy9.a((qy9) value2, null, str4, null, null, null, 117)));
                return Unit.a;
            case 18:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                ((o6i) this.receiver).getClass();
                return o6i.a(dDoubleValue2);
            case 19:
                p5b p5bVar = (p5b) obj;
                p5bVar.getClass();
                v4b v4bVar = (v4b) this.receiver;
                v4bVar.getClass();
                x3b x3bVar = v4bVar.l;
                if (x3bVar != null) {
                    ln1.f0(a930.G(v4bVar), v4bVar.g, null, new ia(p5bVar, v4bVar, x3bVar, null, (byte) 18), 2);
                }
                return Unit.a;
            case 20:
                p5b p5bVar2 = (p5b) obj;
                p5bVar2.getClass();
                v4b v4bVar2 = (v4b) this.receiver;
                v4bVar2.getClass();
                bah bahVar = p5bVar2.d;
                if (bahVar != null) {
                    String strC = v4bVar2.n.c(bah.Companion.serializer(), bahVar);
                    e6x e6xVar3 = v4bVar2.j;
                    do {
                        value3 = e6xVar3.getValue();
                        objA = (n4b) value3;
                        if (objA instanceof l4b) {
                            objA = l4b.a((l4b) objA, null, null, null, strC, 15);
                        }
                    } while (!e6xVar3.k(value3, objA));
                }
                return Unit.a;
            case 21:
                p5b p5bVar3 = (p5b) obj;
                p5bVar3.getClass();
                v4b v4bVar3 = (v4b) this.receiver;
                v4bVar3.getClass();
                x3b x3bVar2 = v4bVar3.l;
                isp ispVar = x3bVar2 instanceof isp ? (isp) x3bVar2 : null;
                if (ispVar != null) {
                    ln1.f0(a930.G(v4bVar3), v4bVar3.g, null, new a47(v4bVar3, p5bVar3, ispVar, (Continuation) null), 2);
                }
                return Unit.a;
            case 22:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ExploreFragment exploreFragment = (ExploreFragment) this.receiver;
                dgh[] dghVarArr = ExploreFragment.O;
                ijf parentFragment = exploreFragment.getParentFragment();
                r3 = parentFragment instanceof kxf ? (kxf) parentFragment : 0;
                if (r3 != 0) {
                    HomepageFragment homepageFragment = (HomepageFragment) r3;
                    if (zBooleanValue2) {
                        ExtendedFloatingActionButton extendedFloatingActionButton = homepageFragment.a0().e;
                        extendedFloatingActionButton.e(extendedFloatingActionButton.v);
                    } else {
                        ExtendedFloatingActionButton extendedFloatingActionButton2 = homepageFragment.a0().e;
                        extendedFloatingActionButton2.e(extendedFloatingActionButton2.u);
                    }
                }
                return Unit.a;
            case 23:
                doh dohVar = (doh) obj;
                dohVar.getClass();
                e6x e6xVar4 = ((q3c) this.receiver).i.f;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, dohVar));
                return Unit.a;
            case 24:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                pub pubVar = (pub) this.receiver;
                pubVar.getClass();
                pubVar.b(f7w.Collapsed, zBooleanValue3);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                oj0 oj0Var = (oj0) obj;
                oj0Var.getClass();
                q3c q3cVar = (q3c) this.receiver;
                q3cVar.getClass();
                q3cVar.j2 = oj0Var;
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                ExploreFragment exploreFragment2 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr2 = ExploreFragment.O;
                exploreFragment2.getClass();
                int i = zBooleanValue4 ? 4 : 0;
                View view = exploreFragment2.getView();
                if (view != null) {
                    view.setImportantForAccessibility(i);
                }
                q activity = exploreFragment2.getActivity();
                HomepageActivity homepageActivity = activity instanceof HomepageActivity ? (HomepageActivity) activity : null;
                if (homepageActivity != null && (bottomNavigationView = (BottomNavigationView) homepageActivity.findViewById(R.id.bottom_navigation_view)) != null) {
                    bottomNavigationView.setImportantForAccessibility(i);
                }
                if (!exploreFragment2.W().Y1) {
                    if (zBooleanValue4) {
                        pub pubVarE0 = exploreFragment2.e0();
                        pubVarE0.getClass();
                        pubVarE0.b(f7w.Collapsed, false);
                    }
                    exploreFragment2.T(zBooleanValue4);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                String str5 = (String) obj;
                str5.getClass();
                ExploreFragment exploreFragment3 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr3 = ExploreFragment.O;
                exploreFragment3.f0(str5);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                kvb kvbVar = (kvb) obj;
                kvbVar.getClass();
                ExploreFragment exploreFragment4 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr4 = ExploreFragment.O;
                nvb nvbVar = exploreFragment4.W().p;
                ovb ovbVarD = vzd.D(kvbVar);
                nvbVar.getClass();
                ovbVarD.getClass();
                synchronized (nvbVar.c) {
                    nvbVar.a.m(null, new psw(ovbVarD, 6));
                    nvbVar.d = true;
                    Unit unit = Unit.a;
                }
                ((hz0) exploreFragment4.U().r).b(nyc.c(((dab) ((tbb) exploreFragment4.U().h)).d(), exploreFragment4.W().U4().b.size(), exploreFragment4.d0(), ((g0r) exploreFragment4.U().e).e(), vzd.D(kvbVar), null, null, SyslogConstants.LOG_ALERT));
                return Unit.a;
            default:
                String str6 = (String) obj;
                str6.getClass();
                ExploreFragment exploreFragment5 = (ExploreFragment) this.receiver;
                dgh[] dghVarArr5 = ExploreFragment.O;
                exploreFragment5.f0(str6);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi7(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi7(p69 p69Var) {
        super(1, p69Var, p69.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0);
        this.b = HttpConstants.CR;
    }
}
