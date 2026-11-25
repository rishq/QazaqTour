package defpackage;

import kotlin.Pair;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wbt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zdk c;

    public /* synthetic */ wbt(zdk zdkVar, byte b) {
        this.b = b;
        this.c = zdkVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        zdk zdkVar = this.c;
        switch (b) {
            case 0:
                s0k s0kVar = (s0k) obj;
                s0kVar.getClass();
                return new bfw(((k930) zdkVar.c).q(a.c(s0kVar)), new bis(new ucr(s0kVar, (byte) 20), (byte) 7), (byte) 1);
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                Object obj2 = pair.b;
                obj2.getClass();
                b40 b40Var = (b40) pair.c;
                return ((v1k) zdkVar.b).d0((s0k) obj2, new fdk(b40Var), null);
        }
    }
}
