package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ub4 extends bc4 {
    public final int i;
    public final boolean j;
    public final boolean k;
    public List o;
    public List p;
    public byte q;
    public byte r;
    public boolean s;
    public boolean t;
    public byte u;
    public byte v;
    public boolean x;
    public long y;
    public static final int[] z = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, SyslogConstants.LOG_AUDIT, 105, 106, 107, 108, 109, 110, 111, SyslogConstants.LOG_ALERT, 113, 114, 115, 116, 117, 118, 119, SyslogConstants.LOG_CLOCK, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] D = {174, SyslogConstants.LOG_LOCAL6, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final lop h = new lop();
    public final ArrayList m = new ArrayList();
    public tb4 n = new tb4(0, 4);
    public int w = 0;
    public final long l = 16000000;

    public ub4(String str, int i) {
        this.i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.k = false;
            this.j = false;
        } else if (i == 2) {
            this.k = true;
            this.j = false;
        } else if (i == 3) {
            this.k = false;
            this.j = true;
        } else if (i != 4) {
            sm30.I("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.k = false;
            this.j = false;
        } else {
            this.k = true;
            this.j = true;
        }
        l(0);
        k();
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // defpackage.bc4
    public final cc4 f() {
        List list = this.o;
        this.p = list;
        list.getClass();
        return new cc4(list);
    }

    @Override // defpackage.bc4, defpackage.yh8
    public final void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        l(0);
        this.r = (byte) 4;
        this.n.h = (byte) 4;
        k();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
        this.y = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0198  */
    /* JADX WARN: Code duplicated, block: B:123:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:134:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01da  */
    /* JADX WARN: Code duplicated, block: B:148:0x0205 A[LOOP:1: B:146:0x01ff->B:148:0x0205, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x0209  */
    /* JADX WARN: Code duplicated, block: B:151:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x0211  */
    /* JADX WARN: Code duplicated, block: B:153:0x0216  */
    /* JADX WARN: Code duplicated, block: B:154:0x021d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0228  */
    /* JADX WARN: Code duplicated, block: B:156:0x0233  */
    /* JADX WARN: Code duplicated, block: B:157:0x023e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0243  */
    /* JADX WARN: Code duplicated, block: B:159:0x0248  */
    /* JADX WARN: Code duplicated, block: B:161:0x0259  */
    /* JADX WARN: Code duplicated, block: B:179:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0102  */
    /* JADX WARN: Code duplicated, block: B:91:0x012a  */
    /* JADX WARN: Code duplicated, block: B:93:0x012e  */
    @Override // defpackage.bc4
    public final void g(zb4 zb4Var) {
        boolean z2;
        int i;
        int[] iArr;
        int i2;
        int i3;
        byte b;
        ArrayList arrayList;
        int iMin;
        ByteBuffer byteBuffer = zb4Var.f;
        byteBuffer.getClass();
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        lop lopVar = this.h;
        lopVar.K(iLimit, bArrArray);
        boolean z3 = false;
        while (true) {
            int iA = lopVar.a();
            int i4 = this.i;
            if (iA < i4) {
                if (z3) {
                    byte b2 = this.q;
                    if (b2 == 1 || b2 == 3) {
                        this.o = j();
                        this.y = this.e;
                        return;
                    }
                    return;
                }
                return;
            }
            int iZ = i4 == 2 ? -4 : lopVar.z();
            int iZ2 = lopVar.z();
            int iZ3 = lopVar.z();
            if ((iZ & 2) == 0 && (iZ & 1) == this.j) {
                byte b3 = (byte) (iZ2 & ModuleDescriptor.MODULE_VERSION);
                byte b4 = (byte) (iZ3 & ModuleDescriptor.MODULE_VERSION);
                if (b3 != 0 || b4 != 0) {
                    boolean z4 = this.s;
                    if ((iZ & 4) == 4) {
                        boolean[] zArr = G;
                        if (zArr[iZ2] && zArr[iZ3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.s = z2;
                    if (!z2 || (b3 & 240) != 16) {
                        this.t = false;
                        if (!z2) {
                            if (1 > b3 && b3 <= 15) {
                                this.x = false;
                            } else if ((b3 & 246) == 20) {
                                if (b4 == 32 && b4 != 47) {
                                    switch (b4) {
                                        default:
                                            switch (b4) {
                                                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                                case ct10.UUID_FIELD_NUMBER /* 43 */:
                                                    this.x = false;
                                                    break;
                                            }
                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                            this.x = true;
                                            break;
                                    }
                                } else {
                                    this.x = true;
                                }
                            }
                            if (this.x) {
                                i = b3 & 224;
                                if (i == 0) {
                                    this.w = (b3 >> 3) & 1;
                                }
                                if (this.w != this.k) {
                                    if (i == 0) {
                                        i2 = b3 & 247;
                                        if (i2 == 17 || (b4 & 240) != 48) {
                                            i3 = b3 & 246;
                                            if (i3 != 18 && (b4 & 224) == 32) {
                                                this.n.b();
                                                this.n.a((char) ((b3 & 1) == 0 ? E[b4 & 31] : F[b4 & 31]));
                                            } else if (i2 != 17 && (b4 & 240) == 32) {
                                                this.n.a(' ');
                                                boolean z5 = (b4 & 1) == 1;
                                                tb4 tb4Var = this.n;
                                                tb4Var.a.add(new sb4((b4 >> 1) & 7, tb4Var.c.length(), z5));
                                            } else if ((b3 & 240) != 16 && (b4 & 192) == 64) {
                                                int i5 = z[b3 & 7];
                                                if ((b4 & HttpConstants.SP) != 0) {
                                                    i5++;
                                                }
                                                tb4 tb4Var2 = this.n;
                                                if (i5 != tb4Var2.d) {
                                                    if (this.q != 1 && !tb4Var2.e()) {
                                                        tb4 tb4Var3 = new tb4(this.q, this.r);
                                                        this.n = tb4Var3;
                                                        this.m.add(tb4Var3);
                                                    }
                                                    tb4Var2 = this.n;
                                                    tb4Var2.d = i5;
                                                }
                                                boolean z6 = (b4 & 16) == 16;
                                                int i6 = (b4 >> 1) & 7;
                                                tb4Var2.a.add(new sb4(z6 ? 8 : i6, tb4Var2.c.length(), (b4 & 1) == 1));
                                                if (z6) {
                                                    this.n.e = A[i6];
                                                }
                                            } else if (i2 != 23 && b4 >= 33 && b4 <= 35) {
                                                this.n.f = b4 - 32;
                                            } else if (i3 == 20 && (b4 & 240) == 32) {
                                                if (b4 == 32) {
                                                    l(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                            l(1);
                                                            this.r = (byte) 2;
                                                            this.n.h = (byte) 2;
                                                            break;
                                                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                            l(1);
                                                            this.r = (byte) 3;
                                                            this.n.h = (byte) 3;
                                                            break;
                                                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                            l(1);
                                                            this.r = (byte) 4;
                                                            this.n.h = (byte) 4;
                                                            break;
                                                        default:
                                                            b = this.q;
                                                            if (b != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.o = Collections.EMPTY_LIST;
                                                                            if (b != 1 || b == 3) {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (b == 1 && !this.n.e()) {
                                                                                tb4 tb4Var4 = this.n;
                                                                                arrayList = tb4Var4.b;
                                                                                arrayList.add(tb4Var4.d());
                                                                                tb4Var4.c.setLength(0);
                                                                                tb4Var4.a.clear();
                                                                                iMin = Math.min((int) tb4Var4.h, tb4Var4.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            this.n.a((char) D[b4 & 15]);
                                        }
                                    } else {
                                        tb4 tb4Var5 = this.n;
                                        iArr = C;
                                        tb4Var5.a((char) iArr[(b3 & 127) - 32]);
                                        if ((b4 & 224) != 0) {
                                            this.n.a((char) iArr[(b4 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            k();
                            z3 = true;
                        }
                    } else if (this.t && this.u == b3 && this.v == b4) {
                        this.t = false;
                    } else {
                        this.t = true;
                        this.u = b3;
                        this.v = b4;
                        if (!z2) {
                            if (1 > b3) {
                                if ((b3 & 246) == 20) {
                                    if (b4 == 32) {
                                        this.x = true;
                                    } else {
                                        this.x = true;
                                    }
                                }
                            } else if ((b3 & 246) == 20) {
                                if (b4 == 32) {
                                    this.x = true;
                                } else {
                                    this.x = true;
                                }
                            }
                            if (this.x) {
                                i = b3 & 224;
                                if (i == 0) {
                                    this.w = (b3 >> 3) & 1;
                                }
                                if (this.w != this.k) {
                                    if (i == 0) {
                                        i2 = b3 & 247;
                                        if (i2 == 17) {
                                            i3 = b3 & 246;
                                            if (i3 != 18) {
                                                if (i2 != 17) {
                                                    if ((b3 & 240) != 16) {
                                                        if (i2 != 23) {
                                                            if (i3 == 20) {
                                                                if (b4 == 32) {
                                                                    l(2);
                                                                } else if (b4 != 41) {
                                                                    switch (b4) {
                                                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                            l(1);
                                                                            this.r = (byte) 2;
                                                                            this.n.h = (byte) 2;
                                                                            break;
                                                                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                            l(1);
                                                                            this.r = (byte) 3;
                                                                            this.n.h = (byte) 3;
                                                                            break;
                                                                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                            l(1);
                                                                            this.r = (byte) 4;
                                                                            this.n.h = (byte) 4;
                                                                            break;
                                                                        default:
                                                                            b = this.q;
                                                                            if (b != 0) {
                                                                                if (b4 != 33) {
                                                                                    switch (b4) {
                                                                                        case 44:
                                                                                            this.o = Collections.EMPTY_LIST;
                                                                                            if (b != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (b == 1) {
                                                                                                tb4 tb4Var6 = this.n;
                                                                                                arrayList = tb4Var6.b;
                                                                                                arrayList.add(tb4Var6.d());
                                                                                                tb4Var6.c.setLength(0);
                                                                                                tb4Var6.a.clear();
                                                                                                iMin = Math.min((int) tb4Var6.h, tb4Var6.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var7 = this.n;
                                                                                            arrayList = tb4Var7.b;
                                                                                            arrayList.add(tb4Var7.d());
                                                                                            tb4Var7.c.setLength(0);
                                                                                            tb4Var7.a.clear();
                                                                                            iMin = Math.min((int) tb4Var7.h, tb4Var7.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var8 = this.n;
                                                                                            arrayList = tb4Var8.b;
                                                                                            arrayList.add(tb4Var8.d());
                                                                                            tb4Var8.c.setLength(0);
                                                                                            tb4Var8.a.clear();
                                                                                            iMin = Math.min((int) tb4Var8.h, tb4Var8.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var9 = this.n;
                                                                                        arrayList = tb4Var9.b;
                                                                                        arrayList.add(tb4Var9.d());
                                                                                        tb4Var9.c.setLength(0);
                                                                                        tb4Var9.a.clear();
                                                                                        iMin = Math.min((int) tb4Var9.h, tb4Var9.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var10 = this.n;
                                                                                            arrayList = tb4Var10.b;
                                                                                            arrayList.add(tb4Var10.d());
                                                                                            tb4Var10.c.setLength(0);
                                                                                            tb4Var10.a.clear();
                                                                                            iMin = Math.min((int) tb4Var10.h, tb4Var10.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var11 = this.n;
                                                                                        arrayList = tb4Var11.b;
                                                                                        arrayList.add(tb4Var11.d());
                                                                                        tb4Var11.c.setLength(0);
                                                                                        tb4Var11.a.clear();
                                                                                        iMin = Math.min((int) tb4Var11.h, tb4Var11.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var12 = this.n;
                                                                                        arrayList = tb4Var12.b;
                                                                                        arrayList.add(tb4Var12.d());
                                                                                        tb4Var12.c.setLength(0);
                                                                                        tb4Var12.a.clear();
                                                                                        iMin = Math.min((int) tb4Var12.h, tb4Var12.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var13 = this.n;
                                                                                    arrayList = tb4Var13.b;
                                                                                    arrayList.add(tb4Var13.d());
                                                                                    tb4Var13.c.setLength(0);
                                                                                    tb4Var13.a.clear();
                                                                                    iMin = Math.min((int) tb4Var13.h, tb4Var13.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 17) {
                                                if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var14 = this.n;
                                                                                            arrayList = tb4Var14.b;
                                                                                            arrayList.add(tb4Var14.d());
                                                                                            tb4Var14.c.setLength(0);
                                                                                            tb4Var14.a.clear();
                                                                                            iMin = Math.min((int) tb4Var14.h, tb4Var14.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var15 = this.n;
                                                                                        arrayList = tb4Var15.b;
                                                                                        arrayList.add(tb4Var15.d());
                                                                                        tb4Var15.c.setLength(0);
                                                                                        tb4Var15.a.clear();
                                                                                        iMin = Math.min((int) tb4Var15.h, tb4Var15.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var16 = this.n;
                                                                                        arrayList = tb4Var16.b;
                                                                                        arrayList.add(tb4Var16.d());
                                                                                        tb4Var16.c.setLength(0);
                                                                                        tb4Var16.a.clear();
                                                                                        iMin = Math.min((int) tb4Var16.h, tb4Var16.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var17 = this.n;
                                                                                    arrayList = tb4Var17.b;
                                                                                    arrayList.add(tb4Var17.d());
                                                                                    tb4Var17.c.setLength(0);
                                                                                    tb4Var17.a.clear();
                                                                                    iMin = Math.min((int) tb4Var17.h, tb4Var17.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b3 & 240) != 16) {
                                                if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var18 = this.n;
                                                                                        arrayList = tb4Var18.b;
                                                                                        arrayList.add(tb4Var18.d());
                                                                                        tb4Var18.c.setLength(0);
                                                                                        tb4Var18.a.clear();
                                                                                        iMin = Math.min((int) tb4Var18.h, tb4Var18.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var19 = this.n;
                                                                                    arrayList = tb4Var19.b;
                                                                                    arrayList.add(tb4Var19.d());
                                                                                    tb4Var19.c.setLength(0);
                                                                                    tb4Var19.a.clear();
                                                                                    iMin = Math.min((int) tb4Var19.h, tb4Var19.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 23) {
                                                if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var110 = this.n;
                                                                                    arrayList = tb4Var110.b;
                                                                                    arrayList.add(tb4Var110.d());
                                                                                    tb4Var110.c.setLength(0);
                                                                                    tb4Var110.a.clear();
                                                                                    iMin = Math.min((int) tb4Var110.h, tb4Var110.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 == 20) {
                                                if (b4 == 32) {
                                                    l(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                            l(1);
                                                            this.r = (byte) 2;
                                                            this.n.h = (byte) 2;
                                                            break;
                                                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                            l(1);
                                                            this.r = (byte) 3;
                                                            this.n.h = (byte) 3;
                                                            break;
                                                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                            l(1);
                                                            this.r = (byte) 4;
                                                            this.n.h = (byte) 4;
                                                            break;
                                                        default:
                                                            b = this.q;
                                                            if (b != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.o = Collections.EMPTY_LIST;
                                                                            if (b != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (b == 1) {
                                                                                tb4 tb4Var111 = this.n;
                                                                                arrayList = tb4Var111.b;
                                                                                arrayList.add(tb4Var111.d());
                                                                                tb4Var111.c.setLength(0);
                                                                                tb4Var111.a.clear();
                                                                                iMin = Math.min((int) tb4Var111.h, tb4Var111.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        } else {
                                            i3 = b3 & 246;
                                            if (i3 != 18) {
                                                if (i2 != 17) {
                                                    if ((b3 & 240) != 16) {
                                                        if (i2 != 23) {
                                                            if (i3 == 20) {
                                                                if (b4 == 32) {
                                                                    l(2);
                                                                } else if (b4 != 41) {
                                                                    switch (b4) {
                                                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                            l(1);
                                                                            this.r = (byte) 2;
                                                                            this.n.h = (byte) 2;
                                                                            break;
                                                                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                            l(1);
                                                                            this.r = (byte) 3;
                                                                            this.n.h = (byte) 3;
                                                                            break;
                                                                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                            l(1);
                                                                            this.r = (byte) 4;
                                                                            this.n.h = (byte) 4;
                                                                            break;
                                                                        default:
                                                                            b = this.q;
                                                                            if (b != 0) {
                                                                                if (b4 != 33) {
                                                                                    switch (b4) {
                                                                                        case 44:
                                                                                            this.o = Collections.EMPTY_LIST;
                                                                                            if (b != 1) {
                                                                                                k();
                                                                                            } else {
                                                                                                k();
                                                                                            }
                                                                                            break;
                                                                                        case 45:
                                                                                            if (b == 1) {
                                                                                                tb4 tb4Var112 = this.n;
                                                                                                arrayList = tb4Var112.b;
                                                                                                arrayList.add(tb4Var112.d());
                                                                                                tb4Var112.c.setLength(0);
                                                                                                tb4Var112.a.clear();
                                                                                                iMin = Math.min((int) tb4Var112.h, tb4Var112.d);
                                                                                                while (arrayList.size() >= iMin) {
                                                                                                    arrayList.remove(0);
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        case 46:
                                                                                            k();
                                                                                            break;
                                                                                        case 47:
                                                                                            this.o = j();
                                                                                            k();
                                                                                            break;
                                                                                    }
                                                                                } else {
                                                                                    this.n.b();
                                                                                    break;
                                                                                }
                                                                            }
                                                                            break;
                                                                    }
                                                                } else {
                                                                    l(3);
                                                                }
                                                            }
                                                        } else if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var113 = this.n;
                                                                                            arrayList = tb4Var113.b;
                                                                                            arrayList.add(tb4Var113.d());
                                                                                            tb4Var113.c.setLength(0);
                                                                                            tb4Var113.a.clear();
                                                                                            iMin = Math.min((int) tb4Var113.h, tb4Var113.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var114 = this.n;
                                                                                            arrayList = tb4Var114.b;
                                                                                            arrayList.add(tb4Var114.d());
                                                                                            tb4Var114.c.setLength(0);
                                                                                            tb4Var114.a.clear();
                                                                                            iMin = Math.min((int) tb4Var114.h, tb4Var114.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var115 = this.n;
                                                                                        arrayList = tb4Var115.b;
                                                                                        arrayList.add(tb4Var115.d());
                                                                                        tb4Var115.c.setLength(0);
                                                                                        tb4Var115.a.clear();
                                                                                        iMin = Math.min((int) tb4Var115.h, tb4Var115.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var116 = this.n;
                                                                                            arrayList = tb4Var116.b;
                                                                                            arrayList.add(tb4Var116.d());
                                                                                            tb4Var116.c.setLength(0);
                                                                                            tb4Var116.a.clear();
                                                                                            iMin = Math.min((int) tb4Var116.h, tb4Var116.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var117 = this.n;
                                                                                        arrayList = tb4Var117.b;
                                                                                        arrayList.add(tb4Var117.d());
                                                                                        tb4Var117.c.setLength(0);
                                                                                        tb4Var117.a.clear();
                                                                                        iMin = Math.min((int) tb4Var117.h, tb4Var117.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var118 = this.n;
                                                                                        arrayList = tb4Var118.b;
                                                                                        arrayList.add(tb4Var118.d());
                                                                                        tb4Var118.c.setLength(0);
                                                                                        tb4Var118.a.clear();
                                                                                        iMin = Math.min((int) tb4Var118.h, tb4Var118.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var119 = this.n;
                                                                                    arrayList = tb4Var119.b;
                                                                                    arrayList.add(tb4Var119.d());
                                                                                    tb4Var119.c.setLength(0);
                                                                                    tb4Var119.a.clear();
                                                                                    iMin = Math.min((int) tb4Var119.h, tb4Var119.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 17) {
                                                if ((b3 & 240) != 16) {
                                                    if (i2 != 23) {
                                                        if (i3 == 20) {
                                                            if (b4 == 32) {
                                                                l(2);
                                                            } else if (b4 != 41) {
                                                                switch (b4) {
                                                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                        l(1);
                                                                        this.r = (byte) 2;
                                                                        this.n.h = (byte) 2;
                                                                        break;
                                                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                        l(1);
                                                                        this.r = (byte) 3;
                                                                        this.n.h = (byte) 3;
                                                                        break;
                                                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                        l(1);
                                                                        this.r = (byte) 4;
                                                                        this.n.h = (byte) 4;
                                                                        break;
                                                                    default:
                                                                        b = this.q;
                                                                        if (b != 0) {
                                                                            if (b4 != 33) {
                                                                                switch (b4) {
                                                                                    case 44:
                                                                                        this.o = Collections.EMPTY_LIST;
                                                                                        if (b != 1) {
                                                                                            k();
                                                                                        } else {
                                                                                            k();
                                                                                        }
                                                                                        break;
                                                                                    case 45:
                                                                                        if (b == 1) {
                                                                                            tb4 tb4Var1110 = this.n;
                                                                                            arrayList = tb4Var1110.b;
                                                                                            arrayList.add(tb4Var1110.d());
                                                                                            tb4Var1110.c.setLength(0);
                                                                                            tb4Var1110.a.clear();
                                                                                            iMin = Math.min((int) tb4Var1110.h, tb4Var1110.d);
                                                                                            while (arrayList.size() >= iMin) {
                                                                                                arrayList.remove(0);
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 46:
                                                                                        k();
                                                                                        break;
                                                                                    case 47:
                                                                                        this.o = j();
                                                                                        k();
                                                                                        break;
                                                                                }
                                                                            } else {
                                                                                this.n.b();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                }
                                                            } else {
                                                                l(3);
                                                            }
                                                        }
                                                    } else if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var1111 = this.n;
                                                                                        arrayList = tb4Var1111.b;
                                                                                        arrayList.add(tb4Var1111.d());
                                                                                        tb4Var1111.c.setLength(0);
                                                                                        tb4Var1111.a.clear();
                                                                                        iMin = Math.min((int) tb4Var1111.h, tb4Var1111.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var1112 = this.n;
                                                                                        arrayList = tb4Var1112.b;
                                                                                        arrayList.add(tb4Var1112.d());
                                                                                        tb4Var1112.c.setLength(0);
                                                                                        tb4Var1112.a.clear();
                                                                                        iMin = Math.min((int) tb4Var1112.h, tb4Var1112.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var1113 = this.n;
                                                                                    arrayList = tb4Var1113.b;
                                                                                    arrayList.add(tb4Var1113.d());
                                                                                    tb4Var1113.c.setLength(0);
                                                                                    tb4Var1113.a.clear();
                                                                                    iMin = Math.min((int) tb4Var1113.h, tb4Var1113.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if ((b3 & 240) != 16) {
                                                if (i2 != 23) {
                                                    if (i3 == 20) {
                                                        if (b4 == 32) {
                                                            l(2);
                                                        } else if (b4 != 41) {
                                                            switch (b4) {
                                                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                    l(1);
                                                                    this.r = (byte) 2;
                                                                    this.n.h = (byte) 2;
                                                                    break;
                                                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                    l(1);
                                                                    this.r = (byte) 3;
                                                                    this.n.h = (byte) 3;
                                                                    break;
                                                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                    l(1);
                                                                    this.r = (byte) 4;
                                                                    this.n.h = (byte) 4;
                                                                    break;
                                                                default:
                                                                    b = this.q;
                                                                    if (b != 0) {
                                                                        if (b4 != 33) {
                                                                            switch (b4) {
                                                                                case 44:
                                                                                    this.o = Collections.EMPTY_LIST;
                                                                                    if (b != 1) {
                                                                                        k();
                                                                                    } else {
                                                                                        k();
                                                                                    }
                                                                                    break;
                                                                                case 45:
                                                                                    if (b == 1) {
                                                                                        tb4 tb4Var1114 = this.n;
                                                                                        arrayList = tb4Var1114.b;
                                                                                        arrayList.add(tb4Var1114.d());
                                                                                        tb4Var1114.c.setLength(0);
                                                                                        tb4Var1114.a.clear();
                                                                                        iMin = Math.min((int) tb4Var1114.h, tb4Var1114.d);
                                                                                        while (arrayList.size() >= iMin) {
                                                                                            arrayList.remove(0);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 46:
                                                                                    k();
                                                                                    break;
                                                                                case 47:
                                                                                    this.o = j();
                                                                                    k();
                                                                                    break;
                                                                            }
                                                                        } else {
                                                                            this.n.b();
                                                                            break;
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        } else {
                                                            l(3);
                                                        }
                                                    }
                                                } else if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var1115 = this.n;
                                                                                    arrayList = tb4Var1115.b;
                                                                                    arrayList.add(tb4Var1115.d());
                                                                                    tb4Var1115.c.setLength(0);
                                                                                    tb4Var1115.a.clear();
                                                                                    iMin = Math.min((int) tb4Var1115.h, tb4Var1115.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i2 != 23) {
                                                if (i3 == 20) {
                                                    if (b4 == 32) {
                                                        l(2);
                                                    } else if (b4 != 41) {
                                                        switch (b4) {
                                                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                                l(1);
                                                                this.r = (byte) 2;
                                                                this.n.h = (byte) 2;
                                                                break;
                                                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                                l(1);
                                                                this.r = (byte) 3;
                                                                this.n.h = (byte) 3;
                                                                break;
                                                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                                l(1);
                                                                this.r = (byte) 4;
                                                                this.n.h = (byte) 4;
                                                                break;
                                                            default:
                                                                b = this.q;
                                                                if (b != 0) {
                                                                    if (b4 != 33) {
                                                                        switch (b4) {
                                                                            case 44:
                                                                                this.o = Collections.EMPTY_LIST;
                                                                                if (b != 1) {
                                                                                    k();
                                                                                } else {
                                                                                    k();
                                                                                }
                                                                                break;
                                                                            case 45:
                                                                                if (b == 1) {
                                                                                    tb4 tb4Var1116 = this.n;
                                                                                    arrayList = tb4Var1116.b;
                                                                                    arrayList.add(tb4Var1116.d());
                                                                                    tb4Var1116.c.setLength(0);
                                                                                    tb4Var1116.a.clear();
                                                                                    iMin = Math.min((int) tb4Var1116.h, tb4Var1116.d);
                                                                                    while (arrayList.size() >= iMin) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    } else {
                                                                        this.n.b();
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            } else if (i3 == 20) {
                                                if (b4 == 32) {
                                                    l(2);
                                                } else if (b4 != 41) {
                                                    switch (b4) {
                                                        case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                                            l(1);
                                                            this.r = (byte) 2;
                                                            this.n.h = (byte) 2;
                                                            break;
                                                        case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                                            l(1);
                                                            this.r = (byte) 3;
                                                            this.n.h = (byte) 3;
                                                            break;
                                                        case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                                            l(1);
                                                            this.r = (byte) 4;
                                                            this.n.h = (byte) 4;
                                                            break;
                                                        default:
                                                            b = this.q;
                                                            if (b != 0) {
                                                                if (b4 != 33) {
                                                                    switch (b4) {
                                                                        case 44:
                                                                            this.o = Collections.EMPTY_LIST;
                                                                            if (b != 1) {
                                                                                k();
                                                                            } else {
                                                                                k();
                                                                            }
                                                                            break;
                                                                        case 45:
                                                                            if (b == 1) {
                                                                                tb4 tb4Var1117 = this.n;
                                                                                arrayList = tb4Var1117.b;
                                                                                arrayList.add(tb4Var1117.d());
                                                                                tb4Var1117.c.setLength(0);
                                                                                tb4Var1117.a.clear();
                                                                                iMin = Math.min((int) tb4Var1117.h, tb4Var1117.d);
                                                                                while (arrayList.size() >= iMin) {
                                                                                    arrayList.remove(0);
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 46:
                                                                            k();
                                                                            break;
                                                                        case 47:
                                                                            this.o = j();
                                                                            k();
                                                                            break;
                                                                    }
                                                                } else {
                                                                    this.n.b();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    l(3);
                                                }
                                            }
                                        }
                                    } else {
                                        tb4 tb4Var20 = this.n;
                                        iArr = C;
                                        tb4Var20.a((char) iArr[(b3 & 127) - 32]);
                                        if ((b4 & 224) != 0) {
                                            this.n.a((char) iArr[(b4 & 127) - 32]);
                                        }
                                    }
                                    z3 = true;
                                }
                            }
                        } else if (z4) {
                            k();
                            z3 = true;
                        }
                    }
                }
            }
        }
    }

    @Override // defpackage.bc4, defpackage.yh8
    /* JADX INFO: renamed from: h */
    public final ac4 b() {
        ac4 ac4Var;
        ac4 ac4VarB = super.b();
        if (ac4VarB != null) {
            return ac4VarB;
        }
        long j = this.l;
        if (j == -9223372036854775807L) {
            return null;
        }
        long j2 = this.y;
        if (j2 == -9223372036854775807L || this.e - j2 < j || (ac4Var = (ac4) this.b.pollFirst()) == null) {
            return null;
        }
        this.o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        cc4 cc4VarF = f();
        long j3 = this.e;
        ac4Var.d = j3;
        ac4Var.f = cc4VarF;
        ac4Var.g = j3;
        return ac4Var;
    }

    @Override // defpackage.bc4
    public final boolean i() {
        return this.o != this.p;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            yz6 yz6VarC = ((tb4) arrayList.get(i)).c(Level.ALL_INT);
            arrayList2.add(yz6VarC);
            if (yz6VarC != null) {
                iMin = Math.min(iMin, yz6VarC.i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            yz6 yz6VarC2 = (yz6) arrayList2.get(i2);
            if (yz6VarC2 != null) {
                if (yz6VarC2.i != iMin) {
                    yz6VarC2 = ((tb4) arrayList.get(i2)).c(iMin);
                    yz6VarC2.getClass();
                }
                arrayList3.add(yz6VarC2);
            }
        }
        return arrayList3;
    }

    public final void k() {
        tb4 tb4Var = this.n;
        tb4Var.g = this.q;
        tb4Var.a.clear();
        tb4Var.b.clear();
        tb4Var.c.setLength(0);
        tb4Var.d = 15;
        tb4Var.e = 0;
        tb4Var.f = 0;
        ArrayList arrayList = this.m;
        arrayList.clear();
        arrayList.add(this.n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(int i) {
        byte b = this.q;
        if (b == i) {
            return;
        }
        this.q = i;
        if (i != 3) {
            k();
            if (b == 3 || i == 1 || i == 0) {
                this.o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((tb4) arrayList.get(i2)).g = i;
            i2++;
        }
    }

    @Override // defpackage.bc4, defpackage.yh8
    public final void release() {
    }
}
