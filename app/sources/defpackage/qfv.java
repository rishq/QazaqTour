package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qfv implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rgv c;

    public /* synthetic */ qfv(rgv rgvVar, byte b) {
        this.b = b;
        this.c = rgvVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        kfv kfvVar;
        kfv kfvVar2;
        byte b = this.b;
        rgv rgvVar = this.c;
        switch (b) {
            case 0:
                return new ik(rgvVar, (byte) 25);
            case 1:
                if (rgvVar.a.a().b(((Long) obj).longValue())) {
                    rgvVar.k();
                    rgvVar.n(null);
                }
                return Unit.a;
            case 2:
                long jLongValue = ((Long) obj).longValue();
                lfv lfvVarH = rgvVar.h();
                if (lfvVarH != null && (kfvVar2 = lfvVarH.a) != null && jLongValue == kfvVar2.c) {
                    ((nqw) rgvVar.p).setValue(null);
                }
                lfv lfvVarH2 = rgvVar.h();
                if (lfvVarH2 != null && (kfvVar = lfvVarH2.b) != null && jLongValue == kfvVar.c) {
                    ((nqw) rgvVar.q).setValue(null);
                }
                if (rgvVar.a.a().b(jLongValue)) {
                    rgvVar.q();
                }
                return Unit.a;
            case 3:
                guh guhVar = (guh) obj;
                zis zisVar = (zis) rgvVar.j.getValue();
                if (zisVar == null) {
                    return null;
                }
                guh guhVar2 = rgvVar.l;
                if (guhVar2 != null) {
                    return c5q.P(zisVar, guhVar2, guhVar);
                }
                jmg.d("Required value was null.");
                lr6.f();
                return null;
            case 4:
                guh guhVar3 = (guh) obj;
                rgvVar.l = guhVar3;
                if (((Boolean) ((nqw) rgvVar.i).getValue()).booleanValue() && rgvVar.h() != null) {
                    z1o z1oVar = guhVar3 != null ? new z1o(guhVar3.C(0L)) : null;
                    if (!Intrinsics.f(rgvVar.k, z1oVar)) {
                        rgvVar.k = z1oVar;
                        rgvVar.o();
                        rgvVar.q();
                    }
                }
                return Unit.a;
            case 5:
                uhl uhlVar = rgvVar.i;
                and andVar = (and) obj;
                if (!andVar.getHasFocus() && ((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
                    rgvVar.k();
                }
                ((nqw) uhlVar).setValue(Boolean.valueOf(andVar.getHasFocus()));
                return Unit.a;
            case 6:
                rgvVar.m(((Boolean) obj).booleanValue());
                return Unit.a;
            case 7:
                rgvVar.n((lfv) obj);
                return Unit.a;
            default:
                if (rgvVar.a.a().b(((Long) obj).longValue())) {
                    ((nqw) rgvVar.m).setValue(Unit.a);
                    rgvVar.o();
                    rgvVar.q();
                }
                return Unit.a;
        }
    }
}
