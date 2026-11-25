package defpackage;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xe30 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ els c;
    public final /* synthetic */ j1s d;
    public final /* synthetic */ els e;
    public final /* synthetic */ els f;

    public /* synthetic */ xe30(j1s j1sVar, els elsVar, els elsVar2, els elsVar3) {
        this.d = j1sVar;
        this.c = elsVar;
        this.e = elsVar2;
        this.f = elsVar3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        byte b = this.b;
        els elsVar = this.f;
        els elsVar2 = this.e;
        j1s j1sVar = this.d;
        els elsVar3 = this.c;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue == 21589) {
                    if (jLongValue < 1) {
                        k530.n("bad zip: extended timestamp extra too short");
                        return null;
                    }
                    byte b2 = j1sVar.readByte();
                    boolean z = (b2 & 1) == 1;
                    boolean z2 = (b2 & 2) == 2;
                    boolean z3 = (b2 & 4) == 4;
                    long j = z ? 5L : 1L;
                    if (z2) {
                        j += 4;
                    }
                    if (z3) {
                        j += 4;
                    }
                    if (jLongValue < j) {
                        k530.n("bad zip: extended timestamp extra too short");
                        return null;
                    }
                    if (z) {
                        elsVar3.b = Integer.valueOf(j1sVar.c());
                    }
                    if (z2) {
                        elsVar2.b = Integer.valueOf(j1sVar.c());
                    }
                    if (z3) {
                        elsVar.b = Integer.valueOf(j1sVar.c());
                    }
                }
                return Unit.a;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                long jLongValue2 = ((Long) obj2).longValue();
                if (iIntValue2 == 1) {
                    if (elsVar3.b != null) {
                        k530.n("bad zip: NTFS extra attribute tag 0x0001 repeated");
                        return null;
                    }
                    if (jLongValue2 != 24) {
                        k530.n("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                        return null;
                    }
                    elsVar3.b = Long.valueOf(j1sVar.e());
                    elsVar2.b = Long.valueOf(j1sVar.e());
                    elsVar.b = Long.valueOf(j1sVar.e());
                }
                return Unit.a;
        }
    }

    public /* synthetic */ xe30(els elsVar, j1s j1sVar, els elsVar2, els elsVar3) {
        this.c = elsVar;
        this.d = j1sVar;
        this.e = elsVar2;
        this.f = elsVar3;
    }
}
