package defpackage;

import com.braze.events.IEventSubscriber;
import com.braze.events.InAppMessageEvent;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sk3 implements IEventSubscriber {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BrazeInAppMessageManager b;

    public /* synthetic */ sk3(BrazeInAppMessageManager brazeInAppMessageManager, byte b) {
        this.a = b;
        this.b = brazeInAppMessageManager;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        byte b = this.a;
        BrazeInAppMessageManager brazeInAppMessageManager = this.b;
        switch (b) {
            case 0:
                fbu.u(obj);
                BrazeInAppMessageManager.m74ensureSubscribedToInAppMessageEvents$lambda1(brazeInAppMessageManager, null);
                break;
            default:
                BrazeInAppMessageManager.m72createInAppMessageEventSubscriber$lambda8(brazeInAppMessageManager, (InAppMessageEvent) obj);
                break;
        }
    }
}
