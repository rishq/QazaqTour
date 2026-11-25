package defpackage;

import io.ktor.http.ContentType;
import io.netty.channel.SelectStrategy;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mt30 implements zs30 {
    public final o160 a;
    public final int b;

    public mt30(int i, g260 g260Var) {
        this.b = i;
        this.a = g260Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static mt30 c(int i, rd50 rd50Var) {
        String str;
        String str2;
        zs30 nt30Var;
        String str3;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = rd50Var.c;
        int iA = -2;
        int i3 = 0;
        while (rd50Var.n() > 8) {
            int iP = rd50Var.p();
            int iP2 = rd50Var.b + rd50Var.p();
            rd50Var.i(iP2);
            if (iP != 1414744396) {
                kt30 kt30Var = null;
                switch (iP) {
                    case 1718776947:
                        if (iA != 2) {
                            if (iA == 1) {
                                int iR = rd50Var.r();
                                if (iR == 1) {
                                    str2 = "audio/raw";
                                } else if (iR == 85) {
                                    str2 = "audio/mpeg";
                                } else if (iR == 255) {
                                    str2 = "audio/mp4a-latm";
                                } else if (iR != 8192) {
                                    str2 = iR != 8193 ? null : "audio/vnd.dts";
                                } else {
                                    str2 = "audio/ac3";
                                }
                                if (str2 != null) {
                                    int iR2 = rd50Var.r();
                                    int iP3 = rd50Var.p();
                                    rd50Var.k(6);
                                    int iR3 = vi50.r(rd50Var.r());
                                    int iR4 = rd50Var.n() > 0 ? rd50Var.r() : 0;
                                    r570 r570Var = new r570();
                                    r570Var.c(str2);
                                    r570Var.B = iR2;
                                    r570Var.C = iP3;
                                    if (str2.equals("audio/raw") && iR3 != 0) {
                                        r570Var.D = iR3;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && iR4 > 0) {
                                        byte[] bArr = new byte[iR4];
                                        rd50Var.f(bArr, 0, iR4);
                                        r570Var.o = o160.v(bArr);
                                    }
                                    nt30Var = new nt30(new r670(r570Var));
                                } else {
                                    n830.i(iR, "Ignoring track with unsupported format tag ", "StreamFormatChunk");
                                }
                            } else {
                                int i4 = vi50.a;
                                switch (iA) {
                                    case SelectStrategy.CONTINUE /* -2 */:
                                        str = "none";
                                        break;
                                    case -1:
                                        str = "unknown";
                                        break;
                                    case 0:
                                        str = "default";
                                        break;
                                    case 1:
                                        str = ContentType.Audio.TYPE;
                                        break;
                                    case 2:
                                        str = ContentType.Video.TYPE;
                                        break;
                                    case 3:
                                        str = ContentType.Text.TYPE;
                                        break;
                                    case 4:
                                        str = ContentType.Image.TYPE;
                                        break;
                                    case 5:
                                        str = "metadata";
                                        break;
                                    default:
                                        str = "camera motion";
                                        break;
                                }
                                uwm.T("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(str));
                            }
                            nt30Var = kt30Var;
                            break;
                        } else {
                            rd50Var.k(4);
                            int iP4 = rd50Var.p();
                            int iP5 = rd50Var.p();
                            rd50Var.k(4);
                            int iP6 = rd50Var.p();
                            switch (iP6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str3 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str3 = "video/avc";
                                    break;
                                case 842289229:
                                    str3 = "video/mp42";
                                    break;
                                case 859066445:
                                    str3 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str3 = "video/mjpeg";
                                    break;
                                default:
                                    str3 = null;
                                    break;
                            }
                            if (str3 != null) {
                                r570 r570Var2 = new r570();
                                r570Var2.s = iP4;
                                r570Var2.t = iP5;
                                r570Var2.c(str3);
                                nt30Var = new nt30(new r670(r570Var2));
                            } else {
                                n830.i(iP6, "Ignoring track with unsupported compression ", "StreamFormatChunk");
                                nt30Var = kt30Var;
                            }
                        }
                        break;
                    case 1751742049:
                        int iP7 = rd50Var.p();
                        rd50Var.k(8);
                        int iP8 = rd50Var.p();
                        int iP9 = rd50Var.p();
                        rd50Var.k(4);
                        rd50Var.p();
                        rd50Var.k(12);
                        nt30Var = new jt30(iP7, iP8, iP9);
                        break;
                    case 1752331379:
                        int iP10 = rd50Var.p();
                        rd50Var.k(12);
                        rd50Var.p();
                        int iP11 = rd50Var.p();
                        int iP12 = rd50Var.p();
                        rd50Var.k(4);
                        int iP13 = rd50Var.p();
                        int iP14 = rd50Var.p();
                        rd50Var.k(4);
                        kt30Var = new kt30(iP10, iP11, iP12, iP13, iP14, rd50Var.p());
                        nt30Var = kt30Var;
                        break;
                    case 1852994675:
                        nt30Var = new ot30(rd50Var.b(rd50Var.n(), StandardCharsets.UTF_8));
                        break;
                    default:
                        nt30Var = kt30Var;
                        break;
                }
            } else {
                nt30Var = c(rd50Var.p(), rd50Var);
            }
            if (nt30Var != null) {
                if (nt30Var.b() == 1752331379) {
                    iA = ((kt30) nt30Var).a();
                }
                int length = objArrCopyOf.length;
                int i5 = i3 + 1;
                int iD = i160.d(length, i5);
                if (iD > length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                }
                objArrCopyOf[i3] = nt30Var;
                i3 = i5;
            }
            rd50Var.j(iP2);
            rd50Var.i(i2);
        }
        return new mt30(i, o160.s(i3, objArrCopyOf));
    }

    public final zs30 a(Class cls) {
        o160 o160Var = this.a;
        int size = o160Var.size();
        int i = 0;
        while (i < size) {
            zs30 zs30Var = (zs30) o160Var.get(i);
            i++;
            if (zs30Var.getClass() == cls) {
                return zs30Var;
            }
        }
        return null;
    }

    @Override // defpackage.zs30
    public final int b() {
        return this.b;
    }
}
