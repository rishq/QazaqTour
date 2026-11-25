package defpackage;

import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uxf extends v4e implements Function0 {
    public final /* synthetic */ HomepageFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uxf(HomepageFragment homepageFragment) {
        super(0, hzg.class, "hideDialog", "invoke$hideDialog(Lcom/alltrails/alltrails/ui/homepage/HomepageFragment;)V", 0);
        this.b = homepageFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        wxf.a(this.b);
        return Unit.a;
    }
}
