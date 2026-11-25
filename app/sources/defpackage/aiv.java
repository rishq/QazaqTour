package defpackage;

import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class aiv extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aiv(String str, byte b) {
        super(1);
        this.h = b;
        this.i = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        String str = this.i;
        switch (b) {
            case 0:
                jiv.g((miv) obj, str);
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                zk30.o = zBooleanValue;
                if (!zBooleanValue) {
                    lj30.a.clear();
                }
                while (true) {
                    LinkedList linkedList = zk30.l;
                    if (linkedList.isEmpty()) {
                        zk30.b.getClass();
                        zk30.w("SDK_READY", str);
                        break;
                    } else {
                        String str2 = (String) linkedList.poll();
                        if (str2 != null) {
                            zk30.r(zk30.b, str2);
                        }
                    }
                }
                break;
        }
        return Unit.a;
    }
}
