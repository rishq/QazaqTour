package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.SizeBasedTriggeringPolicy;
import com.google.android.gms.internal.ads.zzaz;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jw30 implements cs30, rs30 {
    public int A;
    public final jx30 a;
    public final byte b;
    public final rd50 c;
    public final rd50 d;
    public final rd50 e;
    public final rd50 f;
    public final ArrayDeque g;
    public final sw30 h;
    public final ArrayList i;
    public g260 j;
    public int k;
    public int l;
    public long m;
    public int n;
    public rd50 o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public es30 v;
    public iw30[] w;
    public long[][] x;
    public int y;
    public long z;

    /* JADX WARN: Multi-variable type inference failed */
    public jw30(jx30 jx30Var, int i) {
        this.a = jx30Var;
        this.b = i;
        m160 m160Var = o160.c;
        this.j = g260.f;
        this.k = 0;
        this.h = new sw30();
        this.i = new ArrayList();
        this.f = new rd50(16);
        this.g = new ArrayDeque();
        this.c = new rd50(cm60.s);
        this.d = new rd50(6);
        this.e = new rd50();
        this.p = -1;
        this.v = es30.n1;
        this.w = new iw30[0];
    }

    public final void a() {
        this.k = 0;
        this.n = 0;
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.z;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0360 A[Catch: all -> 0x01d0, TryCatch #0 {all -> 0x01d0, blocks: (B:73:0x01b4, B:75:0x01c0, B:80:0x01d3, B:84:0x01e0, B:87:0x01ec, B:90:0x01f8, B:93:0x0207, B:96:0x0213, B:98:0x0220, B:106:0x023d, B:107:0x024d, B:109:0x0264, B:112:0x0274, B:115:0x0280, B:118:0x028c, B:121:0x0298, B:124:0x02a4, B:127:0x02b0, B:130:0x02bc, B:133:0x02ca, B:136:0x02d7, B:139:0x02e3, B:143:0x02f5, B:145:0x02f9, B:147:0x030a, B:149:0x0313, B:151:0x031c, B:158:0x032d, B:165:0x033d, B:205:0x0402, B:167:0x0359, B:169:0x0360, B:171:0x036d, B:172:0x0384, B:186:0x03b5, B:189:0x03c1, B:192:0x03cd, B:195:0x03d9, B:198:0x03e5, B:201:0x03f1, B:204:0x03fb, B:206:0x040e, B:207:0x0415), top: B:378:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x036d A[Catch: all -> 0x01d0, TryCatch #0 {all -> 0x01d0, blocks: (B:73:0x01b4, B:75:0x01c0, B:80:0x01d3, B:84:0x01e0, B:87:0x01ec, B:90:0x01f8, B:93:0x0207, B:96:0x0213, B:98:0x0220, B:106:0x023d, B:107:0x024d, B:109:0x0264, B:112:0x0274, B:115:0x0280, B:118:0x028c, B:121:0x0298, B:124:0x02a4, B:127:0x02b0, B:130:0x02bc, B:133:0x02ca, B:136:0x02d7, B:139:0x02e3, B:143:0x02f5, B:145:0x02f9, B:147:0x030a, B:149:0x0313, B:151:0x031c, B:158:0x032d, B:165:0x033d, B:205:0x0402, B:167:0x0359, B:169:0x0360, B:171:0x036d, B:172:0x0384, B:186:0x03b5, B:189:0x03c1, B:192:0x03cd, B:195:0x03d9, B:198:0x03e5, B:201:0x03f1, B:204:0x03fb, B:206:0x040e, B:207:0x0415), top: B:378:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0384 A[Catch: all -> 0x01d0, TryCatch #0 {all -> 0x01d0, blocks: (B:73:0x01b4, B:75:0x01c0, B:80:0x01d3, B:84:0x01e0, B:87:0x01ec, B:90:0x01f8, B:93:0x0207, B:96:0x0213, B:98:0x0220, B:106:0x023d, B:107:0x024d, B:109:0x0264, B:112:0x0274, B:115:0x0280, B:118:0x028c, B:121:0x0298, B:124:0x02a4, B:127:0x02b0, B:130:0x02bc, B:133:0x02ca, B:136:0x02d7, B:139:0x02e3, B:143:0x02f5, B:145:0x02f9, B:147:0x030a, B:149:0x0313, B:151:0x031c, B:158:0x032d, B:165:0x033d, B:205:0x0402, B:167:0x0359, B:169:0x0360, B:171:0x036d, B:172:0x0384, B:186:0x03b5, B:189:0x03c1, B:192:0x03cd, B:195:0x03d9, B:198:0x03e5, B:201:0x03f1, B:204:0x03fb, B:206:0x040e, B:207:0x0415), top: B:378:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0396  */
    /* JADX WARN: Code duplicated, block: B:176:0x039e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0415 A[Catch: all -> 0x01d0, TRY_LEAVE, TryCatch #0 {all -> 0x01d0, blocks: (B:73:0x01b4, B:75:0x01c0, B:80:0x01d3, B:84:0x01e0, B:87:0x01ec, B:90:0x01f8, B:93:0x0207, B:96:0x0213, B:98:0x0220, B:106:0x023d, B:107:0x024d, B:109:0x0264, B:112:0x0274, B:115:0x0280, B:118:0x028c, B:121:0x0298, B:124:0x02a4, B:127:0x02b0, B:130:0x02bc, B:133:0x02ca, B:136:0x02d7, B:139:0x02e3, B:143:0x02f5, B:145:0x02f9, B:147:0x030a, B:149:0x0313, B:151:0x031c, B:158:0x032d, B:165:0x033d, B:205:0x0402, B:167:0x0359, B:169:0x0360, B:171:0x036d, B:172:0x0384, B:186:0x03b5, B:189:0x03c1, B:192:0x03cd, B:195:0x03d9, B:198:0x03e5, B:201:0x03f1, B:204:0x03fb, B:206:0x040e, B:207:0x0415), top: B:378:0x01b4 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x0420  */
    /* JADX WARN: Code duplicated, block: B:217:0x044d A[EDGE_INSN: B:217:0x044d->B:220:0x047b BREAK  A[LOOP:5: B:59:0x0162->B:218:0x0453]] */
    /* JADX WARN: Code duplicated, block: B:218:0x0453 A[LOOP:5: B:59:0x0162->B:218:0x0453, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x0487  */
    /* JADX WARN: Code duplicated, block: B:223:0x0498  */
    /* JADX WARN: Code duplicated, block: B:226:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:230:0x04b5 A[EDGE_INSN: B:230:0x04b5->B:268:0x0544 BREAK  A[LOOP:8: B:224:0x04a0->B:266:0x0531]] */
    /* JADX WARN: Code duplicated, block: B:231:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:234:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:236:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:237:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:239:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:243:0x04df  */
    /* JADX WARN: Code duplicated, block: B:245:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:247:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:248:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:251:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:253:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:256:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:262:0x0517  */
    /* JADX WARN: Code duplicated, block: B:265:0x051e A[EDGE_INSN: B:265:0x051e->B:268:0x0544 BREAK  A[LOOP:8: B:224:0x04a0->B:266:0x0531]] */
    /* JADX WARN: Code duplicated, block: B:266:0x0531 A[LOOP:8: B:224:0x04a0->B:266:0x0531, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:270:0x054a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0554  */
    /* JADX WARN: Code duplicated, block: B:279:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:283:0x0614  */
    /* JADX WARN: Code duplicated, block: B:285:0x061e  */
    /* JADX WARN: Code duplicated, block: B:286:0x0631  */
    /* JADX WARN: Code duplicated, block: B:289:0x0655  */
    /* JADX WARN: Code duplicated, block: B:292:0x066c  */
    /* JADX WARN: Code duplicated, block: B:293:0x066f  */
    /* JADX WARN: Code duplicated, block: B:296:0x067b  */
    /* JADX WARN: Code duplicated, block: B:298:0x0687  */
    /* JADX WARN: Code duplicated, block: B:300:0x068a  */
    /* JADX WARN: Code duplicated, block: B:301:0x068c  */
    /* JADX WARN: Code duplicated, block: B:312:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:321:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:322:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:325:0x06de  */
    /* JADX WARN: Code duplicated, block: B:328:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:330:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:332:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:334:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:335:0x0705  */
    /* JADX WARN: Code duplicated, block: B:336:0x0708  */
    /* JADX WARN: Code duplicated, block: B:340:0x071a A[LOOP:12: B:339:0x0718->B:340:0x071a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:343:0x0728  */
    /* JADX WARN: Code duplicated, block: B:353:0x0774 A[LOOP:13: B:351:0x0771->B:353:0x0774, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x0794  */
    /* JADX WARN: Code duplicated, block: B:360:0x079f  */
    /* JADX WARN: Code duplicated, block: B:362:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:364:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:401:0x05a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x046e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x0439 A[EDGE_INSN: B:404:0x0439->B:214:0x0439 BREAK  A[LOOP:6: B:64:0x017f->B:211:0x0423], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x053e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x04b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x04d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x0755 A[EDGE_INSN: B:416:0x0755->B:350:0x0755 BREAK  A[LOOP:10: B:281:0x060c->B:349:0x074a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:419:0x0716 A[EDGE_INSN: B:419:0x0716->B:338:0x0716 BREAK  A[LOOP:11: B:326:0x06df->B:337:0x0713], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:421:0x0713 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x07cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x07c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x07ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x07ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0116  */
    /* JADX WARN: Code duplicated, block: B:47:0x0118  */
    /* JADX WARN: Code duplicated, block: B:50:0x0127  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0148  */
    /* JADX WARN: Code duplicated, block: B:57:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ac  */
    public final void d(long j) {
        int i;
        f440 f440Var;
        ArrayList arrayList;
        boolean z;
        is30 is30Var;
        ok50 ok50VarH;
        ArrayDeque arrayDeque;
        f440 f440Var2;
        boolean z2;
        ArrayList arrayList2;
        char c;
        f440 f440Var3;
        f440 f440Var4;
        char c2;
        ArrayList arrayListD;
        String strV;
        int i2;
        int i3;
        long j2;
        int size;
        long j3;
        iw30[] iw30VarArr;
        long[][] jArr;
        int[] iArr;
        long[] jArr2;
        boolean[] zArr;
        int i4;
        int i5;
        long j4;
        int i6;
        int i7;
        long[] jArr3;
        vw30 vw30Var;
        int i8;
        long j5;
        vw30 vw30Var2;
        int i9;
        r670 r670Var;
        long j6;
        int i10;
        boolean zEquals;
        int i11;
        int i12;
        r570 r570Var;
        ArrayList arrayList3;
        f440 f440Var5;
        f440[] f440VarArr;
        f440 f440Var6;
        f440 f440Var7;
        int i13;
        char c3;
        ArrayList arrayList4;
        int i14;
        s340[] s340VarArr;
        s340 s340Var;
        pj50 pj50Var;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        rd50 rd50Var;
        f440 f440Var8;
        int i20;
        int iO;
        int iO2;
        ArrayDeque arrayDeque2;
        f440 f440Var9;
        boolean z3;
        ArrayList arrayList5;
        f440 f440Var10;
        f440 f440VarB;
        int i21;
        f440 f440Var11;
        int iO3;
        int i22;
        int i23;
        int i24;
        int iU;
        int iO4;
        int iT;
        int iT2;
        int i25;
        int i26;
        f440 f440Var12;
        int iO5;
        ArrayList arrayList6;
        int i27;
        int iO6;
        int i28;
        int i29;
        pu30 pu30VarI0;
        int iO7;
        char c4;
        int i30;
        String str;
        pj50 pj50Var2;
        while (true) {
            ArrayDeque arrayDeque3 = this.g;
            if (arrayDeque3.isEmpty() || ((ek50) arrayDeque3.peek()).d != j) {
                break;
            }
            ek50 ek50Var = (ek50) arrayDeque3.pop();
            if (ek50Var.c == 1836019574) {
                int i31 = 1835365473;
                ek50 ek50VarG = ek50Var.g(1835365473);
                new ArrayList();
                int i32 = 1684108385;
                int i33 = 8;
                if (ek50VarG != null) {
                    byte[] bArr = cw30.a;
                    ok50 ok50VarH2 = ek50VarG.h(1751411826);
                    i = -1;
                    ok50 ok50VarH3 = ek50VarG.h(1801812339);
                    ok50 ok50VarH4 = ek50VarG.h(1768715124);
                    if (ok50VarH2 != null && ok50VarH3 != null && ok50VarH4 != null) {
                        rd50 rd50Var2 = ok50VarH2.d;
                        rd50Var2.j(16);
                        if (rd50Var2.o() == 1835299937) {
                            rd50 rd50Var3 = ok50VarH3.d;
                            rd50Var3.j(12);
                            int iO8 = rd50Var3.o();
                            String[] strArr = new String[iO8];
                            for (int i34 = 0; i34 < iO8; i34++) {
                                int iO9 = rd50Var3.o();
                                rd50Var3.k(4);
                                strArr[i34] = rd50Var3.b(iO9 - 8, StandardCharsets.UTF_8);
                            }
                            rd50 rd50Var4 = ok50VarH4.d;
                            rd50Var4.j(8);
                            ArrayList arrayList7 = new ArrayList();
                            while (rd50Var4.n() > 8) {
                                int iO10 = rd50Var4.o() + rd50Var4.b;
                                int iO11 = rd50Var4.o() - 1;
                                if (iO11 < 0 || iO11 >= iO8) {
                                    n830.i(iO11, "Skipped metadata with unknown key index: ", "BoxParsers");
                                } else {
                                    String str2 = strArr[iO11];
                                    while (true) {
                                        int i35 = rd50Var4.b;
                                        if (i35 >= iO10) {
                                            pj50Var2 = null;
                                            break;
                                        }
                                        int iO12 = rd50Var4.o();
                                        if (rd50Var4.o() == i32) {
                                            int iO13 = rd50Var4.o();
                                            int iO14 = rd50Var4.o();
                                            int i36 = iO12 - 16;
                                            byte[] bArr2 = new byte[i36];
                                            rd50Var4.f(bArr2, 0, i36);
                                            pj50Var2 = new pj50(str2, bArr2, iO14, iO13);
                                            break;
                                        }
                                        rd50Var4.j(i35 + iO12);
                                        i32 = 1684108385;
                                    }
                                    if (pj50Var2 != null) {
                                        arrayList7.add(pj50Var2);
                                    }
                                }
                                rd50Var4.j(iO10);
                                i32 = 1684108385;
                            }
                            f440Var = arrayList7.isEmpty() ? null : new f440(arrayList7);
                        }
                    }
                    arrayList = new ArrayList();
                    if (this.A == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    is30Var = new is30();
                    ok50VarH = ek50Var.h(1969517665);
                    if (ok50VarH != null) {
                        byte[] bArr3 = cw30.a;
                        rd50Var = ok50VarH.d;
                        rd50Var.j(8);
                        f440Var8 = new f440(new s340[0]);
                        while (rd50Var.n() >= i33) {
                            i20 = rd50Var.b;
                            iO = rd50Var.o() + i20;
                            iO2 = rd50Var.o();
                            if (iO2 == i31) {
                                rd50Var.j(i20);
                                rd50Var.k(i33);
                                i25 = rd50Var.b;
                                rd50Var.k(4);
                                if (rd50Var.o() != 1751411826) {
                                    i25 += 4;
                                }
                                rd50Var.j(i25);
                                while (true) {
                                    i26 = rd50Var.b;
                                    if (i26 < iO) {
                                        iO5 = rd50Var.o() + i26;
                                        if (rd50Var.o() == 1768715124) {
                                            rd50Var.j(i26);
                                            rd50Var.k(i33);
                                            arrayList6 = new ArrayList();
                                            while (true) {
                                                i27 = rd50Var.b;
                                                if (i27 < iO5) {
                                                    break;
                                                }
                                                int iO15 = rd50Var.o() + i27;
                                                iO6 = rd50Var.o();
                                                ArrayDeque arrayDeque4 = arrayDeque3;
                                                i28 = (iO6 >> 24) & 255;
                                                boolean z4 = z;
                                                ArrayList arrayList8 = arrayList;
                                                f440 f440Var13 = f440Var;
                                                if (i28 != 169 || i28 == 253) {
                                                    i29 = iO6 & 16777215;
                                                    if (i29 == 6516084) {
                                                        iO7 = rd50Var.o();
                                                        if (rd50Var.o() == 1684108385) {
                                                            rd50Var.k(8);
                                                            String strA = rd50Var.a(iO7 - 16);
                                                            pu30VarI0 = new nu30("und", strA, strA);
                                                        } else {
                                                            uwm.T("MetadataUtil", "Failed to parse comment attribute: ".concat(gm3.f(iO6)));
                                                            pu30VarI0 = null;
                                                        }
                                                    } else if (i29 != 7233901 || i29 == 7631467) {
                                                        pu30VarI0 = f6j.i0(iO6, "TIT2", rd50Var);
                                                    } else if (i29 == 6516589 || i29 == 7828084) {
                                                        pu30VarI0 = f6j.i0(iO6, "TCOM", rd50Var);
                                                    } else if (i29 == 6578553) {
                                                        pu30VarI0 = f6j.i0(iO6, "TDRC", rd50Var);
                                                    } else if (i29 == 4280916) {
                                                        pu30VarI0 = f6j.i0(iO6, "TPE1", rd50Var);
                                                    } else if (i29 == 7630703) {
                                                        pu30VarI0 = f6j.i0(iO6, "TSSE", rd50Var);
                                                    } else if (i29 == 6384738) {
                                                        pu30VarI0 = f6j.i0(iO6, "TALB", rd50Var);
                                                    } else if (i29 == 7108978) {
                                                        pu30VarI0 = f6j.i0(iO6, "USLT", rd50Var);
                                                    } else if (i29 == 6776174) {
                                                        pu30VarI0 = f6j.i0(iO6, "TCON", rd50Var);
                                                    } else if (i29 == 6779504) {
                                                        pu30VarI0 = f6j.i0(iO6, "TIT1", rd50Var);
                                                    } else {
                                                        uwm.P("MetadataUtil", "Skipped unknown metadata entry: ".concat(gm3.f(iO6)));
                                                        pu30VarI0 = null;
                                                    }
                                                } else if (iO6 == 1735291493) {
                                                    try {
                                                        String strA2 = qu30.a(f6j.f0(rd50Var) - 1);
                                                        if (strA2 != null) {
                                                            pu30VarI0 = new uu30("TCON", null, o160.v(strA2));
                                                        } else {
                                                            uwm.T("MetadataUtil", "Failed to parse standard genre code");
                                                            pu30VarI0 = null;
                                                        }
                                                    } catch (Throwable th) {
                                                        rd50Var.j(iO15);
                                                        throw th;
                                                    }
                                                } else if (iO6 == 1684632427) {
                                                    pu30VarI0 = f6j.h0(1684632427, "TPOS", rd50Var);
                                                } else if (iO6 == 1953655662) {
                                                    pu30VarI0 = f6j.h0(1953655662, "TRCK", rd50Var);
                                                } else if (iO6 == 1953329263) {
                                                    pu30VarI0 = f6j.g0(1953329263, "TBPM", rd50Var, true, false);
                                                } else if (iO6 == 1668311404) {
                                                    pu30VarI0 = f6j.g0(1668311404, "TCMP", rd50Var, true, true);
                                                } else if (iO6 == 1668249202) {
                                                    int iO16 = rd50Var.o();
                                                    if (rd50Var.o() == 1684108385) {
                                                        int iO17 = rd50Var.o() & 16777215;
                                                        if (iO17 == 13) {
                                                            i30 = iO17;
                                                            str = "image/jpeg";
                                                        } else {
                                                            i30 = 14;
                                                            if (iO17 == 14) {
                                                                str = "image/png";
                                                            } else {
                                                                i30 = iO17;
                                                                str = null;
                                                            }
                                                        }
                                                        if (str == null) {
                                                            uwm.T("MetadataUtil", "Unrecognized cover art flags: " + i30);
                                                            pu30VarI0 = null;
                                                        } else {
                                                            rd50Var.k(4);
                                                            int i37 = iO16 - 16;
                                                            byte[] bArr4 = new byte[i37];
                                                            rd50Var.f(bArr4, 0, i37);
                                                            c4 = 3;
                                                            pu30VarI0 = new ju30(3, str, null, bArr4);
                                                        }
                                                    } else {
                                                        c4 = 3;
                                                        uwm.T("MetadataUtil", "Failed to parse cover art attribute");
                                                        pu30VarI0 = null;
                                                    }
                                                } else {
                                                    c4 = 3;
                                                    if (iO6 == 1631670868) {
                                                        pu30VarI0 = f6j.i0(1631670868, "TPE2", rd50Var);
                                                    } else if (iO6 == 1936682605) {
                                                        pu30VarI0 = f6j.i0(1936682605, "TSOT", rd50Var);
                                                    } else if (iO6 == 1936679276) {
                                                        pu30VarI0 = f6j.i0(1936679276, "TSOA", rd50Var);
                                                    } else if (iO6 == 1936679282) {
                                                        pu30VarI0 = f6j.i0(1936679282, "TSOP", rd50Var);
                                                    } else if (iO6 == 1936679265) {
                                                        pu30VarI0 = f6j.i0(1936679265, "TSO2", rd50Var);
                                                    } else if (iO6 == 1936679791) {
                                                        pu30VarI0 = f6j.i0(1936679791, "TSOC", rd50Var);
                                                    } else if (iO6 == 1920233063) {
                                                        pu30VarI0 = f6j.g0(1920233063, "ITUNESADVISORY", rd50Var, false, false);
                                                    } else if (iO6 == 1885823344) {
                                                        pu30VarI0 = f6j.g0(1885823344, "ITUNESGAPLESS", rd50Var, false, true);
                                                    } else if (iO6 == 1936683886) {
                                                        pu30VarI0 = f6j.i0(1936683886, "TVSHOWSORT", rd50Var);
                                                    } else if (iO6 == 1953919848) {
                                                        pu30VarI0 = f6j.i0(1953919848, "TVSHOW", rd50Var);
                                                    } else if (iO6 == 757935405) {
                                                        String strA3 = null;
                                                        String strA4 = null;
                                                        int i38 = i;
                                                        int i39 = i38;
                                                        while (true) {
                                                            int i40 = rd50Var.b;
                                                            if (i40 >= iO15) {
                                                                break;
                                                            }
                                                            int iO18 = rd50Var.o();
                                                            int iO19 = rd50Var.o();
                                                            rd50Var.k(4);
                                                            if (iO19 == 1835360622) {
                                                                strA4 = rd50Var.a(iO18 - 12);
                                                            } else {
                                                                int i41 = iO18 - 12;
                                                                int i42 = i39;
                                                                if (iO19 == 1851878757) {
                                                                    strA3 = rd50Var.a(i41);
                                                                } else {
                                                                    if (iO19 == 1684108385) {
                                                                        i42 = iO18;
                                                                    }
                                                                    if (iO19 == 1684108385) {
                                                                        i38 = i40;
                                                                    }
                                                                    rd50Var.k(i41);
                                                                }
                                                                i39 = i42;
                                                            }
                                                        }
                                                        int i43 = i39;
                                                        if (strA4 == null || strA3 == null || i38 == i) {
                                                            pu30VarI0 = null;
                                                        } else {
                                                            rd50Var.j(i38);
                                                            rd50Var.k(16);
                                                            pu30VarI0 = new ru30(strA4, strA3, rd50Var.a(i43 - 16));
                                                        }
                                                    } else {
                                                        uwm.P("MetadataUtil", "Skipped unknown metadata entry: ".concat(gm3.f(iO6)));
                                                        pu30VarI0 = null;
                                                    }
                                                }
                                                rd50Var.j(iO15);
                                                if (pu30VarI0 != null) {
                                                    arrayList6.add(pu30VarI0);
                                                }
                                                arrayDeque3 = arrayDeque4;
                                                z = z4;
                                                arrayList = arrayList8;
                                                f440Var = f440Var13;
                                                i = -1;
                                            }
                                            arrayDeque2 = arrayDeque3;
                                            f440Var9 = f440Var;
                                            z3 = z;
                                            arrayList5 = arrayList;
                                            if (arrayList6.isEmpty()) {
                                                f440Var12 = new f440(arrayList6);
                                                break;
                                            }
                                            break;
                                        }
                                        rd50Var.j(iO5);
                                        arrayDeque3 = arrayDeque3;
                                        i33 = 8;
                                        i = -1;
                                    } else {
                                        arrayDeque2 = arrayDeque3;
                                        f440Var9 = f440Var;
                                        z3 = z;
                                        arrayList5 = arrayList;
                                    }
                                    f440Var12 = null;
                                    break;
                                }
                                f440Var8 = f440Var8.b(f440Var12);
                            } else {
                                arrayDeque2 = arrayDeque3;
                                f440Var9 = f440Var;
                                z3 = z;
                                arrayList5 = arrayList;
                                if (iO2 == 1936553057) {
                                    rd50Var.j(i20);
                                    rd50Var.k(12);
                                    while (true) {
                                        i21 = rd50Var.b;
                                        if (i21 < iO) {
                                            iO3 = rd50Var.o();
                                            if (rd50Var.o() == 1935766900) {
                                                if (iO3 < 16) {
                                                    rd50Var.k(4);
                                                    i22 = -1;
                                                    i24 = 0;
                                                    for (i23 = 0; i23 < 2; i23++) {
                                                        iT = rd50Var.t();
                                                        iT2 = rd50Var.t();
                                                        if (iT == 0) {
                                                            i22 = iT2;
                                                        } else if (iT == 1) {
                                                            i24 = iT2;
                                                        }
                                                    }
                                                    if (i22 == 12) {
                                                        iU = 240;
                                                    } else if (i22 == 13) {
                                                        iU = SyslogConstants.LOG_CLOCK;
                                                    } else {
                                                        if (i22 == 21) {
                                                            if (rd50Var.n() < 8) {
                                                                if (rd50Var.b + 8 > iO) {
                                                                    iO4 = rd50Var.o();
                                                                    int iO20 = rd50Var.o();
                                                                    if (iO4 < 12 && iO20 == 1936877170) {
                                                                        iU = rd50Var.u();
                                                                    }
                                                                }
                                                                if (iU == -2147483647) {
                                                                    f440Var11 = new f440(new jv30(i24, iU));
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                            iU = -2147483647;
                                                            if (iU == -2147483647) {
                                                                f440Var11 = new f440(new jv30(i24, iU));
                                                                break;
                                                            }
                                                            break;
                                                        }
                                                        iU = -2147483647;
                                                    }
                                                    if (iU == -2147483647) {
                                                        f440Var11 = new f440(new jv30(i24, iU));
                                                        break;
                                                    }
                                                    break;
                                                }
                                                f440Var11 = null;
                                                break;
                                            }
                                            rd50Var.j(i21 + iO3);
                                        }
                                        f440Var11 = null;
                                        break;
                                    }
                                    f440VarB = f440Var8.b(f440Var11);
                                } else if (iO2 == -1451722374) {
                                    short sD = rd50Var.d();
                                    rd50Var.k(2);
                                    String strB = rd50Var.b(sD, StandardCharsets.UTF_8);
                                    int iMax = Math.max(strB.lastIndexOf(43), strB.lastIndexOf(45));
                                    try {
                                        f440Var10 = new f440(new nl50(Float.parseFloat(strB.substring(0, iMax)), Float.parseFloat(strB.substring(iMax, strB.length() - 1))));
                                    } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                        f440Var10 = null;
                                    }
                                    f440VarB = f440Var8.b(f440Var10);
                                }
                                f440Var8 = f440VarB;
                            }
                            rd50Var.j(iO);
                            arrayDeque3 = arrayDeque2;
                            z = z3;
                            arrayList = arrayList5;
                            f440Var = f440Var9;
                            i31 = 1835365473;
                            i33 = 8;
                            i = -1;
                        }
                        arrayDeque = arrayDeque3;
                        f440Var2 = f440Var;
                        z2 = z;
                        arrayList2 = arrayList;
                        c = 3;
                        is30Var.a(f440Var8);
                        f440Var3 = f440Var8;
                    } else {
                        arrayDeque = arrayDeque3;
                        f440Var2 = f440Var;
                        z2 = z;
                        arrayList2 = arrayList;
                        c = 3;
                        f440Var3 = null;
                    }
                    ok50 ok50VarH5 = ek50Var.h(1836476516);
                    ok50VarH5.getClass();
                    f440Var4 = new f440(cw30.b(ok50VarH5.d));
                    c2 = c;
                    arrayListD = cw30.d(ek50Var, is30Var, -9223372036854775807L, null, false, z2, new ew30((byte) 1));
                    strV = s7j.V(arrayListD);
                    i2 = 0;
                    i3 = 0;
                    j2 = -9223372036854775807L;
                    size = -1;
                    while (true) {
                        j3 = 0;
                        if (i2 < arrayListD.size()) {
                            break;
                        }
                        vw30Var2 = (vw30) arrayListD.get(i2);
                        if (vw30Var2.b == 0) {
                            i10 = i2;
                            c3 = c2;
                            arrayList4 = arrayList2;
                            f440Var7 = f440Var2;
                        } else {
                            tw30 tw30Var = vw30Var2.a;
                            es30 es30Var = this.v;
                            int i44 = i3 + 1;
                            i9 = tw30Var.b;
                            r670Var = tw30Var.g;
                            xs30 xs30VarV = es30Var.v(i3, i9);
                            iw30 iw30Var = new iw30(tw30Var, vw30Var2, xs30VarV);
                            int i45 = i2;
                            j6 = tw30Var.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = vw30Var2.h;
                            }
                            xs30VarV.getClass();
                            long jMax = Math.max(j2, j6);
                            i10 = i45;
                            zEquals = "audio/true-hd".equals(r670Var.m);
                            i11 = vw30Var2.e;
                            if (zEquals) {
                                i12 = i11 * 16;
                            } else {
                                i12 = i11 + 30;
                            }
                            r570Var = new r570(r670Var);
                            r570Var.m = i12;
                            if (i9 == 2) {
                                i17 = r670Var.f;
                                if ((this.b & 8) != 0) {
                                    if (size == -1) {
                                        i19 = 1;
                                    } else {
                                        i19 = 2;
                                    }
                                    i17 |= i19;
                                }
                                if (r670Var.v == -1.0f && j6 > 0 && (i18 = vw30Var2.b) > 0) {
                                    r570Var.u = i18 / (j6 / 1000000.0f);
                                }
                                r570Var.f = i17;
                            }
                            if (i9 == 1 && (i15 = is30Var.a) != -1 && (i16 = is30Var.b) != -1) {
                                r570Var.E = i15;
                                r570Var.F = i16;
                            }
                            arrayList3 = this.i;
                            if (arrayList3.isEmpty()) {
                                f440Var5 = null;
                            } else {
                                f440Var5 = new f440(arrayList3);
                            }
                            f440VarArr = new f440[]{f440Var5, f440Var3, f440Var4};
                            f440Var6 = new f440(new s340[0]);
                            f440Var7 = f440Var2;
                            if (f440Var2 != null) {
                                i14 = 0;
                                while (true) {
                                    s340VarArr = f440Var7.a;
                                    if (i14 < s340VarArr.length) {
                                        break;
                                    }
                                    s340Var = s340VarArr[i14];
                                    if (s340Var instanceof pj50) {
                                        pj50Var = (pj50) s340Var;
                                        if (pj50Var.a.equals("com.android.capture.fps")) {
                                            f440Var6 = f440Var6.a(pj50Var);
                                        } else if (i9 == 2) {
                                            f440Var6 = f440Var6.a(pj50Var);
                                        }
                                    }
                                    i14++;
                                }
                            }
                            c3 = 3;
                            for (i13 = 0; i13 < 3; i13++) {
                                f440Var6 = f440Var6.b(f440VarArr[i13]);
                            }
                            if (f440Var6.a.length > 0) {
                                r570Var.j = f440Var6;
                            }
                            r570Var.a(strV);
                            iw30Var.c.f(new r670(r570Var));
                            if (i9 == 2 && size == -1) {
                                size = arrayList2.size();
                            }
                            arrayList4 = arrayList2;
                            arrayList4.add(iw30Var);
                            i3 = i44;
                            j2 = jMax;
                        }
                        i2 = i10 + 1;
                        arrayList2 = arrayList4;
                        f440Var2 = f440Var7;
                        c2 = c3;
                        arrayListD = arrayListD;
                    }
                    this.y = size;
                    this.z = j2;
                    iw30VarArr = (iw30[]) arrayList2.toArray(new iw30[0]);
                    this.w = iw30VarArr;
                    int length = iw30VarArr.length;
                    jArr = new long[length][];
                    iArr = new int[length];
                    jArr2 = new long[length];
                    zArr = new boolean[length];
                    for (i4 = 0; i4 < iw30VarArr.length; i4++) {
                        jArr[i4] = new long[iw30VarArr[i4].b.b];
                        jArr2[i4] = iw30VarArr[i4].b.f[0];
                    }
                    i5 = 0;
                    while (i5 < iw30VarArr.length) {
                        j4 = Long.MAX_VALUE;
                        i6 = -1;
                        for (i7 = 0; i7 < iw30VarArr.length; i7++) {
                            if (!zArr[i7]) {
                                j5 = jArr2[i7];
                                if (j5 <= j4) {
                                    i6 = i7;
                                    j4 = j5;
                                }
                            }
                        }
                        int i46 = iArr[i6];
                        jArr3 = jArr[i6];
                        jArr3[i46] = j3;
                        vw30Var = iw30VarArr[i6].b;
                        j3 += (long) vw30Var.d[i46];
                        i8 = i46 + 1;
                        iArr[i6] = i8;
                        if (i8 < jArr3.length) {
                            jArr2[i6] = vw30Var.f[i8];
                        } else {
                            zArr[i6] = true;
                            i5++;
                        }
                    }
                    this.x = jArr;
                    this.v.u();
                    this.v.w(this);
                    arrayDeque.clear();
                    this.k = 2;
                } else {
                    i = -1;
                }
                arrayList = new ArrayList();
                if (this.A == 1) {
                    z = true;
                } else {
                    z = false;
                }
                is30Var = new is30();
                ok50VarH = ek50Var.h(1969517665);
                if (ok50VarH != null) {
                    byte[] bArr5 = cw30.a;
                    rd50Var = ok50VarH.d;
                    rd50Var.j(8);
                    f440Var8 = new f440(new s340[0]);
                    while (rd50Var.n() >= i33) {
                        i20 = rd50Var.b;
                        iO = rd50Var.o() + i20;
                        iO2 = rd50Var.o();
                        if (iO2 == i31) {
                            rd50Var.j(i20);
                            rd50Var.k(i33);
                            i25 = rd50Var.b;
                            rd50Var.k(4);
                            if (rd50Var.o() != 1751411826) {
                                i25 += 4;
                            }
                            rd50Var.j(i25);
                            while (true) {
                                i26 = rd50Var.b;
                                if (i26 < iO) {
                                    iO5 = rd50Var.o() + i26;
                                    if (rd50Var.o() == 1768715124) {
                                        rd50Var.j(i26);
                                        rd50Var.k(i33);
                                        arrayList6 = new ArrayList();
                                        while (true) {
                                            i27 = rd50Var.b;
                                            if (i27 < iO5) {
                                                break;
                                                break;
                                            }
                                            int iO110 = rd50Var.o() + i27;
                                            iO6 = rd50Var.o();
                                            ArrayDeque arrayDeque5 = arrayDeque3;
                                            i28 = (iO6 >> 24) & 255;
                                            boolean z5 = z;
                                            ArrayList arrayList9 = arrayList;
                                            f440 f440Var14 = f440Var;
                                            if (i28 != 169) {
                                                i29 = iO6 & 16777215;
                                                if (i29 == 6516084) {
                                                    iO7 = rd50Var.o();
                                                    if (rd50Var.o() == 1684108385) {
                                                        rd50Var.k(8);
                                                        String strA5 = rd50Var.a(iO7 - 16);
                                                        pu30VarI0 = new nu30("und", strA5, strA5);
                                                    } else {
                                                        uwm.T("MetadataUtil", "Failed to parse comment attribute: ".concat(gm3.f(iO6)));
                                                        pu30VarI0 = null;
                                                    }
                                                } else if (i29 != 7233901) {
                                                    pu30VarI0 = f6j.i0(iO6, "TIT2", rd50Var);
                                                } else {
                                                    pu30VarI0 = f6j.i0(iO6, "TIT2", rd50Var);
                                                }
                                            } else {
                                                i29 = iO6 & 16777215;
                                                if (i29 == 6516084) {
                                                    iO7 = rd50Var.o();
                                                    if (rd50Var.o() == 1684108385) {
                                                        rd50Var.k(8);
                                                        String strA6 = rd50Var.a(iO7 - 16);
                                                        pu30VarI0 = new nu30("und", strA6, strA6);
                                                    } else {
                                                        uwm.T("MetadataUtil", "Failed to parse comment attribute: ".concat(gm3.f(iO6)));
                                                        pu30VarI0 = null;
                                                    }
                                                } else if (i29 != 7233901) {
                                                    pu30VarI0 = f6j.i0(iO6, "TIT2", rd50Var);
                                                } else {
                                                    pu30VarI0 = f6j.i0(iO6, "TIT2", rd50Var);
                                                }
                                            }
                                            rd50Var.j(iO110);
                                            if (pu30VarI0 != null) {
                                                arrayList6.add(pu30VarI0);
                                            }
                                            arrayDeque3 = arrayDeque5;
                                            z = z5;
                                            arrayList = arrayList9;
                                            f440Var = f440Var14;
                                            i = -1;
                                        }
                                        arrayDeque2 = arrayDeque3;
                                        f440Var9 = f440Var;
                                        z3 = z;
                                        arrayList5 = arrayList;
                                        if (arrayList6.isEmpty()) {
                                            f440Var12 = new f440(arrayList6);
                                            break;
                                        }
                                        break;
                                    }
                                    rd50Var.j(iO5);
                                    arrayDeque3 = arrayDeque3;
                                    i33 = 8;
                                    i = -1;
                                } else {
                                    arrayDeque2 = arrayDeque3;
                                    f440Var9 = f440Var;
                                    z3 = z;
                                    arrayList5 = arrayList;
                                }
                                f440Var12 = null;
                                break;
                            }
                            f440Var8 = f440Var8.b(f440Var12);
                        } else {
                            arrayDeque2 = arrayDeque3;
                            f440Var9 = f440Var;
                            z3 = z;
                            arrayList5 = arrayList;
                            if (iO2 == 1936553057) {
                                rd50Var.j(i20);
                                rd50Var.k(12);
                                while (true) {
                                    i21 = rd50Var.b;
                                    if (i21 < iO) {
                                        iO3 = rd50Var.o();
                                        if (rd50Var.o() == 1935766900) {
                                            if (iO3 < 16) {
                                                rd50Var.k(4);
                                                i22 = -1;
                                                i24 = 0;
                                                while (i23 < 2) {
                                                    iT = rd50Var.t();
                                                    iT2 = rd50Var.t();
                                                    if (iT == 0) {
                                                        i22 = iT2;
                                                    } else if (iT == 1) {
                                                        i24 = iT2;
                                                    }
                                                }
                                                if (i22 == 12) {
                                                    iU = 240;
                                                } else if (i22 == 13) {
                                                    iU = SyslogConstants.LOG_CLOCK;
                                                } else {
                                                    if (i22 == 21) {
                                                        if (rd50Var.n() < 8) {
                                                            if (rd50Var.b + 8 > iO) {
                                                                iO4 = rd50Var.o();
                                                                int iO21 = rd50Var.o();
                                                                if (iO4 < 12) {
                                                                }
                                                            }
                                                            if (iU == -2147483647) {
                                                                f440Var11 = new f440(new jv30(i24, iU));
                                                                break;
                                                            }
                                                            break;
                                                        }
                                                        iU = -2147483647;
                                                        if (iU == -2147483647) {
                                                            f440Var11 = new f440(new jv30(i24, iU));
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    iU = -2147483647;
                                                }
                                                if (iU == -2147483647) {
                                                    f440Var11 = new f440(new jv30(i24, iU));
                                                    break;
                                                }
                                                break;
                                            }
                                            f440Var11 = null;
                                            break;
                                        }
                                        rd50Var.j(i21 + iO3);
                                    }
                                    f440Var11 = null;
                                    break;
                                }
                                f440VarB = f440Var8.b(f440Var11);
                            } else if (iO2 == -1451722374) {
                                short sD2 = rd50Var.d();
                                rd50Var.k(2);
                                String strB2 = rd50Var.b(sD2, StandardCharsets.UTF_8);
                                int iMax2 = Math.max(strB2.lastIndexOf(43), strB2.lastIndexOf(45));
                                f440Var10 = new f440(new nl50(Float.parseFloat(strB2.substring(0, iMax2)), Float.parseFloat(strB2.substring(iMax2, strB2.length() - 1))));
                                f440VarB = f440Var8.b(f440Var10);
                            }
                            f440Var8 = f440VarB;
                        }
                        rd50Var.j(iO);
                        arrayDeque3 = arrayDeque2;
                        z = z3;
                        arrayList = arrayList5;
                        f440Var = f440Var9;
                        i31 = 1835365473;
                        i33 = 8;
                        i = -1;
                    }
                    arrayDeque = arrayDeque3;
                    f440Var2 = f440Var;
                    z2 = z;
                    arrayList2 = arrayList;
                    c = 3;
                    is30Var.a(f440Var8);
                    f440Var3 = f440Var8;
                } else {
                    arrayDeque = arrayDeque3;
                    f440Var2 = f440Var;
                    z2 = z;
                    arrayList2 = arrayList;
                    c = 3;
                    f440Var3 = null;
                }
                ok50 ok50VarH6 = ek50Var.h(1836476516);
                ok50VarH6.getClass();
                f440Var4 = new f440(cw30.b(ok50VarH6.d));
                c2 = c;
                arrayListD = cw30.d(ek50Var, is30Var, -9223372036854775807L, null, false, z2, new ew30((byte) 1));
                strV = s7j.V(arrayListD);
                i2 = 0;
                i3 = 0;
                j2 = -9223372036854775807L;
                size = -1;
                while (true) {
                    j3 = 0;
                    if (i2 < arrayListD.size()) {
                        break;
                        break;
                    }
                    vw30Var2 = (vw30) arrayListD.get(i2);
                    if (vw30Var2.b == 0) {
                        i10 = i2;
                        c3 = c2;
                        arrayList4 = arrayList2;
                        f440Var7 = f440Var2;
                    } else {
                        tw30 tw30Var2 = vw30Var2.a;
                        es30 es30Var2 = this.v;
                        int i47 = i3 + 1;
                        i9 = tw30Var2.b;
                        r670Var = tw30Var2.g;
                        xs30 xs30VarV2 = es30Var2.v(i3, i9);
                        iw30 iw30Var2 = new iw30(tw30Var2, vw30Var2, xs30VarV2);
                        int i48 = i2;
                        j6 = tw30Var2.e;
                        if (j6 == -9223372036854775807L) {
                            j6 = vw30Var2.h;
                        }
                        xs30VarV2.getClass();
                        long jMax2 = Math.max(j2, j6);
                        i10 = i48;
                        zEquals = "audio/true-hd".equals(r670Var.m);
                        i11 = vw30Var2.e;
                        if (zEquals) {
                            i12 = i11 * 16;
                        } else {
                            i12 = i11 + 30;
                        }
                        r570Var = new r570(r670Var);
                        r570Var.m = i12;
                        if (i9 == 2) {
                            i17 = r670Var.f;
                            if ((this.b & 8) != 0) {
                                if (size == -1) {
                                    i19 = 1;
                                } else {
                                    i19 = 2;
                                }
                                i17 |= i19;
                            }
                            if (r670Var.v == -1.0f) {
                                r570Var.u = i18 / (j6 / 1000000.0f);
                            }
                            r570Var.f = i17;
                        }
                        if (i9 == 1) {
                            r570Var.E = i15;
                            r570Var.F = i16;
                        }
                        arrayList3 = this.i;
                        if (arrayList3.isEmpty()) {
                            f440Var5 = null;
                        } else {
                            f440Var5 = new f440(arrayList3);
                        }
                        f440VarArr = new f440[]{f440Var5, f440Var3, f440Var4};
                        f440Var6 = new f440(new s340[0]);
                        f440Var7 = f440Var2;
                        if (f440Var2 != null) {
                            i14 = 0;
                            while (true) {
                                s340VarArr = f440Var7.a;
                                if (i14 < s340VarArr.length) {
                                    break;
                                    break;
                                }
                                s340Var = s340VarArr[i14];
                                if (s340Var instanceof pj50) {
                                    pj50Var = (pj50) s340Var;
                                    if (pj50Var.a.equals("com.android.capture.fps")) {
                                        f440Var6 = f440Var6.a(pj50Var);
                                    } else if (i9 == 2) {
                                        f440Var6 = f440Var6.a(pj50Var);
                                    }
                                }
                                i14++;
                            }
                        }
                        c3 = 3;
                        while (i13 < 3) {
                            f440Var6 = f440Var6.b(f440VarArr[i13]);
                        }
                        if (f440Var6.a.length > 0) {
                            r570Var.j = f440Var6;
                        }
                        r570Var.a(strV);
                        iw30Var2.c.f(new r670(r570Var));
                        if (i9 == 2) {
                            size = arrayList2.size();
                        }
                        arrayList4 = arrayList2;
                        arrayList4.add(iw30Var2);
                        i3 = i47;
                        j2 = jMax2;
                    }
                    i2 = i10 + 1;
                    arrayList2 = arrayList4;
                    f440Var2 = f440Var7;
                    c2 = c3;
                    arrayListD = arrayListD;
                }
                this.y = size;
                this.z = j2;
                iw30VarArr = (iw30[]) arrayList2.toArray(new iw30[0]);
                this.w = iw30VarArr;
                int length2 = iw30VarArr.length;
                jArr = new long[length2][];
                iArr = new int[length2];
                jArr2 = new long[length2];
                zArr = new boolean[length2];
                while (i4 < iw30VarArr.length) {
                    jArr[i4] = new long[iw30VarArr[i4].b.b];
                    jArr2[i4] = iw30VarArr[i4].b.f[0];
                }
                i5 = 0;
                while (i5 < iw30VarArr.length) {
                    j4 = Long.MAX_VALUE;
                    i6 = -1;
                    while (i7 < iw30VarArr.length) {
                        if (!zArr[i7]) {
                            j5 = jArr2[i7];
                            if (j5 <= j4) {
                                i6 = i7;
                                j4 = j5;
                            }
                        }
                    }
                    int i49 = iArr[i6];
                    jArr3 = jArr[i6];
                    jArr3[i49] = j3;
                    vw30Var = iw30VarArr[i6].b;
                    j3 += (long) vw30Var.d[i49];
                    i8 = i49 + 1;
                    iArr[i6] = i8;
                    if (i8 < jArr3.length) {
                        jArr2[i6] = vw30Var.f[i8];
                    } else {
                        zArr[i6] = true;
                        i5++;
                    }
                }
                this.x = jArr;
                this.v.u();
                this.v.w(this);
                arrayDeque.clear();
                this.k = 2;
            } else if (!arrayDeque3.isEmpty()) {
                ((ek50) arrayDeque3.peek()).f.add(ek50Var);
            }
        }
        if (this.k != 2) {
            a();
        }
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091 A[LOOP:2: B:37:0x0086->B:41:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb A[LOOP:3: B:51:0x00b1->B:55:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e6 A[EDGE_INSN: B:74:0x00e6->B:66:0x00e6 BREAK  A[LOOP:1: B:32:0x006a->B:65:0x00e1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00b9 A[EDGE_INSN: B:81:0x00b9->B:54:0x00b9 BREAK  A[LOOP:3: B:51:0x00b1->B:55:0x00bb], SYNTHETIC] */
    @Override // defpackage.rs30
    public final qs30 j(long j) {
        long j2;
        long j3;
        long j4;
        int i;
        long jMin;
        iw30[] iw30VarArr;
        long j5;
        int i2;
        vw30 vw30Var;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int iK;
        int iA;
        int iK2;
        long jMin2;
        int iA2;
        iw30[] iw30VarArr2 = this.w;
        int length = iw30VarArr2.length;
        ss30 ss30Var = ss30.c;
        if (length == 0) {
            return new qs30(ss30Var, ss30Var);
        }
        int i3 = this.y;
        boolean z = false;
        int i4 = -1;
        long j6 = -1;
        if (i3 != -1) {
            vw30 vw30Var2 = iw30VarArr2[i3].b;
            long[] jArr3 = vw30Var2.f;
            int iK3 = vi50.k(jArr3, j, false);
            while (true) {
                if (iK3 < 0) {
                    iK3 = -1;
                    break;
                }
                if ((vw30Var2.g[iK3] & 1) != 0) {
                    break;
                }
                iK3--;
            }
            if (iK3 == -1) {
                iK3 = vw30Var2.a(j);
            }
            long[] jArr4 = vw30Var2.c;
            if (iK3 == -1) {
                return new qs30(ss30Var, ss30Var);
            }
            j3 = jArr3[iK3];
            j2 = jArr4[iK3];
            if (j3 < j && iK3 < vw30Var2.b - 1 && (iA2 = vw30Var2.a(j)) != -1 && iA2 != iK3) {
                j4 = jArr3[iA2];
                j6 = jArr4[iA2];
            }
            i = 0;
            jMin = j2;
            while (true) {
                iw30VarArr = this.w;
                if (i < iw30VarArr.length) {
                    break;
                }
                if (i != this.y) {
                    vw30Var = iw30VarArr[i].b;
                    jArr = vw30Var.c;
                    iArr = vw30Var.g;
                    jArr2 = vw30Var.f;
                    iK = vi50.k(jArr2, j3, z);
                    while (true) {
                        if (iK >= 0) {
                            iA = i4;
                            break;
                        }
                        if ((iArr[iK] & 1) != 0) {
                            iA = iK;
                            break;
                        }
                        iK--;
                    }
                    if (iA == i4) {
                        iA = vw30Var.a(j3);
                    }
                    if (iA == i4) {
                        jMin = Math.min(jArr[iA], jMin);
                    }
                    if (j4 != -9223372036854775807L) {
                        z = false;
                        iK2 = vi50.k(jArr2, j4, false);
                        while (true) {
                            if (iK2 >= 0) {
                                iK2 = -1;
                                break;
                            }
                            if ((iArr[iK2] & 1) != 0) {
                                break;
                            }
                            iK2--;
                        }
                        i2 = -1;
                        if (iK2 == -1) {
                            iK2 = vw30Var.a(j4);
                        }
                        if (iK2 == -1) {
                            jMin2 = j6;
                        } else {
                            jMin2 = Math.min(jArr[iK2], j6);
                        }
                        j5 = jMin2;
                    } else {
                        j5 = j6;
                        z = false;
                        i2 = -1;
                    }
                } else {
                    j5 = j6;
                    i2 = i4;
                }
                i++;
                i4 = i2;
                j6 = j5;
            }
            long j7 = j6;
            ss30 ss30Var2 = new ss30(j3, jMin);
            return j4 == -9223372036854775807L ? new qs30(ss30Var2, ss30Var2) : new qs30(ss30Var2, new ss30(j4, j7));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j4 = -9223372036854775807L;
        i = 0;
        jMin = j2;
        while (true) {
            iw30VarArr = this.w;
            if (i < iw30VarArr.length) {
                break;
                break;
            }
            if (i != this.y) {
                vw30Var = iw30VarArr[i].b;
                jArr = vw30Var.c;
                iArr = vw30Var.g;
                jArr2 = vw30Var.f;
                iK = vi50.k(jArr2, j3, z);
                while (true) {
                    if (iK >= 0) {
                        iA = i4;
                        break;
                    }
                    if ((iArr[iK] & 1) != 0) {
                        iA = iK;
                        break;
                    }
                    iK--;
                }
                if (iA == i4) {
                    iA = vw30Var.a(j3);
                }
                if (iA == i4) {
                    jMin = Math.min(jArr[iA], jMin);
                }
                if (j4 != -9223372036854775807L) {
                    z = false;
                    iK2 = vi50.k(jArr2, j4, false);
                    while (true) {
                        if (iK2 >= 0) {
                            iK2 = -1;
                            break;
                        }
                        if ((iArr[iK2] & 1) != 0) {
                            break;
                            break;
                        }
                        iK2--;
                    }
                    i2 = -1;
                    if (iK2 == -1) {
                        iK2 = vw30Var.a(j4);
                    }
                    if (iK2 == -1) {
                        jMin2 = j6;
                    } else {
                        jMin2 = Math.min(jArr[iK2], j6);
                    }
                    j5 = jMin2;
                } else {
                    j5 = j6;
                    z = false;
                    i2 = -1;
                }
            } else {
                j5 = j6;
                i2 = i4;
            }
            i++;
            i4 = i2;
            j6 = j5;
        }
        long j8 = j6;
        ss30 ss30Var3 = new ss30(j3, jMin);
        if (j4 == -9223372036854775807L) {
        }
    }

    @Override // defpackage.cs30
    public final /* synthetic */ List k() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:395:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x0142 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:96:0x0249  */
    /* JADX WARN: Code duplicated, block: B:98:0x024d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz {
        long j;
        int i;
        int I;
        int i2;
        long j2;
        long j3;
        rd50 rd50Var;
        char c;
        int i3;
        ArrayList arrayList;
        List listF;
        int i4;
        List listF2;
        boolean z;
        while (true) {
            int i5 = this.k;
            ArrayDeque arrayDeque = this.g;
            rd50 rd50Var2 = this.e;
            int i6 = 4;
            int i7 = 0;
            if (i5 == 0) {
                int i8 = this.n;
                rd50 rd50Var3 = this.f;
                if (i8 == 0) {
                    if (!ds30Var.A(rd50Var3.a, 0, 8, true)) {
                        return -1;
                    }
                    this.n = 8;
                    rd50Var3.j(0);
                    this.m = rd50Var3.B();
                    this.l = rd50Var3.o();
                }
                long j4 = this.m;
                if (j4 == 1) {
                    ds30Var.D(rd50Var3.a, 8, 8);
                    this.n += 8;
                    this.m = rd50Var3.C();
                } else if (j4 == 0) {
                    long jK = ds30Var.k();
                    if (jK == -1) {
                        ek50 ek50Var = (ek50) arrayDeque.peek();
                        jK = ek50Var != null ? ek50Var.d : -1L;
                    }
                    if (jK != -1) {
                        this.m = (jK - ds30Var.d()) + ((long) this.n);
                    }
                }
                long j5 = this.m;
                int i9 = this.n;
                if (j5 < i9) {
                    throw zzaz.b("Atom size less than header length (unsupported).");
                }
                int i10 = this.l;
                if (i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473 || i10 == 1635284069) {
                    long jD = ds30Var.d();
                    long j6 = this.m;
                    long j7 = jD + j6;
                    long j8 = this.n;
                    if (j6 != j8 && this.l == 1835365473) {
                        rd50Var2.g(8);
                        ds30Var.F(rd50Var2.a, 0, 8);
                        byte[] bArr = cw30.a;
                        int i11 = rd50Var2.b;
                        rd50Var2.k(4);
                        if (rd50Var2.o() != 1751411826) {
                            i11 += 4;
                        }
                        rd50Var2.j(i11);
                        ds30Var.z(rd50Var2.b);
                        ds30Var.j();
                    }
                    long j9 = j7 - j8;
                    arrayDeque.push(new ek50(this.l, j9));
                    if (this.m == this.n) {
                        d(j9);
                    } else {
                        a();
                    }
                } else if (i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124) {
                    i150.f(i9 == 8);
                    i150.f(this.m <= 2147483647L);
                    rd50 rd50Var4 = new rd50((int) this.m);
                    System.arraycopy(rd50Var3.a, 0, rd50Var4.a, 0, 8);
                    this.o = rd50Var4;
                    this.k = 1;
                } else {
                    ds30Var.d();
                    this.o = null;
                    this.k = 1;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        long jD2 = ds30Var.d();
                        int i12 = this.p;
                        if (i12 == -1) {
                            int i13 = -1;
                            int i14 = -1;
                            int i15 = 0;
                            boolean z2 = true;
                            boolean z3 = true;
                            long j10 = Long.MAX_VALUE;
                            long j11 = Long.MAX_VALUE;
                            long j12 = Long.MAX_VALUE;
                            while (true) {
                                iw30[] iw30VarArr = this.w;
                                if (i15 >= iw30VarArr.length) {
                                    break;
                                }
                                iw30 iw30Var = iw30VarArr[i15];
                                int i16 = iw30Var.e;
                                vw30 vw30Var = iw30Var.b;
                                long j13 = jD2;
                                if (i16 != vw30Var.b) {
                                    long j14 = vw30Var.c[i16];
                                    long[][] jArr = this.x;
                                    int i17 = vi50.a;
                                    long j15 = jArr[i15][i16];
                                    long j16 = j14 - j13;
                                    boolean z4 = j16 < 0 || j16 >= 262144;
                                    if (z4) {
                                        if (z4 == z2 && j16 < j12) {
                                            z2 = z4;
                                            j11 = j15;
                                            i14 = i15;
                                            j12 = j16;
                                        }
                                    } else if (z2) {
                                        z2 = z4;
                                        j11 = j15;
                                        i14 = i15;
                                        j12 = j16;
                                    } else {
                                        z2 = false;
                                        if (z4 == z2) {
                                            z2 = z4;
                                            j11 = j15;
                                            i14 = i15;
                                            j12 = j16;
                                        }
                                    }
                                    if (j15 < j10) {
                                        z3 = z4;
                                        j10 = j15;
                                        i13 = i15;
                                    }
                                }
                                i15++;
                                jD2 = j13;
                            }
                            j = jD2;
                            i12 = (j10 == Long.MAX_VALUE || !z3 || j11 < j10 + SizeBasedTriggeringPolicy.DEFAULT_MAX_FILE_SIZE) ? i14 : i13;
                            this.p = i12;
                            if (i12 == -1) {
                                return -1;
                            }
                        } else {
                            j = jD2;
                        }
                        iw30 iw30Var2 = this.w[i12];
                        xs30 xs30Var = iw30Var2.c;
                        vw30 vw30Var2 = iw30Var2.b;
                        int[] iArr = vw30Var2.d;
                        tw30 tw30Var = iw30Var2.a;
                        int i18 = tw30Var.k;
                        r670 r670Var = tw30Var.g;
                        int i19 = iw30Var2.e;
                        long j17 = vw30Var2.c[i19];
                        int i20 = iArr[i19];
                        vz00 vz00Var = iw30Var2.d;
                        long j18 = (j17 - j) + ((long) this.q);
                        if (j18 < 0 || j18 >= 262144) {
                            int i21 = 1;
                            s5dVar.b = j17;
                            return i21;
                        }
                        if (tw30Var.h) {
                            j18 += 8;
                            i20 -= 8;
                        }
                        ds30Var.z((int) j18);
                        if (!Objects.equals(r670Var.m, "video/avc")) {
                            Objects.equals(r670Var.m, "video/hevc");
                        }
                        this.t = true;
                        if (i18 == 0) {
                            if ("audio/ac4".equals(r670Var.m)) {
                                if (this.r == 0) {
                                    nh60.D(i20, rd50Var2);
                                    xs30Var.b(7, rd50Var2);
                                    this.r += 7;
                                }
                                i20 += 7;
                            } else if (vz00Var != null) {
                                vz00Var.f(ds30Var);
                            }
                            while (true) {
                                int i22 = this.r;
                                if (i22 >= i20) {
                                    break;
                                }
                                int iD = xs30Var.d(ds30Var, i20 - i22, false);
                                this.q += iD;
                                this.r += iD;
                                this.s -= iD;
                            }
                        } else {
                            rd50 rd50Var5 = this.d;
                            byte[] bArr2 = rd50Var5.a;
                            bArr2[0] = 0;
                            bArr2[1] = 0;
                            bArr2[2] = 0;
                            int i23 = 4 - i18;
                            i20 += i23;
                            while (this.r < i20) {
                                int i24 = this.s;
                                if (i24 == 0) {
                                    if (this.t || cm60.I(r670Var) + i18 > iArr[i19] - this.q) {
                                        i = i18;
                                        I = 0;
                                    } else {
                                        I = cm60.I(r670Var);
                                        i = i18 + I;
                                    }
                                    ds30Var.D(bArr2, i23, i);
                                    this.q += i;
                                    rd50Var5.j(0);
                                    int iO = rd50Var5.o();
                                    if (iO < 0) {
                                        throw zzaz.a(null, "Invalid NAL length");
                                    }
                                    this.s = iO - I;
                                    rd50 rd50Var6 = this.c;
                                    rd50Var6.j(0);
                                    xs30Var.b(4, rd50Var6);
                                    this.r += 4;
                                    if (I > 0) {
                                        xs30Var.b(I, rd50Var5);
                                        this.r += I;
                                        if (cm60.R(bArr2, I, r670Var)) {
                                            this.t = true;
                                        }
                                    }
                                } else {
                                    int iD2 = xs30Var.d(ds30Var, i24, false);
                                    this.q += iD2;
                                    this.r += iD2;
                                    this.s -= iD2;
                                }
                            }
                        }
                        long j19 = vw30Var2.f[i19];
                        int i25 = vw30Var2.g[i19];
                        if (!this.t) {
                            i25 |= 67108864;
                        }
                        int i26 = i25;
                        if (vz00Var != null) {
                            vz00Var.e(xs30Var, j19, i26, i20, 0, null);
                            if (i19 + 1 == vw30Var2.b) {
                                vz00Var.d(xs30Var, null);
                            }
                        } else {
                            xs30Var.c(j19, i26, i20, 0, null);
                        }
                        iw30Var2.e++;
                        this.p = -1;
                        this.q = 0;
                        this.r = 0;
                        this.s = 0;
                        this.t = false;
                        return 0;
                    }
                    sw30 sw30Var = this.h;
                    ArrayList arrayList2 = sw30Var.a;
                    byte b = sw30Var.b;
                    if (b != 0) {
                        if (b != 1) {
                            short s = 2192;
                            int i27 = 8;
                            short s2 = 2816;
                            char c2 = 2820;
                            short s3 = 2817;
                            if (b != 2) {
                                long jD3 = ds30Var.d();
                                int iK = (int) ((ds30Var.k() - ds30Var.d()) - ((long) sw30Var.c));
                                rd50 rd50Var7 = new rd50(iK);
                                ds30Var.D(rd50Var7.a, 0, iK);
                                int i28 = 0;
                                while (i28 < arrayList2.size()) {
                                    kw30 kw30Var = (kw30) arrayList2.get(i28);
                                    int i29 = i7;
                                    rd50Var7.j((int) (kw30Var.a - jD3));
                                    rd50Var7.k(i6);
                                    int iP = rd50Var7.p();
                                    Charset charset = StandardCharsets.UTF_8;
                                    String strB = rd50Var7.b(iP, charset);
                                    switch (strB.hashCode()) {
                                        case -1711564334:
                                            if (strB.equals("SlowMotion_Data")) {
                                                c = 2192;
                                                i3 = kw30Var.b - (iP + 8);
                                                if (c == 2192) {
                                                    arrayList = new ArrayList();
                                                    listF = sw30.e.f(rd50Var7.b(i3, charset));
                                                    i4 = i29;
                                                    while (i4 < listF.size()) {
                                                        listF2 = sw30.d.f((CharSequence) listF.get(i4));
                                                        if (listF2.size() != 3) {
                                                            throw zzaz.a(null, null);
                                                        }
                                                        try {
                                                            arrayList.add(new hv30(Long.parseLong((String) listF2.get(i29)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(1))));
                                                            i4++;
                                                            i29 = 0;
                                                        } catch (NumberFormatException e) {
                                                            throw zzaz.a(e, null);
                                                        }
                                                    }
                                                    this.i.add(new iv30(arrayList));
                                                } else if (c == 2816 && c != 2817 && c != 2819 && c != c2) {
                                                    ea20.q();
                                                    return i29;
                                                }
                                                i28++;
                                                i7 = 0;
                                                c2 = 2820;
                                                i6 = 4;
                                            }
                                            break;
                                        case -1332107749:
                                            if (strB.equals("Super_SlowMotion_Edit_Data")) {
                                                c = 2819;
                                                i3 = kw30Var.b - (iP + 8);
                                                if (c == 2192) {
                                                    arrayList = new ArrayList();
                                                    listF = sw30.e.f(rd50Var7.b(i3, charset));
                                                    i4 = i29;
                                                    while (i4 < listF.size()) {
                                                        listF2 = sw30.d.f((CharSequence) listF.get(i4));
                                                        if (listF2.size() != 3) {
                                                            throw zzaz.a(null, null);
                                                        }
                                                        arrayList.add(new hv30(Long.parseLong((String) listF2.get(i29)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(1))));
                                                        i4++;
                                                        i29 = 0;
                                                    }
                                                    this.i.add(new iv30(arrayList));
                                                } else if (c == 2816) {
                                                    continue;
                                                }
                                                i28++;
                                                i7 = 0;
                                                c2 = 2820;
                                                i6 = 4;
                                            }
                                            break;
                                        case -1251387154:
                                            if (strB.equals("Super_SlowMotion_Data")) {
                                                c = 2816;
                                                i3 = kw30Var.b - (iP + 8);
                                                if (c == 2192) {
                                                    arrayList = new ArrayList();
                                                    listF = sw30.e.f(rd50Var7.b(i3, charset));
                                                    i4 = i29;
                                                    while (i4 < listF.size()) {
                                                        listF2 = sw30.d.f((CharSequence) listF.get(i4));
                                                        if (listF2.size() != 3) {
                                                            throw zzaz.a(null, null);
                                                        }
                                                        arrayList.add(new hv30(Long.parseLong((String) listF2.get(i29)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(1))));
                                                        i4++;
                                                        i29 = 0;
                                                    }
                                                    this.i.add(new iv30(arrayList));
                                                } else if (c == 2816) {
                                                    continue;
                                                }
                                                i28++;
                                                i7 = 0;
                                                c2 = 2820;
                                                i6 = 4;
                                            }
                                            break;
                                        case -830665521:
                                            if (strB.equals("Super_SlowMotion_Deflickering_On")) {
                                                c = c2;
                                                i3 = kw30Var.b - (iP + 8);
                                                if (c == 2192) {
                                                    arrayList = new ArrayList();
                                                    listF = sw30.e.f(rd50Var7.b(i3, charset));
                                                    i4 = i29;
                                                    while (i4 < listF.size()) {
                                                        listF2 = sw30.d.f((CharSequence) listF.get(i4));
                                                        if (listF2.size() != 3) {
                                                            throw zzaz.a(null, null);
                                                        }
                                                        arrayList.add(new hv30(Long.parseLong((String) listF2.get(i29)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(1))));
                                                        i4++;
                                                        i29 = 0;
                                                    }
                                                    this.i.add(new iv30(arrayList));
                                                } else if (c == 2816) {
                                                    continue;
                                                }
                                                i28++;
                                                i7 = 0;
                                                c2 = 2820;
                                                i6 = 4;
                                            }
                                            break;
                                        case 1760745220:
                                            if (strB.equals("Super_SlowMotion_BGM")) {
                                                c = 2817;
                                                i3 = kw30Var.b - (iP + 8);
                                                if (c == 2192) {
                                                    arrayList = new ArrayList();
                                                    listF = sw30.e.f(rd50Var7.b(i3, charset));
                                                    i4 = i29;
                                                    while (i4 < listF.size()) {
                                                        listF2 = sw30.d.f((CharSequence) listF.get(i4));
                                                        if (listF2.size() != 3) {
                                                            throw zzaz.a(null, null);
                                                        }
                                                        arrayList.add(new hv30(Long.parseLong((String) listF2.get(i29)), 1 << (Integer.parseInt((String) listF2.get(2)) - 1), Long.parseLong((String) listF2.get(1))));
                                                        i4++;
                                                        i29 = 0;
                                                    }
                                                    this.i.add(new iv30(arrayList));
                                                } else if (c == 2816) {
                                                    continue;
                                                }
                                                i28++;
                                                i7 = 0;
                                                c2 = 2820;
                                                i6 = 4;
                                            }
                                            break;
                                    }
                                    throw zzaz.a(null, "Invalid SEF name");
                                }
                                s5dVar.b = 0L;
                                i2 = 1;
                            } else {
                                long jK2 = ds30Var.k();
                                int i30 = sw30Var.c - 20;
                                rd50 rd50Var8 = new rd50(i30);
                                ds30Var.D(rd50Var8.a, 0, i30);
                                int i31 = 0;
                                while (i31 < i30 / 12) {
                                    rd50Var8.k(2);
                                    byte[] bArr3 = rd50Var8.a;
                                    int i32 = rd50Var8.b;
                                    int i33 = i32 + 1;
                                    rd50Var8.b = i33;
                                    int i34 = bArr3[i32] & 255;
                                    rd50Var8.b = i32 + 2;
                                    short s4 = (short) (((bArr3[i33] & 255) << 8) | i34);
                                    if (s4 != s && s4 != s2 && s4 != s3) {
                                        if (s4 != 2819 && s4 != 2820) {
                                            rd50Var8.k(i27);
                                            rd50Var = rd50Var8;
                                        }
                                        i31++;
                                        rd50Var8 = rd50Var;
                                        s3 = 2817;
                                        s2 = 2816;
                                        s = 2192;
                                        i27 = 8;
                                    }
                                    rd50Var = rd50Var8;
                                    arrayList2.add(new kw30((jK2 - ((long) sw30Var.c)) - ((long) rd50Var.p()), rd50Var.p()));
                                    i31++;
                                    rd50Var8 = rd50Var;
                                    s3 = 2817;
                                    s2 = 2816;
                                    s = 2192;
                                    i27 = 8;
                                }
                                if (arrayList2.isEmpty()) {
                                    s5dVar.b = 0L;
                                    i2 = 1;
                                } else {
                                    sw30Var.b = (byte) 3;
                                    long j20 = ((kw30) arrayList2.get(0)).a;
                                    s5dVar.b = j20;
                                    j2 = j20;
                                    i2 = 1;
                                }
                            }
                            j3 = 0;
                            j2 = 0;
                        } else {
                            rd50 rd50Var9 = new rd50(8);
                            ds30Var.D(rd50Var9.a, 0, 8);
                            sw30Var.c = rd50Var9.p() + 8;
                            if (rd50Var9.o() != 1397048916) {
                                s5dVar.b = 0L;
                                i2 = 1;
                                j3 = 0;
                                j2 = 0;
                            } else {
                                long jD4 = ds30Var.d() - ((long) (sw30Var.c - 12));
                                s5dVar.b = jD4;
                                sw30Var.b = (byte) 2;
                                j2 = jD4;
                                i2 = 1;
                            }
                        }
                        if (j2 == j3) {
                            return i2;
                        }
                        a();
                        return i2;
                    }
                    long jK3 = ds30Var.k();
                    long j21 = (jK3 == -1 || jK3 < 8) ? 0L : jK3 - 8;
                    s5dVar.b = j21;
                    i2 = 1;
                    sw30Var.b = (byte) 1;
                    j2 = j21;
                    j3 = 0;
                    if (j2 == j3) {
                        return i2;
                    }
                    a();
                    return i2;
                }
                long j22 = this.m - ((long) this.n);
                long jD5 = ds30Var.d() + j22;
                rd50 rd50Var10 = this.o;
                if (rd50Var10 != null) {
                    ds30Var.D(rd50Var10.a, this.n, (int) j22);
                    if (this.l == 1718909296) {
                        this.u = true;
                        rd50Var10.j(8);
                        int iO2 = rd50Var10.o();
                        int i35 = iO2 != 1751476579 ? iO2 != 1903435808 ? 0 : 1 : 2;
                        if (i35 == 0) {
                            rd50Var10.k(4);
                            do {
                                if (rd50Var10.n() <= 0) {
                                    i35 = 0;
                                    break;
                                }
                                int iO3 = rd50Var10.o();
                                i35 = iO3 != 1751476579 ? iO3 != 1903435808 ? 0 : 1 : 2;
                            } while (i35 == 0);
                        }
                        this.A = i35;
                    } else if (!arrayDeque.isEmpty()) {
                        ((ek50) arrayDeque.peek()).e.add(new ok50(this.l, rd50Var10));
                    }
                } else {
                    if (!this.u && this.l == 1835295092) {
                        this.A = 1;
                    }
                    if (j22 < 262144) {
                        ds30Var.z((int) j22);
                    } else {
                        s5dVar.b = ds30Var.d() + j22;
                        z = true;
                    }
                    d(jD5);
                    if (z && this.k != 2) {
                        return 1;
                    }
                }
                z = false;
                d(jD5);
                if (z) {
                    continue;
                }
            }
        }
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        this.g.clear();
        this.n = 0;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        if (j == 0) {
            if (this.k != 3) {
                a();
                return;
            }
            sw30 sw30Var = this.h;
            sw30Var.a.clear();
            sw30Var.b = (byte) 0;
            this.i.clear();
            return;
        }
        for (iw30 iw30Var : this.w) {
            vw30 vw30Var = iw30Var.b;
            int iK = vi50.k(vw30Var.f, j2, false);
            while (true) {
                if (iK < 0) {
                    iK = -1;
                    break;
                } else if ((vw30Var.g[iK] & 1) != 0) {
                    break;
                } else {
                    iK--;
                }
            }
            if (iK == -1) {
                iK = vw30Var.a(j2);
            }
            iw30Var.e = iK;
            vz00 vz00Var = iw30Var.d;
            if (vz00Var != null) {
                vz00Var.b = false;
                vz00Var.c = 0;
            }
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        g260 g260VarV;
        vs30 vs30VarB0 = gn1.b0(ds30Var, false, false);
        if (vs30VarB0 != null) {
            g260VarV = o160.v(vs30VarB0);
        } else {
            m160 m160Var = o160.c;
            g260VarV = g260.f;
        }
        this.j = g260VarV;
        return vs30VarB0 == null;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        if ((this.b & 16) == 0) {
            es30Var = new tnt(es30Var, this.a);
        }
        this.v = es30Var;
    }

    public jw30() {
        this(jx30.o1, 16);
    }
}
