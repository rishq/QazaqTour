package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yb4 extends bc4 {
    public final lop h = new lop();
    public final xb4 i = new xb4((byte) 1);
    public int j = -1;
    public final int k;
    public final wb4[] l;
    public wb4 m;
    public List n;
    public List o;
    public xb4 p;
    public int q;

    public yb4(int i, List list) {
        this.k = i == -1 ? 1 : i;
        if (list != null) {
            byte[] bArr = gs4.a;
            if (list.size() == 1 && ((byte[]) list.get(0)).length == 1) {
                byte b = ((byte[]) list.get(0))[0];
            }
        }
        this.l = new wb4[8];
        int i2 = 0;
        while (true) {
            wb4[] wb4VarArr = this.l;
            if (i2 >= 8) {
                this.m = wb4VarArr[0];
                return;
            } else {
                wb4VarArr[i2] = new wb4();
                i2++;
            }
        }
    }

    @Override // defpackage.bc4
    public final cc4 f() {
        List list = this.n;
        this.o = list;
        list.getClass();
        return new cc4(list);
    }

    @Override // defpackage.bc4, defpackage.yh8
    public final void flush() {
        super.flush();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        l();
        this.p = null;
    }

    @Override // defpackage.bc4
    public final void g(zb4 zb4Var) {
        xb4 xb4Var;
        ByteBuffer byteBuffer = zb4Var.f;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        lop lopVar = this.h;
        lopVar.K(iLimit, bArrArray);
        while (lopVar.a() >= 3) {
            int iZ = lopVar.z();
            int i = iZ & 3;
            boolean z = (iZ & 4) == 4;
            byte bZ = (byte) lopVar.z();
            byte bZ2 = (byte) lopVar.z();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        j();
                        int i2 = (bZ & 192) >> 6;
                        int i3 = this.j;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            l();
                            sm30.I("Cea708Decoder", "Sequence number discontinuity. previous=" + this.j + " current=" + i2);
                        }
                        this.j = i2;
                        int i4 = bZ & 63;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        xb4Var = new xb4(i2, i4);
                        this.p = xb4Var;
                        byte[] bArr = xb4Var.b;
                        xb4Var.e = 1;
                        bArr[0] = bZ2;
                    } else {
                        ln1.w(i == 2);
                        xb4Var = this.p;
                        if (xb4Var == null) {
                            sm30.t("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = xb4Var.b;
                            int i5 = xb4Var.e;
                            int i6 = i5 + 1;
                            xb4Var.e = i6;
                            bArr2[i5] = bZ;
                            xb4Var.e = i5 + 2;
                            bArr2[i6] = bZ2;
                        }
                    }
                    if (xb4Var.e == (xb4Var.d * 2) - 1) {
                        j();
                    }
                }
            }
        }
    }

    @Override // defpackage.bc4
    public final boolean i() {
        return this.n != this.o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:228:0x053d  */
    public final void j() {
        char c;
        boolean z;
        xb4 xb4Var = this.p;
        if (xb4Var == null) {
            return;
        }
        int i = 2;
        if (xb4Var.e != (xb4Var.d * 2) - 1) {
            sm30.s("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.d * 2) - 1) + ", but current index is " + this.p.e + " (sequence number " + this.p.c + ");");
        }
        xb4 xb4Var2 = this.p;
        byte[] bArr = xb4Var2.b;
        int i2 = xb4Var2.e;
        xb4 xb4Var3 = this.i;
        xb4Var3.k(i2, bArr);
        boolean z2 = false;
        while (xb4Var3.b() > 0) {
            int i3 = 3;
            int iG = xb4Var3.g(3);
            int iG2 = xb4Var3.g(5);
            if (iG == 7) {
                xb4Var3.o(i);
                iG = xb4Var3.g(6);
                if (iG < 7) {
                    cy3.q(iG, "Invalid extended service number: ", "Cea708Decoder");
                }
            }
            if (iG2 == 0) {
                if (iG != 0) {
                    sm30.I("Cea708Decoder", "serviceNumber is non-zero (" + iG + ") when blockSize is 0");
                }
                if (z2) {
                    this.n = k();
                }
                this.p = null;
            }
            if (iG != this.k) {
                xb4Var3.p(iG2);
            } else {
                int iE = (iG2 * 8) + xb4Var3.e();
                while (xb4Var3.e() < iE) {
                    int iG3 = xb4Var3.g(8);
                    if (iG3 != 16) {
                        if (iG3 <= 31) {
                            if (iG3 != 0) {
                                if (iG3 == i3) {
                                    this.n = k();
                                } else if (iG3 != 8) {
                                    switch (iG3) {
                                        case 12:
                                            l();
                                            break;
                                        case 13:
                                            this.m.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (iG3 >= 17 && iG3 <= 23) {
                                                sm30.I("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + iG3);
                                                xb4Var3.o(8);
                                            } else if (iG3 < 24 || iG3 > 31) {
                                                cy3.q(iG3, "Invalid C0 command: ", "Cea708Decoder");
                                            } else {
                                                sm30.I("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + iG3);
                                                xb4Var3.o(16);
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.m.b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (iG3 <= 127) {
                            wb4 wb4Var = this.m;
                            if (iG3 == 127) {
                                wb4Var.a((char) 9835);
                            } else {
                                wb4Var.a((char) (iG3 & 255));
                            }
                            z2 = true;
                        } else {
                            if (iG3 <= 159) {
                                wb4[] wb4VarArr = this.l;
                                switch (iG3) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                        z = true;
                                        int i4 = iG3 - 128;
                                        if (this.q != i4) {
                                            this.q = i4;
                                            this.m = wb4VarArr[i4];
                                        }
                                        break;
                                    case SyslogConstants.LOG_LOCAL1 /* 136 */:
                                        z = true;
                                        for (int i5 = 1; i5 <= 8; i5++) {
                                            if (xb4Var3.f()) {
                                                wb4 wb4Var2 = wb4VarArr[8 - i5];
                                                wb4Var2.a.clear();
                                                wb4Var2.b.clear();
                                                wb4Var2.o = -1;
                                                wb4Var2.p = -1;
                                                wb4Var2.q = -1;
                                                wb4Var2.s = -1;
                                                wb4Var2.u = 0;
                                            }
                                        }
                                        break;
                                    case 137:
                                        for (int i6 = 1; i6 <= 8; i6++) {
                                            if (xb4Var3.f()) {
                                                wb4VarArr[8 - i6].d = true;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 138:
                                        for (int i7 = 1; i7 <= 8; i7++) {
                                            if (xb4Var3.f()) {
                                                wb4VarArr[8 - i7].d = false;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 139:
                                        for (int i8 = 1; i8 <= 8; i8++) {
                                            if (xb4Var3.f()) {
                                                wb4 wb4Var3 = wb4VarArr[8 - i8];
                                                wb4Var3.d = !wb4Var3.d;
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 140:
                                        for (int i9 = 1; i9 <= 8; i9++) {
                                            if (xb4Var3.f()) {
                                                wb4VarArr[8 - i9].d();
                                            }
                                        }
                                        z = true;
                                        break;
                                    case 141:
                                        xb4Var3.o(8);
                                        z = true;
                                        break;
                                    case 142:
                                        z = true;
                                        break;
                                    case 143:
                                        l();
                                        z = true;
                                        break;
                                    case SyslogConstants.LOG_LOCAL2 /* 144 */:
                                        int i10 = i;
                                        if (this.m.c) {
                                            xb4Var3.g(4);
                                            xb4Var3.g(i10);
                                            xb4Var3.g(i10);
                                            boolean zF = xb4Var3.f();
                                            boolean zF2 = xb4Var3.f();
                                            i3 = 3;
                                            xb4Var3.g(3);
                                            xb4Var3.g(3);
                                            this.m.e(zF, zF2);
                                            z = true;
                                        } else {
                                            xb4Var3.o(16);
                                            z = true;
                                            i3 = 3;
                                        }
                                        break;
                                    case 145:
                                        if (this.m.c) {
                                            int iC = wb4.c(xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2));
                                            int iC2 = wb4.c(xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2));
                                            xb4Var3.o(2);
                                            wb4.c(xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2), 0);
                                            this.m.f(iC, iC2);
                                        } else {
                                            xb4Var3.o(24);
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                    case 146:
                                        if (this.m.c) {
                                            xb4Var3.o(4);
                                            int iG4 = xb4Var3.g(4);
                                            xb4Var3.o(2);
                                            xb4Var3.g(6);
                                            wb4 wb4Var4 = this.m;
                                            if (wb4Var4.u != iG4) {
                                                wb4Var4.a('\n');
                                            }
                                            wb4Var4.u = iG4;
                                        } else {
                                            xb4Var3.o(16);
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                    case 147:
                                    case 148:
                                    case 149:
                                    case 150:
                                    default:
                                        cy3.q(iG3, "Invalid C1 command: ", "Cea708Decoder");
                                        z = true;
                                        break;
                                    case 151:
                                        if (this.m.c) {
                                            int iC3 = wb4.c(xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2));
                                            xb4Var3.g(2);
                                            wb4.c(xb4Var3.g(2), xb4Var3.g(2), xb4Var3.g(2), 0);
                                            xb4Var3.f();
                                            xb4Var3.f();
                                            xb4Var3.g(2);
                                            xb4Var3.g(2);
                                            int iG5 = xb4Var3.g(2);
                                            xb4Var3.o(8);
                                            wb4 wb4Var5 = this.m;
                                            wb4Var5.n = iC3;
                                            wb4Var5.k = iG5;
                                        } else {
                                            xb4Var3.o(32);
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                    case SyslogConstants.LOG_LOCAL3 /* 152 */:
                                    case 153:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case 159:
                                        int i11 = iG3 - 152;
                                        wb4 wb4Var6 = wb4VarArr[i11];
                                        xb4Var3.o(i);
                                        boolean zF3 = xb4Var3.f();
                                        xb4Var3.o(i);
                                        int iG6 = xb4Var3.g(i3);
                                        boolean zF4 = xb4Var3.f();
                                        int iG7 = xb4Var3.g(7);
                                        int iG8 = xb4Var3.g(8);
                                        int iG9 = xb4Var3.g(4);
                                        int iG10 = xb4Var3.g(4);
                                        xb4Var3.o(i);
                                        xb4Var3.o(6);
                                        xb4Var3.o(i);
                                        int iG11 = xb4Var3.g(3);
                                        int iG12 = xb4Var3.g(3);
                                        ArrayList arrayList = wb4Var6.a;
                                        wb4Var6.c = true;
                                        wb4Var6.d = zF3;
                                        wb4Var6.e = iG6;
                                        wb4Var6.f = zF4;
                                        wb4Var6.g = iG7;
                                        wb4Var6.h = iG8;
                                        wb4Var6.i = iG9;
                                        int i12 = iG10 + 1;
                                        if (wb4Var6.j != i12) {
                                            wb4Var6.j = i12;
                                            while (true) {
                                                if (arrayList.size() >= wb4Var6.j || arrayList.size() >= 15) {
                                                    arrayList.remove(0);
                                                }
                                            }
                                        }
                                        if (iG11 != 0 && wb4Var6.l != iG11) {
                                            wb4Var6.l = iG11;
                                            int i13 = iG11 - 1;
                                            int i14 = wb4.B[i13];
                                            boolean z3 = wb4.A[i13];
                                            int i15 = wb4.y[i13];
                                            int i16 = wb4.z[i13];
                                            int i17 = wb4.x[i13];
                                            wb4Var6.n = i14;
                                            wb4Var6.k = i17;
                                        }
                                        if (iG12 != 0 && wb4Var6.m != iG12) {
                                            wb4Var6.m = iG12;
                                            int i18 = iG12 - 1;
                                            int i19 = wb4.D[i18];
                                            int i20 = wb4.C[i18];
                                            wb4Var6.e(false, false);
                                            wb4Var6.f(wb4.v, wb4.E[i18]);
                                        }
                                        if (this.q != i11) {
                                            this.q = i11;
                                            this.m = wb4VarArr[i11];
                                        }
                                        z = true;
                                        i3 = 3;
                                        break;
                                }
                            } else {
                                z = true;
                                if (iG3 <= 255) {
                                    this.m.a((char) (iG3 & 255));
                                } else {
                                    cy3.q(iG3, "Invalid base command: ", "Cea708Decoder");
                                }
                                i = 2;
                                c = 7;
                            }
                            z2 = z;
                            i = 2;
                            c = 7;
                        }
                        c = 7;
                    } else {
                        int iG13 = xb4Var3.g(8);
                        if (iG13 <= 31) {
                            c = 7;
                            if (iG13 > 7) {
                                if (iG13 <= 15) {
                                    xb4Var3.o(8);
                                } else if (iG13 <= 23) {
                                    xb4Var3.o(16);
                                } else if (iG13 <= 31) {
                                    xb4Var3.o(24);
                                }
                            }
                        } else {
                            c = 7;
                            if (iG13 <= 127) {
                                if (iG13 == 32) {
                                    this.m.a(' ');
                                } else if (iG13 == 33) {
                                    this.m.a((char) 160);
                                } else if (iG13 == 37) {
                                    this.m.a((char) 8230);
                                } else if (iG13 == 42) {
                                    this.m.a((char) 352);
                                } else if (iG13 == 44) {
                                    this.m.a((char) 338);
                                } else if (iG13 == 63) {
                                    this.m.a((char) 376);
                                } else if (iG13 == 57) {
                                    this.m.a((char) 8482);
                                } else if (iG13 == 58) {
                                    this.m.a((char) 353);
                                } else if (iG13 == 60) {
                                    this.m.a((char) 339);
                                } else if (iG13 != 61) {
                                    switch (iG13) {
                                        case 48:
                                            this.m.a((char) 9608);
                                            break;
                                        case 49:
                                            this.m.a((char) 8216);
                                            break;
                                        case 50:
                                            this.m.a((char) 8217);
                                            break;
                                        case 51:
                                            this.m.a((char) 8220);
                                            break;
                                        case 52:
                                            this.m.a((char) 8221);
                                            break;
                                        case 53:
                                            this.m.a((char) 8226);
                                            break;
                                        default:
                                            switch (iG13) {
                                                case 118:
                                                    this.m.a((char) 8539);
                                                    break;
                                                case 119:
                                                    this.m.a((char) 8540);
                                                    break;
                                                case SyslogConstants.LOG_CLOCK /* 120 */:
                                                    this.m.a((char) 8541);
                                                    break;
                                                case 121:
                                                    this.m.a((char) 8542);
                                                    break;
                                                case 122:
                                                    this.m.a((char) 9474);
                                                    break;
                                                case 123:
                                                    this.m.a((char) 9488);
                                                    break;
                                                case 124:
                                                    this.m.a((char) 9492);
                                                    break;
                                                case 125:
                                                    this.m.a((char) 9472);
                                                    break;
                                                case 126:
                                                    this.m.a((char) 9496);
                                                    break;
                                                case ModuleDescriptor.MODULE_VERSION /* 127 */:
                                                    this.m.a((char) 9484);
                                                    break;
                                                default:
                                                    cy3.q(iG13, "Invalid G2 character: ", "Cea708Decoder");
                                                    break;
                                            }
                                            break;
                                    }
                                } else {
                                    this.m.a((char) 8480);
                                }
                                i = 2;
                                z2 = true;
                            } else if (iG13 > 159) {
                                i = 2;
                                if (iG13 <= 255) {
                                    if (iG13 == 160) {
                                        this.m.a((char) 13252);
                                    } else {
                                        cy3.q(iG13, "Invalid G3 character: ", "Cea708Decoder");
                                        this.m.a('_');
                                    }
                                    z2 = true;
                                } else {
                                    cy3.q(iG13, "Invalid extended command: ", "Cea708Decoder");
                                }
                            } else if (iG13 <= 135) {
                                xb4Var3.o(32);
                            } else if (iG13 <= 143) {
                                xb4Var3.o(40);
                            } else if (iG13 <= 159) {
                                i = 2;
                                xb4Var3.o(2);
                                xb4Var3.o(xb4Var3.g(6) * 8);
                            }
                        }
                        i = 2;
                    }
                    i = i;
                }
            }
        }
        if (z2) {
            this.n = k();
        }
        this.p = null;
    }

    public final List k() {
        Layout.Alignment alignment;
        float f;
        float f2;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            wb4[] wb4VarArr = this.l;
            wb4 wb4Var = wb4VarArr[i];
            if (wb4Var.c && (!wb4Var.a.isEmpty() || wb4Var.b.length() != 0)) {
                wb4 wb4Var2 = wb4VarArr[i];
                if (wb4Var2.d) {
                    ArrayList arrayList2 = wb4Var2.a;
                    vb4 vb4Var = null;
                    if (wb4Var2.c && (!arrayList2.isEmpty() || wb4Var2.b.length() != 0)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i2));
                            spannableStringBuilder.append('\n');
                        }
                        spannableStringBuilder.append((CharSequence) wb4Var2.b());
                        int i3 = wb4Var2.k;
                        if (i3 == 0) {
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else if (i3 == 1) {
                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        } else if (i3 != 2) {
                            if (i3 != 3) {
                                rbc.g(wb4Var2.k, "Unexpected justification value: ");
                                return null;
                            }
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                        } else {
                            alignment = Layout.Alignment.ALIGN_CENTER;
                        }
                        Layout.Alignment alignment2 = alignment;
                        boolean z = wb4Var2.f;
                        int i4 = wb4Var2.h;
                        int i5 = wb4Var2.g;
                        if (z) {
                            f = i4 / 99.0f;
                            f2 = i5 / 99.0f;
                        } else {
                            f = i4 / 209.0f;
                            f2 = i5 / 74.0f;
                        }
                        float f3 = (f * 0.9f) + 0.05f;
                        float f4 = (f2 * 0.9f) + 0.05f;
                        int i6 = wb4Var2.i;
                        int i7 = i6 / 3;
                        int i8 = i7 == 0 ? 0 : i7 == 1 ? 1 : 2;
                        int i9 = i6 % 3;
                        int i10 = i9 == 0 ? 0 : i9 == 1 ? 1 : 2;
                        int i11 = wb4Var2.n;
                        vb4Var = new vb4(spannableStringBuilder, alignment2, f4, i8, f3, i10, i11 != wb4.w, i11, wb4Var2.e);
                    }
                    if (vb4Var != null) {
                        arrayList.add(vb4Var);
                    }
                } else {
                    continue;
                }
            }
        }
        Collections.sort(arrayList, vb4.c);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList3.add(((vb4) arrayList.get(i12)).a);
        }
        return Collections.unmodifiableList(arrayList3);
    }

    public final void l() {
        for (int i = 0; i < 8; i++) {
            this.l[i].d();
        }
    }
}
