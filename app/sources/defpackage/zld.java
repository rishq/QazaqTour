package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zld implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ zld(ArrayList arrayList, uhl uhlVar, byte b) {
        this.b = b;
        this.c = arrayList;
        this.d = uhlVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        uhl uhlVar = this.d;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                fvg fvgVar = (fvg) obj;
                if (fvgVar instanceof xld) {
                    arrayList.add(fvgVar);
                } else if (fvgVar instanceof yld) {
                    arrayList.remove(((yld) fvgVar).a);
                }
                uhlVar.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            case 1:
                fvg fvgVar2 = (fvg) obj;
                if (fvgVar2 instanceof q1g) {
                    arrayList.add(fvgVar2);
                } else if (fvgVar2 instanceof r1g) {
                    arrayList.remove(((r1g) fvgVar2).a());
                }
                uhlVar.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
            default:
                fvg fvgVar3 = (fvg) obj;
                if (fvgVar3 instanceof c4r) {
                    arrayList.add(fvgVar3);
                } else if (fvgVar3 instanceof d4r) {
                    arrayList.remove(((d4r) fvgVar3).a);
                } else if (fvgVar3 instanceof b4r) {
                    arrayList.remove(((b4r) fvgVar3).a());
                }
                uhlVar.setValue(Boolean.valueOf(!arrayList.isEmpty()));
                break;
        }
        return Unit.a;
    }
}
