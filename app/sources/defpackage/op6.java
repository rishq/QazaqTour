package defpackage;

import java.io.File;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class op6 implements rp6 {
    public final v2y b;
    public final Object c = new Object();

    public op6(v2y v2yVar) {
        this.b = v2yVar;
    }

    @Override // defpackage.rp6
    public final void d(String str) {
        boolean z;
        synchronized (this.c) {
            try {
                zxc.d((File) this.b.getValue(), "1");
                z = true;
            } catch (Exception unused) {
                z = false;
            }
            if (!z) {
                try {
                    zxc.d((File) this.b.getValue(), "1");
                } catch (Exception unused2) {
                }
            }
            Unit unit = Unit.a;
        }
    }
}
