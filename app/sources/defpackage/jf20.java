package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jf20 {
    public static final jf20[] d;
    public final byte a;
    public final cn40[] b;
    public final int c;

    static {
        int i = 1;
        int i2 = 16;
        int i3 = 10;
        int i4 = 13;
        int i5 = 9;
        int i6 = 17;
        jf20 jf20Var = new jf20(1, new cn40(7, new z6i[]{new z6i(i, 19)}), new cn40(i3, new z6i[]{new z6i(i, i2)}), new cn40(i4, new z6i[]{new z6i(i, i4)}), new cn40(i6, new z6i[]{new z6i(i, i5)}));
        int i7 = 28;
        int i8 = 22;
        int i9 = 2;
        jf20 jf20Var2 = new jf20(2, new cn40(i3, new z6i[]{new z6i(i, 34)}), new cn40(i2, new z6i[]{new z6i(i, i7)}), new cn40(i8, new z6i[]{new z6i(i, i8)}), new cn40(i7, new z6i[]{new z6i(i, i2)}));
        cn40 cn40Var = new cn40(15, new z6i[]{new z6i(i, 55)});
        int i10 = 26;
        cn40 cn40Var2 = new cn40(i10, new z6i[]{new z6i(i, 44)});
        z6i[] z6iVarArr = {new z6i(i9, i6)};
        int i11 = 18;
        jf20 jf20Var3 = new jf20(3, cn40Var, cn40Var2, new cn40(i11, z6iVarArr), new cn40(i8, new z6i[]{new z6i(i9, i4)}));
        int i12 = 24;
        int i13 = 4;
        jf20 jf20Var4 = new jf20(4, new cn40(20, new z6i[]{new z6i(i, 80)}), new cn40(i11, new z6i[]{new z6i(i9, 32)}), new cn40(i10, new z6i[]{new z6i(i9, i12)}), new cn40(i2, new z6i[]{new z6i(i13, i5)}));
        jf20 jf20Var5 = new jf20(5, new cn40(i10, new z6i[]{new z6i(i, 108)}), new cn40(i12, new z6i[]{new z6i(i9, 43)}), new cn40(18, new z6i[]{new z6i(i9, 15), new z6i(i9, i2)}), new cn40(22, new z6i[]{new z6i(i9, 11), new z6i(i9, 12)}));
        jf20 jf20Var6 = new jf20(6, new cn40(18, new z6i[]{new z6i(i9, 68)}), new cn40(i2, new z6i[]{new z6i(i13, 27)}), new cn40(i12, new z6i[]{new z6i(i13, 19)}), new cn40(28, new z6i[]{new z6i(i13, 15)}));
        int i14 = 18;
        int i15 = 14;
        jf20 jf20Var7 = new jf20(7, new cn40(20, new z6i[]{new z6i(i9, 78)}), new cn40(i14, new z6i[]{new z6i(i13, 31)}), new cn40(i14, new z6i[]{new z6i(i9, i15), new z6i(i13, 15)}), new cn40(26, new z6i[]{new z6i(i13, 13), new z6i(1, i15)}));
        int i16 = 2;
        int i17 = 22;
        jf20 jf20Var8 = new jf20(8, new cn40(24, new z6i[]{new z6i(i16, 97)}), new cn40(i17, new z6i[]{new z6i(i16, 38), new z6i(i16, 39)}), new cn40(i17, new z6i[]{new z6i(i13, 18), new z6i(i16, 19)}), new cn40(26, new z6i[]{new z6i(4, 14), new z6i(i16, 15)}));
        int i18 = 4;
        jf20 jf20Var9 = new jf20(9, new cn40(30, new z6i[]{new z6i(i16, 116)}), new cn40(22, new z6i[]{new z6i(3, 36), new z6i(i16, 37)}), new cn40(20, new z6i[]{new z6i(i18, 16), new z6i(i18, 17)}), new cn40(24, new z6i[]{new z6i(i18, 12), new z6i(i18, 13)}));
        int i19 = 2;
        cn40 cn40Var3 = new cn40(18, new z6i[]{new z6i(i19, 68), new z6i(i19, 69)});
        int i20 = 26;
        jf20 jf20Var10 = new jf20(10, cn40Var3, new cn40(i20, new z6i[]{new z6i(4, 43), new z6i(1, 44)}), new cn40(24, new z6i[]{new z6i(6, 19), new z6i(2, 20)}), new cn40(28, new z6i[]{new z6i(6, 15), new z6i(2, 16)}));
        int i21 = 4;
        jf20 jf20Var11 = new jf20(11, new cn40(20, new z6i[]{new z6i(i21, 81)}), new cn40(30, new z6i[]{new z6i(1, 50), new z6i(i21, 51)}), new cn40(28, new z6i[]{new z6i(i21, 22), new z6i(i21, 23)}), new cn40(24, new z6i[]{new z6i(3, 12), new z6i(8, 13)}));
        int i22 = 2;
        int i23 = 6;
        int i24 = 4;
        jf20 jf20Var12 = new jf20(12, new cn40(24, new z6i[]{new z6i(i22, 92), new z6i(i22, 93)}), new cn40(22, new z6i[]{new z6i(i23, 36), new z6i(i22, 37)}), new cn40(26, new z6i[]{new z6i(4, 20), new z6i(i23, 21)}), new cn40(28, new z6i[]{new z6i(7, 14), new z6i(i24, 15)}));
        int i25 = 8;
        int i26 = 12;
        jf20 jf20Var13 = new jf20(13, new cn40(26, new z6i[]{new z6i(i24, 107)}), new cn40(22, new z6i[]{new z6i(i25, 37), new z6i(1, 38)}), new cn40(24, new z6i[]{new z6i(i25, 20), new z6i(4, 21)}), new cn40(22, new z6i[]{new z6i(i26, 11), new z6i(4, i26)}));
        int i27 = 5;
        int i28 = 5;
        jf20 jf20Var14 = new jf20(14, new cn40(30, new z6i[]{new z6i(3, 115), new z6i(1, 116)}), new cn40(24, new z6i[]{new z6i(4, 40), new z6i(i27, 41)}), new cn40(20, new z6i[]{new z6i(11, 16), new z6i(i27, 17)}), new cn40(24, new z6i[]{new z6i(11, 12), new z6i(i28, 13)}));
        int i29 = 24;
        jf20 jf20Var15 = new jf20(15, new cn40(22, new z6i[]{new z6i(i28, 87), new z6i(1, 88)}), new cn40(i29, new z6i[]{new z6i(i28, 41), new z6i(i28, 42)}), new cn40(30, new z6i[]{new z6i(i28, i29), new z6i(7, 25)}), new cn40(24, new z6i[]{new z6i(11, 12), new z6i(7, 13)}));
        int i30 = 24;
        jf20 jf20Var16 = new jf20(16, new cn40(i30, new z6i[]{new z6i(5, 98), new z6i(1, 99)}), new cn40(28, new z6i[]{new z6i(7, 45), new z6i(3, 46)}), new cn40(24, new z6i[]{new z6i(15, 19), new z6i(2, 20)}), new cn40(30, new z6i[]{new z6i(3, 15), new z6i(13, 16)}));
        int i31 = 1;
        int i32 = 28;
        jf20 jf20Var17 = new jf20(17, new cn40(i32, new z6i[]{new z6i(i31, 107), new z6i(5, 108)}), new cn40(i32, new z6i[]{new z6i(10, 46), new z6i(i31, 47)}), new cn40(28, new z6i[]{new z6i(i31, 22), new z6i(15, 23)}), new cn40(28, new z6i[]{new z6i(2, 14), new z6i(17, 15)}));
        jf20 jf20Var18 = new jf20(18, new cn40(30, new z6i[]{new z6i(5, SyslogConstants.LOG_CLOCK), new z6i(1, 121)}), new cn40(26, new z6i[]{new z6i(9, 43), new z6i(4, 44)}), new cn40(28, new z6i[]{new z6i(17, 22), new z6i(1, 23)}), new cn40(28, new z6i[]{new z6i(2, 14), new z6i(19, 15)}));
        int i33 = 3;
        jf20 jf20Var19 = new jf20(19, new cn40(28, new z6i[]{new z6i(i33, 113), new z6i(4, 114)}), new cn40(26, new z6i[]{new z6i(i33, 44), new z6i(11, 45)}), new cn40(26, new z6i[]{new z6i(17, 21), new z6i(4, 22)}), new cn40(26, new z6i[]{new z6i(9, 13), new z6i(16, 14)}));
        int i34 = 3;
        cn40 cn40Var4 = new cn40(28, new z6i[]{new z6i(i34, 107), new z6i(5, 108)});
        cn40 cn40Var5 = new cn40(26, new z6i[]{new z6i(i34, 41), new z6i(13, 42)});
        cn40 cn40Var6 = new cn40(30, new z6i[]{new z6i(15, 24), new z6i(5, 25)});
        int i35 = 15;
        z6i[] z6iVarArr2 = {new z6i(i35, i35), new z6i(10, 16)};
        int i36 = 28;
        jf20 jf20Var20 = new jf20(20, cn40Var4, cn40Var5, cn40Var6, new cn40(i36, z6iVarArr2));
        int i37 = 4;
        cn40 cn40Var7 = new cn40(i36, new z6i[]{new z6i(i37, 116), new z6i(i37, 117)});
        int i38 = 17;
        jf20 jf20Var21 = new jf20(21, cn40Var7, new cn40(26, new z6i[]{new z6i(i38, 42)}), new cn40(28, new z6i[]{new z6i(i38, 22), new z6i(6, 23)}), new cn40(30, new z6i[]{new z6i(19, 16), new z6i(6, 17)}));
        int i39 = 7;
        z6i[] z6iVarArr3 = {new z6i(2, 111), new z6i(i39, SyslogConstants.LOG_ALERT)};
        int i40 = 28;
        jf20 jf20Var22 = new jf20(22, new cn40(i40, z6iVarArr3), new cn40(i40, new z6i[]{new z6i(17, 46)}), new cn40(30, new z6i[]{new z6i(i39, 24), new z6i(16, 25)}), new cn40(24, new z6i[]{new z6i(34, 13)}));
        int i41 = 4;
        cn40 cn40Var8 = new cn40(30, new z6i[]{new z6i(i41, 121), new z6i(5, 122)});
        cn40 cn40Var9 = new cn40(28, new z6i[]{new z6i(i41, 47), new z6i(14, 48)});
        cn40 cn40Var10 = new cn40(30, new z6i[]{new z6i(11, 24), new z6i(14, 25)});
        int i42 = 16;
        z6i[] z6iVarArr4 = {new z6i(i42, 15), new z6i(14, i42)};
        int i43 = 30;
        jf20 jf20Var23 = new jf20(23, cn40Var8, cn40Var9, cn40Var10, new cn40(i43, z6iVarArr4));
        int i44 = 6;
        int i45 = 16;
        int i46 = 30;
        jf20 jf20Var24 = new jf20(24, new cn40(i43, new z6i[]{new z6i(i44, 117), new z6i(4, 118)}), new cn40(28, new z6i[]{new z6i(i44, 45), new z6i(14, 46)}), new cn40(i46, new z6i[]{new z6i(11, 24), new z6i(i45, 25)}), new cn40(30, new z6i[]{new z6i(i46, i45), new z6i(2, 17)}));
        int i47 = 8;
        int i48 = 22;
        jf20 jf20Var25 = new jf20(25, new cn40(26, new z6i[]{new z6i(i47, 106), new z6i(4, 107)}), new cn40(28, new z6i[]{new z6i(i47, 47), new z6i(13, 48)}), new cn40(30, new z6i[]{new z6i(7, 24), new z6i(i48, 25)}), new cn40(30, new z6i[]{new z6i(i48, 15), new z6i(13, 16)}));
        int i49 = 28;
        int i50 = 4;
        int i51 = 30;
        jf20 jf20Var26 = new jf20(26, new cn40(i49, new z6i[]{new z6i(10, 114), new z6i(2, 115)}), new cn40(i49, new z6i[]{new z6i(19, 46), new z6i(4, 47)}), new cn40(28, new z6i[]{new z6i(i49, 22), new z6i(6, 23)}), new cn40(i51, new z6i[]{new z6i(33, 16), new z6i(i50, 17)}));
        int i52 = 30;
        jf20 jf20Var27 = new jf20(27, new cn40(i51, new z6i[]{new z6i(8, 122), new z6i(i50, 123)}), new cn40(28, new z6i[]{new z6i(22, 45), new z6i(3, 46)}), new cn40(30, new z6i[]{new z6i(8, 23), new z6i(26, 24)}), new cn40(i52, new z6i[]{new z6i(12, 15), new z6i(28, 16)}));
        int i53 = 3;
        int i54 = 30;
        jf20 jf20Var28 = new jf20(28, new cn40(i52, new z6i[]{new z6i(i53, 117), new z6i(10, 118)}), new cn40(28, new z6i[]{new z6i(i53, 45), new z6i(23, 46)}), new cn40(30, new z6i[]{new z6i(4, 24), new z6i(31, 25)}), new cn40(i54, new z6i[]{new z6i(11, 15), new z6i(31, 16)}));
        int i55 = 7;
        int i56 = 30;
        jf20 jf20Var29 = new jf20(29, new cn40(i54, new z6i[]{new z6i(i55, 116), new z6i(i55, 117)}), new cn40(28, new z6i[]{new z6i(21, 45), new z6i(i55, 46)}), new cn40(30, new z6i[]{new z6i(1, 23), new z6i(37, 24)}), new cn40(i56, new z6i[]{new z6i(19, 15), new z6i(26, 16)}));
        int i57 = 10;
        cn40 cn40Var11 = new cn40(i56, new z6i[]{new z6i(5, 115), new z6i(i57, 116)});
        cn40 cn40Var12 = new cn40(28, new z6i[]{new z6i(19, 47), new z6i(i57, 48)});
        int i58 = 15;
        int i59 = 25;
        int i60 = 30;
        jf20 jf20Var30 = new jf20(30, cn40Var11, cn40Var12, new cn40(30, new z6i[]{new z6i(i58, 24), new z6i(i59, i59)}), new cn40(i60, new z6i[]{new z6i(23, i58), new z6i(25, 16)}));
        int i61 = 30;
        jf20 jf20Var31 = new jf20(31, new cn40(i60, new z6i[]{new z6i(13, 115), new z6i(3, 116)}), new cn40(28, new z6i[]{new z6i(2, 46), new z6i(29, 47)}), new cn40(30, new z6i[]{new z6i(42, 24), new z6i(1, 25)}), new cn40(i61, new z6i[]{new z6i(23, 15), new z6i(28, 16)}));
        int i62 = 10;
        int i63 = 30;
        jf20 jf20Var32 = new jf20(32, new cn40(i61, new z6i[]{new z6i(17, 115)}), new cn40(28, new z6i[]{new z6i(i62, 46), new z6i(23, 47)}), new cn40(30, new z6i[]{new z6i(i62, 24), new z6i(35, 25)}), new cn40(i63, new z6i[]{new z6i(19, 15), new z6i(35, 16)}));
        int i64 = 30;
        jf20 jf20Var33 = new jf20(33, new cn40(i63, new z6i[]{new z6i(17, 115), new z6i(1, 116)}), new cn40(28, new z6i[]{new z6i(14, 46), new z6i(21, 47)}), new cn40(30, new z6i[]{new z6i(29, 24), new z6i(19, 25)}), new cn40(i64, new z6i[]{new z6i(11, 15), new z6i(46, 16)}));
        int i65 = 30;
        jf20 jf20Var34 = new jf20(34, new cn40(i64, new z6i[]{new z6i(13, 115), new z6i(6, 116)}), new cn40(28, new z6i[]{new z6i(14, 46), new z6i(23, 47)}), new cn40(30, new z6i[]{new z6i(44, 24), new z6i(7, 25)}), new cn40(i65, new z6i[]{new z6i(59, 16), new z6i(1, 17)}));
        int i66 = 12;
        int i67 = 30;
        jf20 jf20Var35 = new jf20(35, new cn40(i65, new z6i[]{new z6i(i66, 121), new z6i(7, 122)}), new cn40(28, new z6i[]{new z6i(i66, 47), new z6i(26, 48)}), new cn40(30, new z6i[]{new z6i(39, 24), new z6i(14, 25)}), new cn40(i67, new z6i[]{new z6i(22, 15), new z6i(41, 16)}));
        int i68 = 6;
        int i69 = 30;
        jf20 jf20Var36 = new jf20(36, new cn40(i67, new z6i[]{new z6i(i68, 121), new z6i(14, 122)}), new cn40(28, new z6i[]{new z6i(i68, 47), new z6i(34, 48)}), new cn40(30, new z6i[]{new z6i(46, 24), new z6i(10, 25)}), new cn40(i69, new z6i[]{new z6i(2, 15), new z6i(64, 16)}));
        int i70 = 30;
        jf20 jf20Var37 = new jf20(37, new cn40(i69, new z6i[]{new z6i(17, 122), new z6i(4, 123)}), new cn40(28, new z6i[]{new z6i(29, 46), new z6i(14, 47)}), new cn40(30, new z6i[]{new z6i(49, 24), new z6i(10, 25)}), new cn40(i70, new z6i[]{new z6i(24, 15), new z6i(46, 16)}));
        int i71 = 30;
        jf20 jf20Var38 = new jf20(38, new cn40(i70, new z6i[]{new z6i(4, 122), new z6i(18, 123)}), new cn40(28, new z6i[]{new z6i(13, 46), new z6i(32, 47)}), new cn40(30, new z6i[]{new z6i(48, 24), new z6i(14, 25)}), new cn40(i71, new z6i[]{new z6i(42, 15), new z6i(32, 16)}));
        int i72 = 30;
        int i73 = 34;
        d = new jf20[]{jf20Var, jf20Var2, jf20Var3, jf20Var4, jf20Var5, jf20Var6, jf20Var7, jf20Var8, jf20Var9, jf20Var10, jf20Var11, jf20Var12, jf20Var13, jf20Var14, jf20Var15, jf20Var16, jf20Var17, jf20Var18, jf20Var19, jf20Var20, jf20Var21, jf20Var22, jf20Var23, jf20Var24, jf20Var25, jf20Var26, jf20Var27, jf20Var28, jf20Var29, jf20Var30, jf20Var31, jf20Var32, jf20Var33, jf20Var34, jf20Var35, jf20Var36, jf20Var37, jf20Var38, new jf20(39, new cn40(i71, new z6i[]{new z6i(20, 117), new z6i(4, 118)}), new cn40(28, new z6i[]{new z6i(40, 47), new z6i(7, 48)}), new cn40(30, new z6i[]{new z6i(43, 24), new z6i(22, 25)}), new cn40(i72, new z6i[]{new z6i(10, 15), new z6i(67, 16)})), new jf20(40, new cn40(i72, new z6i[]{new z6i(19, 118), new z6i(6, 119)}), new cn40(28, new z6i[]{new z6i(18, 47), new z6i(31, 48)}), new cn40(30, new z6i[]{new z6i(i73, 24), new z6i(i73, 25)}), new cn40(30, new z6i[]{new z6i(20, 15), new z6i(61, 16)}))};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jf20(int i, cn40... cn40VarArr) {
        this.a = i;
        this.b = cn40VarArr;
        cn40 cn40Var = cn40VarArr[0];
        byte b = cn40Var.b;
        int i2 = 0;
        for (z6i z6iVar : (z6i[]) cn40Var.c) {
            i2 += (z6iVar.b + b) * z6iVar.a;
        }
        this.c = i2;
    }

    public static jf20 a(int i) {
        if (i <= 0 || i > 40) {
            qfu.e();
            return null;
        }
        return d[i - 1];
    }

    public final String toString() {
        return String.valueOf((int) this.a);
    }
}
