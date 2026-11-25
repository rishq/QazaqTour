package defpackage;

import androidx.media3.common.ParserException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p8h implements c7c {
    public e7c b;
    public byte c;
    public int d;
    public int e;
    public nbl g;
    public d7c h;
    public edj i;
    public qcl j;
    public final lop a = new lop(2);
    public long f = -1;

    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        String strU;
        edj edjVarP;
        cqs cqsVar;
        int i;
        nbl nblVar;
        long j;
        byte b = this.c;
        long j2 = -1;
        lop lopVar = this.a;
        if (b == 0) {
            lopVar.J(2);
            d7cVar.readFully(lopVar.a, 0, 2);
            int iG = lopVar.G();
            this.d = iG;
            if (iG == 65498) {
                if (this.f != -1) {
                    this.c = (byte) 4;
                    return 0;
                }
                g();
                return 0;
            }
            if ((iG < 65488 || iG > 65497) && iG != 65281) {
                this.c = (byte) 1;
            }
            return 0;
        }
        if (b == 1) {
            lopVar.J(2);
            d7cVar.J(lopVar.a, 0, 2);
            this.e = lopVar.G() - 2;
            d7cVar.H(2);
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
                if (this.i == null || d7cVar != this.h) {
                    this.h = d7cVar;
                    this.i = new edj(d7cVar, this.f);
                }
                qcl qclVar = this.j;
                qclVar.getClass();
                int iA = qclVar.a(this.i, s5dVar);
                if (iA == 1) {
                    s5dVar.b += this.f;
                }
                return iA;
            }
            long position = d7cVar.getPosition();
            long j3 = this.f;
            if (position != j3) {
                s5dVar.b = j3;
                return 1;
            }
            if (!d7cVar.g(lopVar.a, 0, 1, true)) {
                g();
                return 0;
            }
            d7cVar.l();
            if (this.j == null) {
                this.j = new qcl(iox.R0, 8);
            }
            edj edjVar = new edj(d7cVar, this.f);
            this.i = edjVar;
            if (!this.j.b(edjVar)) {
                g();
                return 0;
            }
            qcl qclVar2 = this.j;
            long j4 = this.f;
            e7c e7cVar = this.b;
            e7cVar.getClass();
            qclVar2.f(new edj(j4, e7cVar));
            nbl nblVar2 = this.g;
            nblVar2.getClass();
            e7c e7cVar2 = this.b;
            e7cVar2.getClass();
            jbz jbzVarI = e7cVar2.I(1024, 4);
            nud nudVar = new nud();
            nudVar.n = b4l.n("image/jpeg");
            nudVar.l = new f2l(nblVar2);
            yjx.s(nudVar, jbzVarI);
            this.c = (byte) 5;
            return 0;
        }
        if (this.d == 65505) {
            lop lopVar2 = new lop(this.e);
            d7cVar.readFully(lopVar2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(lopVar2.u()) && (strU = lopVar2.u()) != null) {
                long length = d7cVar.getLength();
                if (length == -1) {
                    nblVar = null;
                } else {
                    try {
                        edjVarP = hj30.P(strU);
                    } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                        sm30.I("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        edjVarP = null;
                    }
                    if (edjVarP != null && (i = (cqsVar = (cqs) edjVarP.c).e) >= 2) {
                        int i2 = i - 1;
                        long j5 = -1;
                        long j6 = -1;
                        long j7 = -1;
                        long j8 = -1;
                        while (i2 >= 0) {
                            mbl mblVar = (mbl) cqsVar.get(i2);
                            String str = mblVar.a;
                            boolean z = str.equals("video/mp4") || str.equals("video/quicktime");
                            if (i2 == 0) {
                                length -= mblVar.c;
                                j = 0;
                            } else {
                                j = length - mblVar.b;
                            }
                            long j9 = length;
                            length = j;
                            if (z && length != j9) {
                                j8 = j9 - length;
                                j7 = length;
                            }
                            if (i2 == 0) {
                                j6 = j9;
                                j5 = length;
                            }
                            i2--;
                            j2 = j2;
                        }
                        long j10 = j2;
                        if (j7 == j10 || j8 == j10 || j5 == j10 || j6 == j10) {
                            nblVar = null;
                        } else {
                            nblVar = new nbl(j5, j6, edjVarP.b, j7, j8);
                        }
                    } else {
                        nblVar = null;
                    }
                }
                this.g = nblVar;
                if (nblVar != null) {
                    this.f = nblVar.d;
                }
            }
        } else {
            d7cVar.H(this.e);
        }
        this.c = (byte) 0;
        return 0;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        String strU;
        lop lopVar = this.a;
        lopVar.J(2);
        d7cVar.J(lopVar.a, 0, 2);
        if (lopVar.G() == 65496) {
            while (true) {
                lopVar.J(2);
                d7cVar.J(lopVar.a, 0, 2);
                int iG = lopVar.G();
                this.d = iG;
                if (iG == 65498) {
                    break;
                }
                lopVar.J(2);
                d7cVar.J(lopVar.a, 0, 2);
                int iG2 = lopVar.G() - 2;
                if (iG2 < 0) {
                    break;
                }
                if (this.d != 65505) {
                    d7cVar.r(iG2);
                } else {
                    lopVar.J(iG2);
                    d7cVar.J(lopVar.a, 0, iG2);
                    if (Objects.equals(lopVar.u(), "http://ns.adobe.com/xap/1.0/") && (strU = lopVar.u()) != null) {
                        String[] strArr = hj30.g;
                        for (int i = 0; i < 4; i++) {
                            if (strU.contains(strArr[i] + "=\"1\"")) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        if (j == 0) {
            this.c = (byte) 0;
            this.j = null;
        } else if (this.c == 5) {
            qcl qclVar = this.j;
            qclVar.getClass();
            qclVar.c(j, j2);
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.b = e7cVar;
    }

    public final void g() {
        e7c e7cVar = this.b;
        e7cVar.getClass();
        e7cVar.E();
        this.b.m(new yw2(-9223372036854775807L));
        this.c = (byte) 6;
    }

    @Override // defpackage.c7c
    public final void release() {
        qcl qclVar = this.j;
        if (qclVar != null) {
            qclVar.getClass();
        }
    }
}
