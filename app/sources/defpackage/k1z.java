package defpackage;

import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k1z implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ToolboxActivity c;

    public /* synthetic */ k1z(ToolboxActivity toolboxActivity, byte b) {
        this.b = b;
        this.c = toolboxActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ToolboxActivity toolboxActivity = this.c;
        switch (b) {
            case 0:
                return toolboxActivity.getViewModelStore();
            case 1:
                return toolboxActivity.getDefaultViewModelCreationExtras();
            case 2:
                return toolboxActivity.getViewModelStore();
            default:
                return toolboxActivity.getDefaultViewModelCreationExtras();
        }
    }
}
