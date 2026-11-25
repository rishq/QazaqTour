package defpackage;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q4r implements DisplayManager.DisplayListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q4r(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        byte b = this.b;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                u4r u4rVar = (u4r) obj;
                Display defaultDisplay = u4rVar.getDefaultDisplay();
                if (defaultDisplay != null && defaultDisplay.getDisplayId() == i) {
                    u4rVar.a();
                    break;
                }
                break;
            default:
                if (i == 0) {
                    rp20 rp20Var = (rp20) obj;
                    rp20Var.j.a(rp20Var.g());
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        byte b = this.b;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void d(int i) {
    }
}
