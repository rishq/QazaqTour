package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jj extends enl {
    public Intent h;
    public String i;

    public jj(kj kjVar) {
        super(kjVar);
    }

    public static String r(Context context, String str) {
        if (str == null) {
            return null;
        }
        String packageName = context.getPackageName();
        packageName.getClass();
        return c.q(str, "${applicationId}", packageName, false);
    }

    @Override // defpackage.enl
    public final boolean equals(Object obj) {
        boolean zFilterEquals;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof jj) && super.equals(obj)) {
            Intent intent = this.h;
            if (intent != null) {
                zFilterEquals = intent.filterEquals(((jj) obj).h);
            } else {
                zFilterEquals = ((jj) obj).h == null;
            }
            if (zFilterEquals && Intrinsics.f(this.i, ((jj) obj).i)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.enl
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Intent intent = this.h;
        int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
        String str = this.i;
        return iFilterHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.enl
    public final void l(Context context, AttributeSet attributeSet) {
        context.getClass();
        super.l(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, jwr.a);
        typedArrayObtainAttributes.getClass();
        String strR = r(context, typedArrayObtainAttributes.getString(4));
        Intent intent = this.h;
        if (intent == null) {
            intent = new Intent();
            this.h = intent;
        }
        intent.setPackage(strR);
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            if (string.charAt(0) == '.') {
                string = context.getPackageName() + string;
            }
            ComponentName componentName = new ComponentName(context, string);
            Intent intent2 = this.h;
            if (intent2 == null) {
                intent2 = new Intent();
                this.h = intent2;
            }
            intent2.setComponent(componentName);
        }
        String string2 = typedArrayObtainAttributes.getString(1);
        Intent intent3 = this.h;
        if (intent3 == null) {
            intent3 = new Intent();
            this.h = intent3;
        }
        intent3.setAction(string2);
        String strR2 = r(context, typedArrayObtainAttributes.getString(2));
        if (strR2 != null) {
            Uri uri = Uri.parse(strR2);
            Intent intent4 = this.h;
            if (intent4 == null) {
                intent4 = new Intent();
                this.h = intent4;
            }
            intent4.setData(uri);
        }
        this.i = r(context, typedArrayObtainAttributes.getString(3));
        typedArrayObtainAttributes.recycle();
    }

    public final String p() {
        return this.i;
    }

    public final Intent q() {
        return this.h;
    }

    @Override // defpackage.enl
    public final String toString() {
        Intent intent = this.h;
        ComponentName component = intent != null ? intent.getComponent() : null;
        StringBuilder sb = new StringBuilder(super.toString());
        if (component != null) {
            sb.append(" class=");
            sb.append(component.getClassName());
        } else {
            Intent intent2 = this.h;
            String action = intent2 != null ? intent2.getAction() : null;
            if (action != null) {
                sb.append(" action=");
                sb.append(action);
            }
        }
        return sb.toString();
    }
}
