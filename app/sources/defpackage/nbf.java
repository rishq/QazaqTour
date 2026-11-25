package defpackage;

import com.alltrails.guides.ui.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nbf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nbf(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.e = i;
        this.f = obj2;
        this.d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        int i = this.e;
        Object obj = this.d;
        Object obj2 = this.f;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ncf ncfVar = ((scf) obj3).a;
                ((rud) obj2).invoke(ncfVar);
                ((Function1) obj).invoke(a.d(ncfVar.j, i, pcf.PhotoGallery));
                return Unit.a;
            case 1:
                ncf ncfVar2 = ((scf) obj3).a;
                long j = ncfVar2.j;
                ((jv1) obj2).invoke(Long.valueOf(j), Long.valueOf(ncfVar2.k));
                ((Function1) obj).invoke(a.d(j, i, pcf.Download));
                return Unit.a;
            case 2:
                ((y3e) obj3).invoke(Integer.valueOf(i), (String) obj2, (String) obj);
                return Unit.a;
            case 3:
                return Boolean.valueOf(((Boolean) ((uhl) obj2).getValue()).booleanValue() && ((Boolean) ((uhl) obj).getValue()).booleanValue() && ((h0p) obj3).d.c() == i);
            default:
                ((dfq) ((kif) obj3)).a(9);
                ygz.E((ygz) obj2, (y60) obj, Integer.valueOf(i), 4);
                return Unit.a;
        }
    }

    public /* synthetic */ nbf(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.f = obj2;
        this.d = obj3;
        this.e = i;
    }
}
