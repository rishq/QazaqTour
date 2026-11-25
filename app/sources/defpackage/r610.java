package defpackage;

import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r610 extends yol {
    public static final r610 s = new r610(false, 0);
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r610(boolean z, byte b) {
        super(z);
        this.r = b;
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        switch (this.r) {
            case 0:
                bundle.getClass();
                str.getClass();
                return null;
            case 1:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return Boolean.valueOf(x9j.C(bundle, str));
            case 2:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return Double.valueOf(x9j.E(bundle, str));
            case 3:
                bundle.getClass();
                str.getClass();
                return Double.valueOf(x9j.E(bundle, str));
            case 4:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return Float.valueOf(x9j.F(bundle, str));
            case 5:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return Integer.valueOf(x9j.G(bundle, str));
            case 6:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return Long.valueOf(x9j.J(bundle, str));
            default:
                bundle.getClass();
                str.getClass();
                return (!x9j.v(bundle, str) || x9j.U(bundle, str)) ? "null" : x9j.N(bundle, str);
        }
    }

    @Override // defpackage.yol
    public final String b() {
        switch (this.r) {
            case 0:
                return "unknown";
            case 1:
                return "boolean_nullable";
            case 2:
                return "double_nullable";
            case 3:
                return "double";
            case 4:
                return "float_nullable";
            case 5:
                return "integer_nullable";
            case 6:
                return "long_nullable";
            default:
                return "string_non_nullable";
        }
    }

    @Override // defpackage.yol
    public final Object f(String str) {
        switch (this.r) {
            case 0:
                str.getClass();
                return "null";
            case 1:
                str.getClass();
                if (str.equals("null")) {
                    return null;
                }
                return (Boolean) yol.l.f(str);
            case 2:
                str.getClass();
                if (str.equals("null")) {
                    return null;
                }
                return Double.valueOf(Double.parseDouble(str));
            case 3:
                str.getClass();
                return Double.valueOf(Double.parseDouble(str));
            case 4:
                str.getClass();
                if (str.equals("null")) {
                    return null;
                }
                return Float.valueOf(Float.parseFloat(str));
            case 5:
                str.getClass();
                if (str.equals("null")) {
                    return null;
                }
                return (Integer) yol.b.f(str);
            case 6:
                str.getClass();
                if (str.equals("null")) {
                    return null;
                }
                return (Long) yol.f.f(str);
            default:
                str.getClass();
                return str;
        }
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        switch (this.r) {
            case 0:
                str.getClass();
                ((String) obj).getClass();
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                str.getClass();
                if (bool != null) {
                    yol.l.g(bundle, str, bool);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 2:
                Double d = (Double) obj;
                str.getClass();
                if (d != null) {
                    bundle.putDouble(str, d.doubleValue());
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 3:
                double dDoubleValue = ((Number) obj).doubleValue();
                str.getClass();
                bundle.putDouble(str, dDoubleValue);
                break;
            case 4:
                Float f = (Float) obj;
                str.getClass();
                if (f != null) {
                    yol.i.g(bundle, str, f);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                str.getClass();
                if (num != null) {
                    yol.b.g(bundle, str, num);
                } else {
                    bundle.putString(str, null);
                }
                break;
            case 6:
                Long l = (Long) obj;
                str.getClass();
                if (l != null) {
                    yol.f.g(bundle, str, l);
                } else {
                    bundle.putString(str, null);
                }
                break;
            default:
                String str2 = (String) obj;
                str.getClass();
                str2.getClass();
                bundle.putString(str, str2);
                break;
        }
    }

    @Override // defpackage.yol
    public String h(Object obj) {
        switch (this.r) {
            case 7:
                String str = (String) obj;
                str.getClass();
                String strEncode = Uri.encode(str, null);
                strEncode.getClass();
                return strEncode;
            default:
                return super.h(obj);
        }
    }
}
