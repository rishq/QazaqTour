package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j3a {
    public final ArrayList a;

    public j3a(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                break;
            case 2:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public synchronized ArrayList a(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (yn00 yn00Var : this.a) {
            if ((yn00Var.a.isAssignableFrom(cls) && cls2.isAssignableFrom(yn00Var.b)) && !arrayList.contains(yn00Var.b)) {
                arrayList.add(yn00Var.b);
            }
        }
        return arrayList;
    }
}
