package defpackage;

import bo.p000app.d5;
import bo.p000app.g3;
import bo.p000app.m;
import bo.p000app.r0;
import com.braze.events.IEventSubscriber;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zl30 implements IEventSubscriber {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zl30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m.a((m) obj2, (d5) obj);
                break;
            default:
                r0.a((r0) obj2, (g3) obj);
                break;
        }
    }
}
