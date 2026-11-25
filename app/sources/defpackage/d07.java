package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d07 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d07(cpy cpyVar, riy riyVar, o7l o7lVar, ufx ufxVar, int i, int i2, int i3) {
        this.b = (byte) 0;
        this.g = cpyVar;
        this.h = riyVar;
        this.c = o7lVar;
        this.i = ufxVar;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                coj.d((cpy) obj5, (riy) obj4, this.c, (ufx) obj3, this.d, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((gsv) obj5).u((Function0) obj4, this.c, this.d, (String) obj3, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                o7l o7lVar = this.c;
                int i2 = this.d;
                j0x.c((Function0) obj5, (List) obj4, o7lVar, i2, (Integer) obj3, (rk5) obj, iI0, this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d07(Object obj, Object obj2, o7l o7lVar, int i, Object obj3, int i2, int i3, byte b) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.c = o7lVar;
        this.d = i;
        this.i = obj3;
        this.e = i2;
        this.f = i3;
    }
}
