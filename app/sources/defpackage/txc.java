package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class txc extends l3 {
    public final ArrayDeque d;
    public final /* synthetic */ vxc e;

    public txc(vxc vxcVar) {
        this.e = vxcVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.d = arrayDeque;
        File file = vxcVar.a;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            arrayDeque.push(new qxc(file));
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // defpackage.l3
    public final void a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.d;
            uxc uxcVar = (uxc) arrayDeque.peek();
            if (uxcVar == null) {
                file = null;
                break;
            }
            File fileA = uxcVar.a();
            if (fileA == null) {
                arrayDeque.pop();
            } else {
                if (fileA.equals(uxcVar.a) || !fileA.isDirectory() || arrayDeque.size() >= this.e.f) {
                    file = fileA;
                    break;
                }
                arrayDeque.push(b(fileA));
            }
        }
        if (file == null) {
            this.b = (byte) 2;
        } else {
            this.c = file;
            this.b = (byte) 1;
        }
    }

    public final oxc b(File file) {
        int i = sxc.a[this.e.b.ordinal()];
        if (i == 1) {
            return new rxc(this, file);
        }
        if (i == 2) {
            return new pxc(this, file);
        }
        k530.a();
        return null;
    }
}
