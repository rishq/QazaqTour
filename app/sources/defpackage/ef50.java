package defpackage;

import android.content.DialogInterface;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ef50 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cg50 c;
    public final /* synthetic */ eu30 d;

    public /* synthetic */ ef50(cg50 cg50Var, eu30 eu30Var, byte b) {
        this.b = b;
        this.c = cg50Var;
        this.d = eu30Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.b;
        eu30 eu30Var = this.d;
        cg50 cg50Var = this.c;
        switch (b) {
            case 0:
                cg50Var.f.a(cg50Var.g);
                HashMap map = new HashMap();
                map.put("dialog_action", "dismiss");
                cg50Var.g4(cg50Var.g, "rtsdc", map);
                if (eu30Var != null) {
                    eu30Var.n();
                }
                break;
            default:
                cg50Var.f.a(cg50Var.g);
                HashMap map2 = new HashMap();
                map2.put("dialog_action", "dismiss");
                cg50Var.g4(cg50Var.g, "dialog_click", map2);
                if (eu30Var != null) {
                    eu30Var.n();
                }
                break;
        }
    }
}
