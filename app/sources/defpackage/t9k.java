package defpackage;

import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t9k implements v0p {
    public final a.b b;

    public t9k(a.b bVar) {
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kig kigVar = (kig) obj;
        kigVar.getClass();
        a aVar = kigVar.b;
        if (aVar instanceof a.b) {
            String itemID = ((a.b) aVar).getFeedItemData().getItemID();
            a.b bVar = this.b;
            if (Intrinsics.f(itemID, bVar.getFeedItemData().getItemID())) {
                return new w0p(new kig(kigVar.a, bVar));
            }
        }
        return new nv5();
    }
}
