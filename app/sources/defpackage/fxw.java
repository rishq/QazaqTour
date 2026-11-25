package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fxw extends wgj {
    public final lop c = new lop();
    public final xb4 d = new xb4((byte) 1);
    public pvy e;

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    @Override // defpackage.wgj
    public final f2l D(t2l t2lVar, ByteBuffer byteBuffer) {
        e2l gxwVar;
        long j;
        long j2;
        lop lopVar = this.c;
        xb4 xb4Var = this.d;
        pvy pvyVar = this.e;
        if (pvyVar != null) {
            long j3 = t2lVar.k;
            synchronized (pvyVar) {
                j2 = pvyVar.b;
            }
            if (j3 != j2) {
                pvy pvyVar2 = new pvy(t2lVar.h);
                this.e = pvyVar2;
                pvyVar2.a(t2lVar.h - t2lVar.k);
            }
        } else {
            pvy pvyVar3 = new pvy(t2lVar.h);
            this.e = pvyVar3;
            pvyVar3.a(t2lVar.h - t2lVar.k);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        lopVar.K(iLimit, bArrArray);
        xb4Var.k(iLimit, bArrArray);
        xb4Var.o(39);
        long jG = (((long) xb4Var.g(1)) << 32) | ((long) xb4Var.g(32));
        xb4Var.o(20);
        int iG = xb4Var.g(12);
        int iG2 = xb4Var.g(8);
        lopVar.N(14);
        if (iG2 == 0) {
            gxwVar = new gxw();
        } else if (iG2 == 255) {
            long jB = lopVar.B();
            int i = iG - 4;
            lopVar.k(new byte[i], 0, i);
            gxwVar = new p9r((byte) 0, jB, jG);
        } else if (iG2 == 4) {
            int iZ = lopVar.z();
            ArrayList arrayList = new ArrayList(iZ);
            for (int i2 = 0; i2 < iZ; i2++) {
                lopVar.B();
                boolean z = (lopVar.z() & 128) != 0;
                ArrayList arrayList2 = new ArrayList();
                if (!z) {
                    int iZ2 = lopVar.z();
                    boolean z2 = (iZ2 & 64) != 0;
                    boolean z3 = (iZ2 & 32) != 0;
                    if (z2) {
                        lopVar.B();
                    }
                    if (!z2) {
                        int iZ3 = lopVar.z();
                        ArrayList arrayList3 = new ArrayList(iZ3);
                        for (int i3 = 0; i3 < iZ3; i3++) {
                            lopVar.z();
                            lopVar.B();
                            arrayList3.add(new dbu((byte) 2));
                        }
                        arrayList2 = arrayList3;
                    }
                    if (z3) {
                        lopVar.z();
                        lopVar.B();
                    }
                    lopVar.G();
                    lopVar.z();
                    lopVar.z();
                }
                igu iguVar = new igu((byte) 2);
                Collections.unmodifiableList(arrayList2);
                arrayList.add(iguVar);
            }
            gxwVar = new gxw();
            Collections.unmodifiableList(arrayList);
        } else if (iG2 == 5) {
            pvy pvyVar4 = this.e;
            lopVar.B();
            boolean z4 = (lopVar.z() & 128) != 0;
            List list = Collections.EMPTY_LIST;
            if (z4) {
                j = -9223372036854775807L;
            } else {
                int iZ4 = lopVar.z();
                boolean z5 = (iZ4 & 64) != 0;
                boolean z6 = (iZ4 & 32) != 0;
                boolean z7 = (iZ4 & 16) != 0;
                long jD = (!z5 || z7) ? -9223372036854775807L : p9r.d(jG, lopVar);
                if (!z5) {
                    int iZ5 = lopVar.z();
                    ArrayList arrayList4 = new ArrayList(iZ5);
                    for (int i4 = 0; i4 < iZ5; i4++) {
                        lopVar.z();
                        pvyVar4.b(!z7 ? p9r.d(jG, lopVar) : -9223372036854775807L);
                        arrayList4.add(new w5u((byte) 2));
                    }
                    list = arrayList4;
                }
                if (z6) {
                    lopVar.z();
                    lopVar.B();
                }
                lopVar.G();
                lopVar.z();
                lopVar.z();
                j = jD;
            }
            gxwVar = new p9r(j, pvyVar4.b(j), list);
        } else if (iG2 != 6) {
            gxwVar = null;
        } else {
            pvy pvyVar5 = this.e;
            long jD2 = p9r.d(jG, lopVar);
            gxwVar = new p9r((byte) 2, jD2, pvyVar5.b(jD2));
        }
        return gxwVar == null ? new f2l(new e2l[0]) : new f2l(gxwVar);
    }
}
