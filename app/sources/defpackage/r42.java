package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r42 implements ri6 {
    public static final r42 b = new r42(new Object[0]);
    public final Object[] a;

    public r42(Object[] objArr) {
        this.a = objArr;
    }

    @Override // defpackage.ri6
    public final ri6 a(zl8 zl8Var, Object obj) {
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 2);
                objArrCopyOf[objArrCopyOf.length - 2] = zl8Var;
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                return new r42(objArrCopyOf);
            }
            if (objArr[i] == zl8Var) {
                int i2 = i + 1;
                if (objArr[i2] == obj) {
                    return this;
                }
                Object[] objArr2 = (Object[]) objArr.clone();
                objArr2[i2] = obj;
                return new r42(objArr2);
            }
            i += 2;
        }
    }

    @Override // defpackage.ri6
    public final Object b(zl8 zl8Var) {
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                return null;
            }
            if (objArr[i] == zl8Var) {
                return objArr[i + 1];
            }
            i += 2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                break;
            }
            sb.append(objArr[i]);
            sb.append('=');
            sb.append(objArr[i + 1]);
            sb.append(", ");
            i += 2;
        }
        if (sb.length() > 1) {
            sb.setLength(sb.length() - 2);
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
