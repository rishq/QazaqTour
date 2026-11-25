package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class p05 implements cbt {
    public final int a(Context context) {
        context.getClass();
        if (this instanceof m05) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{((m05) this).b});
            typedArrayObtainStyledAttributes.getClass();
            int color = typedArrayObtainStyledAttributes.getColor(0, -65281);
            typedArrayObtainStyledAttributes.recycle();
            return color;
        }
        if (this instanceof n05) {
            return context.getColor(((n05) this).d());
        }
        if (this instanceof o05) {
            return ((o05) this).d();
        }
        k530.a();
        return 0;
    }

    public final long c(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(-1646569147);
        long jB = uq50.b(a((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)));
        wceVar.C();
        return jB;
    }
}
