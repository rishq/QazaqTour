package defpackage;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a86 {
    public int a;
    public int b;
    public Object c;
    public Cloneable d;
    public Cloneable e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int[], java.lang.Cloneable] */
    public int a(long j) {
        int i = this.a + 1;
        int length = ((long[]) this.c).length;
        if (i > length) {
            int i2 = length * 2;
            long[] jArrI = b3j.I(i2);
            ?? r1 = new int[i2];
            long[] jArr = (long[]) this.c;
            t52.g(jArr, jArrI, 0, 0, jArr.length);
            t52.i((int[]) this.d, 0, 0, r1, 14);
            this.c = jArrI;
            this.d = r1;
        }
        int i3 = this.a;
        this.a = i3 + 1;
        int[] iArr = (int[]) this.e;
        int length2 = iArr.length;
        Object[] objArr = iArr;
        if (this.b >= length2) {
            int i4 = length2 * 2;
            ?? r2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                r2[i5] = i6;
                i5 = i6;
            }
            t52.i((int[]) this.e, 0, 0, r2, 14);
            this.e = r2;
            objArr = r2;
        }
        Object[] objArr2 = objArr;
        int i7 = this.b;
        this.b = objArr[i7];
        long[] jArr2 = (long[]) this.c;
        jArr2[i3] = j;
        ((int[]) this.d)[i3] = i7;
        objArr2[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (Intrinsics.h(jArr2[i8], j) <= 0) {
                break;
            }
            c(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    public void b(Context context, XmlResourceParser xmlResourceParser) {
        l86 l86Var = new l86();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = xmlResourceParser.getAttributeName(i);
            String attributeValue = xmlResourceParser.getAttributeValue(i);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                l86Var.l(context, xmlResourceParser);
                ((SparseArray) this.e).put(identifier, l86Var);
                return;
            }
        }
    }

    public void c(int i, int i2) {
        long[] jArr = (long[]) this.c;
        int[] iArr = (int[]) this.d;
        int[] iArr2 = (int[]) this.e;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }
}
