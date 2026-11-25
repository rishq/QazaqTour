package defpackage;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xwf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ HomepageActivity i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xwf(byte b, HomepageActivity homepageActivity, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.i = homepageActivity;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        HomepageActivity homepageActivity = this.i;
        switch (b) {
            case 0:
                return new xwf((byte) 0, homepageActivity, continuation);
            default:
                return new xwf((byte) 1, homepageActivity, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((xwf) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        HomepageActivity homepageActivity = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (homepageActivity.getSupportFragmentManager().F("HomepageFragment") == null) {
                    int i = HomepageActivity.O1;
                    homepageActivity.k.f(ykb.FromHomepageLaunchTimeToInteractive);
                    try {
                        Intent intent = homepageActivity.getIntent();
                        intent.getClass();
                        f7w f7wVar = (f7w) w7.q(intent, "RequestedSheetStateKey", f7w.class);
                        String stringExtra = homepageActivity.getIntent().getStringExtra("RequestedOverlayTypeKey");
                        String stringExtra2 = homepageActivity.getIntent().getStringExtra("IamTypeKey");
                        if (stringExtra != null) {
                            homepageActivity.getIntent().removeExtra("RequestedOverlayTypeKey");
                        }
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        a aVar = new a(supportFragmentManager);
                        c56 c56Var = HomepageFragment.G;
                        String stringExtra3 = homepageActivity.getIntent().getStringExtra("TOOLTIP_ID");
                        c56Var.getClass();
                        HomepageFragment homepageFragment = new HomepageFragment();
                        Bundle bundle = new Bundle(0);
                        if (f7wVar != null) {
                            bundle.putInt("ArgRequestedSheetState", f7wVar.ordinal());
                        }
                        if (stringExtra3 != null) {
                            bundle.putString("TOOLTIP_ID", stringExtra3);
                        }
                        if (stringExtra != null) {
                            bundle.putString("RequestedOverlayTypeKey", stringExtra);
                        }
                        if (stringExtra2 != null) {
                            bundle.putString("IamTypeKey", stringExtra2);
                        }
                        homepageFragment.setArguments(bundle);
                        aVar.n(R.id.full_screen_layout, homepageFragment, "HomepageFragment");
                        aVar.g();
                    } catch (Exception e) {
                        nn3.Companion.getClass();
                        nn3 nn3VarA = mn3.a();
                        homepageActivity.k.a().f("HomepageActivity", "HomepageFragment failed to display", e, sjk.e(new Pair("flavor", nn3VarA.getFlavorName()), new Pair("bundle_id", nn3VarA.getBundleId()), new Pair("build_type", "release")), luv.b(pfj.a));
                    }
                    break;
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i2 = HomepageActivity.O1;
                return Boolean.valueOf(((dms) homepageActivity.y1.getValue()).B6());
        }
    }
}
