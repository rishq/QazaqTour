package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b03 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ b03(uhl uhlVar, uhl uhlVar2, byte b) {
        this.b = b;
        this.c = uhlVar;
        this.d = uhlVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listJ;
        byte b = this.b;
        uhl uhlVar = this.d;
        uhl uhlVar2 = this.c;
        switch (b) {
            case 0:
                uhlVar2.setValue(Boolean.TRUE);
                uhlVar.setValue(null);
                return Unit.a;
            case 1:
                String str = (String) uhlVar2.getValue();
                rkx rkxVar = (rkx) uhlVar.getValue();
                rkx rkxVar2 = (rkx) uhlVar.getValue();
                nnx nnxVar = rkxVar2.b;
                lnx lnxVar = lnx.INSTANCE;
                if (Intrinsics.f(nnxVar, lnxVar)) {
                    listJ = a.c(lnxVar);
                } else {
                    mnx mnxVar = mnx.INSTANCE;
                    if (!Intrinsics.f(nnxVar, mnxVar)) {
                        k530.a();
                        return null;
                    }
                    listJ = iz4.j(lnxVar, mnxVar);
                }
                List list = listJ;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(iaj.n0(rkxVar2.h, (nnx) it.next()));
                }
                return new wts(str, rkxVar, arrayList);
            case 2:
                String str2 = (String) uhlVar2.getValue();
                rkx rkxVar3 = (rkx) uhlVar.getValue();
                wrs wrsVarN0 = iaj.n0(((rkx) uhlVar.getValue()).h, ((rkx) uhlVar.getValue()).b);
                wrs wrsVarN1 = iaj.n0(((rkx) uhlVar.getValue()).h, lnx.INSTANCE);
                inx inxVar = onx.Companion;
                nnx nnxVar2 = ((rkx) uhlVar.getValue()).b;
                inxVar.getClass();
                return new sts(str2, rkxVar3, wrsVarN0, inx.d(nnxVar2) ? wrsVarN1 : null);
            default:
                String str3 = (String) uhlVar2.getValue();
                rkx rkxVar4 = (rkx) uhlVar.getValue();
                wrs wrsVarN2 = iaj.n0(((rkx) uhlVar.getValue()).h, ((rkx) uhlVar.getValue()).b);
                wrs wrsVarN3 = iaj.n0(((rkx) uhlVar.getValue()).h, lnx.INSTANCE);
                inx inxVar2 = onx.Companion;
                nnx nnxVar3 = ((rkx) uhlVar.getValue()).b;
                inxVar2.getClass();
                return new pts(str3, rkxVar4, wrsVarN2, inx.d(nnxVar3) ? wrsVarN3 : null);
        }
    }
}
