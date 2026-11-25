package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ui7 extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui7(xm8 xm8Var) {
        super(0, xm8Var, xm8.class, "mergeInitialFlagsWithStorage", "mergeInitialFlagsWithStorage()V", 0);
        this.b = (byte) 21;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object objA;
        byte b = 2;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                ((lf7) this.receiver).h4();
                return Unit.a;
            case 1:
                ((lf7) this.receiver).c();
                return Unit.a;
            case 2:
                ((lf7) this.receiver).L4();
                return Unit.a;
            case 3:
                ((lf7) this.receiver).l2();
                return Unit.a;
            case 4:
                ((lf7) this.receiver).e2();
                return Unit.a;
            case 5:
                e6x e6xVar = ((e2v) this.receiver).c;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, f2v.a((f2v) e6xVar.getValue(), "", false, null, 1022)));
                return Unit.a;
            case 6:
                o6v o6vVar = (o6v) this.receiver;
                o6vVar.getClass();
                ln1.f0(a930.G(o6vVar), null, null, new l6v(o6vVar, continuation, b), 3);
                return Unit.a;
            case 7:
                o6v o6vVar2 = (o6v) this.receiver;
                o6vVar2.getClass();
                ln1.f0(a930.G(o6vVar2), null, null, new l6v(o6vVar2, continuation, (byte) 1), 3);
                return Unit.a;
            case 8:
                ((lf7) this.receiver).b5();
                return Unit.a;
            case 9:
                ((lf7) this.receiver).Q5();
                return Unit.a;
            case 10:
                ((lf7) this.receiver).Z4();
                return Unit.a;
            case 11:
                ((lf7) this.receiver).G5();
                return Unit.a;
            case 12:
                ((lf7) this.receiver).e2();
                return Unit.a;
            case 13:
                ((lf7) this.receiver).p2();
                return Unit.a;
            case 14:
                ((lf7) this.receiver).a4();
                return Unit.a;
            case 15:
                ((lf7) this.receiver).y5();
                return Unit.a;
            case 16:
                ((Function0) this.receiver).invoke();
                return Unit.a;
            case 17:
                ((Function0) this.receiver).invoke();
                return Unit.a;
            case 18:
                ((lf7) this.receiver).k6();
                return Unit.a;
            case 19:
                ((t77) this.receiver).D3();
                return Unit.a;
            case 20:
                ((lf7) this.receiver).y5();
                return Unit.a;
            case 21:
                ((xm8) this.receiver).g();
                return Unit.a;
            case 22:
                return ((ejy) this.receiver).C();
            case 23:
                return ((zrv) this.receiver).a();
            case 24:
                s600 s600Var = (s600) this.receiver;
                boolean zIsConnected = s600Var.e.isConnected();
                e6x e6xVar2 = s600Var.f;
                if (zIsConnected) {
                    do {
                        value2 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value2, t600.a((t600) value2, f7w.MidExpanded, new l600(), null, null, null, null, null, null, 252)));
                } else {
                    do {
                        value3 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value3, t600.a((t600) value3, null, null, null, null, null, null, null, q600.f, ModuleDescriptor.MODULE_VERSION)));
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                e6x e6xVar3 = ((s600) this.receiver).f;
                do {
                    value4 = e6xVar3.getValue();
                } while (!e6xVar3.k(value4, t600.a((t600) value4, null, null, null, null, null, null, null, null, ModuleDescriptor.MODULE_VERSION)));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ty9 ty9Var = (ty9) this.receiver;
                isp ispVar = ty9Var.g;
                if (ispVar != null) {
                    ln1.f0(a930.G(ty9Var), ty9Var.f, null, new x61((Object) ty9Var, (Object) ispVar, continuation, (byte) 5), 2);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((ty9) this.receiver).j.a(oy9.a);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Boolean.valueOf(((AtomicBoolean) this.receiver).get());
            default:
                e6x e6xVar4 = ((v4b) this.receiver).j;
                do {
                    value5 = e6xVar4.getValue();
                    objA = (n4b) value5;
                    if (objA instanceof l4b) {
                        objA = l4b.a((l4b) objA, null, null, null, null, 15);
                    }
                } while (!e6xVar4.k(value5, objA));
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui7(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
