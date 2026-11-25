package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gxd extends enl {
    public String h;

    @Override // defpackage.enl
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof gxd) && super.equals(obj) && Intrinsics.f(this.h, ((gxd) obj).h);
    }

    @Override // defpackage.enl
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.h;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.enl
    public final void l(Context context, AttributeSet attributeSet) {
        context.getClass();
        super.l(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, zur.b);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            this.h = string;
        }
        Unit unit = Unit.a;
        typedArrayObtainAttributes.recycle();
    }

    @Override // defpackage.enl
    public final String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append(" class=");
        String str = this.h;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        return sb.toString();
    }
}
