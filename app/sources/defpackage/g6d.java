package defpackage;

import android.view.MotionEvent;
import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g6d {
    public final sqw a = new sqw();
    public final uhl b;
    public final e6x c;
    public final g1s d;
    public final uhl e;
    public final k49 f;

    public g6d() {
        vlf vlfVar = vlf.t;
        dr9 dr9Var = dr9.c;
        this.b = b.d(dr9Var, vlfVar);
        e6x e6xVarO = al6.O(dr9Var);
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
        this.e = b.d(null, vlfVar);
        final byte b = 0;
        pqw.b(new Function0(this) { // from class: f6d
            public final /* synthetic */ g6d c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                g6d g6dVar = this.c;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(((nqw) g6dVar.e).getValue() != null);
                    default:
                        return Boolean.valueOf(!Intrinsics.f(((nqw) g6dVar.b).getValue(), dr9.c));
                }
            }
        });
        final byte b2 = 1;
        this.f = pqw.b(new Function0(this) { // from class: f6d
            public final /* synthetic */ g6d c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                g6d g6dVar = this.c;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(((nqw) g6dVar.e).getValue() != null);
                    default:
                        return Boolean.valueOf(!Intrinsics.f(((nqw) g6dVar.b).getValue(), dr9.c));
                }
            }
        });
    }

    public static sbd a(MotionEvent motionEvent, cfz cfzVar) {
        double radians = Math.toRadians(cfzVar.w);
        return new sbd((motionEvent.getX() * ((float) Math.cos(radians))) - (motionEvent.getY() * ((float) Math.sin(radians))), (motionEvent.getX() * ((float) Math.sin(radians))) + (motionEvent.getY() * ((float) Math.cos(radians))));
    }
}
