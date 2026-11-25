package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kb1 extends df1 {
    public final /* synthetic */ byte d;

    public kb1(ArrayList arrayList, byte b) {
        this.d = b;
        switch (b) {
            case 1:
                super(arrayList, (byte) 1);
                break;
            default:
                for (int i = 0; i < arrayList.size(); i++) {
                    iih iihVar = (iih) arrayList.get(i);
                    g3f g3fVar = (g3f) iihVar.b;
                    g3f g3fVar2 = (g3f) iihVar.c;
                    if (g3fVar != null && g3fVar2 != null) {
                        float[] fArr = g3fVar.a;
                        int length = fArr.length;
                        float[] fArr2 = g3fVar2.a;
                        if (length != fArr2.length) {
                            int length2 = fArr.length + fArr2.length;
                            float[] fArr3 = new float[length2];
                            System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                            System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                            Arrays.sort(fArr3);
                            float f = Float.NaN;
                            int i2 = 0;
                            for (int i3 = 0; i3 < length2; i3++) {
                                float f2 = fArr3[i3];
                                if (f2 != f) {
                                    fArr3[i2] = f2;
                                    i2++;
                                    f = fArr3[i3];
                                }
                            }
                            float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i2);
                            iihVar = new iih(g3fVar.b(fArrCopyOfRange), g3fVar2.b(fArrCopyOfRange));
                        }
                    }
                    arrayList.set(i, iihVar);
                }
                super(arrayList, (byte) 1);
                break;
        }
    }

    @Override // defpackage.rb1
    public final t33 a0() {
        switch (this.d) {
            case 0:
                return new h3f((List) this.c);
            default:
                return new smy((List) this.c);
        }
    }
}
