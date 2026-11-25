package defpackage;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.widget.OverScroller;
import androidx.work.impl.foreground.SystemForegroundService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cw7 implements Runnable {
    public final /* synthetic */ byte b = 2;
    public int c;
    public int d;
    public final Object e;
    public final /* synthetic */ Object f;

    public cw7(vbq vbqVar, Context context) {
        this.f = vbqVar;
        this.e = new OverScroller(context);
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ((dw7) obj2).c.c(this.c, this.d, (Bundle) obj);
                break;
            case 1:
                vbq vbqVar = (vbq) obj2;
                OverScroller overScroller = (OverScroller) obj;
                if (!overScroller.isFinished() && overScroller.computeScrollOffset()) {
                    int currX = overScroller.getCurrX();
                    int currY = overScroller.getCurrY();
                    vbqVar.n.postTranslate(this.c - currX, this.d - currY);
                    vbqVar.b();
                    this.c = currX;
                    this.d = currY;
                    vbqVar.i.postOnAnimation(this);
                }
                break;
            default:
                int i = this.d;
                SystemForegroundService systemForegroundService = (SystemForegroundService) obj2;
                Notification notification = (Notification) obj;
                int i2 = this.c;
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 31) {
                    l3y.a(systemForegroundService, i2, notification, i);
                } else if (i3 < 29) {
                    systemForegroundService.startForeground(i2, notification);
                } else {
                    k3y.a(systemForegroundService, i2, notification, i);
                }
                break;
        }
    }

    public cw7(dw7 dw7Var, int i, int i2, Bundle bundle) {
        this.f = dw7Var;
        this.c = i;
        this.d = i2;
        this.e = bundle;
    }

    public cw7(SystemForegroundService systemForegroundService, int i, Notification notification, int i2) {
        this.f = systemForegroundService;
        this.c = i;
        this.e = notification;
        this.d = i2;
    }
}
