package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vs40 {
    public final o160 a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public vs40(o160 o160Var) {
        this.a = o160Var;
        jt40 jt40Var = jt40.e;
        this.d = false;
    }

    public final void a() {
        ArrayList arrayList = this.b;
        arrayList.clear();
        this.d = false;
        int i = 0;
        while (true) {
            o160 o160Var = this.a;
            if (i >= o160Var.size()) {
                break;
            }
            ku40 ku40Var = (ku40) o160Var.get(i);
            ku40Var.i();
            if (ku40Var.f()) {
                arrayList.add(ku40Var);
            }
            i++;
        }
        this.c = new ByteBuffer[arrayList.size()];
        for (int i2 = 0; i2 <= d(); i2++) {
            this.c[i2] = ((ku40) arrayList.get(i2)).g();
        }
    }

    public final boolean b() {
        return this.d && ((ku40) this.b.get(d())).h() && !this.c[d()].hasRemaining();
    }

    public final boolean c() {
        return !this.b.isEmpty();
    }

    public final int d() {
        return this.c.length - 1;
    }

    public final void e(ByteBuffer byteBuffer) {
        boolean z;
        do {
            z = false;
            for (int i = 0; i <= d(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    ku40 ku40Var = (ku40) arrayList.get(i);
                    if (!ku40Var.h()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : ku40.a;
                        long jRemaining = byteBuffer2.remaining();
                        ku40Var.a(byteBuffer2);
                        this.c[i] = ku40Var.g();
                        boolean z2 = true;
                        if (jRemaining - ((long) byteBuffer2.remaining()) <= 0 && !this.c[i].hasRemaining()) {
                            z2 = false;
                        }
                        z |= z2;
                    } else if (!this.c[i].hasRemaining() && i < d()) {
                        ((ku40) arrayList.get(i + 1)).k();
                    }
                }
            }
        } while (z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs40)) {
            return false;
        }
        o160 o160Var = ((vs40) obj).a;
        o160 o160Var2 = this.a;
        if (o160Var2.size() != o160Var.size()) {
            return false;
        }
        for (int i = 0; i < o160Var2.size(); i++) {
            if (o160Var2.get(i) != o160Var.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
