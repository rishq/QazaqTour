package defpackage;

import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.html.TagConsumer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a2g implements Function1 {
    public final /* synthetic */ Set b;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TagConsumer tagConsumer = (TagConsumer) obj;
        tagConsumer.getClass();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            b2g.a(tagConsumer, (oj8) it.next());
        }
        return Unit.a;
    }
}
