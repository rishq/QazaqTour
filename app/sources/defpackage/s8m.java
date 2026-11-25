package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s8m implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorComposeFragment c;
    public final /* synthetic */ NavigatorComposeFragment d;

    public /* synthetic */ s8m(NavigatorComposeFragment navigatorComposeFragment, NavigatorComposeFragment navigatorComposeFragment2, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
        this.d = navigatorComposeFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        NavigatorComposeFragment navigatorComposeFragment = this.d;
        NavigatorComposeFragment navigatorComposeFragment2 = this.c;
        switch (b) {
            case 0:
                return new r8m(navigatorComposeFragment2, navigatorComposeFragment, (byte) 0);
            default:
                return new r8m(navigatorComposeFragment2, navigatorComposeFragment, (byte) 1);
        }
    }
}
