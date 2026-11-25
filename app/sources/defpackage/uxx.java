package defpackage;

import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uxx extends o8a {
    public final WeakReference b;

    public uxx(SwitchCompat switchCompat) {
        this.b = new WeakReference(switchCompat);
    }

    @Override // defpackage.o8a
    public final void a() {
        SwitchCompat switchCompat = (SwitchCompat) this.b.get();
        if (switchCompat != null) {
            switchCompat.c();
        }
    }

    @Override // defpackage.o8a
    public final void b() {
        SwitchCompat switchCompat = (SwitchCompat) this.b.get();
        if (switchCompat != null) {
            switchCompat.c();
        }
    }
}
