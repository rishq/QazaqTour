package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class nad implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uad c;

    public /* synthetic */ nad(uad uadVar, byte b) {
        this.b = b;
        this.c = uadVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        r4k r4kVar;
        byte b = this.b;
        String str = "ign-plan";
        Continuation continuation = null;
        uad uadVar = this.c;
        switch (b) {
            case 0:
                f5k f5kVar = (f5k) obj;
                f5kVar.getClass();
                if (f5kVar instanceof d5k) {
                    uadVar.J4(new j7d(((d5k) f5kVar).a));
                } else {
                    if (!(f5kVar instanceof e5k)) {
                        k530.a();
                        return null;
                    }
                    uadVar.J4(new k7d(((e5k) f5kVar).a));
                }
                return Unit.a;
            case 1:
                y4k y4kVar = (y4k) obj;
                y4kVar.getClass();
                if (y4kVar instanceof x4k) {
                    uadVar.J4(new e7d(((x4k) y4kVar).a));
                } else {
                    if (!(y4kVar instanceof w4k)) {
                        k530.a();
                        return null;
                    }
                    uadVar.J4(new f7d(((w4k) y4kVar).a));
                }
                return Unit.a;
            case 2:
                c5k c5kVar = (c5k) obj;
                c5kVar.getClass();
                if (c5kVar instanceof b5k) {
                    uadVar.J4(h7d.a);
                } else if (c5kVar instanceof z4k) {
                    uadVar.J4(new g7d(((z4k) c5kVar).a));
                } else {
                    if (!(c5kVar instanceof a5k)) {
                        k530.a();
                        return null;
                    }
                    uadVar.J4(new i7d(((a5k) c5kVar).a));
                }
                return Unit.a;
            case 3:
                irj irjVar = (irj) obj;
                irjVar.getClass();
                uadVar.J4(new b7d(irjVar));
                return Unit.a;
            case 4:
                g5k g5kVar = (g5k) obj;
                g5kVar.getClass();
                int i = pad.a[((l4k) uadVar.h.e.getValue()).a.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        str = i != 3 ? null : "os-gb";
                    } else {
                        str = "ign-scan25";
                    }
                }
                if (Intrinsics.f(str, g5kVar.a)) {
                    uadVar.J4(new j8d(!Intrinsics.f(g5kVar.b, Boolean.TRUE)));
                }
                return Unit.a;
            case 5:
                s4k s4kVar = (s4k) obj;
                s4kVar.getClass();
                i43 i43Var = ((l4k) uadVar.h.e.getValue()).a;
                String str2 = s4kVar.a;
                if (str2 != null) {
                    int i2 = pad.a[i43Var.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            str = i2 != 3 ? null : "os-gb";
                        } else {
                            str = "ign-scan25";
                        }
                    }
                    if (str2.equals(str) && ((r4kVar = s4kVar.b) == r4k.Source || r4kVar == r4k.Tile)) {
                        uadVar.J4(new j8d(false));
                    }
                } else if (i43Var == i43.IgnPlan || i43Var == i43.IgnScan25 || i43Var == i43.OsGreatBritain) {
                    uadVar.J4(new j8d(false));
                }
                return Unit.a;
            case 6:
                irj irjVar2 = (irj) obj;
                irjVar2.getClass();
                uadVar.J4(new r7d(irjVar2));
                return Unit.a;
            case 7:
                v4k v4kVar = (v4k) obj;
                v4kVar.getClass();
                if (v4kVar instanceof t4k) {
                    uadVar.J4(new c7d(((t4k) v4kVar).a));
                } else {
                    if (!(v4kVar instanceof u4k)) {
                        k530.a();
                        return null;
                    }
                    uadVar.J4(new d7d(((u4k) v4kVar).a));
                }
                return Unit.a;
            case 8:
                irj irjVar3 = (irj) obj;
                irjVar3.getClass();
                uadVar.J4(new a7d(irjVar3));
                return Unit.a;
            default:
                ((r8i) obj).getClass();
                ln1.f0(a930.G(uadVar), null, null, new lfc((Object) uadVar, continuation, (byte) 6), 3);
                return new ql((byte) 1);
        }
    }
}
