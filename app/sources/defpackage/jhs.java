package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jhs implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingSaveFlowFragment c;

    public /* synthetic */ jhs(RecordingSaveFlowFragment recordingSaveFlowFragment, byte b) {
        this.b = b;
        this.c = recordingSaveFlowFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        RecordingSaveFlowFragment recordingSaveFlowFragment = this.c;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                shu shuVarD0 = recordingSaveFlowFragment.d0();
                bool.getClass();
                shuVarD0.j.k(bool);
                return Unit.a;
            case 1:
                z9w z9wVar = (z9w) obj;
                z9wVar.getClass();
                z9wVar.a(recordingSaveFlowFragment);
                return Unit.a;
            case 2:
                phu phuVar = (phu) obj;
                if (phuVar != null) {
                    if (phuVar instanceof ohu) {
                        recordingSaveFlowFragment.T();
                    } else if (phuVar instanceof nhu) {
                        c8j.S(recordingSaveFlowFragment);
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                aot aotVar = (aot) recordingSaveFlowFragment.x.getValue();
                aotVar.h = false;
                aotVar.e.k(Float.valueOf(iIntValue));
                return Unit.a;
            case 4:
                List list = (List) obj;
                net netVarC0 = recordingSaveFlowFragment.c0();
                list.getClass();
                netVarC0.e.k(list);
                return Unit.a;
            case 5:
                if (((Boolean) obj).booleanValue()) {
                    c8j.S(recordingSaveFlowFragment);
                }
                return Unit.a;
            case 6:
                if (((Boolean) obj).booleanValue()) {
                    c8j.S(recordingSaveFlowFragment);
                }
                return Unit.a;
            default:
                b40 b40Var = (b40) obj;
                ths thsVar = (ths) recordingSaveFlowFragment.B.getValue();
                String dataUid = b40Var.getDataUid();
                dataUid.getClass();
                thsVar.g.m(null, dataUid);
                shu shuVarD1 = recordingSaveFlowFragment.d0();
                String dataUid2 = b40Var.getDataUid();
                dataUid2.getClass();
                e6x e6xVar = shuVarD1.o;
                e6xVar.getClass();
                e6xVar.m(null, dataUid2);
                return Unit.a;
        }
    }
}
