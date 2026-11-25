package defpackage;

import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h1z implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ToolboxActivity c;

    public /* synthetic */ h1z(ToolboxActivity toolboxActivity, byte b) {
        this.b = b;
        this.c = toolboxActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ToolboxActivity toolboxActivity = this.c;
        switch (b) {
            case 0:
                int i = ToolboxActivity.t;
                return toolboxActivity.t();
            case 1:
                int i2 = ToolboxActivity.t;
                return toolboxActivity.t();
            case 2:
                int i3 = ToolboxActivity.t;
                return toolboxActivity;
            case 3:
                int i4 = ToolboxActivity.t;
                return toolboxActivity.t();
            default:
                int i5 = ToolboxActivity.t;
                String stringExtra = toolboxActivity.getIntent().getStringExtra("ToolboxActivity:destination");
                if (stringExtra != null) {
                    t8h t8hVar = u8h.d;
                    t8hVar.getClass();
                    g3z g3zVar = (g3z) t8hVar.b(g3z.Companion.serializer(), stringExtra);
                    if (g3zVar != null) {
                        return g3zVar;
                    }
                }
                k530.f("Missing ToolboxActivity argument ToolboxActivity:destination in intent");
                return null;
        }
    }
}
