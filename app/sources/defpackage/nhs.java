package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nhs implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ RecordingSaveFlowFragment c;
    public final /* synthetic */ RecordingSaveFlowFragment d;

    public /* synthetic */ nhs(RecordingSaveFlowFragment recordingSaveFlowFragment, RecordingSaveFlowFragment recordingSaveFlowFragment2, byte b) {
        this.b = b;
        this.c = recordingSaveFlowFragment;
        this.d = recordingSaveFlowFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        RecordingSaveFlowFragment recordingSaveFlowFragment = this.d;
        RecordingSaveFlowFragment recordingSaveFlowFragment2 = this.c;
        switch (b) {
            case 0:
                return new mhs(recordingSaveFlowFragment2, recordingSaveFlowFragment, (byte) 0);
            case 1:
                return new mhs(recordingSaveFlowFragment2, recordingSaveFlowFragment, (byte) 1);
            case 2:
                return new mhs(recordingSaveFlowFragment2, recordingSaveFlowFragment, (byte) 2);
            default:
                return new mhs(recordingSaveFlowFragment2, recordingSaveFlowFragment, (byte) 3);
        }
    }
}
