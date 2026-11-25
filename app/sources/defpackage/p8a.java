package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p8a implements Runnable {
    public final ArrayList b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public p8a(List list, int i, Throwable th) {
        oo3.C(list, "initCallbacks cannot be null");
        this.b = new ArrayList(list);
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        if (this.c != 1) {
            while (i < size) {
                ((o8a) arrayList.get(i)).a();
                i++;
            }
        } else {
            while (i < size) {
                ((o8a) arrayList.get(i)).b();
                i++;
            }
        }
    }
}
