package defpackage;

import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.io.StringReader;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xt30 implements cs30 {
    public es30 b;
    public byte c;
    public int d;
    public int e;
    public gv30 g;
    public ds30 h;
    public edj i;
    public jw30 j;
    public final rd50 a = new rd50(6);
    public long f = -1;

    public final int a(tr30 tr30Var) {
        rd50 rd50Var = this.a;
        rd50Var.g(2);
        tr30Var.B(rd50Var.a, 0, 2, false);
        return rd50Var.x();
    }

    public final void b() {
        es30 es30Var = this.b;
        es30Var.getClass();
        es30Var.u();
        this.b.w(new gs30(-9223372036854775807L, 0L));
        this.c = (byte) 6;
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x020b  */
    /* JADX WARN: Code duplicated, block: B:110:0x021c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0227  */
    /* JADX WARN: Code duplicated, block: B:118:0x0239  */
    /* JADX WARN: Code duplicated, block: B:120:0x023d  */
    /* JADX WARN: Code duplicated, block: B:165:0x023f A[SYNTHETIC] */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz {
        String strE;
        long j;
        edj edjVar;
        g260 g260Var;
        int i;
        int i2;
        boolean zEquals;
        long j2;
        long j3;
        long j4;
        long j5;
        yt30 yt30Var;
        long j6;
        long j7;
        byte b = this.c;
        rd50 rd50Var = this.a;
        long j8 = -1;
        if (b == 0) {
            rd50Var.g(2);
            ds30Var.D(rd50Var.a, 0, 2);
            int iX = rd50Var.x();
            this.d = iX;
            if (iX == 65498) {
                if (this.f != -1) {
                    this.c = (byte) 4;
                    return 0;
                }
                b();
                return 0;
            }
            if ((iX < 65488 || iX > 65497) && iX != 65281) {
                this.c = (byte) 1;
            }
            return 0;
        }
        if (b == 1) {
            rd50Var.g(2);
            ds30Var.D(rd50Var.a, 0, 2);
            this.e = rd50Var.x() - 2;
            this.c = (byte) 2;
            return 0;
        }
        if (b != 2) {
            if (b != 4) {
                if (b != 5) {
                    if (b == 6) {
                        return -1;
                    }
                    ea20.q();
                    return 0;
                }
                if (this.i == null || ds30Var != this.h) {
                    this.h = ds30Var;
                    this.i = new edj(ds30Var, this.f);
                }
                jw30 jw30Var = this.j;
                jw30Var.getClass();
                int iL = jw30Var.l(this.i, s5dVar);
                if (iL == 1) {
                    s5dVar.b += this.f;
                }
                return iL;
            }
            long jD = ds30Var.d();
            long j9 = this.f;
            if (jD != j9) {
                s5dVar.b = j9;
                return 1;
            }
            if (!ds30Var.B(rd50Var.a, 0, 1, true)) {
                b();
                return 0;
            }
            ds30Var.j();
            if (this.j == null) {
                this.j = new jw30(jx30.o1, 8);
            }
            edj edjVar2 = new edj(ds30Var, this.f);
            this.i = edjVar2;
            if (!this.j.n(edjVar2)) {
                b();
                return 0;
            }
            jw30 jw30Var2 = this.j;
            long j10 = this.f;
            es30 es30Var = this.b;
            es30Var.getClass();
            jw30Var2.o(new edj(j10, es30Var));
            gv30 gv30Var = this.g;
            gv30Var.getClass();
            es30 es30Var2 = this.b;
            es30Var2.getClass();
            xs30 xs30VarV = es30Var2.v(1024, 4);
            r570 r570Var = new r570();
            r570Var.a("image/jpeg");
            r570Var.j = new f440(gv30Var);
            xs30VarV.f(new r670(r570Var));
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            rd50 rd50Var2 = new rd50(this.e);
            ds30Var.D(rd50Var2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(rd50Var2.E()) && (strE = rd50Var2.E()) != null) {
                long jK = ds30Var.k();
                gv30 gv30Var2 = null;
                if (jK != -1) {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                        xmlPullParserNewPullParser.setInput(new StringReader(strE));
                        xmlPullParserNewPullParser.next();
                        try {
                            if (!kj50.e(xmlPullParserNewPullParser, "x:xmpmeta")) {
                                throw zzaz.a(null, "Couldn't find xmp metadata");
                            }
                            m160 m160Var = o160.c;
                            g260 g260VarX = g260.f;
                            long j11 = -9223372036854775807L;
                            loop0: while (true) {
                                xmlPullParserNewPullParser.next();
                                j = j8;
                                if (kj50.e(xmlPullParserNewPullParser, "rdf:Description")) {
                                    String[] strArr = pjf.m;
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < 4) {
                                            String strA = kj50.a(xmlPullParserNewPullParser, strArr[i3]);
                                            if (strA == null) {
                                                i3++;
                                            } else if (Integer.parseInt(strA) == 1) {
                                                String[] strArr2 = pjf.n;
                                                int i4 = 0;
                                                while (true) {
                                                    if (i4 < 4) {
                                                        String strA2 = kj50.a(xmlPullParserNewPullParser, strArr2[i4]);
                                                        if (strA2 != null) {
                                                            long j12 = Long.parseLong(strA2);
                                                            if (j12 != j) {
                                                                j11 = j12;
                                                                break;
                                                            }
                                                            break;
                                                        }
                                                        i4++;
                                                    }
                                                    j11 = -9223372036854775807L;
                                                    break;
                                                }
                                                String[] strArr3 = pjf.o;
                                                int i5 = 0;
                                                while (true) {
                                                    if (i5 >= 2) {
                                                        g260VarX = g260.f;
                                                        break;
                                                    }
                                                    String strA3 = kj50.a(xmlPullParserNewPullParser, strArr3[i5]);
                                                    if (strA3 != null) {
                                                        g260VarX = o160.x(new yt30("image/jpeg", 0L, 0L), new yt30("video/mp4", Long.parseLong(strA3), 0L));
                                                        break;
                                                    }
                                                    i5++;
                                                }
                                            }
                                        }
                                        edjVar = null;
                                        break loop0;
                                    }
                                }
                                if (kj50.e(xmlPullParserNewPullParser, "Container:Directory")) {
                                    g260VarX = pjf.a0(xmlPullParserNewPullParser, "Container", "Item");
                                } else if (kj50.e(xmlPullParserNewPullParser, "GContainer:Directory")) {
                                    g260VarX = pjf.a0(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                                }
                                long j13 = j11;
                                if (kj50.c(xmlPullParserNewPullParser, "x:xmpmeta")) {
                                    if (!g260VarX.isEmpty()) {
                                        edjVar = new edj(j13, g260VarX);
                                        break;
                                    }
                                    edjVar = null;
                                    break loop0;
                                }
                                j11 = j13;
                                j8 = j;
                            }
                            if (edjVar != null && (i = (g260Var = (g260) edjVar.c).e) >= 2) {
                                zEquals = false;
                                j2 = j;
                                j3 = j2;
                                j4 = j3;
                                j5 = j4;
                                for (i2 = i - 1; i2 >= 0; i2--) {
                                    yt30Var = (yt30) g260Var.get(i2);
                                    zEquals |= "video/mp4".equals(yt30Var.a);
                                    if (i2 == 0) {
                                        jK -= yt30Var.c;
                                        j6 = 0;
                                    } else {
                                        j6 = jK - yt30Var.b;
                                    }
                                    j7 = jK;
                                    jK = j6;
                                    if (zEquals && jK != j7) {
                                        j5 = j7 - jK;
                                        zEquals = false;
                                        j4 = jK;
                                    }
                                    if (i2 == 0) {
                                        j3 = j7;
                                    }
                                    if (i2 == 0) {
                                        j2 = jK;
                                    }
                                }
                                if (j4 != j && j5 != j && j2 != j && j3 != j) {
                                    gv30Var2 = new gv30(j2, j3, edjVar.b, j4, j5);
                                }
                            }
                        } catch (zzaz | NumberFormatException | XmlPullParserException unused) {
                            uwm.T("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        }
                    } catch (zzaz | NumberFormatException | XmlPullParserException unused2) {
                        j = j8;
                    }
                    uwm.T("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                    edjVar = null;
                    if (edjVar != null) {
                        zEquals = false;
                        j2 = j;
                        j3 = j2;
                        j4 = j3;
                        j5 = j4;
                        while (i2 >= 0) {
                            yt30Var = (yt30) g260Var.get(i2);
                            zEquals |= "video/mp4".equals(yt30Var.a);
                            if (i2 == 0) {
                                jK -= yt30Var.c;
                                j6 = 0;
                            } else {
                                j6 = jK - yt30Var.b;
                            }
                            j7 = jK;
                            jK = j6;
                            if (zEquals) {
                                j5 = j7 - jK;
                                zEquals = false;
                                j4 = jK;
                            }
                            if (i2 == 0) {
                                j3 = j7;
                            }
                            if (i2 == 0) {
                                j2 = jK;
                            }
                        }
                        if (j4 != j) {
                            gv30Var2 = new gv30(j2, j3, edjVar.b, j4, j5);
                        }
                    }
                }
                this.g = gv30Var2;
                if (gv30Var2 != null) {
                    this.f = gv30Var2.d;
                }
            }
        } else {
            ds30Var.z(this.e);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            jw30 jw30Var = this.j;
            jw30Var.getClass();
            jw30Var.m(j, j2);
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) throws EOFException, InterruptedIOException {
        tr30 tr30Var = (tr30) ds30Var;
        if (a(tr30Var) == 65496) {
            int iA = a(tr30Var);
            this.d = iA;
            rd50 rd50Var = this.a;
            if (iA == 65504) {
                rd50Var.g(2);
                tr30Var.B(rd50Var.a, 0, 2, false);
                tr30Var.a(rd50Var.x() - 2, false);
                iA = a(tr30Var);
                this.d = iA;
            }
            if (iA == 65505) {
                tr30Var.a(2, false);
                rd50Var.g(6);
                tr30Var.B(rd50Var.a, 0, 6, false);
                if (rd50Var.B() == 1165519206 && rd50Var.x() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.b = es30Var;
    }
}
