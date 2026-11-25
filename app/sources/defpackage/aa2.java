package defpackage;

import android.app.Activity;
import com.qazaqtour.model.MapIdentifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aa2 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ aa2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
        this.i = obj7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                MapIdentifier mapIdentifier = (MapIdentifier) obj6;
                int i = da2.g;
                ftg.i(((da2) obj7).c, mapIdentifier, (cm9) obj5, (Activity) obj4, (l8i) obj3, null, cx0.Manual, 16);
                ((Function0) obj2).invoke();
                ((Function1) obj).invoke(mapIdentifier.getTrailRemoteId());
                return Unit.a;
            default:
                xyb xybVar = (xyb) obj2;
                return new zyj((hm2) obj7, (sfk) obj6, (cgn) obj5, (v1k) obj4, (j1k) obj3, xybVar.b, xybVar, (xi50) obj);
        }
    }
}
