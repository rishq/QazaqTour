package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a29 implements Function1 {
    public final /* synthetic */ byte b;
    public static final a29 c = new a29(0);
    public static final a29 d = new a29(1);
    public static final a29 e = new a29(2);
    public static final a29 f = new a29(3);
    public static final a29 g = new a29(4);
    public static final a29 h = new a29(5);
    public static final a29 i = new a29(6);
    public static final a29 j = new a29(7);
    public static final a29 k = new a29(8);
    public static final a29 l = new a29(9);
    public static final a29 m = new a29(10);
    public static final a29 n = new a29(11);
    public static final a29 o = new a29(12);
    public static final a29 p = new a29(HttpConstants.CR);
    public static final a29 q = new a29(14);
    public static final a29 r = new a29(15);
    public static final a29 s = new a29(16);
    public static final a29 t = new a29(17);
    public static final a29 u = new a29(18);
    public static final a29 v = new a29(19);
    public static final a29 w = new a29(20);
    public static final a29 x = new a29(21);
    public static final a29 y = new a29(22);
    public static final a29 z = new a29(23);
    public static final a29 A = new a29(24);
    public static final a29 B = new a29(25);
    public static final a29 C = new a29(26);
    public static final a29 D = new a29(27);
    public static final a29 E = new a29(28);
    public static final a29 F = new a29(29);

    public /* synthetic */ a29(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                vz4 vz4Var = (vz4) ((sw8) obj).a.get("colorTextDark");
                long j2 = vz4Var.a;
                return vz4Var;
            case 1:
                vz4 vz4Var2 = (vz4) ((sw8) obj).a.get("colorTextInfo");
                long j3 = vz4Var2.a;
                return vz4Var2;
            case 2:
                vz4 vz4Var3 = (vz4) ((sw8) obj).a.get("colorTextLight");
                long j4 = vz4Var3.a;
                return vz4Var3;
            case 3:
                vz4 vz4Var4 = (vz4) ((sw8) obj).a.get("colorTextLightSecondary");
                long j5 = vz4Var4.a;
                return vz4Var4;
            case 4:
                vz4 vz4Var5 = (vz4) ((sw8) obj).a.get("colorTextPeak");
                long j6 = vz4Var5.a;
                return vz4Var5;
            case 5:
                vz4 vz4Var6 = (vz4) ((sw8) obj).a.get("colorTextPlaceholder");
                long j7 = vz4Var6.a;
                return vz4Var6;
            case 6:
                vz4 vz4Var7 = (vz4) ((sw8) obj).a.get("colorTextPrimaryPress");
                long j8 = vz4Var7.a;
                return vz4Var7;
            case 7:
                vz4 vz4Var8 = (vz4) ((sw8) obj).a.get("colorTextSecondaryPress");
                long j9 = vz4Var8.a;
                return vz4Var8;
            case 8:
                vz4 vz4Var9 = (vz4) ((sw8) obj).a.get("colorTextSuccess");
                long j10 = vz4Var9.a;
                return vz4Var9;
            case 9:
                vz4 vz4Var10 = (vz4) ((sw8) obj).a.get("colorTextTertiary");
                long j11 = vz4Var10.a;
                return vz4Var10;
            case 10:
                vz4 vz4Var11 = (vz4) ((sw8) obj).a.get("colorYellow300");
                long j12 = vz4Var11.a;
                return vz4Var11;
            case 11:
                vz4 vz4Var12 = (vz4) ((sw8) obj).a.get("colorYellow400");
                long j13 = vz4Var12.a;
                return vz4Var12;
            case 12:
                vz4 vz4Var13 = (vz4) ((sw8) obj).a.get("colorYellow700");
                long j14 = vz4Var13.a;
                return vz4Var13;
            case 13:
                vz4 vz4Var14 = (vz4) ((sw8) obj).a.get("colorYellow800");
                long j15 = vz4Var14.a;
                return vz4Var14;
            case 14:
                vmh vmhVar = (vmh) obj;
                p69 p69Var = p69.c;
                vmhVar.getClass();
                return vmhVar;
            case 15:
                p69 p69Var2 = p69.c;
                return "";
            case 16:
                vmh vmhVar2 = (vmh) obj;
                dgh[] dghVarArr = t69.Z;
                vmhVar2.getClass();
                return vmhVar2;
            case 17:
                dgh[] dghVarArr2 = t69.Z;
                ((lc20) obj).getClass();
                return "...";
            case 18:
                eh8 eh8Var = (eh8) obj;
                int i2 = y69.a;
                eh8Var.getClass();
                return eh8Var.h();
            case 19:
                return ((lc20) obj).getType();
            case 20:
                nsy nsyVar = (nsy) obj;
                nsyVar.getClass();
                return msy.toDownloadStateUiModel$default(nsyVar, null, 1, null);
            case 21:
                Pair pair = (Pair) obj;
                pair.getClass();
                vn9 vn9Var = (vn9) pair.b;
                vn9 vn9Var2 = (vn9) pair.c;
                vn9Var.getClass();
                vn9Var2.getClass();
                return new pm9(vn9Var, vn9Var2);
            case 22:
                dos dosVar = (dos) obj;
                dd5 dd5Var = r9c.a;
                dosVar.getClass();
                ym4 ym4VarD = r9c.d(dosVar);
                ceh cehVar = ym4VarD instanceof ceh ? (ceh) ym4VarD : null;
                return Boolean.valueOf(cehVar != null && vbh.E(cehVar).isInterface());
            case 23:
                dos dosVar2 = (dos) obj;
                dd5 dd5Var2 = r9c.a;
                dosVar2.getClass();
                return Boolean.valueOf(Intrinsics.f(r9c.d(dosVar2), tos.a.b(Object.class)));
            case 24:
                ((jn4) obj).getClass();
                return 0;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                throw new IllegalStateException(rr4.j(obj, "Unknown screen "));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return obj.toString();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.TRUE;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vmh vmhVar3 = (vmh) obj;
                vmhVar3.getClass();
                return vmhVar3.toString();
            default:
                vmh vmhVar4 = (vmh) obj;
                vmhVar4.getClass();
                return vmhVar4.toString();
        }
    }
}
