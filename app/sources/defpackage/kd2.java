package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kd2 {
    public final sfg a;
    public final ArrayList b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public boolean d;

    public kd2(sfg sfgVar) {
        this.a = sfgVar;
        ld2 ld2Var = ld2.e;
        this.d = false;
    }

    public final int a() {
        return this.c.length - 1;
    }

    public final boolean b() {
        return this.d && ((nd2) this.b.get(a())).b() && !this.c[a()].hasRemaining();
    }

    public final boolean c() {
        return !this.b.isEmpty();
    }

    public final void d(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= a(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ArrayList arrayList = this.b;
                    nd2 nd2Var = (nd2) arrayList.get(i);
                    if (!nd2Var.b()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : nd2.a;
                        long jRemaining = byteBuffer2.remaining();
                        nd2Var.e(byteBuffer2);
                        this.c[i] = nd2Var.c();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < a()) {
                        ((nd2) arrayList.get(i + 1)).g();
                    }
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd2)) {
            return false;
        }
        sfg sfgVar = ((kd2) obj).a;
        sfg sfgVar2 = this.a;
        if (sfgVar2.size() != sfgVar.size()) {
            return false;
        }
        for (int i = 0; i < sfgVar2.size(); i++) {
            if (sfgVar2.get(i) != sfgVar.get(i)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
