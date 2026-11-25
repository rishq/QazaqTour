package defpackage;

import android.content.Context;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v8l implements Function0 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ModularUpsellFragment c;

    public v8l(boolean z, ModularUpsellFragment modularUpsellFragment) {
        this.b = z;
        this.c = modularUpsellFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!this.b) {
            ModularUpsellFragment modularUpsellFragment = this.c;
            if (modularUpsellFragment.e == null) {
                Intrinsics.l("showUpgradeWelcome");
                throw null;
            }
            Context contextRequireContext = modularUpsellFragment.requireContext();
            contextRequireContext.getClass();
            int i = PlusWelcomeActivity.c;
            contextRequireContext.startActivity(nv5.t(contextRequireContext, null));
        }
        return Unit.a;
    }
}
