package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.EOFException;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b3p extends ut3 {
    public final Method c;
    public final int d;
    public final String e;
    public final boolean f;

    public b3p(Method method, int i, String str, boolean z) {
        this.c = method;
        this.d = i;
        Objects.requireNonNull(str, "name == null");
        this.e = str;
        this.f = z;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) throws EOFException {
        String strW;
        String str = this.e;
        if (obj == null) {
            throw vbh.Z(this.c, this.d, d6e.B("Path parameter \"", str, "\" value must not be null."), new Object[0]);
        }
        String string = obj.toString();
        if (v6tVar.c == null) {
            throw new AssertionError();
        }
        int length = string.length();
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strW = string;
                break;
            }
            int iCodePointAt = string.codePointAt(iCharCount);
            boolean z = this.f;
            int i = 47;
            int i2 = -1;
            int i3 = ModuleDescriptor.MODULE_VERSION;
            int i4 = 32;
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z && (iCodePointAt == 47 || iCodePointAt == 37))) {
                fm3 fm3Var = new fm3();
                fm3Var.X(0, iCharCount, string);
                fm3 fm3Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = string.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 < i4 || iCodePointAt2 >= i3 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != i2 || (!z && (iCodePointAt2 == i || iCodePointAt2 == 37))) {
                            if (fm3Var2 == null) {
                                fm3Var2 = new fm3();
                            }
                            fm3Var2.Z(iCodePointAt2);
                            long j = fm3Var2.c;
                            long j2 = 0;
                            while (j2 < j) {
                                byte bF = fm3Var2.f(j2);
                                fm3Var.H(37);
                                char[] cArr = v6t.l;
                                fm3Var.H(cArr[((bF & 255) >> 4) & 15]);
                                fm3Var.H(cArr[bF & 15]);
                                j2++;
                                fm3Var2 = fm3Var2;
                            }
                            fm3Var2.a();
                        } else {
                            fm3Var.Z(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i = 47;
                    i2 = -1;
                    i3 = ModuleDescriptor.MODULE_VERSION;
                    i4 = 32;
                }
                strW = fm3Var.w();
                break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strReplace = v6tVar.c.replace("{" + str + "}", strW);
        if (v6t.m.matcher(strReplace).matches()) {
            k530.l("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(string));
        } else {
            v6tVar.c = strReplace;
        }
    }
}
