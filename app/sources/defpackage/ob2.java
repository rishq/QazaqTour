package defpackage;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import org.jsoup.SerializationException;
import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ob2 implements Iterable, Cloneable {
    public int b = 0;
    public String[] c = new String[3];
    public Object[] d = new Object[3];

    public static String k(Object obj) {
        return obj == null ? "" : (String) obj;
    }

    public static boolean t(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    public final void d(String str, String str2) {
        f(this.b + 1);
        String[] strArr = this.c;
        int i = this.b;
        strArr[i] = str;
        this.d[i] = str2;
        this.b = i + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ob2.class == obj.getClass()) {
            ob2 ob2Var = (ob2) obj;
            if (this.b == ob2Var.b) {
                for (int i = 0; i < this.b; i++) {
                    int iR = ob2Var.r(this.c[i]);
                    if (iR != -1) {
                        Object obj2 = this.d[i];
                        Object obj3 = ob2Var.d[iR];
                        if (obj2 == null) {
                            if (obj3 == null) {
                            }
                        } else if (obj2.equals(obj3)) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i) {
        tb20.H(i >= this.b);
        String[] strArr = this.c;
        int length = strArr.length;
        if (length >= i) {
            return;
        }
        int i2 = length >= 3 ? this.b * 2 : 3;
        if (i <= i2) {
            i = i2;
        }
        this.c = (String[]) Arrays.copyOf(strArr, i);
        this.d = Arrays.copyOf(this.d, i);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.d) + (((this.b * 31) + Arrays.hashCode(this.c)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ua2(this, (byte) 0);
    }

    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final ob2 clone() {
        try {
            ob2 ob2Var = (ob2) super.clone();
            ob2Var.b = this.b;
            ob2Var.c = (String[]) Arrays.copyOf(this.c, this.b);
            ob2Var.d = Arrays.copyOf(this.d, this.b);
            return ob2Var;
        } catch (CloneNotSupportedException e) {
            i1f.q(e);
            return null;
        }
    }

    public final String n(String str) {
        int iR = r(str);
        return iR == -1 ? "" : k(this.d[iR]);
    }

    public final String p(String str) {
        int iS = s(str);
        return iS == -1 ? "" : k(this.d[iS]);
    }

    public final void q(Appendable appendable, qk9 qk9Var) {
        String strA;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (!t(this.c[i2]) && (strA = ja2.a(this.c[i2], qk9Var.f)) != null) {
                ja2.b(strA, (String) this.d[i2], appendable.append(' '), qk9Var);
            }
        }
    }

    public final int r(String str) {
        tb20.K(str);
        for (int i = 0; i < this.b; i++) {
            if (str.equals(this.c[i])) {
                return i;
            }
        }
        return -1;
    }

    public final int s(String str) {
        tb20.K(str);
        for (int i = 0; i < this.b; i++) {
            if (str.equalsIgnoreCase(this.c[i])) {
                return i;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sbB = hdx.b();
        try {
            q(sbB, new sk9("").k);
            return hdx.g(sbB);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    public final void u(ja2 ja2Var) {
        v(ja2Var.b, k(ja2Var.c));
        ja2Var.d = this;
    }

    public final void v(String str, String str2) {
        tb20.K(str);
        int iR = r(str);
        if (iR != -1) {
            this.d[iR] = str2;
        } else {
            d(str, str2);
        }
    }

    public final void x(int i) {
        int i2 = this.b;
        if (i >= i2) {
            throw new ValidationException("Must be false");
        }
        int i3 = (i2 - i) - 1;
        if (i3 > 0) {
            String[] strArr = this.c;
            int i4 = i + 1;
            System.arraycopy(strArr, i4, strArr, i, i3);
            Object[] objArr = this.d;
            System.arraycopy(objArr, i4, objArr, i, i3);
        }
        int i5 = this.b - 1;
        this.b = i5;
        this.c[i5] = null;
        this.d[i5] = null;
    }
}
