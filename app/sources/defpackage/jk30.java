package defpackage;

import bo.p000app.f;
import bo.p000app.g2;
import bo.p000app.p0;
import bo.p000app.z0;
import com.braze.events.IEventSubscriber;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jk30 implements IEventSubscriber {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jk30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) throws Throwable {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                f.a((f) obj3, (g2) obj2, (p0) obj);
                break;
            default:
                z0.a((z0) obj3, (Semaphore) obj2, (Throwable) obj);
                break;
        }
    }
}
