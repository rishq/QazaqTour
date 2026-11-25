package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zwz extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwz(Object obj, byte b) {
        super(0, obj, n500.class, "onPermitInformationSheetDismiss", "onPermitInformationSheetDismiss()V", 0);
        this.b = b;
        switch (b) {
            case 1:
                super(0, obj, n500.class, "onPermitInformationSheetDismiss", "onPermitInformationSheetDismiss()V", 0);
                break;
            case 2:
                super(0, obj, n500.class, "clearSnackbar", "clearSnackbar()V", 0);
                break;
            case 3:
                super(0, obj, n500.class, "hideVerifiedCompleted", "hideVerifiedCompleted()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = 2;
        byte b2 = 1;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                ((n500) this.receiver).F6();
                return Unit.a;
            case 1:
                ((n500) this.receiver).F6();
                return Unit.a;
            case 2:
                n500 n500Var = (n500) this.receiver;
                e6x e6xVar = n500Var.J;
                b200 b200Var = ((o500) e6xVar.getValue()).a;
                Boolean boolValueOf = b200Var != null ? Boolean.valueOf(b200Var.d) : null;
                e6xVar.m(null, o500.a((o500) e6xVar.getValue(), null, false, false, false, 16382));
                if (Intrinsics.f(boolValueOf, Boolean.TRUE)) {
                    ln1.f0(a930.G(n500Var), null, null, new e400(b, n500Var, continuation), 3);
                }
                return Unit.a;
            case 3:
                e6x e6xVar2 = ((n500) this.receiver).J;
                e6xVar2.m(null, o500.a((o500) e6xVar2.getValue(), null, false, false, false, 16381));
                return Unit.a;
            case 4:
                ((d000) this.receiver).e.invoke();
                return Unit.a;
            case 5:
                ((doz) this.receiver).b.invoke(dtz.a);
                return Unit.a;
            case 6:
                ((doz) this.receiver).b.invoke(ctz.a);
                return Unit.a;
            case 7:
                ((doz) this.receiver).b();
                return Unit.a;
            case 8:
                ((doz) this.receiver).b();
                return Unit.a;
            case 9:
                ((xyz) this.receiver).a();
                return Unit.a;
            case 10:
                ((goz) this.receiver).a.invoke(aqz.a);
                return Unit.a;
            case 11:
                ((goz) this.receiver).a.invoke(ppz.a);
                return Unit.a;
            case 12:
                ((goz) this.receiver).a.invoke(psz.a);
                return Unit.a;
            case 13:
                ((goz) this.receiver).a.invoke(osz.a);
                return Unit.a;
            case 14:
                ((goz) this.receiver).a.invoke(nsz.a);
                return Unit.a;
            case 15:
                j9z j9zVar = (j9z) this.receiver;
                j9zVar.getClass();
                ln1.f0(a930.G(j9zVar), null, null, new b9z(j9zVar, continuation, b2), 3);
                return Unit.a;
            case 16:
                ((j9z) this.receiver).e.k.g();
                return Unit.a;
            case 17:
                j9z j9zVar2 = (j9z) this.receiver;
                j9zVar2.i.a(new gce(true), a930.G(j9zVar2));
                return Unit.a;
            case 18:
                j9z j9zVar3 = (j9z) this.receiver;
                j9zVar3.i.a(new gce(false), a930.G(j9zVar3));
                return Unit.a;
            case 19:
                m8z m8zVar = ((j9z) this.receiver).f;
                m8zVar.a.a(Boolean.valueOf(!((Boolean) m8zVar.c.b.getValue()).booleanValue()));
                return Unit.a;
            case 20:
                ((mk00) this.receiver).a.v.a();
                return Unit.a;
            case 21:
                ((mk00) this.receiver).a.v.a();
                return Unit.a;
            case 22:
                ((mk00) this.receiver).a.v.a();
                return Unit.a;
            case 23:
                ((hoz) this.receiver).a.invoke(atz.a);
                return Unit.a;
            case 24:
                ((hoz) this.receiver).a.invoke(nqz.a);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((hoz) this.receiver).a.invoke(mqz.a);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((hoz) this.receiver).a.invoke(zsz.a);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uw00 uw00Var = (uw00) this.receiver;
                uw00Var.getClass();
                ln1.f0(a930.G(uw00Var), null, null, new ea(uw00Var, continuation, (byte) 28), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                y1x y1xVar = ((uw00) this.receiver).w;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                return Unit.a;
            default:
                uw00 uw00Var2 = (uw00) this.receiver;
                int i = qw00.a[uw00Var2.B.ordinal()];
                if (i == 1) {
                    uw00Var2.B = pw00.AwaitingView;
                } else if (i == 2) {
                    euw euwVar = uw00Var2.q;
                    ((hz0) euwVar.c).b(new nx00((ae0) euwVar.d, (Long) euwVar.e, (Long) euwVar.f));
                    uw00Var2.B = pw00.Logged;
                } else if (i != 3) {
                    k530.a();
                    return null;
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zwz(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
