package defpackage;

import androidx.media3.common.a;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cfi implements xw2 {
    public final sfg a;
    public final int b;

    public cfi(int i, cqs cqsVar) {
        this.b = i;
        this.a = cqsVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static cfi b(int i, lop lopVar) {
        String str;
        xw2 bcxVar;
        String str2;
        int i2 = 4;
        szr.m(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i3 = lopVar.c;
        int iA = -2;
        int i4 = 0;
        while (lopVar.a() > 8) {
            int iO = lopVar.o();
            int iO2 = lopVar.b + lopVar.o();
            lopVar.L(iO2);
            if (iO != 1414744396) {
                bx2 bx2Var = null;
                switch (iO) {
                    case 1718776947:
                        if (iA != 2) {
                            if (iA == 1) {
                                int iS = lopVar.s();
                                if (iS == 1) {
                                    str = "audio/raw";
                                } else if (iS == 85) {
                                    str = "audio/mpeg";
                                } else if (iS == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (iS != 8192) {
                                    str = iS != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str = "audio/ac3";
                                }
                                if (str != null) {
                                    int iS2 = lopVar.s();
                                    int iO3 = lopVar.o();
                                    lopVar.N(6);
                                    int iS3 = lopVar.s();
                                    String str3 = va20.a;
                                    int iD = va20.D(iS3, ByteOrder.LITTLE_ENDIAN);
                                    int iS4 = lopVar.a() > 0 ? lopVar.s() : 0;
                                    nud nudVar = new nud();
                                    nudVar.o = b4l.n(str);
                                    nudVar.I = iS2;
                                    nudVar.K = iO3;
                                    if (str.equals("audio/raw") && iD != 0) {
                                        nudVar.L = iD;
                                    }
                                    if (str.equals("audio/mp4a-latm") && iS4 > 0) {
                                        byte[] bArr = new byte[iS4];
                                        lopVar.k(bArr, 0, iS4);
                                        nudVar.r = sfg.z(bArr);
                                    }
                                    bcxVar = new bcx(new a(nudVar));
                                } else {
                                    cy3.q(iS, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                sm30.I("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(va20.H(iA)));
                            }
                            bcxVar = bx2Var;
                            break;
                        } else {
                            lopVar.N(i2);
                            int iO4 = lopVar.o();
                            int iO5 = lopVar.o();
                            lopVar.N(i2);
                            int iO6 = lopVar.o();
                            switch (iO6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 != null) {
                                nud nudVar2 = new nud();
                                nudVar2.v = iO4;
                                nudVar2.w = iO5;
                                nudVar2.o = b4l.n(str2);
                                bcxVar = new bcx(new a(nudVar2));
                            } else {
                                cy3.q(iO6, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                bcxVar = bx2Var;
                            }
                        }
                        break;
                    case 1751742049:
                        int iO7 = lopVar.o();
                        lopVar.N(8);
                        int iO8 = lopVar.o();
                        int iO9 = lopVar.o();
                        lopVar.N(i2);
                        lopVar.o();
                        lopVar.N(12);
                        bcxVar = new ax2(iO7, iO8, iO9);
                        break;
                    case 1752331379:
                        int iO10 = lopVar.o();
                        lopVar.N(12);
                        lopVar.o();
                        int iO11 = lopVar.o();
                        int iO12 = lopVar.o();
                        lopVar.N(i2);
                        int iO13 = lopVar.o();
                        int iO14 = lopVar.o();
                        lopVar.N(i2);
                        bx2Var = new bx2(iO10, iO11, iO12, iO13, iO14, lopVar.o());
                        bcxVar = bx2Var;
                        break;
                    case 1852994675:
                        bcxVar = new ecx(lopVar.x(lopVar.a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        bcxVar = bx2Var;
                        break;
                }
            } else {
                bcxVar = b(lopVar.o(), lopVar);
            }
            if (bcxVar != null) {
                if (bcxVar.getType() == 1752331379) {
                    iA = ((bx2) bcxVar).a();
                }
                int i5 = i4 + 1;
                int iF = ifg.f(objArrCopyOf.length, i5);
                if (iF > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iF);
                }
                objArrCopyOf[i4] = bcxVar;
                i4 = i5;
            }
            lopVar.M(iO2);
            lopVar.L(i3);
            i2 = 4;
        }
        return new cfi(i, sfg.r(i4, objArrCopyOf));
    }

    public final xw2 a(Class cls) {
        ofg ofgVarListIterator = this.a.listIterator(0);
        while (ofgVarListIterator.hasNext()) {
            xw2 xw2Var = (xw2) ofgVarListIterator.next();
            if (xw2Var.getClass() == cls) {
                return xw2Var;
            }
        }
        return null;
    }

    @Override // defpackage.xw2
    public final int getType() {
        return this.b;
    }
}
