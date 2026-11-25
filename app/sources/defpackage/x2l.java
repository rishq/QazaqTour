package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x2l extends f63 implements Handler.Callback {
    public boolean A;
    public long B;
    public f2l C;
    public long D;
    public final elv u;
    public final g2b v;
    public final Handler w;
    public final t2l x;
    public wgj y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2l(g2b g2bVar, Looper looper) {
        super(5);
        elv elvVar = elv.l;
        this.v = g2bVar;
        this.w = looper == null ? null : new Handler(looper, this);
        this.u = elvVar;
        this.x = new t2l(1);
        this.D = -9223372036854775807L;
    }

    @Override // defpackage.f63
    public final int D(a aVar) {
        if (this.u.R(aVar)) {
            return f63.b(aVar.T == 0 ? 4 : 2, 0, 0, 0);
        }
        return f63.b(0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    public final void H(f2l f2lVar, ArrayList arrayList) {
        int i = 0;
        while (true) {
            e2l[] e2lVarArr = f2lVar.a;
            if (i >= e2lVarArr.length) {
                return;
            }
            a aVarA = e2lVarArr[i].a();
            if (aVarA != null) {
                elv elvVar = this.u;
                if (elvVar.R(aVarA)) {
                    wgj wgjVarL = elvVar.L(aVarA);
                    byte[] bArrC = e2lVarArr[i].c();
                    bArrC.getClass();
                    t2l t2lVar = this.x;
                    t2lVar.g();
                    t2lVar.i(bArrC.length);
                    ByteBuffer byteBuffer = t2lVar.f;
                    String str = va20.a;
                    byteBuffer.put(bArrC);
                    t2lVar.l();
                    f2l f2lVarC = wgjVarL.C(t2lVar);
                    if (f2lVarC != null) {
                        H(f2lVarC, arrayList);
                    }
                } else {
                    arrayList.add(e2lVarArr[i]);
                }
            } else {
                arrayList.add(e2lVarArr[i]);
            }
            i++;
        }
    }

    public final long I(long j) {
        ln1.F(j != -9223372036854775807L);
        ln1.F(this.D != -9223372036854775807L);
        return j - this.D;
    }

    public final void J(f2l f2lVar) {
        g2b g2bVar = this.v;
        m2b m2bVar = g2bVar.b;
        pqk pqkVar = m2bVar.m0;
        q7c q7cVar = m2bVar.m;
        s18 s18VarA = pqkVar.a();
        int i = 0;
        while (true) {
            e2l[] e2lVarArr = f2lVar.a;
            if (i >= e2lVarArr.length) {
                break;
            }
            e2lVarArr[i].b(s18VarA);
            i++;
        }
        m2bVar.m0 = new pqk(s18VarA);
        pqk pqkVarA = m2bVar.a();
        if (!pqkVarA.equals(m2bVar.R)) {
            m2bVar.R = pqkVarA;
            q7cVar.d(14, new au6(g2bVar, (byte) 23));
        }
        q7cVar.d(28, new au6(f2lVar, (byte) 24));
        q7cVar.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            J((f2l) message.obj);
            return true;
        }
        ea20.q();
        return false;
    }

    @Override // defpackage.f63
    public final String k() {
        return "MetadataRenderer";
    }

    @Override // defpackage.f63
    public final boolean m() {
        return this.A;
    }

    @Override // defpackage.f63
    public final boolean o() {
        return true;
    }

    @Override // defpackage.f63
    public final void p() {
        this.C = null;
        this.y = null;
        this.D = -9223372036854775807L;
    }

    @Override // defpackage.f63
    public final void r(long j, boolean z, boolean z2) {
        this.C = null;
        this.z = false;
        this.A = false;
    }

    @Override // defpackage.f63
    public final void w(a[] aVarArr, long j, long j2, ark arkVar) {
        this.y = this.u.L(aVarArr[0]);
        f2l f2lVar = this.C;
        if (f2lVar != null) {
            long j3 = f2lVar.b;
            long j4 = (this.D + j3) - j2;
            if (j3 != j4) {
                f2lVar = new f2l(j4, f2lVar.a);
            }
            this.C = f2lVar;
        }
        this.D = j2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    @Override // defpackage.f63
    public final void z(long j, long j2) {
        int iY;
        f2l f2lVarC;
        ArrayList arrayList;
        boolean z = true;
        while (z) {
            if (!this.z && this.C == null) {
                t2l t2lVar = this.x;
                t2lVar.g();
                anc ancVar = this.d;
                ancVar.c();
                int iY2 = y(ancVar, t2lVar, 5);
                if (iY2 != -3 || t2lVar.e(4)) {
                    if (iY2 != -4 || t2lVar.e(4)) {
                        if (iY2 == -4 || iY2 == -3) {
                            long j3 = this.s;
                            long j4 = j - this.l;
                            if (j3 != -9223372036854775807L && j4 >= j3 - 1000000) {
                                iY = y(ancVar, t2lVar, 0);
                                if (iY == -4) {
                                    if (t2lVar.e(4)) {
                                        this.z = true;
                                    } else if (t2lVar.h >= this.m) {
                                        t2lVar.k = this.B;
                                        t2lVar.l();
                                        wgj wgjVar = this.y;
                                        String str = va20.a;
                                        f2lVarC = wgjVar.C(t2lVar);
                                        if (f2lVarC != null) {
                                            arrayList = new ArrayList(f2lVarC.a.length);
                                            H(f2lVarC, arrayList);
                                            if (!arrayList.isEmpty()) {
                                                this.C = new f2l(I(t2lVar.h), (e2l[]) arrayList.toArray(new e2l[0]));
                                            }
                                        }
                                    }
                                } else if (iY == -5) {
                                    a aVar = (a) ancVar.d;
                                    aVar.getClass();
                                    this.B = aVar.u;
                                }
                            }
                        } else {
                            iY = y(ancVar, t2lVar, 0);
                            if (iY == -4) {
                                if (t2lVar.e(4)) {
                                    this.z = true;
                                } else if (t2lVar.h >= this.m) {
                                    t2lVar.k = this.B;
                                    t2lVar.l();
                                    wgj wgjVar2 = this.y;
                                    String str2 = va20.a;
                                    f2lVarC = wgjVar2.C(t2lVar);
                                    if (f2lVarC != null) {
                                        arrayList = new ArrayList(f2lVarC.a.length);
                                        H(f2lVarC, arrayList);
                                        if (!arrayList.isEmpty()) {
                                            this.C = new f2l(I(t2lVar.h), (e2l[]) arrayList.toArray(new e2l[0]));
                                        }
                                    }
                                }
                            } else if (iY == -5) {
                                a aVar2 = (a) ancVar.d;
                                aVar2.getClass();
                                this.B = aVar2.u;
                            }
                        }
                    } else if (j >= t2lVar.h - 1000000) {
                        iY = y(ancVar, t2lVar, 0);
                        if (iY == -4) {
                            if (t2lVar.e(4)) {
                                this.z = true;
                            } else if (t2lVar.h >= this.m) {
                                t2lVar.k = this.B;
                                t2lVar.l();
                                wgj wgjVar3 = this.y;
                                String str3 = va20.a;
                                f2lVarC = wgjVar3.C(t2lVar);
                                if (f2lVarC != null) {
                                    arrayList = new ArrayList(f2lVarC.a.length);
                                    H(f2lVarC, arrayList);
                                    if (!arrayList.isEmpty()) {
                                        this.C = new f2l(I(t2lVar.h), (e2l[]) arrayList.toArray(new e2l[0]));
                                    }
                                }
                            }
                        } else if (iY == -5) {
                            a aVar3 = (a) ancVar.d;
                            aVar3.getClass();
                            this.B = aVar3.u;
                        }
                    }
                }
            }
            f2l f2lVar = this.C;
            if (f2lVar == null || f2lVar.b > I(j)) {
                z = false;
            } else {
                f2l f2lVar2 = this.C;
                Handler handler = this.w;
                if (handler != null) {
                    handler.obtainMessage(1, f2lVar2).sendToTarget();
                } else {
                    J(f2lVar2);
                }
                this.C = null;
                z = true;
            }
            if (this.z && this.C == null) {
                this.A = true;
            }
        }
    }
}
