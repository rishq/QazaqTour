package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.f;
import androidx.fragment.app.y;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yq8 extends unh implements Function0 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ f i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ ViewGroup k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq8(f fVar, Object obj, ViewGroup viewGroup) {
        super(0);
        this.i = fVar;
        this.j = obj;
        this.k = viewGroup;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        ViewGroup viewGroup = this.k;
        Object obj = this.j;
        f fVar = this.i;
        switch (b) {
            case 0:
                fVar.f.e(viewGroup, obj);
                break;
            default:
                ArrayList arrayList = fVar.c;
                uzd uzdVar = fVar.f;
                if (arrayList.isEmpty()) {
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    Object obj2 = fVar.q;
                    obj2.getClass();
                    uzdVar.d(obj2, new om8(fVar, viewGroup, (byte) 5));
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((zq8) it.next()).a.g) {
                            if (y.P(2)) {
                                Log.v("FragmentManager", "Completing animating immediately");
                            }
                            g74 g74Var = new g74();
                            uzdVar.u(((zq8) arrayList.get(0)).a.c, obj, g74Var, new ig5(fVar, (byte) 11));
                            g74Var.a();
                        }
                    }
                    if (y.P(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    Object obj3 = fVar.q;
                    obj3.getClass();
                    uzdVar.d(obj3, new om8(fVar, viewGroup, (byte) 5));
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq8(f fVar, ViewGroup viewGroup, Object obj) {
        super(0);
        this.i = fVar;
        this.k = viewGroup;
        this.j = obj;
    }
}
