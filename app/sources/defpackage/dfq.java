package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dfq implements kif {
    public final View a;

    public dfq(View view) {
        this.a = view;
    }

    public final void a(int i) {
        int i2 = 16;
        if (!lif.b(i, 16)) {
            i2 = 6;
            if (!lif.b(i, 6)) {
                i2 = 13;
                if (!lif.b(i, 13)) {
                    i2 = 23;
                    if (!lif.b(i, 23)) {
                        i2 = 3;
                        if (!lif.b(i, 3)) {
                            i2 = 0;
                            if (!lif.b(i, 0)) {
                                i2 = 17;
                                if (!lif.b(i, 17)) {
                                    i2 = 27;
                                    if (!lif.b(i, 27)) {
                                        i2 = 26;
                                        if (!lif.b(i, 26)) {
                                            i2 = 9;
                                            if (!lif.b(i, 9)) {
                                                i2 = 22;
                                                if (!lif.b(i, 22)) {
                                                    i2 = 21;
                                                    if (!lif.b(i, 21)) {
                                                        i2 = 1;
                                                        if (!lif.b(i, 1)) {
                                                            i2 = -1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        WeakHashMap weakHashMap = tj20.a;
        int iW = nw4.w(i2);
        if (iW == -1) {
            return;
        }
        this.a.performHapticFeedback(iW);
    }
}
