package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dy8 implements Function1 {
    public static final dy8 c = new dy8(0);
    public static final dy8 d = new dy8(1);
    public static final dy8 e = new dy8(2);
    public static final dy8 f = new dy8(3);
    public static final dy8 g = new dy8(4);
    public static final dy8 h = new dy8(5);
    public static final dy8 i = new dy8(6);
    public static final dy8 j = new dy8(7);
    public static final dy8 k = new dy8(8);
    public static final dy8 l = new dy8(9);
    public static final dy8 m = new dy8(10);
    public static final dy8 n = new dy8(11);
    public static final dy8 o = new dy8(12);
    public static final dy8 p = new dy8(HttpConstants.CR);
    public static final dy8 q = new dy8(14);
    public static final dy8 r = new dy8(15);
    public static final dy8 s = new dy8(16);
    public static final dy8 t = new dy8(17);
    public static final dy8 u = new dy8(18);
    public static final dy8 v = new dy8(19);
    public static final dy8 w = new dy8(20);
    public static final dy8 x = new dy8(21);
    public final /* synthetic */ byte b;

    public /* synthetic */ dy8(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                vz4 vz4Var = (vz4) ((sw8) obj).a.get("colorBackgroundDisabled");
                long j2 = vz4Var.a;
                return vz4Var;
            case 1:
                vz4 vz4Var2 = (vz4) ((sw8) obj).a.get("colorBackgroundPrimary");
                long j3 = vz4Var2.a;
                return vz4Var2;
            case 2:
                vz4 vz4Var3 = (vz4) ((sw8) obj).a.get("colorBackgroundSecondary");
                long j4 = vz4Var3.a;
                return vz4Var3;
            case 3:
                vz4 vz4Var4 = (vz4) ((sw8) obj).a.get("colorBorderDisabled");
                long j5 = vz4Var4.a;
                return vz4Var4;
            case 4:
                vz4 vz4Var5 = (vz4) ((sw8) obj).a.get("colorBorderError");
                long j6 = vz4Var5.a;
                return vz4Var5;
            case 5:
                vz4 vz4Var6 = (vz4) ((sw8) obj).a.get("colorBorderInteractive");
                long j7 = vz4Var6.a;
                return vz4Var6;
            case 6:
                vz4 vz4Var7 = (vz4) ((sw8) obj).a.get("colorBorderSeparator");
                long j8 = vz4Var7.a;
                return vz4Var7;
            case 7:
                vz4 vz4Var8 = (vz4) ((sw8) obj).a.get("colorInteractivePrimary");
                long j9 = vz4Var8.a;
                return vz4Var8;
            case 8:
                vz4 vz4Var9 = (vz4) ((sw8) obj).a.get("colorNeutralBlack");
                long j10 = vz4Var9.a;
                return vz4Var9;
            case 9:
                vz4 vz4Var10 = (vz4) ((sw8) obj).a.get("colorNeutralTransparent");
                long j11 = vz4Var10.a;
                return vz4Var10;
            case 10:
                vz4 vz4Var11 = (vz4) ((sw8) obj).a.get("colorNeutralWhite");
                long j12 = vz4Var11.a;
                return vz4Var11;
            case 11:
                vz4 vz4Var12 = (vz4) ((sw8) obj).a.get("colorTextDisabled");
                long j13 = vz4Var12.a;
                return vz4Var12;
            case 12:
                vz4 vz4Var13 = (vz4) ((sw8) obj).a.get("colorTextError");
                long j14 = vz4Var13.a;
                return vz4Var13;
            case 13:
                vz4 vz4Var14 = (vz4) ((sw8) obj).a.get("colorTextLinkPrimary");
                long j15 = vz4Var14.a;
                return vz4Var14;
            case 14:
                vz4 vz4Var15 = (vz4) ((sw8) obj).a.get("colorTextPlus");
                long j16 = vz4Var15.a;
                return vz4Var15;
            case 15:
                vz4 vz4Var16 = (vz4) ((sw8) obj).a.get("colorTextPrimary");
                long j17 = vz4Var16.a;
                return vz4Var16;
            case 16:
                vz4 vz4Var17 = (vz4) ((sw8) obj).a.get("colorTextPrimaryInverse");
                long j18 = vz4Var17.a;
                return vz4Var17;
            case 17:
                vz4 vz4Var18 = (vz4) ((sw8) obj).a.get("colorTextSecondary");
                long j19 = vz4Var18.a;
                return vz4Var18;
            case 18:
                vz4 vz4Var19 = (vz4) ((sw8) obj).a.get("colorVendorFacebook");
                long j20 = vz4Var19.a;
                return vz4Var19;
            case 19:
                vz4 vz4Var20 = (vz4) ((sw8) obj).a.get("colorVendorGoogle");
                long j21 = vz4Var20.a;
                return vz4Var20;
            case 20:
                ((Number) obj).intValue();
                return null;
            case 21:
                if (Intrinsics.f(obj, Boolean.FALSE)) {
                    return new vz4(vz4.j);
                }
                obj.getClass();
                return new vz4(uq50.b(((Integer) obj).intValue()));
            default:
                return ((zbj) obj).b.invoke();
        }
    }
}
