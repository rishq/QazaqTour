package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s5d implements zzw {
    public long b;

    public s5d(byte b) {
        switch (b) {
            case 2:
                this.b = System.currentTimeMillis();
                break;
            default:
                this.b = Long.MIN_VALUE;
                break;
        }
    }

    public double a() {
        return b() / 1000.0d;
    }

    public long b() {
        return System.currentTimeMillis() - this.b;
    }

    public long c(ByteBuffer byteBuffer) {
        j140 j140Var;
        i140 i140Var;
        long j = this.b;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            g140 g140Var = new g140(new gp8(byteBufferDuplicate), xr40.c);
            ArrayList arrayList = g140Var.g;
            List nl60Var = arrayList;
            if (g140Var.c != null) {
                nl60Var = arrayList;
                if (g140Var.d != ll60.h) {
                    nl60Var = new nl60(arrayList, g140Var);
                }
            }
            Iterator it = nl60Var.iterator();
            while (true) {
                j140Var = null;
                if (!it.hasNext()) {
                    i140Var = null;
                    break;
                }
                h140 h140Var = (h140) it.next();
                if (h140Var instanceof i140) {
                    i140Var = (i140) h140Var;
                    break;
                }
            }
            ArrayList arrayList2 = i140Var.g;
            List<h140> nl60Var2 = arrayList2;
            if (i140Var.c != null) {
                nl60Var2 = arrayList2;
                if (i140Var.d != ll60.h) {
                    nl60Var2 = new nl60(arrayList2, i140Var);
                }
            }
            for (h140 h140Var2 : nl60Var2) {
                if (h140Var2 instanceof j140) {
                    j140Var = (j140) h140Var2;
                    break;
                }
            }
            long j2 = (j140Var.n * 1000) / j140Var.m;
            this.b = j2;
            return j2;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }

    @Override // defpackage.zzw
    public yzw u() {
        return new phm(this);
    }

    public s5d(vl8 vl8Var) {
        cn1.x(vl8Var);
    }
}
