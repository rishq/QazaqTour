package defpackage;

import android.view.View;
import androidx.recyclerview.widget.h;
import com.google.android.gms.location.ActivityTransition;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xm {
    public int a;
    public int b;

    public xm(byte b) {
        switch (b) {
            case 4:
                break;
            default:
                this.a = -1;
                this.b = -1;
                break;
        }
    }

    public ActivityTransition a() {
        cn1.z("Activity type not set.", this.a != -1);
        cn1.z("Activity transition type not set.", this.b != -1);
        return new ActivityTransition(this.a, this.b);
    }

    public int b() {
        int i = this.b;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return Pow2.MAX_POW2;
    }

    public void c() {
        ActivityTransition.Z(0);
        this.b = 0;
    }

    public void d(int i) {
        this.a = i;
    }

    public void e(h hVar) {
        View view = hVar.itemView;
        this.a = view.getLeft();
        this.b = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public int f() {
        int i = this.b;
        if (i == 2) {
            return 10;
        }
        if (i == 5) {
            return 11;
        }
        if (i == 29) {
            return 12;
        }
        if (i == 42) {
            return 16;
        }
        if (i != 22) {
            return i != 23 ? 0 : 15;
        }
        return Pow2.MAX_POW2;
    }

    public /* synthetic */ xm(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
