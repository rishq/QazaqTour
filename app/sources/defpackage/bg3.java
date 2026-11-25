package defpackage;

import android.net.Uri;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bg3 extends yol {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bg3(boolean z, byte b) {
        super(z);
        this.r = b;
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        switch (this.r) {
            case 0:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return Boolean.valueOf(x9j.C(bundle, str));
            case 1:
                bundle.getClass();
                str.getClass();
                return Float.valueOf(x9j.F(bundle, str));
            case 2:
                bundle.getClass();
                str.getClass();
                return Integer.valueOf(x9j.G(bundle, str));
            case 3:
                bundle.getClass();
                str.getClass();
                return Long.valueOf(x9j.J(bundle, str));
            case 4:
                bundle.getClass();
                str.getClass();
                return Integer.valueOf(x9j.G(bundle, str));
            default:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return x9j.N(bundle, str);
        }
    }

    @Override // defpackage.yol
    public final String b() {
        switch (this.r) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            case 4:
                return "reference";
            default:
                return "string";
        }
    }

    @Override // defpackage.yol
    public final Object f(String str) {
        boolean z = true;
        switch (this.r) {
            case 0:
                str.getClass();
                if (!Intrinsics.f(str, "true")) {
                    if (!Intrinsics.f(str, "false")) {
                        k530.l("A boolean NavType only accepts \"true\" or \"false\" values.");
                        return null;
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                str.getClass();
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                str.getClass();
                return Integer.valueOf(c.t(str, "0x", false) ? Integer.parseInt(str.substring(2), CharsKt.checkRadix(16)) : Integer.parseInt(str));
            case 3:
                str.getClass();
                String strG = c.m(str, "L", false) ? d6e.g(1, 0, str) : str;
                return Long.valueOf(c.t(str, "0x", false) ? Long.parseLong(strG.substring(2), CharsKt.checkRadix(16)) : Long.parseLong(strG));
            case 4:
                str.getClass();
                return Integer.valueOf(c.t(str, "0x", false) ? Integer.parseInt(str.substring(2), CharsKt.checkRadix(16)) : Integer.parseInt(str));
            default:
                str.getClass();
                if (Intrinsics.f(str, "null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        switch (this.r) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                str.getClass();
                bundle.putBoolean(str, zBooleanValue);
                break;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                str.getClass();
                bundle.putFloat(str, fFloatValue);
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                str.getClass();
                bundle.putInt(str, iIntValue);
                break;
            case 3:
                long jLongValue = ((Number) obj).longValue();
                str.getClass();
                bundle.putLong(str, jLongValue);
                break;
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                str.getClass();
                bundle.putInt(str, iIntValue2);
                break;
            default:
                String str2 = (String) obj;
                str.getClass();
                if (str2 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putString(str, str2);
                }
                break;
        }
    }

    @Override // defpackage.yol
    public String h(Object obj) {
        switch (this.r) {
            case 5:
                String str = (String) obj;
                if (str == null) {
                    return "null";
                }
                String strEncode = Uri.encode(str, null);
                strEncode.getClass();
                return strEncode;
            default:
                return super.h(obj);
        }
    }
}
