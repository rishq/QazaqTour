package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uk6 extends vk6 {
    public final Function1 a;

    public uk6(Function1 function1) {
        function1.getClass();
        this.a = function1;
    }

    @Override // defpackage.vk6
    public final egh a(List list) {
        list.getClass();
        return (egh) this.a.invoke(list);
    }

    public final Function1 b() {
        return this.a;
    }
}
