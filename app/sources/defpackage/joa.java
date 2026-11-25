package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class joa implements Iterable {
    public final /* synthetic */ byte b;
    public final ArrayList c;

    public joa() {
        this.b = (byte) 1;
        this.c = new ArrayList();
    }

    public boolean d(gt40 gt40Var) {
        ArrayList arrayList = new ArrayList();
        for (zr40 zr40Var : this.c) {
            if (zr40Var.d == gt40Var) {
                arrayList.add(zr40Var);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((zr40) it.next()).e.j();
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.b;
        ArrayList arrayList = this.c;
        switch (b) {
            case 0:
                break;
        }
        return arrayList.iterator();
    }

    public joa(ArrayList arrayList) {
        this.b = (byte) 0;
        this.c = arrayList;
    }
}
