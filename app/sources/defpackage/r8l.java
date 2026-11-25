package defpackage;

import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r8l implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ModularUpsellFragment c;

    public /* synthetic */ r8l(ModularUpsellFragment modularUpsellFragment, byte b) {
        this.b = b;
        this.c = modularUpsellFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ModularUpsellFragment modularUpsellFragment = this.c;
        switch (b) {
            case 0:
                modularUpsellFragment.T().J6(a8l.a);
                break;
            case 1:
                modularUpsellFragment.T().J6(h8l.a);
                break;
            default:
                modularUpsellFragment.T().J6(e8l.a);
                break;
        }
        return Unit.a;
    }
}
