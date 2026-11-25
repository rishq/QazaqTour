package defpackage;

import android.content.Context;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hlf extends v4e implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Collection<String> collection = (Collection) obj;
        collection.getClass();
        ((Context) this.receiver).revokeSelfPermissionsOnKill(collection);
        return Unit.a;
    }
}
