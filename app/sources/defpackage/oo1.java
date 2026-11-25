package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oo1 extends wgj {
    public final /* synthetic */ byte c;

    public /* synthetic */ oo1(byte b) {
        this.c = b;
    }

    public static aya a0(lop lopVar) {
        String strU = lopVar.u();
        strU.getClass();
        String strU2 = lopVar.u();
        strU2.getClass();
        return new aya(strU, strU2, lopVar.t(), lopVar.t(), Arrays.copyOfRange(lopVar.a, lopVar.b, lopVar.c));
    }

    @Override // defpackage.wgj
    public final f2l D(t2l t2lVar, ByteBuffer byteBuffer) {
        switch (this.c) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                xb4 xb4Var = new xb4(byteBuffer.array(), byteBuffer.limit(), (byte) 1);
                xb4Var.o(12);
                int iD = (xb4Var.d() + xb4Var.g(12)) - 4;
                xb4Var.o(44);
                xb4Var.p(xb4Var.g(12));
                xb4Var.o(16);
                ArrayList arrayList = new ArrayList();
                while (xb4Var.d() < iD) {
                    xb4Var.o(48);
                    int iG = xb4Var.g(8);
                    xb4Var.o(4);
                    int iD2 = xb4Var.d() + xb4Var.g(12);
                    String str = null;
                    String str2 = null;
                    while (xb4Var.d() < iD2) {
                        int iG2 = xb4Var.g(8);
                        int iG3 = xb4Var.g(8);
                        int iD3 = xb4Var.d() + iG3;
                        if (iG2 == 2) {
                            int iG4 = xb4Var.g(16);
                            xb4Var.o(8);
                            if (iG4 == 3) {
                                while (xb4Var.d() < iD3) {
                                    int iG5 = xb4Var.g(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[iG5];
                                    xb4Var.j(iG5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int iG6 = xb4Var.g(8);
                                    for (int i = 0; i < iG6; i++) {
                                        xb4Var.p(xb4Var.g(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (iG2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[iG3];
                            xb4Var.j(iG3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        xb4Var.m(iD3 * 8);
                    }
                    xb4Var.m(iD2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new no1(iG, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new f2l(arrayList);
            default:
                return new f2l(a0(new lop(byteBuffer.array(), byteBuffer.limit())));
        }
    }
}
