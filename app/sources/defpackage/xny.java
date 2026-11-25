package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import androidx.media3.common.a;
import androidx.media3.extractor.text.SubtitleDecoderException;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xny extends f63 implements Handler.Callback {
    public xnx A;
    public znx B;
    public ac4 C;
    public ac4 D;
    public int E;
    public final Handler F;
    public final g2b G;
    public final anc H;
    public boolean I;
    public boolean J;
    public a K;
    public long L;
    public long M;
    public final hw5 u;
    public final ai8 v;
    public t17 w;
    public final ynx x;
    public boolean y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xny(g2b g2bVar, Looper looper) {
        super(3);
        ykg ykgVar = ynx.Q0;
        this.G = g2bVar;
        this.F = looper == null ? null : new Handler(looper, this);
        this.x = ykgVar;
        this.u = new hw5();
        this.v = new ai8(1);
        this.H = new anc((byte) 4);
        this.M = -9223372036854775807L;
        this.L = -9223372036854775807L;
    }

    @Override // defpackage.f63
    public final int D(a aVar) {
        boolean zEquals = Objects.equals(aVar.p, "application/x-media3-cues");
        String str = aVar.p;
        if (!zEquals) {
            ykg ykgVar = (ykg) this.x;
            ykgVar.getClass();
            if (!((ir5) ykgVar.c).i(aVar) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return b4l.l(str) ? f63.b(1, 0, 0, 0) : f63.b(0, 0, 0, 0);
            }
        }
        return f63.b(aVar.T == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void H() {
        boolean z = Objects.equals(this.K.p, "application/cea-608") || Objects.equals(this.K.p, "application/x-mp4-cea-608") || Objects.equals(this.K.p, "application/cea-708");
        String str = this.K.p;
        if (z) {
            return;
        }
        k530.f(mcj.Z("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void I() {
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        K(this.L);
        e07 e07Var = new e07(cqsVar);
        Handler handler = this.F;
        if (handler != null) {
            handler.obtainMessage(1, e07Var).sendToTarget();
        } else {
            M(e07Var);
        }
    }

    public final long J() {
        if (this.E == -1) {
            return Long.MAX_VALUE;
        }
        this.C.getClass();
        if (this.E >= this.C.k()) {
            return Long.MAX_VALUE;
        }
        return this.C.j(this.E);
    }

    public final long K(long j) {
        ln1.F(j != -9223372036854775807L);
        return j - this.l;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    public final void L() {
        xnx pu8Var;
        byte b = 1;
        this.y = true;
        a aVar = this.K;
        aVar.getClass();
        ir5 ir5Var = (ir5) ((ykg) this.x).c;
        String str = aVar.p;
        int i = aVar.P;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    b = !str.equals("application/x-mp4-cea-608") ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals("application/cea-608")) {
                        b = -1;
                    }
                    break;
                case 1566016562:
                    b = !str.equals("application/cea-708") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                    pu8Var = new ub4(str, i);
                    break;
                case 2:
                    pu8Var = new yb4(i, aVar.s);
                    break;
                default:
                    if (ir5Var.i(aVar)) {
                        k530.l(rr4.l("Attempted to create decoder for unsupported MIME type: ", str));
                        return;
                    }
                    kox koxVarH = ir5Var.h(aVar);
                    koxVarH.getClass().getSimpleName().concat("Decoder");
                    pu8Var = new pu8(koxVarH);
                    break;
                    break;
            }
        } else if (ir5Var.i(aVar)) {
            k530.l(rr4.l("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        } else {
            kox koxVarH2 = ir5Var.h(aVar);
            koxVarH2.getClass().getSimpleName().concat("Decoder");
            pu8Var = new pu8(koxVarH2);
        }
        this.A = pu8Var;
        pu8Var.d(this.m);
    }

    public final void M(e07 e07Var) {
        cqs cqsVar = e07Var.a;
        g2b g2bVar = this.G;
        g2bVar.b.m.f(27, new au6(cqsVar, (byte) 25));
        m2b m2bVar = g2bVar.b;
        m2bVar.d0 = e07Var;
        m2bVar.m.f(27, new au6(e07Var, (byte) 22));
    }

    public final void N() {
        this.B = null;
        this.E = -1;
        ac4 ac4Var = this.C;
        if (ac4Var != null) {
            ac4Var.h();
            this.C = null;
        }
        ac4 ac4Var2 = this.D;
        if (ac4Var2 != null) {
            ac4Var2.h();
            this.D = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((e07) message.obj);
            return true;
        }
        ea20.q();
        return false;
    }

    @Override // defpackage.f63
    public final String k() {
        return "TextRenderer";
    }

    @Override // defpackage.f63
    public final boolean m() {
        return this.J;
    }

    @Override // defpackage.f63
    public final boolean o() {
        a aVar = this.K;
        if (aVar != null) {
            if (Objects.equals(aVar.p, "application/x-media3-cues")) {
                t17 t17Var = this.w;
                t17Var.getClass();
                if (t17Var.d(this.L) == Long.MIN_VALUE) {
                    try {
                        rgu rguVar = this.j;
                        rguVar.getClass();
                        rguVar.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.J) {
                    return false;
                }
                if (this.I) {
                    ac4 ac4Var = this.C;
                    long j = this.L;
                    if (ac4Var == null || ac4Var.k() <= 0 || ac4Var.j(ac4Var.k() - 1) <= j) {
                        ac4 ac4Var2 = this.D;
                        long j2 = this.L;
                        if ((ac4Var2 == null || ac4Var2.k() <= 0 || ac4Var2.j(ac4Var2.k() - 1) <= j2) && this.B != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.f63
    public final void p() {
        this.K = null;
        this.M = -9223372036854775807L;
        I();
        this.L = -9223372036854775807L;
        if (this.A != null) {
            N();
            xnx xnxVar = this.A;
            xnxVar.getClass();
            xnxVar.release();
            this.A = null;
            this.z = (byte) 0;
        }
    }

    @Override // defpackage.f63
    public final void r(long j, boolean z, boolean z2) {
        this.L = j;
        t17 t17Var = this.w;
        if (t17Var != null) {
            t17Var.clear();
        }
        I();
        this.I = false;
        this.J = false;
        this.M = -9223372036854775807L;
        a aVar = this.K;
        if (aVar == null || Objects.equals(aVar.p, "application/x-media3-cues")) {
            return;
        }
        if (this.z == 0) {
            N();
            xnx xnxVar = this.A;
            xnxVar.getClass();
            xnxVar.flush();
            xnxVar.d(this.m);
            return;
        }
        N();
        xnx xnxVar2 = this.A;
        xnxVar2.getClass();
        xnxVar2.release();
        this.A = null;
        this.z = (byte) 0;
        L();
    }

    @Override // defpackage.f63
    public final void w(a[] aVarArr, long j, long j2, ark arkVar) {
        a aVar = aVarArr[0];
        this.K = aVar;
        if (Objects.equals(aVar.p, "application/x-media3-cues")) {
            this.w = this.K.Q == 1 ? new d1l() : new ecr();
            return;
        }
        H();
        if (this.A != null) {
            this.z = (byte) 1;
        } else {
            L();
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02be A[Catch: SubtitleDecoderException -> 0x027f, TryCatch #0 {SubtitleDecoderException -> 0x027f, blocks: (B:116:0x0265, B:118:0x0269, B:120:0x026d, B:123:0x027c, B:126:0x0282, B:128:0x0286, B:130:0x0295, B:132:0x029c, B:137:0x02a7, B:139:0x02ad, B:151:0x02d1, B:153:0x02d8, B:155:0x02de, B:161:0x02fe, B:156:0x02e4, B:159:0x02eb, B:146:0x02be, B:148:0x02ca), top: B:167:0x0265 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x02ca A[Catch: SubtitleDecoderException -> 0x027f, TryCatch #0 {SubtitleDecoderException -> 0x027f, blocks: (B:116:0x0265, B:118:0x0269, B:120:0x026d, B:123:0x027c, B:126:0x0282, B:128:0x0286, B:130:0x0295, B:132:0x029c, B:137:0x02a7, B:139:0x02ad, B:151:0x02d1, B:153:0x02d8, B:155:0x02de, B:161:0x02fe, B:156:0x02e4, B:159:0x02eb, B:146:0x02be, B:148:0x02ca), top: B:167:0x0265 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0334 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[LOOP:0: B:42:0x00dd->B:44:0x00e3, LOOP_END] */
    @Override // defpackage.f63
    public final void z(long j, long j2) {
        boolean z;
        long j3;
        long j4;
        boolean z2;
        long j5;
        ai8 ai8Var;
        int iY;
        ArrayList parcelableArrayList;
        oa6 oa6Var;
        nfg nfgVarS;
        if (this.o) {
            long j6 = this.M;
            if (j6 != -9223372036854775807L && j >= j6) {
                N();
                this.J = true;
            }
        }
        if (this.J) {
            return;
        }
        a aVar = this.K;
        aVar.getClass();
        boolean zEquals = Objects.equals(aVar.p, "application/x-media3-cues");
        Handler handler = this.F;
        boolean zA = false;
        zA = false;
        zA = false;
        zA = false;
        zA = false;
        zA = false;
        zA = false;
        anc ancVar = this.H;
        if (zEquals) {
            this.w.getClass();
            if (!this.I && ((iY = y(ancVar, (ai8Var = this.v), 5)) != -3 || ai8Var.e(4))) {
                if (iY != -4 || ai8Var.e(4)) {
                    if (iY == -4 || iY == -3) {
                        long j7 = this.s;
                        long j8 = j - this.l;
                        if (j7 != -9223372036854775807L && j8 >= j7 - 1000000) {
                            if (y(ancVar, ai8Var, 0) == -4) {
                                if (ai8Var.e(4)) {
                                    this.I = true;
                                } else {
                                    ai8Var.l();
                                    ByteBuffer byteBuffer = ai8Var.f;
                                    byteBuffer.getClass();
                                    long j9 = ai8Var.h;
                                    byte[] bArrArray = byteBuffer.array();
                                    int iArrayOffset = byteBuffer.arrayOffset();
                                    int iLimit = byteBuffer.limit();
                                    this.u.getClass();
                                    Parcel parcelObtain = Parcel.obtain();
                                    parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                                    parcelObtain.setDataPosition(0);
                                    Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                                    parcelObtain.recycle();
                                    parcelableArrayList = bundle.getParcelableArrayList("c");
                                    parcelableArrayList.getClass();
                                    oa6Var = new oa6((byte) 19);
                                    nfgVarS = sfg.s();
                                    for (int i = 0; i < parcelableArrayList.size(); i++) {
                                        Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                                        bundle2.getClass();
                                        nfgVarS.b(oa6Var.apply(bundle2));
                                    }
                                    u17 u17Var = new u17(j9, bundle.getLong(DateTokenConverter.CONVERTER_KEY), nfgVarS.g());
                                    ai8Var.g();
                                    zA = this.w.a(u17Var, j);
                                }
                            }
                        }
                    } else if (y(ancVar, ai8Var, 0) == -4) {
                        if (ai8Var.e(4)) {
                            this.I = true;
                        } else {
                            ai8Var.l();
                            ByteBuffer byteBuffer2 = ai8Var.f;
                            byteBuffer2.getClass();
                            long j10 = ai8Var.h;
                            byte[] bArrArray2 = byteBuffer2.array();
                            int iArrayOffset2 = byteBuffer2.arrayOffset();
                            int iLimit2 = byteBuffer2.limit();
                            this.u.getClass();
                            Parcel parcelObtain2 = Parcel.obtain();
                            parcelObtain2.unmarshall(bArrArray2, iArrayOffset2, iLimit2);
                            parcelObtain2.setDataPosition(0);
                            Bundle bundle3 = parcelObtain2.readBundle(Bundle.class.getClassLoader());
                            parcelObtain2.recycle();
                            parcelableArrayList = bundle3.getParcelableArrayList("c");
                            parcelableArrayList.getClass();
                            oa6Var = new oa6((byte) 19);
                            nfgVarS = sfg.s();
                            while (i < parcelableArrayList.size()) {
                                Bundle bundle4 = (Bundle) parcelableArrayList.get(i);
                                bundle4.getClass();
                                nfgVarS.b(oa6Var.apply(bundle4));
                            }
                            u17 u17Var2 = new u17(j10, bundle3.getLong(DateTokenConverter.CONVERTER_KEY), nfgVarS.g());
                            ai8Var.g();
                            zA = this.w.a(u17Var2, j);
                        }
                    }
                } else if (j >= ai8Var.h - 1000000) {
                    if (y(ancVar, ai8Var, 0) == -4) {
                        if (ai8Var.e(4)) {
                            this.I = true;
                        } else {
                            ai8Var.l();
                            ByteBuffer byteBuffer3 = ai8Var.f;
                            byteBuffer3.getClass();
                            long j11 = ai8Var.h;
                            byte[] bArrArray3 = byteBuffer3.array();
                            int iArrayOffset3 = byteBuffer3.arrayOffset();
                            int iLimit3 = byteBuffer3.limit();
                            this.u.getClass();
                            Parcel parcelObtain3 = Parcel.obtain();
                            parcelObtain3.unmarshall(bArrArray3, iArrayOffset3, iLimit3);
                            parcelObtain3.setDataPosition(0);
                            Bundle bundle5 = parcelObtain3.readBundle(Bundle.class.getClassLoader());
                            parcelObtain3.recycle();
                            parcelableArrayList = bundle5.getParcelableArrayList("c");
                            parcelableArrayList.getClass();
                            oa6Var = new oa6((byte) 19);
                            nfgVarS = sfg.s();
                            while (i < parcelableArrayList.size()) {
                                Bundle bundle6 = (Bundle) parcelableArrayList.get(i);
                                bundle6.getClass();
                                nfgVarS.b(oa6Var.apply(bundle6));
                            }
                            u17 u17Var3 = new u17(j11, bundle5.getLong(DateTokenConverter.CONVERTER_KEY), nfgVarS.g());
                            ai8Var.g();
                            zA = this.w.a(u17Var3, j);
                        }
                    }
                }
            }
            long jD = this.w.d(this.L);
            if (jD == Long.MIN_VALUE && this.I && !zA) {
                this.J = true;
            }
            if (jD != Long.MIN_VALUE && jD <= j) {
                zA = true;
            }
            if (zA) {
                sfg sfgVarB = this.w.b(j);
                long jC = this.w.c(j);
                K(jC);
                e07 e07Var = new e07(sfgVarB);
                if (handler != null) {
                    handler.obtainMessage(1, e07Var).sendToTarget();
                } else {
                    M(e07Var);
                }
                this.w.e(jC);
            }
            this.L = j;
            return;
        }
        H();
        this.L = j;
        if (this.D == null) {
            xnx xnxVar = this.A;
            xnxVar.getClass();
            xnxVar.a(j);
            try {
                xnx xnxVar2 = this.A;
                xnxVar2.getClass();
                this.D = (ac4) xnxVar2.b();
            } catch (SubtitleDecoderException e) {
                sm30.u("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.K, e);
                I();
                N();
                xnx xnxVar3 = this.A;
                xnxVar3.getClass();
                xnxVar3.release();
                this.A = null;
                this.z = (byte) 0;
                L();
                return;
            }
        }
        if (this.i != 2) {
            return;
        }
        if (this.C != null) {
            long J = J();
            z = false;
            while (J <= j) {
                this.E++;
                J = J();
                z = true;
            }
        } else {
            z = false;
        }
        ac4 ac4Var = this.D;
        boolean z3 = z;
        if (ac4Var != null) {
            z3 = z;
            if (!ac4Var.e(4)) {
                z3 = z;
                if (ac4Var.d <= j) {
                    ac4 ac4Var2 = this.C;
                    if (ac4Var2 != null) {
                        ac4Var2.h();
                    }
                    this.E = ac4Var.a(j);
                    this.C = ac4Var;
                    this.D = null;
                    z3 = true;
                }
            } else if (!z) {
                z3 = z;
                if (J() == Long.MAX_VALUE) {
                    if (this.z == 2) {
                        N();
                        xnx xnxVar4 = this.A;
                        xnxVar4.getClass();
                        xnxVar4.release();
                        this.A = null;
                        this.z = (byte) 0;
                        L();
                        z3 = z;
                    } else {
                        N();
                        this.J = true;
                        z3 = z;
                    }
                }
            }
        }
        if (z3) {
            this.C.getClass();
            int iA = this.C.a(j);
            if (iA == 0 || this.C.k() == 0) {
                j5 = this.C.d;
            } else {
                ac4 ac4Var3 = this.C;
                j5 = iA == -1 ? ac4Var3.j(ac4Var3.k() - 1) : ac4Var3.j(iA - 1);
            }
            K(j5);
            e07 e07Var2 = new e07(this.C.d(j));
            if (handler != null) {
                handler.obtainMessage(1, e07Var2).sendToTarget();
            } else {
                M(e07Var2);
            }
        }
        if (this.z == 2) {
            return;
        }
        while (!this.I) {
            try {
                znx znxVar = this.B;
                if (znxVar == null) {
                    xnx xnxVar5 = this.A;
                    xnxVar5.getClass();
                    znxVar = (znx) xnxVar5.e();
                    if (znxVar == null) {
                        return;
                    } else {
                        this.B = znxVar;
                    }
                }
                if (this.z == 1) {
                    znxVar.c = 4;
                    xnx xnxVar6 = this.A;
                    xnxVar6.getClass();
                    xnxVar6.c(znxVar);
                    this.B = null;
                    this.z = (byte) 2;
                    return;
                }
                int iY2 = y(ancVar, znxVar, 5);
                if (iY2 == -3 && !znxVar.e(4)) {
                    return;
                }
                int i2 = -4;
                if (iY2 != -4) {
                    if (iY2 != i2 || iY2 == -3) {
                        j3 = this.s;
                        j4 = j - this.l;
                        if (j3 == -9223372036854775807L) {
                            return;
                        }
                        if (j4 < j3 - 1000000) {
                            return;
                        }
                    }
                } else if (znxVar.e(4)) {
                    i2 = -4;
                    if (iY2 != i2) {
                        j3 = this.s;
                        j4 = j - this.l;
                        if (j3 == -9223372036854775807L) {
                            return;
                        }
                        if (j4 < j3 - 1000000) {
                            return;
                        }
                    } else {
                        j3 = this.s;
                        j4 = j - this.l;
                        if (j3 == -9223372036854775807L) {
                            return;
                        }
                        if (j4 < j3 - 1000000) {
                            return;
                        }
                    }
                } else if (j < znxVar.h - 1000000) {
                    return;
                }
                int iY3 = y(ancVar, znxVar, 0);
                if (iY3 == -4) {
                    if (znxVar.e(4)) {
                        this.I = true;
                        this.y = false;
                        z2 = false;
                    } else {
                        a aVar2 = (a) ancVar.d;
                        if (aVar2 == null) {
                            return;
                        }
                        znxVar.k = aVar2.u;
                        znxVar.l();
                        z2 = this.y & (!znxVar.e(1));
                        this.y = z2;
                    }
                    if (!z2) {
                        xnx xnxVar7 = this.A;
                        xnxVar7.getClass();
                        xnxVar7.c(znxVar);
                        this.B = null;
                    }
                } else if (iY3 == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                sm30.u("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.K, e2);
                I();
                N();
                xnx xnxVar8 = this.A;
                xnxVar8.getClass();
                xnxVar8.release();
                this.A = null;
                this.z = (byte) 0;
                L();
                return;
            }
        }
    }
}
