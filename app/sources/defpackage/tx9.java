package defpackage;

import android.text.TextUtils;
import android.util.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class tx9 implements c9a, bs60 {
    public static final tx9 d = new tx9();
    public static final String[] e = {"standard", "accelerate", "decelerate", "linear"};
    public static final tx9 f;
    public static final tx9 g;
    public final /* synthetic */ byte b;
    public String c;

    static {
        byte b = 1;
        f = new tx9("TINK", b);
        g = new tx9("NO_PREFIX", b);
    }

    public tx9(s7n s7nVar) {
        this.b = (byte) 3;
        this.c = s7nVar.a;
    }

    public static tx9 e(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new sx9(str);
        }
        if (str.startsWith("spline")) {
            m9x m9xVar = new m9x();
            m9xVar.c = str;
            double[] dArr = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i = 0;
            while (iIndexOf2 != -1) {
                dArr[i] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i++;
            }
            dArr[i] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr, i + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d2 = 1.0d / ((double) length2);
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
            double[] dArr3 = new double[length];
            for (int i2 = 0; i2 < dArrCopyOf.length; i2++) {
                double d3 = dArrCopyOf[i2];
                int i3 = i2 + length2;
                dArr2[i3][0] = d3;
                double d4 = ((double) i2) * d2;
                dArr3[i3] = d4;
                if (i2 > 0) {
                    int i4 = (length2 * 2) + i2;
                    dArr2[i4][0] = d3 + 1.0d;
                    dArr3[i4] = d4 + 1.0d;
                    int i5 = i2 - 1;
                    dArr2[i5][0] = (d3 - 1.0d) - d2;
                    dArr3[i5] = (d4 - 1.0d) - d2;
                }
            }
            kal kalVar = new kal(dArr3, dArr2);
            System.out.println(" 0 " + kalVar.N(0.0d));
            System.out.println(" 1 " + kalVar.N(1.0d));
            m9xVar.h = kalVar;
            return m9xVar;
        }
        if (str.startsWith("Schlick")) {
            cxu cxuVar = new cxu();
            cxuVar.c = str;
            int iIndexOf3 = str.indexOf(40);
            int iIndexOf4 = str.indexOf(44, iIndexOf3);
            cxuVar.h = Double.parseDouble(str.substring(iIndexOf3 + 1, iIndexOf4).trim());
            int i6 = iIndexOf4 + 1;
            cxuVar.i = Double.parseDouble(str.substring(i6, str.indexOf(44, i6)).trim());
            return cxuVar;
        }
        switch (str) {
            case "accelerate":
                return new sx9("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new sx9("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new sx9("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new sx9("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new sx9("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new sx9("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(e));
                return d;
        }
    }

    @Override // defpackage.c9a
    public boolean b(CharSequence charSequence, int i, int i2, h510 h510Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.c)) {
            return true;
        }
        h510Var.c = (h510Var.c & 3) | 4;
        return false;
    }

    public double d(double d2) {
        return 1.0d;
    }

    @Override // defpackage.bs60
    public void h(JsonWriter jsonWriter) throws IOException {
        Object obj = mt60.b;
        jsonWriter.name("params").beginObject();
        String str = this.c;
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return this.c;
            case 1:
                return this.c;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ tx9(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    public tx9() {
        this.b = (byte) 0;
        this.c = "identity";
    }

    @Override // defpackage.c9a
    public Object a() {
        return this;
    }

    public double c(double d2) {
        return d2;
    }
}
