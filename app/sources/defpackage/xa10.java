package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xa10 implements Function0 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ xa10(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) ((uhl) obj).getValue();
                bool.booleanValue();
                return bool;
            default:
                return ((kc20) obj).z0();
        }
    }
}
