package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.widget.Toolbar;
import com.alltrails.alltrails.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class v23 extends z13 implements fh3 {
    public static final /* synthetic */ int H = 0;
    public wvh A;
    public final xvh B;
    public final xvh C;
    public final int D;
    public final xvh E;
    public final m4w F;
    public final e1s G;
    public hz0 q;
    public xo1 r;
    public s9 s;
    public io6 t;
    public io6 u;
    public u8h v;
    public zt9 w;
    public ntd x;
    public p9b y;
    public fbr z;

    public v23() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: n23
            public final /* synthetic */ v23 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                v23 v23Var = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = v23Var.A;
                        if (wvhVar != null) {
                            return (baw) wvhVar.get();
                        }
                        Intrinsics.l("lazyShowUpsellUseCase");
                        throw null;
                    case 1:
                        return (BottomNavigationView) v23Var.findViewById(R.id.bottom_navigation_view);
                    default:
                        ylj yljVar = new ylj();
                        jlj.f(v23Var, R.raw.navigator_in_progress, jlj.l(R.raw.navigator_in_progress, v23Var)).b(new o23(yljVar, (byte) 0));
                        return yljVar;
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.B = myh.a(f2iVar, function0);
        final byte b2 = 1;
        this.C = myh.a(f2iVar, new Function0(this) { // from class: n23
            public final /* synthetic */ v23 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                v23 v23Var = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = v23Var.A;
                        if (wvhVar != null) {
                            return (baw) wvhVar.get();
                        }
                        Intrinsics.l("lazyShowUpsellUseCase");
                        throw null;
                    case 1:
                        return (BottomNavigationView) v23Var.findViewById(R.id.bottom_navigation_view);
                    default:
                        ylj yljVar = new ylj();
                        jlj.f(v23Var, R.raw.navigator_in_progress, jlj.l(R.raw.navigator_in_progress, v23Var)).b(new o23(yljVar, (byte) 0));
                        return yljVar;
                }
            }
        });
        this.D = R.layout.activity_generic_fragment_placeholder;
        final byte b3 = 2;
        this.E = myh.a(f2iVar, new Function0(this) { // from class: n23
            public final /* synthetic */ v23 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                v23 v23Var = this.c;
                switch (b4) {
                    case 0:
                        wvh wvhVar = v23Var.A;
                        if (wvhVar != null) {
                            return (baw) wvhVar.get();
                        }
                        Intrinsics.l("lazyShowUpsellUseCase");
                        throw null;
                    case 1:
                        return (BottomNavigationView) v23Var.findViewById(R.id.bottom_navigation_view);
                    default:
                        ylj yljVar = new ylj();
                        jlj.f(v23Var, R.raw.navigator_in_progress, jlj.l(R.raw.navigator_in_progress, v23Var)).b(new o23(yljVar, (byte) 0));
                        return yljVar;
                }
            }
        });
        m4w m4wVarC = cn1.c(1, 0, null, 6);
        this.F = m4wVarC;
        this.G = oo3.r(m4wVarC);
    }

    public final void H(boolean z) {
        ssd ssdVarA = kf60.A(z, N() == R.id.navigation_for_you);
        MenuItem menuItemFindItem = M().getMenu().findItem(R.id.navigation_for_you);
        if (menuItemFindItem != null) {
            menuItemFindItem.setTitle(ssdVarA.b());
            menuItemFindItem.setIcon(ssdVarA.a());
        }
    }

    public int I() {
        return R.layout.activity_base_bottom_navigation;
    }

    public final hz0 J() {
        hz0 hz0Var = this.q;
        if (hz0Var != null) {
            return hz0Var;
        }
        Intrinsics.l("analyticsLogger");
        throw null;
    }

    public final xo1 K() {
        xo1 xo1Var = this.r;
        if (xo1Var != null) {
            return xo1Var;
        }
        Intrinsics.l("appNavigationAnalyticsLogger");
        throw null;
    }

    public int L() {
        return R.menu.bottom_navigation_community;
    }

    public final BottomNavigationView M() {
        Object value = this.C.getValue();
        value.getClass();
        return (BottomNavigationView) value;
    }

    public int N() {
        return R.id.navigation_community;
    }

    public final u8h O() {
        u8h u8hVar = this.v;
        if (u8hVar != null) {
            return u8hVar;
        }
        Intrinsics.l("json");
        throw null;
    }

    public k6o P() {
        return k6o.COMMUNITY;
    }

    public boolean R() {
        moveTaskToBack(true);
        return true;
    }

    public final void S(un8 un8Var, Function0 function0) {
        ged gedVarQ = eo1.q(new t23(this.G, this, (byte) 0), 1);
        ln1.f0(szr.x((l8i) un8Var.c), null, null, new p23(un8Var, k7i.RESUMED, (ycd) gedVarQ, (Continuation) null, (Object) function0, (byte) 0), 3);
    }

    public void T() {
        ln1.f0(vbh.B(getLifecycle()), null, null, new u23(this, null, (byte) 0), 3);
    }

    public void U(boolean z) {
        M().setVisibility(doy.c(z));
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 != 5000) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("NAVIGATION_DESTINATION", -1);
        if (intExtra == 2) {
            gn.j(this, nqu.DownloadedMaps);
            return;
        }
        if (intExtra == 3) {
            gn.d(this);
            return;
        }
        if (intExtra != 4) {
            if (intExtra != 6) {
                super.onActivityResult(i, i2, intent);
                return;
            } else {
                gn.j(this, nqu.Activities);
                return;
            }
        }
        long longExtra = intent.getLongExtra("LIST_REMOTE_ID", 0L);
        v2y v2yVar = gn.a;
        v2y v2yVar2 = gn.a;
        Intent intentH = sju.h(this, (u8h) gn.a.getValue(), new itl(qnl.Lists, new kzi(0L, false, 0L, longExtra, 48)));
        intentH.setFlags(196608);
        startActivity(intentH);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(I());
        View viewFindViewById = findViewById(R.id.toolbar);
        viewFindViewById.getClass();
        this.f = (Toolbar) viewFindViewById;
        Continuation continuation = null;
        B(null);
        xb supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.q(false);
        }
        xb supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.r(false);
        }
        View viewFindViewById2 = findViewById(R.id.bottom_navigation_content);
        ViewStub viewStub = viewFindViewById2 instanceof ViewStub ? (ViewStub) viewFindViewById2 : null;
        if (viewStub != null) {
            viewStub.setLayoutResource(this.D);
            viewStub.inflate();
        }
        boolean zBooleanValue = ((Boolean) gn1.V(new u23(this, continuation, (byte) 2))).booleanValue();
        BottomNavigationView bottomNavigationViewM = M();
        bottomNavigationViewM.getMenu().clear();
        byte b = 1;
        if (zBooleanValue) {
            bottomNavigationViewM.a(R.menu.bottom_navigation_for_you);
            int iN = N();
            if (iN == R.id.navigation_explore) {
                i = R.drawable.ic_denali_search_filled;
            } else if (iN == R.id.navigation_saved) {
                i = R.drawable.ic_denali_heart_filled;
            } else {
                if (iN == R.id.navigation_community) {
                    i = R.drawable.ic_denali_activity_line;
                }
                H(((Boolean) gn1.V(new u23(this, continuation, b))).booleanValue());
            }
            MenuItem menuItemFindItem = M().getMenu().findItem(iN);
            if (menuItemFindItem != null) {
                menuItemFindItem.setIcon(i);
            }
            H(((Boolean) gn1.V(new u23(this, continuation, b))).booleanValue());
        } else {
            bottomNavigationViewM.a(L());
        }
        bottomNavigationViewM.setSelectedItemId(N());
        M().setOnNavigationItemSelectedListener(this);
        un8 un8Var = new un8(this);
        zt9 zt9Var = this.w;
        if (zt9Var == null) {
            Intrinsics.l("recorderStateUseCase");
            throw null;
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new gl(un8Var, k7i.STARTED, zt9Var.u(), (Continuation) null, (Object) this, (byte) 10), 3);
        szr.f(getOnBackPressedDispatcher(), null, new vz(this, b), 3);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        overridePendingTransition(0, 0);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public void onResume() {
        super.onResume();
        M().setSelectedItemId(N());
        ln1.f0(vbh.B(getLifecycle()), null, null, new gw(this, null, (byte) 9), 3);
        T();
    }

    @Override // defpackage.z13
    public final void w() {
        gn.d(this);
    }
}
