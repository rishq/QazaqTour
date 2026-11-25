package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fd9 extends enl implements vcd {
    public String h;

    @Override // defpackage.enl
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof fd9) && super.equals(obj) && Intrinsics.f(this.h, ((fd9) obj).h);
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
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, zur.a);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(0);
        if (string != null) {
            this.h = string;
        }
        typedArrayObtainAttributes.recycle();
    }
}
