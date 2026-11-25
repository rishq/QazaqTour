package defpackage;

import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f86 {
    public int[] a = new int[10];
    public int[] b = new int[10];
    public int c = 0;
    public int[] d = new int[10];
    public float[] e = new float[10];
    public int f = 0;
    public int[] g = new int[5];
    public String[] h = new String[5];
    public int i = 0;
    public int[] j = new int[4];
    public boolean[] k = new boolean[4];
    public int l = 0;

    public final void a(int i, float f) {
        int i2 = this.f;
        int[] iArr = this.d;
        if (i2 >= iArr.length) {
            this.d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.e;
            this.e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.d;
        int i3 = this.f;
        iArr2[i3] = i;
        float[] fArr2 = this.e;
        this.f = i3 + 1;
        fArr2[i3] = f;
    }

    public final void b(int i, int i2) {
        int i3 = this.c;
        int[] iArr = this.a;
        if (i3 >= iArr.length) {
            this.a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.b;
            this.b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.a;
        int i4 = this.c;
        iArr3[i4] = i;
        int[] iArr4 = this.b;
        this.c = i4 + 1;
        iArr4[i4] = i2;
    }

    public final void c(int i, String str) {
        int i2 = this.i;
        int[] iArr = this.g;
        if (i2 >= iArr.length) {
            this.g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.h;
            this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.g;
        int i3 = this.i;
        iArr2[i3] = i;
        String[] strArr2 = this.h;
        this.i = i3 + 1;
        strArr2[i3] = str;
    }

    public final void d(int i, boolean z) {
        int i2 = this.l;
        int[] iArr = this.j;
        if (i2 >= iArr.length) {
            this.j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.k;
            this.k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.j;
        int i3 = this.l;
        iArr2[i3] = i;
        boolean[] zArr2 = this.k;
        this.l = i3 + 1;
        zArr2[i3] = z;
    }

    public final void e(g86 g86Var) {
        for (int i = 0; i < this.c; i++) {
            int i2 = this.a[i];
            int i3 = this.b[i];
            if (i2 == 6) {
                g86Var.e.D = i3;
            } else if (i2 == 7) {
                g86Var.e.E = i3;
            } else if (i2 == 8) {
                g86Var.e.K = i3;
            } else if (i2 == 27) {
                g86Var.e.F = i3;
            } else if (i2 == 28) {
                g86Var.e.H = i3;
            } else if (i2 == 41) {
                g86Var.e.W = i3;
            } else if (i2 == 42) {
                g86Var.e.X = i3;
            } else if (i2 == 61) {
                g86Var.e.A = i3;
            } else if (i2 == 62) {
                g86Var.e.B = i3;
            } else if (i2 == 72) {
                g86Var.e.g0 = i3;
            } else if (i2 == 73) {
                g86Var.e.h0 = i3;
            } else if (i2 == 2) {
                g86Var.e.J = i3;
            } else if (i2 == 31) {
                g86Var.e.L = i3;
            } else if (i2 == 34) {
                g86Var.e.I = i3;
            } else if (i2 == 38) {
                g86Var.a = i3;
            } else if (i2 == 64) {
                g86Var.d.b = i3;
            } else if (i2 == 66) {
                g86Var.d.f = i3;
            } else if (i2 == 76) {
                g86Var.d.e = i3;
            } else if (i2 == 78) {
                g86Var.c.c = i3;
            } else if (i2 == 97) {
                g86Var.e.p0 = i3;
            } else if (i2 == 93) {
                g86Var.e.M = i3;
            } else if (i2 != 94) {
                switch (i2) {
                    case 11:
                        g86Var.e.Q = i3;
                        break;
                    case 12:
                        g86Var.e.R = i3;
                        break;
                    case 13:
                        g86Var.e.N = i3;
                        break;
                    case 14:
                        g86Var.e.P = i3;
                        break;
                    case 15:
                        g86Var.e.S = i3;
                        break;
                    case 16:
                        g86Var.e.O = i3;
                        break;
                    case 17:
                        g86Var.e.e = i3;
                        break;
                    case 18:
                        g86Var.e.f = i3;
                        break;
                    default:
                        switch (i2) {
                            case 21:
                                g86Var.e.d = i3;
                                break;
                            case 22:
                                g86Var.c.b = i3;
                                break;
                            case 23:
                                g86Var.e.c = i3;
                                break;
                            case 24:
                                g86Var.e.G = i3;
                                break;
                            default:
                                switch (i2) {
                                    case 54:
                                        g86Var.e.Y = i3;
                                        break;
                                    case 55:
                                        g86Var.e.Z = i3;
                                        break;
                                    case SyslogConstants.LOG_NEWS /* 56 */:
                                        g86Var.e.a0 = i3;
                                        break;
                                    case 57:
                                        g86Var.e.b0 = i3;
                                        break;
                                    case 58:
                                        g86Var.e.c0 = i3;
                                        break;
                                    case 59:
                                        g86Var.e.d0 = i3;
                                        break;
                                    default:
                                        switch (i2) {
                                            case 82:
                                                g86Var.d.c = i3;
                                                break;
                                            case 83:
                                                g86Var.f.i = i3;
                                                break;
                                            case 84:
                                                g86Var.d.j = i3;
                                                break;
                                            default:
                                                switch (i2) {
                                                    case 87:
                                                        break;
                                                    case SyslogConstants.LOG_FTP /* 88 */:
                                                        g86Var.d.l = i3;
                                                        break;
                                                    case 89:
                                                        g86Var.d.m = i3;
                                                        break;
                                                    default:
                                                        Log.w("ConstraintSet", "Unknown attribute 0x");
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                g86Var.e.T = i3;
            }
        }
        for (int i4 = 0; i4 < this.f; i4++) {
            int i5 = this.d[i4];
            float f = this.e[i4];
            if (i5 == 19) {
                g86Var.e.g = f;
            } else if (i5 == 20) {
                g86Var.e.x = f;
            } else if (i5 == 37) {
                g86Var.e.y = f;
            } else if (i5 == 60) {
                g86Var.f.b = f;
            } else if (i5 == 63) {
                g86Var.e.C = f;
            } else if (i5 == 79) {
                g86Var.d.g = f;
            } else if (i5 == 85) {
                g86Var.d.i = f;
            } else if (i5 != 87) {
                if (i5 == 39) {
                    g86Var.e.V = f;
                } else if (i5 != 40) {
                    switch (i5) {
                        case ct10.UUID_FIELD_NUMBER /* 43 */:
                            g86Var.c.d = f;
                            break;
                        case 44:
                            k86 k86Var = g86Var.f;
                            k86Var.n = f;
                            k86Var.m = true;
                            break;
                        case 45:
                            g86Var.f.c = f;
                            break;
                        case 46:
                            g86Var.f.d = f;
                            break;
                        case 47:
                            g86Var.f.e = f;
                            break;
                        case 48:
                            g86Var.f.f = f;
                            break;
                        case 49:
                            g86Var.f.g = f;
                            break;
                        case 50:
                            g86Var.f.h = f;
                            break;
                        case 51:
                            g86Var.f.j = f;
                            break;
                        case 52:
                            g86Var.f.k = f;
                            break;
                        case 53:
                            g86Var.f.l = f;
                            break;
                        default:
                            switch (i5) {
                                case 67:
                                    g86Var.d.h = f;
                                    break;
                                case 68:
                                    g86Var.c.e = f;
                                    break;
                                case 69:
                                    g86Var.e.e0 = f;
                                    break;
                                case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                                    g86Var.e.f0 = f;
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x");
                                    break;
                            }
                            break;
                    }
                } else {
                    g86Var.e.U = f;
                }
            }
        }
        for (int i6 = 0; i6 < this.i; i6++) {
            int i7 = this.g[i6];
            String str = this.h[i6];
            if (i7 == 5) {
                g86Var.e.z = str;
            } else if (i7 == 65) {
                g86Var.d.d = str;
            } else if (i7 == 74) {
                h86 h86Var = g86Var.e;
                h86Var.k0 = str;
                h86Var.j0 = null;
            } else if (i7 == 77) {
                g86Var.e.l0 = str;
            } else if (i7 != 87) {
                if (i7 != 90) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    g86Var.d.k = str;
                }
            }
        }
        for (int i8 = 0; i8 < this.l; i8++) {
            int i9 = this.j[i8];
            boolean z = this.k[i8];
            if (i9 == 44) {
                g86Var.f.m = z;
            } else if (i9 == 75) {
                g86Var.e.o0 = z;
            } else if (i9 != 87) {
                if (i9 == 80) {
                    g86Var.e.m0 = z;
                } else if (i9 != 81) {
                    Log.w("ConstraintSet", "Unknown attribute 0x");
                } else {
                    g86Var.e.n0 = z;
                }
            }
        }
    }
}
